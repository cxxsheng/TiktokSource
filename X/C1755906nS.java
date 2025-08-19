package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.MultiTabManagerImpl;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1755906nS {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.06p3] */
    public final C1765806p3 LIZ(final DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new AbstractC1941107cE(dataCenter) { // from class: X.06p3
            public final DataCenter LJFF;

            @Override // X.AbstractC1941107cE
            public final NewToolbarButtonConstants LJIIJ() {
                return C1765906p4.LJ;
            }

            @Override // X.AbstractC1941107cE
            public final C1940907cC LJIIIZ() {
                ToolbarButton toolbarButton = ToolbarButton.LANDSCAPE_MULTI_TAB;
                return new C1940907cC(toolbarButton, toolbarButton, 12);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 7);
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.LJFF = dataCenter;
            }

            @Override // X.AbstractC1941107cE
            public final C078W LJI(C1888507Lc button, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(button, "button");
                if (MultiTabManagerImpl.LIZ.LJI(this.LJFF)) {
                    if (!DataCenterExtensionsKt.LIZLLL(this.LJFF, true) || (PadConfigUtils.LIZJ() && OrientationUtils.LJIIL())) {
                        return new C078W() { // from class: X.06w2
                            @Override // X.C078W
                            public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void j0(View view, DataCenter dataCenter2) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter2);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void onDialogClose() {
                                IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void onHide(boolean z3) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z3);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ RedDot q() {
                                return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
                                IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
                                IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ void setAlpha(float f) {
                                IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                            }

                            @Override // X.C078W
                            public final /* synthetic */ boolean showRedDot() {
                                return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                    LIZ(this, view);
                                } else {
                                    OperateMonitor.onClick(view, C1809106w2.class.getName());
                                    LIZ(this, view);
                                }
                            }

                            public static void LIZ(C1809106w2 c1809106w2, View view) {
                                c1809106w2.getClass();
                                String simpleName = null;
                                RxBus.LIZJ().LIZ(new C1809806w9(null));
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        String strLIZ = v2.LIZ();
                                        StringBuilder sb = new StringBuilder();
                                        sb.append(System.currentTimeMillis());
                                        sb.append(",2,");
                                        sb.append(c1809106w2.toString());
                                        sb.append(',');
                                        if (view != null) {
                                            simpleName = view.getClass().getSimpleName();
                                        }
                                        sb.append(simpleName);
                                        sb.append(',');
                                        sb.append(strLIZ);
                                        C0XNL.LIZJ.LIZ(sb.toString());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.com3.tab3.to.LandscapeMultiTabBehavior", "com_bytedance_android_livesdk_vscore_impl_component_tabs_toolbar_LandscapeMultiTabBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }

                            /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
                            /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
                            /* JADX WARN: Removed duplicated region for block: B:59:0x00fb A[SYNTHETIC] */
                            @Override // X.C078W
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final void LLLLLLIL(android.view.View r17, com.bytedance.ies.sdk.widgets.DataCenter r18) {
                                /*
                                    Method dump skipped, instructions count: 253
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C1809106w2.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
                            }
                        };
                    }
                    return null;
                }
                return null;
            }
        };
    }
}
