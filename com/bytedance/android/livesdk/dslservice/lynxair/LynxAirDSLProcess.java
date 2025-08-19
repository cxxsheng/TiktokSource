package com.bytedance.android.livesdk.dslservice.lynxair;

import X.C02ZC;
import X.C1510030pHy;
import X.C1899100zPV;
import X.C2286141ETp;
import X.C2323651Fqi;
import X.C2323691Fqm;
import X.C2323701Fqn;
import X.C2323751Fqs;
import X.C2323801Fqx;
import X.C2323841Fr1;
import X.C2323871Fr4;
import X.C2323911Fr8;
import X.C2323921Fr9;
import X.C818650VxE;
import X.C955860as9;
import X.C956230ask;
import X.C956310ass;
import X.C956430at4;
import X.InterfaceC1510040pHz;
import X.InterfaceC1896740zLh;
import X.InterfaceC2323641Fqh;
import X.InterfaceC956240asl;
import X.InterfaceC956410at2;
import X.InterfaceC956450at6;
import Y.AConsumerS137S0100000_50;
import Y.AConsumerS13S2000000_50;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.live.core.setting.LIVE_DSL_NEW_LYNX_AIR_NO_JS;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.RefType;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.UIGroup;
import com.lynx.tasm.behavior.ui.view.AndroidView;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.UIImage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.SingleSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import javax.xml.transform.Transformer;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class LynxAirDSLProcess implements InterfaceC956410at2 {
    public final C2323801Fqx LIZ = C2323801Fqx.LIZIZ;
    public final HashMap<String, Behavior> LIZIZ = new HashMap<>();
    public final CompositeDisposable LIZJ = new CompositeDisposable();
    public final C818650VxE<C2323701Fqn> LIZLLL = new C818650VxE<>(C2323651Fqi.LIZLLL);
    public ArrayList<InterfaceC1510040pHz> LJ;
    public final C2323921Fr9 LJFF;
    public InterfaceC956450at6 LJI;
    public final boolean LJII;

    @Override // X.InterfaceC956410at2
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LynxAirDSLProcess() {
        /*
            r2 = this;
            r2.<init>()
            X.1Fqx r0 = X.C2323801Fqx.LIZIZ
            r2.LIZ = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.LIZIZ = r0
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            r2.LIZJ = r0
            X.0VxE r1 = new X.0VxE
            X.1Fqi r0 = X.C2323651Fqi.LIZLLL
            r1.<init>(r0)
            r2.LIZLLL = r1
            X.1Fr6 r0 = new com.bytedance.android.live.core.setting.SettingKey<X.C2323921Fr9>() { // from class: X.1Fr6
                static {
                    /*
                        X.1Fr6 r0 = new X.1Fr6
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1Fr6) X.1Fr6.LIZ X.1Fr6
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2323891Fr6.<clinit>():void");
                }

                {
                    /*
                        r6 = this;
                        java.lang.String r1 = "live_dsl_lynx_air_configs"
                        java.lang.String r2 = "直播lynxair配置策略"
                        X.1Fr9 r3 = new X.1Fr9
                        r3.<init>()
                        X.1Fr9 r4 = new X.1Fr9
                        r4.<init>()
                        r5 = 0
                        r0 = r6
                        r0.<init>(r1, r2, r3, r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2323891Fr6.<init>():void");
                }
            }
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.1Fr9 r1 = (X.C2323921Fr9) r1
            r2.LJFF = r1
            X.0rwS r0 = X.C1612010rwS.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L41
        L3e:
            r2.LJII = r1
            return
        L41:
            r1 = 0
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess.<init>():void");
    }

    public final List<Behavior> LJIIIIZZ() {
        Behavior behavior;
        Map mapPlus = MapsKt__MapsKt.plus(C956430at4.LIZJ, C956430at4.LIZIZ);
        for (String str : mapPlus.keySet()) {
            final InterfaceC1896740zLh interfaceC1896740zLh = (InterfaceC1896740zLh) mapPlus.get(str);
            if (this.LIZIZ.get(str) == null && interfaceC1896740zLh != null) {
                HashMap<String, Behavior> map = this.LIZIZ;
                final String lowerCase = str.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                int type = interfaceC1896740zLh.getType();
                if (type != 2) {
                    if (type != 3) {
                        behavior = new Behavior(lowerCase, interfaceC1896740zLh) { // from class: com.bytedance.android.livesdk.dslservice.lynxair.view.LynxAirBehaviorFactory$create$3
                            public final /* synthetic */ String LIZ;
                            public final /* synthetic */ InterfaceC1896740zLh<? extends View> LIZIZ;

                            @Override // com.lynx.tasm.behavior.Behavior
                            public final LynxUI<View> createUI(final LynxContext lynxContext) {
                                final InterfaceC1896740zLh<? extends View> interfaceC1896740zLh2 = this.LIZIZ;
                                final String str2 = this.LIZ;
                                return new LynxUI<View>(lynxContext) { // from class: com.bytedance.android.livesdk.dslservice.lynxair.view.LynxAirBehaviorFactory$create$3$createUI$1
                                    @Override // com.lynx.tasm.behavior.ui.LynxUI
                                    public final void handleLayout() {
                                        super.handleLayout();
                                        C2323651Fqi.LIZLLL.LIZ(new ALambdaS70S1000000_19(str2, 16));
                                        InterfaceC1896740zLh<? extends View> interfaceC1896740zLh3 = interfaceC1896740zLh2;
                                        Intrinsics.checkNotNull(interfaceC1896740zLh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.dsl.api.DSLCustomViewInterface<android.view.View>");
                                        C1899100zPV c1899100zPV = new C1899100zPV(this, getView());
                                        JavaOnlyMap props = getProps();
                                        Intrinsics.checkNotNullExpressionValue(props, "getProps(...)");
                                        interfaceC1896740zLh3.LIZ(c1899100zPV, props);
                                    }

                                    @Override // com.lynx.tasm.behavior.ui.LynxUI
                                    public final View createView(Context context) {
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        return interfaceC1896740zLh2.createView(context);
                                    }
                                };
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(lowerCase);
                                this.LIZ = lowerCase;
                                this.LIZIZ = interfaceC1896740zLh;
                            }
                        };
                    } else {
                        behavior = new Behavior(lowerCase, interfaceC1896740zLh) { // from class: com.bytedance.android.livesdk.dslservice.lynxair.view.LynxAirBehaviorFactory$create$1
                            public final /* synthetic */ String LIZ;
                            public final /* synthetic */ InterfaceC1896740zLh<? extends View> LIZIZ;

                            @Override // com.lynx.tasm.behavior.Behavior
                            public final LynxUI<AndroidView> createUI(final LynxContext lynxContext) {
                                final InterfaceC1896740zLh<? extends View> interfaceC1896740zLh2 = this.LIZIZ;
                                final String str2 = this.LIZ;
                                return new UIView(lynxContext) { // from class: com.bytedance.android.livesdk.dslservice.lynxair.view.LynxAirBehaviorFactory$create$1$createUI$1
                                    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
                                    @Override // com.lynx.tasm.behavior.ui.LynxUI
                                    public void handleLayout() {
                                        super.handleLayout();
                                        C2323651Fqi.LIZLLL.LIZ(new ALambdaS70S1000000_19(str2, 14));
                                        InterfaceC1896740zLh<? extends View> interfaceC1896740zLh3 = interfaceC1896740zLh2;
                                        Intrinsics.checkNotNull(interfaceC1896740zLh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.dsl.api.DSLCustomViewInterface<com.lynx.tasm.behavior.ui.view.AndroidView>");
                                        C1899100zPV c1899100zPV = new C1899100zPV(this, getView());
                                        JavaOnlyMap props = getProps();
                                        Intrinsics.checkNotNullExpressionValue(props, "getProps(...)");
                                        interfaceC1896740zLh3.LIZ(c1899100zPV, props);
                                    }

                                    @Override // com.lynx.tasm.behavior.ui.view.UIView
                                    public AndroidView onCreateView(Context context) {
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        InterfaceC1896740zLh<? extends View> interfaceC1896740zLh3 = interfaceC1896740zLh2;
                                        Intrinsics.checkNotNull(interfaceC1896740zLh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.dsl.api.DSLCustomViewInterface<com.lynx.tasm.behavior.ui.view.AndroidView>");
                                        return (AndroidView) interfaceC1896740zLh3.createView(context);
                                    }
                                };
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(lowerCase);
                                this.LIZ = lowerCase;
                                this.LIZIZ = interfaceC1896740zLh;
                            }
                        };
                    }
                } else {
                    behavior = new Behavior(lowerCase, interfaceC1896740zLh) { // from class: X.0zPW
                        public final /* synthetic */ String LIZ;
                        public final /* synthetic */ InterfaceC1896740zLh<? extends View> LIZIZ;

                        @Override // com.lynx.tasm.behavior.Behavior
                        public final LynxUI createUI(final LynxContext lynxContext) {
                            final InterfaceC1896740zLh<? extends View> interfaceC1896740zLh2 = this.LIZIZ;
                            final String str2 = this.LIZ;
                            return new UIGroup<ViewGroup>(lynxContext) { // from class: com.bytedance.android.livesdk.dslservice.lynxair.view.LynxAirBehaviorFactory$create$2$createUI$1
                                /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View] */
                                @Override // com.lynx.tasm.behavior.ui.LynxUI
                                public void handleLayout() {
                                    super.handleLayout();
                                    C2323651Fqi.LIZLLL.LIZ(new ALambdaS70S1000000_19(str2, 15));
                                    InterfaceC1896740zLh<? extends View> interfaceC1896740zLh3 = interfaceC1896740zLh2;
                                    Intrinsics.checkNotNull(interfaceC1896740zLh3, "null cannot be cast to non-null type com.bytedance.android.livesdk.dsl.api.DSLCustomViewInterface<android.view.ViewGroup>");
                                    C1899100zPV c1899100zPV = new C1899100zPV(this, getView());
                                    JavaOnlyMap props = getProps();
                                    Intrinsics.checkNotNullExpressionValue(props, "getProps(...)");
                                    interfaceC1896740zLh3.LIZ(c1899100zPV, props);
                                }

                                @Override // com.lynx.tasm.behavior.ui.LynxUI
                                public ViewGroup createView(Context context) {
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    View viewCreateView = interfaceC1896740zLh2.createView(context);
                                    Intrinsics.checkNotNull(viewCreateView, "null cannot be cast to non-null type android.view.ViewGroup");
                                    return (ViewGroup) viewCreateView;
                                }
                            };
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(lowerCase);
                            this.LIZ = lowerCase;
                            this.LIZIZ = interfaceC1896740zLh;
                        }
                    };
                }
                map.put(str, behavior);
            }
        }
        this.LIZIZ.put("image", new Behavior() { // from class: X.0qsG
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoSizeImage();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIImage(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIImage(lynxContext);
            }
        });
        Collection<Behavior> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return CollectionsKt___CollectionsKt.toList(collectionValues);
    }

    @Override // X.InterfaceC956410at2
    public final void release() {
        Object objCreateFailure;
        C2323651Fqi.LIZLLL.LIZLLL(AFLambdaS377S0000000_19.get$arr$(71));
        this.LIZJ.clear();
        try {
            this.LIZLLL.LIZJ(AFLambdaS410S0000000_50.get$arr$(19));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.lyn29.lyn70", "rel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS903S0100000_19(thM1869exceptionOrNullimpl, 33));
        }
        this.LIZLLL.LIZIZ.clear();
    }

    public final ContextProviderFactory LJII(C2323751Fqs c2323751Fqs) {
        TemplateBundle templateBundleLIZ;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerProvider(IBulletPerfClient.class, new ALambdaS881S0100000_50(c2323751Fqs, 65));
        if (this.LJII && (templateBundleLIZ = C2323911Fr8.LIZIZ.LIZ(c2323751Fqs)) != null) {
            C2323651Fqi.LIZLLL.LIZ(new ALambdaS903S0100000_19(c2323751Fqs, 30));
            contextProviderFactory.registerHolder(TemplateBundle.class, templateBundleLIZ);
        }
        return contextProviderFactory;
    }

    @Override // X.InterfaceC956410at2
    public final void LIZJ(final Map map, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(key, "key");
        final String str = "";
        final int i = 1;
        this.LIZLLL.LIZLLL(key, new Function1<C2323701Fqn, Unit>() { // from class: com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess$refreshTemplate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C2323701Fqn c2323701Fqn) {
                C2323701Fqn it = c2323701Fqn;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LIZJ(i, str, map);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC956410at2
    public final boolean LJFF(C2323751Fqs c2323751Fqs, String str) {
        if (c2323751Fqs == null) {
            return false;
        }
        C2323801Fqx c2323801Fqx = C2323801Fqx.LIZIZ;
        c2323801Fqx.getClass();
        if (c2323801Fqx.LIZIZ().get(c2323751Fqs) == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC956410at2
    public final void LIZLLL(C2323751Fqs key, InterfaceC956240asl component) {
        Intrinsics.checkNotNullParameter(key, "key");
        C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
        c2323651Fqi.LIZLLL(new ALambdaS903S0100000_19(key, 32));
        if (component instanceof C2323701Fqn) {
            C2323701Fqn c2323701Fqn = (C2323701Fqn) component;
            this.LIZLLL.LIZIZ(key, c2323701Fqn);
            c2323701Fqn.LIZIZ(C2323841Fr1.LIZIZ, false);
            C02ZC.LIZ(c2323701Fqn.LIZJ);
            if (c2323701Fqn.LIZIZ != 1) {
                c2323701Fqn.LIZIZ = 3;
                c2323701Fqn.LIZJ.destroy();
                c2323651Fqi.LIZLLL(new ALambdaS934S0100000_50(component, 45));
                return;
            }
            if (this.LJFF.LIZ() == 1) {
                LynxViewClient lynxViewClient = c2323701Fqn.LJI;
                if (lynxViewClient != null) {
                    c2323701Fqn.LIZJ.removeLynxViewClient(lynxViewClient);
                }
                C2323801Fqx c2323801Fqx = this.LIZ;
                c2323801Fqx.getClass();
                Intrinsics.checkNotNullParameter(component, "component");
                if (key.LIZIZ.length() != 0 || key.LIZJ.length() != 0) {
                    if (c2323801Fqx.LIZIZ().get(key) == null) {
                        c2323801Fqx.LIZIZ().put(key, new LinkedList<>());
                    }
                    LinkedList<InterfaceC956240asl> linkedList = c2323801Fqx.LIZIZ().get(key);
                    if (linkedList != null) {
                        linkedList.offer(component);
                    }
                }
                c2323701Fqn.LIZJ.unRegisterService(C1510030pHy.class);
            }
        }
    }

    @Override // X.InterfaceC956410at2
    public final void LIZIZ(Context context, InterfaceC956450at6 interfaceC956450at6, ArrayList<InterfaceC1510040pHz> arrayList) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJ = arrayList;
        this.LJI = interfaceC956450at6;
    }

    public final void LJIIJ(C2323701Fqn c2323701Fqn, AnnieXLynxView annieXLynxView, ArrayList<InterfaceC1510040pHz> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Collection<? extends InterfaceC1510040pHz> collectionEmptyList = this.LJ;
        if (collectionEmptyList == null) {
            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(collectionEmptyList);
        C1510030pHy c1510030pHy = new C1510030pHy(arrayList);
        c2323701Fqn.LJFF = c1510030pHy;
        annieXLynxView.registerService(C1510030pHy.class, c1510030pHy, RefType.NORMAL);
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess$getLifecycleObserve$3] */
    public final LynxAirDSLProcess$getLifecycleObserve$3 LJIIIZ(final C2323701Fqn c2323701Fqn, final InterfaceC2323641Fqh interfaceC2323641Fqh, final C2286141ETp c2286141ETp, final Long l) {
        final String str = c2323701Fqn.LIZLLL.LIZ;
        final SingleSubject singleSubject = new SingleSubject();
        RxUtilKt.LIZIZ(singleSubject.subscribe(new AConsumerS137S0100000_50((Function1) new Function1<String, Unit>() { // from class: com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess$getLifecycleObserve$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                C2286141ETp c2286141ETp2;
                C2323701Fqn c2323701Fqn2 = c2323701Fqn;
                boolean z = true;
                c2323701Fqn2.LIZIZ = 1;
                String str3 = c2323701Fqn2.LJII;
                if (str3 == null) {
                    str3 = "UnKnown";
                }
                this.getClass();
                if (!Intrinsics.areEqual(str3, "NodeCache") && !Intrinsics.areEqual(str3, "LocalRawData")) {
                    z = false;
                }
                if (LIVE_DSL_NEW_LYNX_AIR_NO_JS.INSTANCE.getValue().booleanValue()) {
                    if (!C2323871Fr4.LIZ.getValue().booleanValue() && (c2286141ETp2 = c2286141ETp) != null) {
                        c2286141ETp2.LIZ(new AConsumerS13S2000000_50(str, str3, 0));
                    }
                    c2323701Fqn.LIZIZ(C2323691Fqm.LIZIZ, false);
                    InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                    if (interfaceC2323641Fqh2 != null) {
                        interfaceC2323641Fqh2.LIZIZ(c2323701Fqn, z, str3);
                    }
                } else {
                    InterfaceC2323641Fqh interfaceC2323641Fqh3 = interfaceC2323641Fqh;
                    if (interfaceC2323641Fqh3 != null) {
                        interfaceC2323641Fqh3.LIZIZ(c2323701Fqn, z, str3);
                    }
                    if (!z) {
                        C2286141ETp c2286141ETp3 = c2286141ETp;
                        if (c2286141ETp3 != null) {
                            c2286141ETp3.LIZ(new AConsumerS13S2000000_50(str, str3, 1));
                        }
                        c2323701Fqn.LIZIZ(C2323691Fqm.LIZIZ, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 9), new AConsumerS137S0100000_50((Function1) new ALambdaS522S0200000_50(c2323701Fqn, interfaceC2323641Fqh, 12), 9)), this.LIZJ);
        return new IAnnieXLifeCycle() { // from class: com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess$getLifecycleObserve$3
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final String shouldRedirectImageUrl(String str2) {
                return null;
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str, 7));
                singleSubject.onSuccess("");
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str, 8));
                singleSubject.onSuccess("");
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingSetup(Map<String, Object> map) {
                Object obj;
                long jCurrentTimeMillis;
                HashMap map2;
                Long l2;
                Long l3 = l;
                String str2 = str;
                C2323701Fqn c2323701Fqn2 = c2323701Fqn;
                try {
                    IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
                    if (!C2323871Fr4.LIZ.getValue().booleanValue()) {
                        return;
                    }
                    Unit unit = null;
                    if (map == null) {
                        obj = null;
                    } else {
                        obj = map.get("setup_timing");
                    }
                    if ((obj instanceof HashMap) && (map2 = (HashMap) obj) != null && (l2 = (Long) map2.get("load_template_end")) != null) {
                        jCurrentTimeMillis = l2.longValue();
                    } else {
                        jCurrentTimeMillis = System.currentTimeMillis();
                    }
                    if (l3 != null) {
                        long jLongValue = l3.longValue();
                        C2323651Fqi c2323651Fqi = C2323651Fqi.LIZLLL;
                        long j = jCurrentTimeMillis - jLongValue;
                        String str3 = c2323701Fqn2.LJII;
                        if (str3 == null) {
                            str3 = "UnKnown";
                        }
                        c2323651Fqi.LJIIIIZZ(j, str2, str3);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.dsl1.lyn29.LynxAirDSLProcess$getLifecycleObserve$3", "otimset3", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onPageStart(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS144S1100000_19(str, e, 3));
                if (!singleSubject.LIZIZ()) {
                    singleSubject.onError(e);
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str2);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS26S2000000_19(str, str2, 2));
                if (!singleSubject.LIZIZ()) {
                    SingleSubject<String> singleSubject2 = singleSubject;
                    if (str2 == null) {
                        str2 = "";
                    }
                    singleSubject2.onError(new Exception(str2));
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
                IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS70S1000000_19(str, 9));
                if (!C2323871Fr4.LIZ.getValue().booleanValue()) {
                    singleSubject.onSuccess("");
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                String string;
                IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                C2323651Fqi.LIZLLL.LIZLLL(new ALambdaS174S1100000_50(str, lynxError, 5));
                if (!singleSubject.LIZIZ()) {
                    SingleSubject<String> singleSubject2 = singleSubject;
                    if (lynxError == null || (string = lynxError.toString()) == null) {
                        string = "";
                    }
                    singleSubject2.onError(new Exception(string));
                }
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTemplateReady(String resFrom, boolean z) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                if (this.a.LJII) {
                    InterfaceC2323641Fqh interfaceC2323641Fqh2 = interfaceC2323641Fqh;
                    if (interfaceC2323641Fqh2 != null) {
                        interfaceC2323641Fqh2.LIZ();
                    }
                    C2323701Fqn c2323701Fqn2 = c2323701Fqn;
                    switch (resFrom.hashCode()) {
                        case -1785310379:
                            if (resFrom.equals("cdnCache")) {
                                resFrom = "LocalCdnCacheData";
                                break;
                            }
                            break;
                        case -318613945:
                            if (resFrom.equals("externalTemplateBundle")) {
                                resFrom = "NodeCache";
                                break;
                            }
                            break;
                        case 98349:
                            if (resFrom.equals("cdn")) {
                                resFrom = "RemoteData";
                                break;
                            }
                            break;
                        case 98230121:
                            if (resFrom.equals("gecko")) {
                                resFrom = "LocalRawData";
                                break;
                            }
                            break;
                    }
                    c2323701Fqn2.LJII = resFrom;
                }
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onModuleMethodInvoked(String str2, String str3, int i) {
                IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str2, str3, i);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str2) {
                IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str2);
            }

            @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
            public final void loadImage(Context context, String str2, String str3, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str2, str3, f, f2, transformer, completionHandler);
            }
        };
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LIZ(C956230ask template, String data, Context context, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(context, "context");
        return LJIIJJI(this, template, data, c955860as9, context, interfaceC2323641Fqh);
    }

    @Override // X.InterfaceC956410at2
    public final InterfaceC956240asl LJ(C956230ask template, String data, ViewGroup viewGroup, C955860as9 c955860as9, InterfaceC2323641Fqh interfaceC2323641Fqh) {
        C956310ass c956310ass;
        Intrinsics.checkNotNullParameter(template, "template");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2323701Fqn c2323701FqnLJIIJJI = LJIIJJI(this, template, data, c955860as9, context, interfaceC2323641Fqh);
        if (LIVE_DSL_NEW_LYNX_AIR_NO_JS.INSTANCE.getValue().booleanValue() && (c956310ass = template.LIZLLL) != null) {
            AnnieXLynxView annieXLynxView = c2323701FqnLJIIJJI.LIZJ;
            int iLJIIJ = (int) c956310ass.LIZIZ;
            if (iLJIIJ >= 0) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(iLJIIJ);
            }
            int iLJIIJ2 = (int) c956310ass.LIZ;
            if (iLJIIJ2 >= 0) {
                iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(iLJIIJ2);
            }
            viewGroup.addView(annieXLynxView, new ViewGroup.LayoutParams(iLJIIJ, iLJIIJ2));
            return c2323701FqnLJIIJJI;
        }
        viewGroup.addView(c2323701FqnLJIIJJI.LIZJ);
        return c2323701FqnLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02a3  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2323701Fqn LJIIJJI(final com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess r43, X.C956230ask r44, java.lang.String r45, final X.C955860as9 r46, android.content.Context r47, final X.InterfaceC2323641Fqh r48) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess.LJIIJJI(com.bytedance.android.livesdk.dslservice.lynxair.LynxAirDSLProcess, X.0ask, java.lang.String, X.0as9, android.content.Context, X.1Fqh):X.1Fqn");
    }
}
