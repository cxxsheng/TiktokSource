package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1818106xU implements C078W {
    public final DataCenter a;
    public View b;
    public Episode c;
    public Episode d;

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

    public final Map<String, String> LIZIZ() {
        String string;
        ReplayPaidInfo replayPaidInfo;
        TicketData ticketData;
        String str;
        Long lValueOf = null;
        Episode episode = (Episode) this.a.get("data_vs_episode_data", (String) null);
        if (episode == null) {
            return new LinkedHashMap();
        }
        IMainEpisode iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("buyticket_module_form", "paidlive_live_bottom_buyticket_icon");
        pairArr[1] = TuplesKt.to("from_author_id", C1708206fl.LIZ(episode));
        pairArr[2] = TuplesKt.to("from_content_type", "live_replay");
        if (iMainEpisode == null || (string = Long.valueOf(iMainEpisode.getId()).toString()) == null) {
            string = "";
        }
        pairArr[3] = TuplesKt.to("from_content_id", string);
        if (iMainEpisode != null && (replayPaidInfo = iMainEpisode.getReplayPaidInfo()) != null && (ticketData = replayPaidInfo.getTicketData()) != null && (str = ticketData.price) != null) {
            lValueOf = Long.valueOf((long) (Float.parseFloat(str) * 100));
        }
        pairArr[4] = TuplesKt.to("pay_num", String.valueOf(lValueOf));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1818106xU.class.getName());
            LIZ(this, view);
        }
    }

    public C1818106xU(Context mContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = view;
        InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
        if (interfaceC1894107NgLJFF != null) {
            interfaceC1894107NgLJFF.LIZIZ(this.a, "livesdk_paidlive_buyticket_module_show", LIZIZ(), new Object[0]);
        }
    }

    public static void LIZ(C1818106xU c1818106xU, View view) {
        boolean z;
        boolean z2;
        IMainEpisode iMainEpisode;
        IMainEpisode iMainEpisode2;
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        IMainEpisode iMainEpisode3;
        ReplayPaidInfo replayPaidInfo;
        IReplayExternalVideoService iReplayExternalVideoServiceLJIIIZ;
        Observable<List<EpisodeGroup>> playList;
        c1818106xU.getClass();
        String simpleName = null;
        if (C1680506bI.LIZ()) {
            InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
            if (interfaceC1894107NgLJFF != null) {
                interfaceC1894107NgLJFF.LIZIZ(c1818106xU.a, "livesdk_paidlive_buyticket_module_click", c1818106xU.LIZIZ(), new Object[0]);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ticket_entrance", "paidlive_live_bottom_buyticket_icon");
            if (c1818106xU.c == null && (iReplayExternalVideoServiceLJIIIZ = C1756906nc.LJIIIZ()) != null && (playList = iReplayExternalVideoServiceLJIIIZ.getPlayList(c1818106xU.a)) != null) {
                RxUtilKt.LJII(playList, new ALambdaS887S0100000_3(c1818106xU, 370));
            }
            Episode episode = c1818106xU.c;
            if (episode != null && (iMainEpisode3 = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (replayPaidInfo = iMainEpisode3.getReplayPaidInfo()) != null && replayPaidInfo.hasViewRight()) {
                z = true;
            } else {
                z = false;
            }
            Episode episode2 = c1818106xU.d;
            if (episode2 != null && (iMainEpisode2 = (IMainEpisode) episode2.castToOrNull(IMainEpisode.class)) != null && (privilegeInfo = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(6)) != null && (c2513809mP = c2556109tE.d) != null && c2513809mP.LIZ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (c1818106xU.d == null || !z) {
                c1818106xU.LIZJ(PaidSceneEnum.PAID_REPLAY_ROOM, linkedHashMap, null);
            } else if (!z2) {
                PaidSceneEnum paidSceneEnum = PaidSceneEnum.PAID_REPLAY_PRIVILEGE_CAMERA;
                Episode episodeLIZ = DataCenterExtensionsKt.LIZ(c1818106xU.a);
                if (episodeLIZ == null || (iMainEpisode = (IMainEpisode) episodeLIZ.castToOrNull(IMainEpisode.class)) == null || !iMainEpisode.isPrivilegeCameraReplay()) {
                    linkedHashMap.put("paid_live_type", "0");
                }
                c1818106xU.LIZJ(paidSceneEnum, linkedHashMap, c1818106xU.d);
            } else {
                c1818106xU.LIZJ(PaidSceneEnum.PAID_REPLAY_ROOM, linkedHashMap, c1818106xU.c);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1818106xU.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.to.beh.ReplayToolbarUnfoldedTicketSaleBehavior", "com_bytedance_android_livesdk_chatroom_replay_toolbar_behavior_ReplayToolbarUnfoldedTicketSaleBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(PaidSceneEnum paidSceneEnum, Map<String, String> map, Episode episode) {
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && interfaceC1819206xfLIZJ.LJJII(this.a, Boolean.FALSE)) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ2 = C1704906fE.LIZJ();
            if (interfaceC1819206xfLIZJ2 != null) {
                interfaceC1819206xfLIZJ2.LJJIFFI(this.a, paidSceneEnum, map, episode);
                return;
            }
            return;
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.a;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ == null || (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null) {
            return;
        }
        value.LJ(episode, MapsKt__MapsKt.toMutableMap(map));
    }
}
