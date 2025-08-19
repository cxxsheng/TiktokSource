package X;

import Y.AObserverS271S0100000_42;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.poi.newdetail.component.BottomBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15MO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15MO extends BaseDitoView<C1909030zfW> {
    public BottomBar v;
    public PoiBundle w;
    public final C15MH x;
    public boolean y;
    public boolean z;

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.y = true;
        BottomBar bottomBar = this.v;
        if (bottomBar != null) {
            bottomBar.LIZ(false);
        }
        this.v = null;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.w = poiBundle;
        getDataCenter().LJJJJZI(0, "poi_footer_card_refresh_event").observe(this, new AObserverS271S0100000_42(this, 32));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.15MP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                Activity activity;
                int iLIZ;
                C0UPR c0uprLIZJ;
                int iDp2px;
                String resourceEntryName;
                C15MO c15mo = this.a;
                if (!c15mo.y && !c15mo.z && !HostServiceUtilsKt.LJJJI().LIZIZ()) {
                    c15mo.x.getClass();
                    long j = HostServiceUtilsKt.LJJJJZ().getLong("poi_repo", "last_location_bottom_bar_show_time", 0L);
                    int dimensionPixelSize = 0;
                    if (j > 0) {
                        c15mo.x.getClass();
                        if (HostServiceUtilsKt.LJJJJZ().getBoolean("poi_repo", "has_closed_location_bottom_bar_by_user", false)) {
                            if (System.currentTimeMillis() - j < TimeUnit.DAYS.toMillis(7L)) {
                                return;
                            }
                        } else if (C1252500iab.LIZ(j, System.currentTimeMillis())) {
                            return;
                        }
                    }
                    if (HostServiceUtilsKt.LJJIIZI().LJFF()) {
                        return;
                    }
                    Context context = c15mo.getContext();
                    String str = null;
                    if (!(context instanceof Activity) || (activity = (Activity) context) == null) {
                        return;
                    }
                    BottomBar bottomBar = c15mo.v;
                    if (bottomBar != null) {
                        Window window = activity.getWindow();
                        Intrinsics.checkNotNullExpressionValue(window, "activity.window");
                        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "null cannot be cast to non-null type android.view.ViewGroup");
                        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                        int childCount = viewGroup.getChildCount();
                        int i = 0;
                        while (true) {
                            if (i >= childCount) {
                                break;
                            }
                            View childAt = viewGroup.getChildAt(i);
                            int id = childAt.getId();
                            if (id != -1) {
                                try {
                                    resourceEntryName = HostServiceUtilsKt.LJJII().getApplicationContext().getResources().getResourceEntryName(id);
                                    Intrinsics.checkNotNullExpressionValue(resourceEntryName, "{\n            val app = …ceEntryName(id)\n        }");
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.lo.biz.ut.nav10", "gres4nabid", "java/lang/Exception", ProfileManager.VERSION);
                                    resourceEntryName = "";
                                }
                                if (Intrinsics.areEqual("navigationBarBackground", resourceEntryName) && childAt.getVisibility() == 0) {
                                    if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewGroup) & 2) == 0) {
                                        int iDp2px2 = DuxUnitExtensionKt.dp2px(12);
                                        Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
                                        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "navigation_bar_height", "dimen", "android");
                                        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                                            dimensionPixelSize = resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                                        }
                                        iDp2px = iDp2px2 + Math.max(dimensionPixelSize, DuxUnitExtensionKt.dp2px(34));
                                    }
                                }
                            }
                            i++;
                        }
                        iDp2px = DuxUnitExtensionKt.dp2px(46);
                        bottomBar.LIZJ(iDp2px, c15mo);
                        bottomBar.LIZLLL(activity);
                    }
                    String strLJJIJIIJI = c15mo.LJJIJIIJI();
                    C1909030zfW model = c15mo.getModel();
                    if (model != null && (c0uprLIZJ = model.LIZJ()) != null) {
                        iLIZ = c0uprLIZJ.LIZ();
                    } else {
                        iLIZ = UserPublishActiveness.INVALID_VALUE;
                    }
                    C786010Ulg c786010Ulg = new C786010Ulg(strLJJIJIIJI, iLIZ);
                    PoiBundle poiBundle2 = c15mo.w;
                    if (poiBundle2 != null) {
                        str = poiBundle2.sessionId;
                    }
                    C1906960zcB.LIZ(c786010Ulg, str);
                    HostServiceUtilsKt.LJJJI().LIZ();
                }
            }
        });
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiDetailLocationBottomBarDitoView", "com_bytedance_locallife_poi_newdetail_component_PoiDetailLocationBottomBarDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.15MH] */
    public C15MO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC20546415Lf interfaceC20546415Lf = new InterfaceC20546415Lf() { // from class: X.15MG
            @Override // X.InterfaceC20546415Lf
            public final void LIZ() {
            }

            @Override // X.InterfaceC20546415Lf
            public final void onPermissionDenied() {
            }

            @Override // X.InterfaceC20546415Lf
            public final void onPermissionGranted() {
                HostServiceUtilsKt.LJJIIZI().LJ();
            }

            @Override // X.InterfaceC20546415Lf
            public final void LIZIZ() {
                C15MH c15mh = this.LIZ.x;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c15mh.getClass();
                HostServiceUtilsKt.LJJJJZ().LJ(jCurrentTimeMillis, "poi_repo", "last_location_bottom_bar_show_time");
            }

            @Override // X.InterfaceC20546415Lf
            public void onBottomBarEvent(boolean z, boolean z2) {
                C884470Yg6.onBottomBarEvent(this, z, z2);
            }

            @Override // X.InterfaceC20546415Lf
            public final void LIZJ(boolean z, boolean z2) {
                if (z) {
                    getClass();
                    HostServiceUtilsKt.LJJJJZ().LIZIZ("poi_repo", "has_closed_location_bottom_bar_by_user", true);
                }
            }
        };
        BottomBar bottomBar = new BottomBar();
        bottomBar.LIZIZ = interfaceC20546415Lf;
        this.v = bottomBar;
        this.x = new Object() { // from class: X.15MH
        };
    }
}
