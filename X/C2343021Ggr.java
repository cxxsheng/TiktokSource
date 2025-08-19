package X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.GXITrackListener;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.alibaba.gaiax.model.GXTrack;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeDSLAsyncBindingExperiment;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ggr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343021Ggr extends ViewOnAttachStateChangeListenerC2343001Ggp {

    /* renamed from: m, reason: collision with root package name */
    public final C2320931FmK f4906m;
    public final boolean n;
    public final boolean o;
    public boolean p;

    @Override // X.ViewOnAttachStateChangeListenerC2343001Ggp, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View p0) {
        IGXEngineTemplateEngine iGXEngineTemplateEngine;
        Intrinsics.checkNotNullParameter(p0, "p0");
        super.onViewAttachedToWindow(p0);
        View templateView = this.f4906m.getTemplateView();
        if (templateView != null && (iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ) != null) {
            iGXEngineTemplateEngine.onAppear(templateView);
        }
    }

    public final <T extends View> T o2(String id) {
        T t2;
        Intrinsics.checkNotNullParameter(id, "id");
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        View templateView = this.f4906m.getTemplateView();
        IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
        if (iGXEngineTemplateEngine != null) {
            t2 = (T) iGXEngineTemplateEngine.getGXViewById(templateView, id);
        } else {
            t2 = null;
        }
        try {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine.findViewById");
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dsl.liv551", "finvbid", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2343021Ggr(C2320931FmK dslView, Function0<Unit> checkShowListener, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        boolean z;
        super(dslView, checkShowListener, liveGoodsShelvesViewModel);
        Intrinsics.checkNotNullParameter(dslView, "dslView");
        Intrinsics.checkNotNullParameter(checkShowListener, "checkShowListener");
        this.f4906m = dslView;
        Lazy lazy = LiveLocalLifeDSLAsyncBindingExperiment.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        this.n = z;
        this.o = ((Number) lazy.getValue()).intValue() == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m2(final Map map, LiveGoodsShelvesCard liveGoodsShelvesCard, final int i, FragmentActivity fragmentActivity, int i2, final int i3, final C1GS9 c1gs9, Boolean bool) {
        Map map2;
        boolean z;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl1;
        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine;
        String str;
        Map map3;
        Map<String, String> extraSession;
        String string;
        Map<String, String> extraMap;
        String string2;
        int adapterPosition = getAdapterPosition();
        this.e = liveGoodsShelvesCard;
        this.d = fragmentActivity;
        this.g = i2;
        this.c = i3;
        this.f = Boolean.FALSE;
        this.h = c1gs9;
        this.i = bool;
        this.j = adapterPosition;
        if (map != null && map.get("card_UI") != null) {
            Object obj = map.get("card_track");
            if (obj instanceof Map) {
                map2 = (Map) obj;
            } else {
                map2 = null;
            }
            String str2 = "";
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (liveGoodsShelvesCard != null && (extraMap = liveGoodsShelvesCard.getExtraMap()) != 0) {
                        if (value == null || (string2 = value.toString()) == null) {
                            string2 = "";
                        }
                        extraMap.put(key, string2);
                    }
                }
            }
            Object obj2 = map.get("card_session");
            if ((obj2 instanceof Map) && (map3 = (Map) obj2) != null) {
                for (Map.Entry entry2 : map3.entrySet()) {
                    Object key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (liveGoodsShelvesCard != null && (extraSession = liveGoodsShelvesCard.getExtraSession()) != 0) {
                        if (value2 == null || (string = value2.toString()) == null) {
                            string = "";
                        }
                        extraSession.put(key2, string);
                    }
                }
            }
            final String shelfId = String.valueOf(hashCode());
            if (this.n) {
                if (!this.f4906m.getHasBind()) {
                    this.f4906m.setForeground(new ColorDrawable(-1));
                }
                z = true;
            } else if (this.o) {
                z = this.p;
            } else {
                z = false;
            }
            IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
            if (iGXEngineTemplateEngine != null) {
                View templateView = this.f4906m.getTemplateView();
                Object obj3 = map.get("card_UI");
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject((Map) obj3));
                gXTemplateData.setEventListener(new GXIEventListener() { // from class: X.1GhD
                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onAnimationEvent(GXAnimation gXAnimation) {
                        GXIEventListener.DefaultImpls.onAnimationEvent(this, gXAnimation);
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onScrollEvent(GXScroll gXScroll) {
                        GXIEventListener.DefaultImpls.onScrollEvent(this, gXScroll);
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onGestureEvent(GXGesture gxGesture) {
                        String str3;
                        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
                        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2;
                        Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
                        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZ.b;
                        if (liveGoodsShelvesViewModel == null || (str3 = liveGoodsShelvesViewModel.a) == null) {
                            str3 = "";
                        }
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str3);
                        if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(c1gs9))) != null && (liveLocalLifeShelfDSLEngine2 = liveGoodsShelvesViewModelDl12.F) != null) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            String str4 = shelfId;
                            int i4 = i;
                            Map<String, Object> map4 = map;
                            int i5 = i3;
                            linkedHashMap.put("card_ref_key", str4);
                            linkedHashMap.put("view_id", gxGesture.getNodeId());
                            linkedHashMap.put("type", gxGesture.getGestureType());
                            linkedHashMap.put("event_params", gxGesture.getEventParams());
                            linkedHashMap.put("native_list_index", Integer.valueOf(i4));
                            if (C3290019h.LIZ()) {
                                linkedHashMap.put("native_list_index", map4.get("native_list_index"));
                                linkedHashMap.put("tab_id", Integer.valueOf(i5));
                            }
                            liveLocalLifeShelfDSLEngine2.LIZIZ("moduleClickEvent", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap));
                        }
                    }
                });
                gXTemplateData.setTrackListener(new GXITrackListener() { // from class: X.1GhB
                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualClickTrackEvent(GXTrack gXTrack) {
                        GXITrackListener.DefaultImpls.onManualClickTrackEvent(this, gXTrack);
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onTrackEvent(GXTrack gXTrack) {
                        GXITrackListener.DefaultImpls.onTrackEvent(this, gXTrack);
                    }

                    @Override // com.alibaba.gaiax.api.GXITrackListener
                    public void onManualExposureTrackEvent(GXTrack gxTrack) {
                        String str3;
                        LiveGoodsShelvesViewModel liveGoodsShelvesViewModelDl12;
                        LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2;
                        Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
                        View view = gxTrack.getView();
                        if (view != null && view.getVisibility() == 0) {
                            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZ.b;
                            if (liveGoodsShelvesViewModel == null || (str3 = liveGoodsShelvesViewModel.a) == null) {
                                str3 = "";
                            }
                            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str3);
                            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl12 = liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(c1gs9))) != null && (liveLocalLifeShelfDSLEngine2 = liveGoodsShelvesViewModelDl12.F) != null) {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                String str4 = shelfId;
                                int i4 = i;
                                Map<String, Object> map4 = map;
                                int i5 = i3;
                                linkedHashMap.put("card_ref_key", str4);
                                linkedHashMap.put("view_id", gxTrack.getNodeId());
                                linkedHashMap.put("type", "exposure");
                                linkedHashMap.put("event_params", gxTrack.getTrackParams());
                                linkedHashMap.put("native_list_index", Integer.valueOf(i4));
                                if (C3290019h.LIZ()) {
                                    linkedHashMap.put("native_list_index", map4.get("native_list_index"));
                                    linkedHashMap.put("tab_id", Integer.valueOf(i5));
                                }
                                liveLocalLifeShelfDSLEngine2.LIZIZ("moduleClickEvent", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap));
                            }
                        }
                    }
                });
                IGXTemplateEngine.DefaultImpls.bindData$default(iGXEngineTemplateEngine, templateView, gXTemplateData, null, z, new ALambdaS882S0100000_51(this, 290), 4, null);
            }
            LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.b;
            if (liveGoodsShelvesViewModel != null && (str = liveGoodsShelvesViewModel.a) != null) {
                str2 = str;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(str2);
            if (liveLocalLifeViewModelLIZ != null && (liveGoodsShelvesViewModelDl1 = liveLocalLifeViewModelLIZ.dl1(C1GAC.LIZ(c1gs9))) != null && (liveLocalLifeShelfDSLEngine = liveGoodsShelvesViewModelDl1.F) != null) {
                Intrinsics.checkNotNullParameter(shelfId, "shelfId");
                if (C01JR.LIZ()) {
                    liveLocalLifeShelfDSLEngine.LJIILIIL.put(shelfId, new WeakReference<>(this));
                }
            }
        }
    }
}
