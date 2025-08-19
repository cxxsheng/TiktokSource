package com.bytedance.android.livesdk.dslservice;

import X.C06FY;
import X.C06MW;
import X.C1510000pHv;
import X.C2323751Fqs;
import X.C2323781Fqv;
import X.C2323801Fqx;
import X.C2323831Fr0;
import X.C2323911Fr8;
import X.C2323971FrE;
import X.C956390at0;
import X.C956430at4;
import X.InterfaceC1896740zLh;
import X.InterfaceC956410at2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.dslservice.TriangleServiceWidget;
import com.bytedance.android.livesdk.dslservice.util.DSLTemplateCenter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class DSLServiceImpl implements IDSLManagerService {
    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public InterfaceC956410at2 createDummy() {
        return new C956390at0();
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public LayerDescriptor<? extends LayerContext> getDescriptor() {
        return new C06FY<MiddlewareBaseLayerContext>() { // from class: X.06Mr
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return TriangleServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C787200Unb.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getTriangleService();
            }
        };
    }

    public DSLServiceImpl() {
        ServiceManager.registerService(IDSLManagerService.class, this);
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public void onClear() {
        try {
            C1510000pHv.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(67));
            SlcRenderContext slcRenderContext = C2323971FrE.LIZ;
            if (slcRenderContext != null) {
                slcRenderContext.destroy();
            }
            C2323971FrE.LIZ = null;
            C2323781Fqv.LIZJ.LIZIZ().evictAll();
            C2323801Fqx.LIZIZ.LIZIZ().evictAll();
            DSLTemplateCenter.LJ.clear();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.dsl5", "ocle", "java/lang/Throwable", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(th, "SliceLoadError");
        }
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public C06MW createDSLTemplateCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new DSLTemplateCenter(dataCenter);
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public boolean hasLocalGlobalCache(C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (C2323831Fr0.LIZIZ.LIZ(key) == null && C2323911Fr8.LIZIZ.LIZ(key) == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public InterfaceC956410at2 createDSLManager(Context context, DataCenter dataCenter) {
        return new InterfaceC956410at2() { // from class: X.0at3
            public static boolean LJ;
            public final ArrayList<InterfaceC1510040pHz> LIZ = new ArrayList<>();
            public final ArrayList<String> LIZIZ = CollectionsKt__CollectionsKt.arrayListOf("Slice", "LynxAir", "Lynx");
            public final HashMap<String, InterfaceC956410at2> LIZJ = new HashMap<>();
            public InterfaceC956450at6 LIZLLL;

            @Override // X.InterfaceC956410at2
            public final void release() {
                InterfaceC956450at6 interfaceC956450at6 = this.LIZLLL;
                if (interfaceC956450at6 != null) {
                    interfaceC956450at6.clear();
                }
                Iterator<Map.Entry<String, InterfaceC956410at2>> it = this.LIZJ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().release();
                }
            }

            {
                if (!LJ) {
                    LJ = true;
                    C956430at4.LIZ("Normal_container", new AbstractC950990akI<C042W>() { // from class: X.0at8
                        @Override // X.InterfaceC1896740zLh
                        public final View createView(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            return new C042W(context2);
                        }
                    });
                    C956430at4.LIZ("Constraint_container", new AbstractC950990akI<ConstraintLayout>() { // from class: X.0at7
                        @Override // X.InterfaceC1896740zLh
                        public final View createView(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            return new C042V(context2);
                        }
                    });
                    C956430at4.LIZIZ("LivePDPFlexWidthView", new InterfaceC1896740zLh<C283310Awo>() { // from class: X.0akO
                        @Override // X.InterfaceC1896740zLh
                        public final <D> void LIZ(AbstractC951020akL<D, C283310Awo> viewDelegate, Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(viewDelegate, "viewDelegate");
                            Intrinsics.checkNotNullParameter(props, "props");
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final int getType() {
                            return 3;
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final View createView(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            return new C283310Awo(context2);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // X.InterfaceC1896740zLh
                        public final void LIZIZ(SlcFlexElementViewManager viewManger, ISlcViewManager childViewManager, int i, int i2, int i3, int i4) {
                            C283310Awo c283310Awo;
                            Intrinsics.checkNotNullParameter(viewManger, "viewManger");
                            Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                            boolean zLIZ = C0DZ4.LIZ(viewManger.LIZ("default_hide"));
                            VType view = viewManger.getView();
                            if ((view instanceof C283310Awo) && (c283310Awo = (C283310Awo) view) != null && zLIZ) {
                                if (i3 > c283310Awo.getWidth()) {
                                    if (childViewManager.getView().getVisibility() == 0) {
                                        UtilityKotlinExtentionsKt.LJIJI(childViewManager.getView());
                                        View lastSeparateView = c283310Awo.getLastSeparateView();
                                        if (lastSeparateView != null) {
                                            UtilityKotlinExtentionsKt.LJIJI(lastSeparateView);
                                        }
                                        c283310Awo.getAutoGoneViewSet().add(childViewManager.getView());
                                        View lastSeparateView2 = c283310Awo.getLastSeparateView();
                                        if (lastSeparateView2 != null) {
                                            c283310Awo.getAutoGoneViewSet().add(lastSeparateView2);
                                        }
                                    }
                                } else if (childViewManager.getView().getVisibility() == 8) {
                                    Iterator<View> it = c283310Awo.getAutoGoneViewSet().iterator();
                                    while (it.hasNext()) {
                                        View next = it.next();
                                        if (Intrinsics.areEqual(next, childViewManager.getView()) || Intrinsics.areEqual(next, c283310Awo.getLastSeparateView())) {
                                            UtilityKotlinExtentionsKt.LJIL(next);
                                        }
                                    }
                                }
                                Object objLIZ = childViewManager.LIZ("is_separate");
                                if (objLIZ != null && C0DZ4.LIZ(objLIZ)) {
                                    c283310Awo.setLastSeparateView(childViewManager.getView());
                                } else {
                                    c283310Awo.setLastSeparateView(null);
                                }
                            }
                        }
                    });
                    C956430at4.LIZIZ("liveforcefontfamilytext", new InterfaceC1896740zLh<C041D>() { // from class: X.0akM
                        @Override // X.InterfaceC1896740zLh
                        public final <D> void LIZ(AbstractC951020akL<D, C041D> viewDelegate, Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(viewDelegate, "viewDelegate");
                            Intrinsics.checkNotNullParameter(props, "props");
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final int getType() {
                            return 1;
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final View createView(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            TextView textView = new TextView(context2) { // from class: X.041D
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(context2);
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                }

                                @Override // android.widget.TextView, android.view.View
                                public final boolean onTouchEvent(MotionEvent motionEvent) {
                                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                    if (boolValueOf != null) {
                                        boolean zBooleanValue = boolValueOf.booleanValue();
                                        try {
                                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                                return zBooleanValue;
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.li.dsl1.sl.v.LiveForceFontFamilyTextView", "com_bytedance_android_livesdk_dslservice_slice_view_LiveForceFontFamilyTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                        return zBooleanValue;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                            };
                            textView.setTypeface(Typeface.SANS_SERIF);
                            return textView;
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final void LIZIZ(SlcFlexElementViewManager viewManger, ISlcViewManager childViewManager, int i, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(viewManger, "viewManger");
                            Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                        }
                    });
                    InterfaceC1896740zLh<C592300N4v> interfaceC1896740zLh = new InterfaceC1896740zLh<C592300N4v>() { // from class: X.0akJ
                        @Override // X.InterfaceC1896740zLh
                        public final int getType() {
                            return 3;
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final View createView(Context context2) {
                            Intrinsics.checkNotNullParameter(context2, "context");
                            return new C592300N4v(context2);
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final <D> void LIZ(final AbstractC951020akL<D, C592300N4v> viewDelegate, Map<String, ? extends Object> props) {
                            Intrinsics.checkNotNullParameter(viewDelegate, "viewDelegate");
                            Intrinsics.checkNotNullParameter(props, "props");
                            boolean zLIZ = C0DZ4.LIZ(props.get("default_hide"));
                            final C592300N4v c592300N4v = (C592300N4v) viewDelegate.LIZIZ;
                            if (c592300N4v != null) {
                                c592300N4v.reset();
                                if (zLIZ) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c592300N4v.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0akK
                                        public int a;

                                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                        public final void onGlobalLayout() {
                                            T t2;
                                            int width = c592300N4v.getWidth();
                                            int iLIZIZ = viewDelegate.LIZIZ();
                                            AbstractC951020akL abstractC951020akL = null;
                                            int iLJFF = 0;
                                            for (int i = 0; i < iLIZIZ; i++) {
                                                AbstractC951020akL abstractC951020akLLIZ = viewDelegate.LIZ(i);
                                                if ((abstractC951020akLLIZ instanceof AbstractC951020akL) && abstractC951020akLLIZ != null) {
                                                    iLJFF = iLJFF + abstractC951020akLLIZ.LJFF() + abstractC951020akLLIZ.LIZJ() + abstractC951020akLLIZ.LIZLLL();
                                                    if (iLJFF > width) {
                                                        abstractC951020akLLIZ.LJI();
                                                        if (abstractC951020akL != null) {
                                                            abstractC951020akL.LJI();
                                                        }
                                                        c592300N4v.getAutoGoneViewSet().add(new WeakReference<>(abstractC951020akLLIZ.LIZ));
                                                        if (abstractC951020akL != null && (t2 = abstractC951020akL.LIZ) != 0) {
                                                            c592300N4v.getAutoGoneViewSet().add(new WeakReference<>(t2));
                                                        }
                                                        ALogger.i("PdpFlexWidthViewManager", "remove view.");
                                                    }
                                                    Object objLJ = abstractC951020akLLIZ.LJ();
                                                    if (objLJ != null && C0DZ4.LIZ(objLJ)) {
                                                        abstractC951020akL = abstractC951020akLLIZ;
                                                    }
                                                }
                                            }
                                            int i2 = this.a;
                                            this.a = i2 + 1;
                                            if (i2 > 6 || (c592300N4v.getChildCount() == viewDelegate.LIZIZ() && width > 0 && iLJFF > 0)) {
                                                try {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c592300N4v.getViewTreeObserver(), this);
                                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.lyn29.v.LiveLynxAirWidthAutoGoneViewManager$bindPropData$1", "onGlobalLayout", "java/lang/Throwable", ProfileManager.VERSION);
                                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                                }
                                            }
                                        }
                                    });
                                }
                            }
                        }

                        @Override // X.InterfaceC1896740zLh
                        public final void LIZIZ(SlcFlexElementViewManager viewManger, ISlcViewManager childViewManager, int i, int i2, int i3, int i4) {
                            Intrinsics.checkNotNullParameter(viewManger, "viewManger");
                            Intrinsics.checkNotNullParameter(childViewManager, "childViewManager");
                        }
                    };
                    HashMap<String, InterfaceC1896740zLh<? extends View>> map = C956430at4.LIZIZ;
                    if (!map.containsKey("LivePDPFlexWidthView")) {
                        map.put("LivePDPFlexWidthView", interfaceC1896740zLh);
                    }
                    SliceRender sliceRender = SliceRender.INSTANCE;
                    ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new BaseSlcPoolCreator() { // from class: X.0CTN
                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final boolean canPreCreate() {
                            return true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final String getElementType() {
                            return "Image";
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final int poolSize() {
                            return 5;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final float threshold() {
                            return 0.2f;
                        }
                    }, new BaseSlcPoolCreator() { // from class: X.0DuW
                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final boolean canPreCreate() {
                            return true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final String getElementType() {
                            return "LivePDPFlexWidthView";
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final int poolSize() {
                            return 2;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final float threshold() {
                            return 0.2f;
                        }
                    }, new BaseSlcPoolCreator() { // from class: X.0CTO
                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final boolean canPreCreate() {
                            return true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final String getElementType() {
                            return "Text";
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final int poolSize() {
                            return 5;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final float threshold() {
                            return 0.2f;
                        }
                    }, new BaseSlcPoolCreator() { // from class: X.0CTP
                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final boolean canPreCreate() {
                            return true;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final String getElementType() {
                            return "View";
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final int poolSize() {
                            return 5;
                        }

                        @Override // com.bytedance.android.ecom.arch.slice.render.cache.BaseSlcPoolCreator, com.bytedance.android.ecom.arch.slice.render.cache.ISlcPoolCreator
                        public final float threshold() {
                            return 0.2f;
                        }
                    });
                    sliceRender.getClass();
                    SliceRender.LIZLLL("Live", arrayListArrayListOf);
                }
            }

            public final InterfaceC956410at2 LJII(String str) {
                InterfaceC956410at2 interfaceC956410at2 = this.LIZJ.get(str);
                if (interfaceC956410at2 == null) {
                    return new C956390at0();
                }
                return interfaceC956410at2;
            }

            @Override // X.InterfaceC956410at2
            public final void LJI(Context context2) {
                Intrinsics.checkNotNullParameter(context2, "context");
                ALogger.i("TriangleManager", "initFramework.");
                Iterator<Map.Entry<String, InterfaceC956410at2>> it = this.LIZJ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LJI(context2);
                }
            }

            @Override // X.InterfaceC956410at2
            public final void LIZLLL(C2323751Fqs key, InterfaceC956240asl interfaceC956240asl) {
                String str;
                Intrinsics.checkNotNullParameter(key, "key");
                if (interfaceC956240asl instanceof C2323701Fqn) {
                    str = "LynxAir";
                } else if (interfaceC956240asl instanceof C2323721Fqp) {
                    str = "Slice";
                } else {
                    str = "Unknown";
                }
                LJII(str).LIZLLL(key, interfaceC956240asl);
            }

            @Override // X.InterfaceC956410at2
            public final boolean LJFF(C2323751Fqs c2323751Fqs, String str) {
                if (str != null) {
                    return Intrinsics.areEqual(Boolean.valueOf(LJII(str).LJFF(c2323751Fqs, str)), Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC956410at2
            public final void LIZJ(Map map, C2323751Fqs key) {
                Intrinsics.checkNotNullParameter(key, "key");
                Iterator<Map.Entry<String, InterfaceC956410at2>> it = this.LIZJ.entrySet().iterator();
                while (it.hasNext()) {
                    it.next().getValue().LIZJ(map, key);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00ab  */
            @Override // X.InterfaceC956410at2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(final android.content.Context r6, X.InterfaceC956450at6 r7, java.util.ArrayList<X.InterfaceC1510040pHz> r8) {
                /*
                    r5 = this;
                    java.lang.String r0 = "context"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0aPZ r0 = new X.0aPZ
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0aPa r0 = new X.0aPa
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0aPe r0 = new X.0aPe
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0pHq r0 = new X.0pHq
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0at5 r0 = new X.0at5
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0aPc r0 = new X.0aPc
                    r0.<init>()
                    r1.add(r0)
                    java.util.ArrayList<X.0pHz> r1 = r5.LIZ
                    X.0atD r0 = new X.0atD
                    r0.<init>(r6)
                    r1.add(r0)
                    r5.LIZLLL = r7
                    if (r7 == 0) goto L52
                    r7.LIZ()
                L52:
                    java.util.ArrayList<java.lang.String> r0 = r5.LIZIZ
                    java.util.Iterator r4 = r0.iterator()
                L58:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto Lb1
                    java.lang.Object r3 = r4.next()
                    java.lang.String r3 = (java.lang.String) r3
                    java.util.HashMap<java.lang.String, X.0at2> r2 = r5.LIZJ
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    int r1 = r3.hashCode()
                    r0 = -1994808941(0xffffffff8919a193, float:-1.8492677E-33)
                    if (r1 == r0) goto L9d
                    r0 = 2383927(0x246037, float:3.340593E-39)
                    if (r1 == r0) goto L8f
                    r0 = 79973746(0x4c44d72, float:4.61505E-36)
                    if (r1 != r0) goto Lab
                    java.lang.String r0 = "Slice"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto Lab
                    com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess r0 = new com.bytedance.android.livesdk.dslservice.slice.SliceDSLProcess
                    r0.<init>()
                L8b:
                    r2.put(r3, r0)
                    goto L58
                L8f:
                    java.lang.String r0 = "Lynx"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto Lab
                    com.bytedance.android.livesdk.dslservice.lynx.LynxProcess r0 = new com.bytedance.android.livesdk.dslservice.lynx.LynxProcess
                    r0.<init>()
                    goto L8b
                L9d:
                    java.lang.String r0 = "LynxAir"
                    boolean r0 = r3.equals(r0)
                    if (r0 == 0) goto Lab
                    com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess r0 = new com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess
                    r0.<init>()
                    goto L8b
                Lab:
                    X.0at0 r0 = new X.0at0
                    r0.<init>()
                    goto L8b
                Lb1:
                    java.util.HashMap<java.lang.String, X.0at2> r0 = r5.LIZJ
                    java.util.Set r0 = r0.entrySet()
                    java.util.Iterator r3 = r0.iterator()
                Lbb:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto Ld5
                    java.lang.Object r0 = r3.next()
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                    java.lang.Object r2 = r0.getValue()
                    X.0at2 r2 = (X.InterfaceC956410at2) r2
                    X.0at6 r1 = r5.LIZLLL
                    java.util.ArrayList<X.0pHz> r0 = r5.LIZ
                    r2.LIZIZ(r6, r1, r0)
                    goto Lbb
                Ld5:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C956420at3.LIZIZ(android.content.Context, X.0at6, java.util.ArrayList):void");
            }

            @Override // X.InterfaceC956410at2
            public final InterfaceC956240asl LIZ(C956230ask template, String data, Context context2, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
                Intrinsics.checkNotNullParameter(template, "template");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(context2, "context");
                return LJII(template.LIZJ).LIZ(template, data, context2, c955860as9, interfaceC2323641Fqh);
            }

            @Override // X.InterfaceC956410at2
            public final InterfaceC956240asl LJ(C956230ask template, String data, ViewGroup viewGroup, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
                Intrinsics.checkNotNullParameter(template, "template");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                return LJII(template.LIZJ).LJ(template, data, viewGroup, c955860as9, interfaceC2323641Fqh);
            }
        };
    }

    @Override // com.bytedance.android.livesdk.dsl.api.IDSLManagerService
    public <T extends View> void registerCustomViewManger(String name, InterfaceC1896740zLh<T> customProvider, String type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(customProvider, "customProvider");
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "Slice")) {
            C956430at4.LIZIZ(name, customProvider);
            return;
        }
        if (Intrinsics.areEqual(type, "LynxAir")) {
            HashMap<String, InterfaceC1896740zLh<? extends View>> map = C956430at4.LIZIZ;
            if (map.containsKey(name)) {
                return;
            }
            map.put(name, customProvider);
            return;
        }
        C956430at4.LIZ(name, customProvider);
    }
}
