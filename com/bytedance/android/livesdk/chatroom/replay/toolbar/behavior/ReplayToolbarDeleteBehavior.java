package com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior;

import X.AbstractC1128204Mr;
import X.C06JH;
import X.C078W;
import X.C0XNL;
import X.C1263404qD;
import X.C1621630sBy;
import X.C1702906eu;
import X.C1721806hx;
import X.C1819006xd;
import X.C1872707Fa;
import X.C1888507Lc;
import X.InterfaceC1818606xZ;
import X.InterfaceC1818706xa;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.api.ReplayDeleteApi;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarDeleteBehavior;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.AsyncSubject;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S0100100_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayToolbarDeleteBehavior implements C078W {
    public final Context a;
    public final DataCenter b;
    public final String c;
    public final String d;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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
            OperateMonitor.onClick(view, ReplayToolbarDeleteBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(boolean z) {
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDialog hasOnlineTicket:");
        sb.append(z);
        ALogger.e(str, StringBuilderCache.release(sb));
        if (z) {
            C1872707Fa c1872707Fa = new C1872707Fa(this.a);
            c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11ada2);
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ad92);
            c1263404qD.LIZJ = InterfaceC1818706xa.LIZ;
            C1263404qD c1263404qD2 = new C1263404qD();
            c1263404qD2.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ada1);
            c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.06xY
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    Map<String, String> map;
                    String str2;
                    String str3;
                    IMainEpisode iMainEpisodeLIZ;
                    ReplayPaidInfo replayPaidInfo;
                    TicketData ticketData;
                    ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(this.LIZIZ.b).LIZJ(C18354070r.class);
                    String string = null;
                    if (iLiveLogFilterLIZJ != null) {
                        map = iLiveLogFilterLIZJ.getMap();
                    } else {
                        map = null;
                    }
                    C1819006xd c1819006xdLIZ = C06JH.LIZ();
                    if (c1819006xdLIZ != null && (iMainEpisodeLIZ = c1819006xdLIZ.LIZ()) != null && (replayPaidInfo = iMainEpisodeLIZ.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                        string = Long.valueOf(ticketData.ticketId).toString();
                    }
                    C18479075m c18479075mLIZ = C1724606iP.LIZ();
                    ReplayToolbarDeleteBehavior replayToolbarDeleteBehavior = this.LIZIZ;
                    Context context = replayToolbarDeleteBehavior.a;
                    Uri.Builder builderBuildUpon = Uri.parse(replayToolbarDeleteBehavior.d).buildUpon();
                    String str4 = "";
                    if (string == null) {
                        string = "";
                    }
                    Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("ticket_id", string);
                    if (map == null || (str2 = map.get("enter_from_merge")) == null) {
                        str2 = "";
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("enter_from_merge", str2);
                    if (map != null && (str3 = map.get("enter_method")) != null) {
                        str4 = str3;
                    }
                    String string2 = builderAppendQueryParameter2.appendQueryParameter("enter_method", str4).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    c18479075mLIZ.LLIIII(context, string2);
                }
            };
            c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
            c1872707Fa.LIZ();
            return;
        }
        C1872707Fa c1872707Fa2 = new C1872707Fa(this.a);
        c1872707Fa2.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11ada0);
        C1263404qD c1263404qD3 = new C1263404qD();
        c1263404qD3.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ad92);
        c1263404qD3.LIZJ = InterfaceC1818706xa.LIZ;
        C1263404qD c1263404qD4 = new C1263404qD();
        c1263404qD4.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11ad9f);
        c1263404qD4.LIZJ = new InterfaceC1818706xa() { // from class: X.06xX
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                Episode episode;
                ReplayToolbarDeleteBehavior replayToolbarDeleteBehavior = this.LIZIZ;
                replayToolbarDeleteBehavior.getClass();
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null) {
                    long id = episode.getId();
                    String str2 = replayToolbarDeleteBehavior.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteReplay id:");
                    sb2.append(id);
                    ALogger.e(str2, StringBuilderCache.release(sb2));
                    Object objProvideService = VSScopeUtil.INSTANCE.provideService(C1727706iu.class);
                    Intrinsics.checkNotNull(objProvideService);
                    ((ReplayDeleteApi) ((C1727706iu) objProvideService).getService(ReplayDeleteApi.class)).deleteReplay(String.valueOf(id)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(replayToolbarDeleteBehavior, id, 6), BuildConfig.VERSION_CODE), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(replayToolbarDeleteBehavior, 365), BuildConfig.VERSION_CODE));
                }
            }
        };
        c1872707Fa2.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD3, c1263404qD4});
        c1872707Fa2.LIZ();
    }

    public ReplayToolbarDeleteBehavior(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.c = "ReplayToolbarDeleteBehavior";
        this.d = "sslocal://webcast_redirect?entry=paid_ticket_anchor_detail";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    @Override // X.C078W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLIL(android.view.View r7, com.bytedance.ies.sdk.widgets.DataCenter r8) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC.$default$onLoad(r6, r7, r8)
            X.06xd r0 = X.C06JH.LIZ()
            r5 = 0
            if (r0 == 0) goto L7c
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L7c
            boolean r1 = r0.isPaidReplay()
            r0 = 1
            if (r1 != r0) goto L7c
        L21:
            r4 = 0
            if (r0 == 0) goto L6e
            X.06xd r0 = X.C06JH.LIZ()
            if (r0 == 0) goto L36
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L36
            X.09tE r0 = r0.subscribeReplayInfo()
            if (r0 != 0) goto L6e
        L36:
            X.06xd r0 = X.C06JH.LIZ()
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r0 = r0.LIZ()
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo r0 = r0.getReplayPaidInfo()
            if (r0 == 0) goto L7a
            com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData r0 = r0.getTicketData()
            if (r0 == 0) goto L7a
            long r0 = r0.ticketId
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            java.lang.String r3 = r0.toString()
        L58:
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope r2 = X.C1702906eu.LIZ
            if (r2 == 0) goto L6e
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<X.06xZ> r0 = X.InterfaceC1818606xZ.class
            r1.getClass()
            java.lang.Object r0 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r0)
            X.06xZ r0 = (X.InterfaceC1818606xZ) r0
            if (r0 == 0) goto L6e
            r0.LIZIZ(r3)
        L6e:
            X.06hx r2 = X.C1721806hx.LIZ(r8)
            java.lang.String r1 = "livesdk_replay_video_delete_show"
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r2.LIZLLL(r1, r4, r0)
            return
        L7a:
            r3 = r4
            goto L58
        L7c:
            r0 = 0
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarDeleteBehavior.LLLLLLIL(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public static void LIZ(ReplayToolbarDeleteBehavior replayToolbarDeleteBehavior, View view) {
        IMainEpisode iMainEpisodeLIZ;
        C1819006xd c1819006xdLIZ;
        AsyncSubject asyncSubjectLIZ;
        IMainEpisode iMainEpisodeLIZ2;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        IMainEpisode iMainEpisodeLIZ3;
        ALogger.e(replayToolbarDeleteBehavior.c, "onClick");
        String simpleName = null;
        C1721806hx.LIZ(replayToolbarDeleteBehavior.b).LIZLLL("livesdk_replay_video_delete_click", null, new Object[0]);
        C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
        if (c1819006xdLIZ2 != null && (iMainEpisodeLIZ = c1819006xdLIZ2.LIZ()) != null && iMainEpisodeLIZ.isPaidReplay() && ((c1819006xdLIZ = C06JH.LIZ()) == null || (iMainEpisodeLIZ3 = c1819006xdLIZ.LIZ()) == null || iMainEpisodeLIZ3.subscribeReplayInfo() == null)) {
            C1819006xd c1819006xdLIZ3 = C06JH.LIZ();
            if (c1819006xdLIZ3 != null && (iMainEpisodeLIZ2 = c1819006xdLIZ3.LIZ()) != null && (replayPaidInfo = iMainEpisodeLIZ2.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null) {
                Long.valueOf(ticketData.ticketId).getClass();
            }
            ReplayInteractionFragmentScope replayInteractionFragmentScope = C1702906eu.LIZ;
            if (replayInteractionFragmentScope != null) {
                ScopeManager.LIZ.getClass();
                InterfaceC1818606xZ interfaceC1818606xZ = (InterfaceC1818606xZ) ScopeManager.LJFF(replayInteractionFragmentScope, InterfaceC1818606xZ.class);
                if (interfaceC1818606xZ != null && (asyncSubjectLIZ = interfaceC1818606xZ.LIZ()) != null) {
                    if (asyncSubjectLIZ.hasComplete()) {
                        replayToolbarDeleteBehavior.LIZIZ(Intrinsics.areEqual(asyncSubjectLIZ.getValue(), Boolean.TRUE));
                    } else {
                        Observable<T> observableObserveOn = asyncSubjectLIZ.observeOn(AndroidSchedulers.mainThread());
                        if (observableObserveOn != 0) {
                            observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(replayToolbarDeleteBehavior, 366), BuildConfig.VERSION_CODE), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(replayToolbarDeleteBehavior, 367), BuildConfig.VERSION_CODE));
                        }
                    }
                }
            }
        } else {
            replayToolbarDeleteBehavior.LIZIZ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayToolbarDeleteBehavior.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarDeleteBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarDeleteBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
