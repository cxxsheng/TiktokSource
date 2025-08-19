package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentStatisticLog;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.ReplayToolbarFilterUtils;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplaySpeedUpPlayBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarDeleteBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarResolutionBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarUnfoldedVSMsgBoardBehavior;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.configs.ReplayToolbarLandscapeConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06eS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1700106eS implements InterfaceC1700606eX {
    public final InterfaceC1700206eT LIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class);
        if (abstractC1711206gFLIZ.LJFF() && !abstractC1711206gFLIZ.LJII()) {
            return ReplayToolbarLandscapeConfig.LIZ;
        }
        return new InterfaceC1700206eT() { // from class: X.06f0
            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LIZ(Context context, DataCenter dataCenter2) {
                return C1703406ez.LIZ(this, context, dataCenter2);
            }

            @Override // X.InterfaceC1700206eT
            public final Function1<C1700406eV, Boolean> LIZIZ(Context context, DataCenter dataCenter2) {
                return C1703406ez.LIZJ(context, dataCenter2);
            }

            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LIZJ(Context context, DataCenter dataCenter2) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LJI(Context context, DataCenter dataCenter2) {
                ToolbarButton toolbarButton;
                C078W c078wLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
                boolean z = !ReplayRoomFragmentScopeUtil.LIZ(C1703206ex.class).LJIIL();
                if (AnonymousClass0701.LIZLLL().isSaas()) {
                    toolbarButton = ToolbarButton.REPLAY_CAST_SCREEN;
                } else {
                    toolbarButton = ToolbarButton.VS_CAST_SCREEN;
                }
                C06J0 c06j0LIZJ = C1739306km.LIZJ();
                if (c06j0LIZJ != null) {
                    c078wLIZIZ = c06j0LIZJ.LIZIZ(dataCenter2, false, Boolean.valueOf(z), false);
                } else {
                    c078wLIZIZ = null;
                }
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C1700406eV(c078wLIZIZ, toolbarButton));
                Function1 function1LIZ = ReplayToolbarFilterUtils.LIZ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOf) {
                    if (((Boolean) function1LIZ.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LJFF(Context context, DataCenter dataCenter2) {
                C1707906fi c1707906fiLIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                C1700406eV[] c1700406eVArr = new C1700406eV[4];
                ToolbarButton toolbarButton = ToolbarButton.VS_CACHE;
                InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
                Episode episode = null;
                if (interfaceC1725306iWLIZ != null) {
                    c1707906fiLIZ = interfaceC1725306iWLIZ.LIZ(context, dataCenter2);
                } else {
                    c1707906fiLIZ = null;
                }
                c1700406eVArr[0] = new C1700406eV(c1707906fiLIZ, toolbarButton);
                ToolbarButton toolbarButton2 = ToolbarButton.VS_VISIBILITY_SETTING;
                C06JR c06jrLJJIII = AnonymousClass0701.LJJIII();
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null) {
                    episode = c1819006xdLIZ.a;
                }
                c1700406eVArr[1] = new C1700406eV(c06jrLJJIII.LIZ(context, episode), toolbarButton2);
                c1700406eVArr[2] = new C1700406eV(new ReplayToolbarDeleteBehavior(context, dataCenter2), ToolbarButton.VS_DELETE);
                c1700406eVArr[3] = new C1700406eV(new C078W(context) { // from class: X.06e9
                    public DataCenter a;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void j0(View view, DataCenter dataCenter3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ boolean showRedDot() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1698206e9.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        this.a = dataCenter3;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LIZ(X.C1698206e9 r16, android.view.View r17) {
                        /*
                            r0 = r16
                            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.a
                            if (r2 != 0) goto L12
                            X.06f9 r1 = com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext.Q
                            r1.getClass()
                            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r1 = X.C1704406f9.LIZIZ(r2)
                            if (r1 != 0) goto L12
                            goto L80
                        L12:
                            X.06f9 r2 = com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext.Q
                            com.bytedance.ies.sdk.widgets.DataCenter r1 = r0.a
                            r2.getClass()
                            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r1 = X.C1704406f9.LIZIZ(r1)
                            if (r1 == 0) goto L80
                            X.04Zy r1 = r1.getEpisode()
                            if (r1 == 0) goto L80
                            java.lang.Object r3 = r1.getValue()
                            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r3 = (com.bytedance.android.livesdkapi.depend.model.live.episode.Episode) r3
                            if (r3 == 0) goto L80
                            X.06xV r2 = X.C1704906fE.LIZLLL()
                            java.lang.String r11 = ""
                            if (r2 == 0) goto L61
                            com.bytedance.android.live.base.model.user.IBaseUser r1 = r3.getOwner()
                            if (r1 == 0) goto L45
                            com.bytedance.android.live.base.model.user.IBaseUser r1 = r3.getOwner()
                            java.lang.String r4 = r1.getSecUid()
                            if (r4 != 0) goto L46
                        L45:
                            r4 = r11
                        L46:
                            X.073m r1 = X.C1696306dq.LIZ()
                            com.bytedance.android.live.base.model.user.IBaseUser r1 = r1.getCurrentUser()
                            if (r1 == 0) goto L56
                            java.lang.String r5 = r1.getSecUid()
                            if (r5 != 0) goto L57
                        L56:
                            r5 = r11
                        L57:
                            r6 = 0
                            java.lang.String r8 = "report_anchor"
                            java.lang.String r9 = "more"
                            r10 = 0
                            r7 = r6
                            r2.v0(r3, r4, r5, r6, r7, r8, r9, r10)
                        L61:
                            X.070K r9 = X.C1704906fE.LJFF()
                            com.bytedance.android.live.base.model.user.IBaseUser r1 = r3.getOwner()
                            if (r1 == 0) goto L72
                            java.lang.String r1 = r1.getIdString()
                            if (r1 == 0) goto L72
                            r11 = r1
                        L72:
                            java.lang.String r14 = "more"
                            com.bytedance.ies.sdk.widgets.DataCenter r15 = r0.a
                            java.lang.String r13 = "report_official_account"
                            r10 = 0
                            java.lang.String r12 = ""
                            r16 = 0
                            r9.logReport(r10, r11, r12, r13, r14, r15, r16)
                        L80:
                            X.0XNM r1 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lcf
                            boolean r1 = r1.LIZIZ     // Catch: java.lang.Exception -> Lcf
                            if (r1 == 0) goto Ldb
                            X.0XNL r1 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lcf
                            boolean r1 = r1.LIZIZ()     // Catch: java.lang.Exception -> Lcf
                            if (r1 == 0) goto Ldb
                            java.lang.String r4 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lcf
                            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcf
                            r3.<init>()     // Catch: java.lang.Exception -> Lcf
                            long r1 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lcf
                            r3.append(r1)     // Catch: java.lang.Exception -> Lcf
                            java.lang.String r1 = ",2,"
                            r3.append(r1)     // Catch: java.lang.Exception -> Lcf
                            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lcf
                            r3.append(r0)     // Catch: java.lang.Exception -> Lcf
                            r1 = 44
                            r3.append(r1)     // Catch: java.lang.Exception -> Lcf
                            if (r17 == 0) goto Lb2
                            goto Lb4
                        Lb2:
                            r0 = 0
                            goto Lbc
                        Lb4:
                            java.lang.Class r0 = r17.getClass()     // Catch: java.lang.Exception -> Lcf
                            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lcf
                        Lbc:
                            r3.append(r0)     // Catch: java.lang.Exception -> Lcf
                            r3.append(r1)     // Catch: java.lang.Exception -> Lcf
                            r3.append(r4)     // Catch: java.lang.Exception -> Lcf
                            java.lang.String r1 = r3.toString()     // Catch: java.lang.Exception -> Lcf
                            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lcf
                            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lcf
                            return
                        Lcf:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.a.li.ch.rep2.to.beh.ReplayToolbarVideoReportBehavior"
                            java.lang.String r2 = "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarVideoReportBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        Ldb:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1698206e9.LIZ(X.06e9, android.view.View):void");
                    }
                }, ToolbarButton.VS_REPORT);
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1700406eVArr);
                Function1 function1LIZIZ = C1703406ez.LIZIZ(dataCenter2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMutableListOf) {
                    if (((Boolean) function1LIZIZ.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                Function1<C1700406eV, Boolean> function1LIZLLL = ReplayToolbarFilterUtils.LIZLLL(dataCenter2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Boolean) function1LIZLLL.invoke(next)).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                Function1 function1LJ = ReplayToolbarFilterUtils.LJ();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((Boolean) function1LJ.invoke(next2)).booleanValue()) {
                        arrayList3.add(next2);
                    }
                }
                return arrayList3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LIZLLL(Context context, DataCenter dataCenter2) {
                ToolbarButton toolbarButton;
                C078W c078wLIZIZ;
                ReplaySpeedUpPlayBehavior replaySpeedUpPlayBehaviorLJIIIIZZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                C1700406eV[] c1700406eVArr = new C1700406eV[8];
                if (AnonymousClass0701.LIZLLL().isSaas()) {
                    toolbarButton = ToolbarButton.REPLAY_CAST_SCREEN;
                } else {
                    toolbarButton = ToolbarButton.VS_CAST_SCREEN;
                }
                C06J0 c06j0LIZJ = C1739306km.LIZJ();
                if (c06j0LIZJ != null) {
                    c078wLIZIZ = c06j0LIZJ.LIZIZ(dataCenter2, false, Boolean.FALSE, true);
                } else {
                    c078wLIZIZ = null;
                }
                c1700406eVArr[0] = new C1700406eV(c078wLIZIZ, toolbarButton);
                ToolbarButton toolbarButton2 = ToolbarButton.VS_FAST_PLAY;
                InterfaceC1667106Xy interfaceC1667106XyLJI = C1739306km.LJI();
                if (interfaceC1667106XyLJI != null) {
                    replaySpeedUpPlayBehaviorLJIIIIZZ = interfaceC1667106XyLJI.LJIIIIZZ(toolbarButton2);
                } else {
                    replaySpeedUpPlayBehaviorLJIIIIZZ = null;
                }
                c1700406eVArr[1] = new C1700406eV(replaySpeedUpPlayBehaviorLJIIIIZZ, toolbarButton2);
                c1700406eVArr[2] = new C1700406eV(new ReplayToolbarResolutionBehavior(context, dataCenter2), ToolbarButton.VS_VERTICAL_RESOLUTION);
                c1700406eVArr[3] = new C1700406eV(new C1704106f6(context), ToolbarButton.VS_FLOAT_WINDOW);
                c1700406eVArr[4] = new C1700406eV(new C1678606az(), ToolbarButton.VS_SCHEDULE_CLOSE);
                c1700406eVArr[5] = new C1700406eV(new C078W() { // from class: X.06fC
                    public boolean a;
                    public TextView b;
                    public DataCenter c;

                    @Override // X.C078W
                    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onDialogClose() {
                        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void onHide(boolean z) {
                        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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
                    public final /* synthetic */ void ry(ToolbarButton toolbarButton3) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton3);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ void setAlpha(float f) {
                        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
                    }

                    @Override // X.C078W
                    public final /* synthetic */ boolean showRedDot() {
                        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
                    }

                    public final void LIZIZ() {
                        if (this.a) {
                            TextView textView = this.b;
                            if (textView != null) {
                                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ad9a));
                                return;
                            }
                            return;
                        }
                        TextView textView2 = this.b;
                        if (textView2 == null) {
                            return;
                        }
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b2dc));
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C1704706fC.class.getName());
                            LIZ(this, view);
                        }
                    }

                    @Override // X.C078W
                    public final void j0(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter3);
                    }

                    @Override // X.C078W
                    public final void LLLLLLIL(View view, DataCenter dataCenter3) {
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(dataCenter3, "dataCenter");
                        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter3);
                        this.c = dataCenter3;
                        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.c);
                        boolean zBooleanValue = true;
                        if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                            if (C1704806fD.LIZIZ(dataCenter3)) {
                                zBooleanValue = false;
                            }
                        } else {
                            Boolean boolLIZ = AnonymousClass0731.LJII.LIZ();
                            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                            zBooleanValue = boolLIZ.booleanValue();
                        }
                        this.a = zBooleanValue;
                        view.setSelected(zBooleanValue);
                        LIZIZ();
                        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
                        if (interfaceC1726106ieLIZ != null) {
                            interfaceC1726106ieLIZ.LIZJ(0, "replay", this.a, false);
                        }
                        ReplayCommentStatisticLog.LJ(dataCenter3);
                    }

                    public static void LIZ(C1704706fC c1704706fC, View view) {
                        String simpleName;
                        boolean z = !c1704706fC.a;
                        c1704706fC.a = z;
                        if (view != null) {
                            view.setSelected(z);
                        }
                        if (c1704706fC.a) {
                            C1741306l6.LIZ(R.string.__res_0x7f11b2e0);
                        } else {
                            C1741306l6.LIZ(R.string.__res_0x7f11b2e1);
                        }
                        c1704706fC.LIZIZ();
                        PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJII;
                        Boolean boolValueOf = Boolean.valueOf(c1704706fC.a);
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, boolValueOf);
                        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLIZIZ = AnonymousClass0701.LIZIZ().LIZIZ(c1704706fC.c);
                        if (interfaceC1162204ZtLIZIZ != null) {
                            interfaceC1162204ZtLIZIZ.setValue(Boolean.valueOf(!c1704706fC.a));
                        }
                        InterfaceC1726106ie interfaceC1726106ieLIZ = C1704906fE.LIZ();
                        if (interfaceC1726106ieLIZ != null) {
                            interfaceC1726106ieLIZ.LIZJ(0, "replay", c1704706fC.a, false);
                        }
                        if (c1704706fC.a) {
                            DataCenter dataCenter3 = c1704706fC.c;
                            if (dataCenter3 != null) {
                                C1721806hx.LIZ(dataCenter3).LIZLLL("shield_comments_icon_click", ReplayCommentStatisticLog.LIZ(dataCenter3), new Object[0]);
                            }
                        } else {
                            DataCenter dataCenter4 = c1704706fC.c;
                            if (dataCenter4 != null) {
                                C1721806hx.LIZ(dataCenter4).LIZLLL("cancel_shield_comments_icon_click", ReplayCommentStatisticLog.LIZ(dataCenter4), new Object[0]);
                            }
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c1704706fC.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarPortraitDanmakuBlockBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarPortraitDanmakuBlockBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, ToolbarButton.VS_RECORD_PORTAIT_DAMAKU_ENABLE);
                c1700406eVArr[6] = new C1700406eV(null, ToolbarButton.VS_BARRAGE_SETTING);
                c1700406eVArr[7] = new C1700406eV(new C070B(context, null), ToolbarButton.VS_SHARE);
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(c1700406eVArr);
                Function1 function1LIZIZ = C1703406ez.LIZIZ(dataCenter2);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listMutableListOf) {
                    if (((Boolean) function1LIZIZ.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                Function1<C1700406eV, Boolean> function1LIZLLL = ReplayToolbarFilterUtils.LIZLLL(dataCenter2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Boolean) function1LIZLLL.invoke(next)).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                Function1 function1LJ = ReplayToolbarFilterUtils.LJ();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((Boolean) function1LJ.invoke(next2)).booleanValue()) {
                        arrayList3.add(next2);
                    }
                }
                return arrayList3;
            }

            @Override // X.InterfaceC1700206eT
            public final List<C1700406eV> LJ(Context context, DataCenter dataCenter2) {
                List listListOf;
                ToolbarButton toolbarButton;
                C078W c078wLIZIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                ReplayFragmentScope replayFragmentScope2 = ReplayRoomFragmentScopeUtil.LIZ;
                if (ReplayRoomFragmentScopeUtil.LIZ(C1703206ex.class).LJIIL()) {
                    C1700406eV[] c1700406eVArr = new C1700406eV[5];
                    c1700406eVArr[0] = new C1700406eV(new C1818106xU(context, dataCenter2), ToolbarButton.REPLAY_TICKET_SALE);
                    c1700406eVArr[1] = new C1700406eV(new ReplayToolbarUnfoldedVSMsgBoardBehavior(context, dataCenter2, true), ToolbarButton.VS_MESSAGE_BOARD);
                    if (AnonymousClass0701.LIZLLL().isSaas()) {
                        toolbarButton = ToolbarButton.REPLAY_CAST_SCREEN;
                    } else {
                        toolbarButton = ToolbarButton.VS_CAST_SCREEN;
                    }
                    C06J0 c06j0LIZJ = C1739306km.LIZJ();
                    if (c06j0LIZJ != null) {
                        c078wLIZIZ = c06j0LIZJ.LIZIZ(dataCenter2, false, Boolean.FALSE, false);
                    } else {
                        c078wLIZIZ = null;
                    }
                    c1700406eVArr[2] = new C1700406eV(c078wLIZIZ, toolbarButton);
                    c1700406eVArr[3] = new C1700406eV(new C1703606f1(context, "toolbar", true), ToolbarButton.VS_SHARE);
                    c1700406eVArr[4] = new C1700406eV(((C1709706g0) ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class)).LJIILL(context, dataCenter2), ToolbarButton.VS_PORTRAIT_MORE);
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) c1700406eVArr);
                } else {
                    listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C1700406eV[]{new C1700406eV(((C1709706g0) ReplayRoomFragmentScopeUtil.LIZ(C1709706g0.class)).LJIILL(context, dataCenter2), ToolbarButton.VS_PORTRAIT_MORE), new C1700406eV(new C1703606f1(context, "toolbar", true), ToolbarButton.VS_SHARE), new C1700406eV(new C1818106xU(context, dataCenter2), ToolbarButton.REPLAY_TICKET_SALE), new C1700406eV(new ReplayToolbarUnfoldedVSMsgBoardBehavior(context, dataCenter2, true), ToolbarButton.VS_MESSAGE_BOARD)});
                }
                Function1 function1LIZ = ReplayToolbarFilterUtils.LIZ();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listListOf) {
                    if (((Boolean) function1LIZ.invoke(obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                Function1 function1LIZJ = ReplayToolbarFilterUtils.LIZJ(dataCenter2);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (((Boolean) function1LIZJ.invoke(next)).booleanValue()) {
                        arrayList2.add(next);
                    }
                }
                Function1 function1LIZIZ = ReplayToolbarFilterUtils.LIZIZ(dataCenter2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    if (((Boolean) function1LIZIZ.invoke(next2)).booleanValue()) {
                        arrayList3.add(next2);
                    }
                }
                return arrayList3;
            }
        };
    }
}
