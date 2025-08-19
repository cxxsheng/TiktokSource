package X;

import X.C1EQ1;
import X.C1EQ2;
import X.C1EQ9;
import X.InterfaceC983050ba0;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.pin_tab.PinTopTabSnackBar;
import com.ss.android.ugc.aweme.feed.pin_tab.ab.PinTopTabSnackBarMainConfigExp;
import com.ss.android.ugc.aweme.feed.pin_tab.popview.PinTopTabSnackBarTrigger;
import com.ss.android.ugc.aweme.homepage.edit.PinTopFailedReason;
import com.ss.android.ugc.aweme.homepage.edit.pintop.component.PzPinTopTask;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQ7, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EQ7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final int i, final Activity activity, final Aweme aweme, final C1EQA iPinTopTabSnackBarConfig, final C1EQ8 c1eq8, final String enterFrom, final Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(iPinTopTabSnackBarConfig, "iPinTopTabSnackBarConfig");
        if (!(activity instanceof FragmentActivity)) {
            c1eq8.onShowFailed("activity is not FragmentActivity");
            return;
        }
        if (!AccountProxyService.userService().isLogin()) {
            c1eq8.onShowFailed("not login");
            return;
        }
        if (i != 0) {
            c1eq8.onShowFailed("not in recommend");
            return;
        }
        if (aweme.isAd()) {
            c1eq8.onShowFailed("is ad");
            return;
        }
        if (CollectionsKt___CollectionsKt.contains(C1141710fhu.LIZ((FragmentActivity) activity).c, aweme.getAid())) {
            c1eq8.onShowFailed("avoid tab land guide");
            return;
        }
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            String componentId = iPinTopTabSnackBarConfig.getComponentId();
            String strLIZJ = C2208701BPt.LIZJ(i);
            if (strLIZJ == null) {
                strLIZJ = "homepage_hot";
            }
            pinTopAbility.ym(componentId, strLIZJ, new InterfaceC1006720cCB() { // from class: X.1EQ6
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r2v0, types: [X.1EQ4] */
                @Override // X.InterfaceC1006720cCB
                public final void LIZ(final PzPinTopTask pzPinTopTask, PinTopFailedReason reason, String str) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (pzPinTopTask != null && reason == PinTopFailedReason.SUCCESS) {
                        if (!Intrinsics.areEqual(iPinTopTabSnackBarConfig.getTabId(), pzPinTopTask.LJIIIIZZ("tab_id"))) {
                            C1EQ8 c1eq82 = c1eq8;
                            if (c1eq82 != null) {
                                c1eq82.onShowFailed("tab_id error");
                                return;
                            }
                            return;
                        }
                        if (!Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(iPinTopTabSnackBarConfig.getTabId()), "homepage_home")) {
                            C1EQ8 c1eq83 = c1eq8;
                            if (c1eq83 != null) {
                                c1eq83.onShowFailed("not showing in top tab");
                                return;
                            }
                            return;
                        }
                        C1EQB c1eqb = C1EQ8.LIZ;
                        final C1EQ8 c1eq84 = c1eq8;
                        final Aweme aweme2 = aweme;
                        final Activity activity2 = activity;
                        final ?? r2 = new C1EQ8() { // from class: X.1EQ4
                            @Override // X.C1EQ8
                            public final void LIZJ() {
                            }

                            @Override // X.C1EQ8
                            public final void onShow() {
                                String aid = aweme2.getAid();
                                if (aid != null) {
                                    C1141710fhu.LIZ((FragmentActivity) activity2).b.add(aid);
                                }
                            }

                            @Override // X.C1EQ8
                            public final void LIZ(PinTopTabSnackBar.HideReason reason2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                            }

                            @Override // X.C1EQ8
                            public final void onShowFailed(String reason2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                            }

                            @Override // X.C1EQ8
                            public final void LIZIZ(PinTopFailedReason reason2, String str2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                            }
                        };
                        c1eqb.getClass();
                        final C1EQ8 c1eq85 = new C1EQ8() { // from class: X.1EQ5
                            @Override // X.C1EQ8
                            public final void LIZJ() {
                                C1EQ8 c1eq86 = c1eq84;
                                if (c1eq86 != null) {
                                    c1eq86.LIZJ();
                                }
                                C1EQ8 c1eq87 = r2;
                                if (c1eq87 != null) {
                                    c1eq87.LIZJ();
                                }
                            }

                            @Override // X.C1EQ8
                            public final void onShow() {
                                C1EQ8 c1eq86 = c1eq84;
                                if (c1eq86 != null) {
                                    c1eq86.onShow();
                                }
                                C1EQ8 c1eq87 = r2;
                                if (c1eq87 != null) {
                                    c1eq87.onShow();
                                }
                            }

                            @Override // X.C1EQ8
                            public final void LIZ(PinTopTabSnackBar.HideReason reason2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                                C1EQ8 c1eq86 = c1eq84;
                                if (c1eq86 != null) {
                                    c1eq86.LIZ(reason2);
                                }
                                C1EQ8 c1eq87 = r2;
                                if (c1eq87 != null) {
                                    c1eq87.LIZ(reason2);
                                }
                            }

                            @Override // X.C1EQ8
                            public final void onShowFailed(String reason2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                                C1EQ8 c1eq86 = c1eq84;
                                if (c1eq86 != null) {
                                    c1eq86.onShowFailed(reason2);
                                }
                                C1EQ8 c1eq87 = r2;
                                if (c1eq87 != null) {
                                    c1eq87.onShowFailed(reason2);
                                }
                            }

                            @Override // X.C1EQ8
                            public final void LIZIZ(PinTopFailedReason reason2, String str2) {
                                Intrinsics.checkNotNullParameter(reason2, "reason");
                                C1EQ8 c1eq86 = c1eq84;
                                if (c1eq86 != null) {
                                    c1eq86.LIZIZ(reason2, str2);
                                }
                                C1EQ8 c1eq87 = r2;
                                if (c1eq87 != null) {
                                    c1eq87.LIZIZ(reason2, str2);
                                }
                            }
                        };
                        final int i2 = i;
                        if (i2 == 0) {
                            final C1EQA c1eqa = iPinTopTabSnackBarConfig;
                            final String str2 = enterFrom;
                            final Map<String, Object> map2 = map;
                            PopViewManager.LJIIIIZZ((LifecycleOwner) activity, new String[]{"PinTopTabSnackBarPopViewRegistry"}, new Function0<Object>() { // from class: com.ss.android.ugc.aweme.feed.pin_tab.PinTopTabHelper$tryShowRecSnackBar$1$onFinish$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    InterfaceC983050ba0 interfaceC983050ba0 = pzPinTopTask;
                                    String tabId = c1eqa.getTabId();
                                    String componentId2 = c1eqa.getComponentId();
                                    String strLIZ = c1eqa.LIZ();
                                    Lazy lazy = PinTopTabSnackBarMainConfigExp.LIZIZ;
                                    String strLIZIZ = ((C1EQ9) lazy.getValue()).LIZIZ();
                                    return new C1EQ2(interfaceC983050ba0, new C1EQ1(tabId, componentId2, ((C1EQ9) lazy.getValue()).LIZJ(), map2, i2, strLIZ, ((C1EQ9) lazy.getValue()).LIZ(), strLIZIZ, str2), c1eq85);
                                }
                            });
                            C112K c112k = C112J.LIZJ;
                            Activity activity3 = activity;
                            PopViewManager.LJIIJJI(C112K.LIZ(c112k, activity3, (LifecycleOwner) activity3), PinTopTabSnackBarTrigger.LIZ);
                            return;
                        }
                        return;
                    }
                    C1EQ8 c1eq86 = c1eq8;
                    if (c1eq86 != null) {
                        c1eq86.onShowFailed(reason.name());
                    }
                }
            });
        }
    }
}
