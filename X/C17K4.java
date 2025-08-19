package X;

import Y.ACListenerS80S0100000_43;
import Y.AConsumerS115S0100000_28;
import Y.AConsumerS182S0000000_19;
import Y.ARunnableS379S0100000_43;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.network.model.AnchorApplyData;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.PkItemExposeRecyclerView;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkedUserInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17K4, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17K4 extends C17KR implements InterfaceC21056717Lm, C17LP {
    public static final /* synthetic */ int K = 0;
    public final TransmitHandler B;
    public boolean C;
    public boolean D;
    public boolean E;
    public RivalExtraInfo F;
    public final C21056117Lg G;
    public final C20991116yQ H;
    public final C17IW I;

    /* renamed from: J, reason: collision with root package name */
    public final C21054017Kl f4420J;
    public boolean f;
    public PkItemExposeRecyclerView g;
    public TextView h;
    public PkInviteUserListRefreshLayout j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f4421m;
    public View n;
    public TextView o;
    public ImageView p;
    public DataCenter q;
    public boolean r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f4422t;
    public C0ARV v;
    public C849740XEz w;
    public AnchorLinkUserCenter x;
    public InterfaceC21050717Je z;
    public int u = UserPublishActiveness.INVALID_VALUE;
    public final Room y = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
    public boolean A = true;

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/bgbroadcast/game/link/ui/ScreenLiveAnchorLinkUserListFragment";
    }

    @Override // X.C17K3, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ScreenLiveAnchorLinkUserListFragment";
    }

    @Override // X.C17K3
    public final String getTitle() {
        if (this.f4422t == 3) {
            return getString(R.string.__res_0x7f119145);
        }
        return getString(R.string.__res_0x7f119145);
    }

    @Override // X.C17K3
    public final float uV() {
        return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.B, null);
        this.e.LIZ = null;
        C20991116yQ c20991116yQ = this.H;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(EV(this.f4422t), this.I);
        }
        AnchorLinkUserCenter anchorLinkUserCenter = this.x;
        if (anchorLinkUserCenter != null) {
            anchorLinkUserCenter.LIZLLL(this.f4420J);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (C671160QEd.LIZ.LIZ() || this.r || this.f) {
            AnchorLinkUserCenter anchorLinkUserCenter = this.x;
            if (anchorLinkUserCenter != null) {
                anchorLinkUserCenter.LIZJ(4, "show_link_list_dialog");
            }
            ((C17KT) this.e).LIZJ(this.f4422t, false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.17IW] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.17Kl] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.17Lg] */
    public C17K4() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ScreenLiveAnchorLinkUserListFragment_<init>_mHandler");
        this.B = transmitHandler;
        this.C = true;
        this.D = false;
        this.E = true;
        this.G = new Object() { // from class: X.17Lg
        };
        C17I8.LIZ.getClass();
        this.H = C17I5.LIZ();
        this.I = new C21050217Iz() { // from class: X.17IW
            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void b8(C20990916yO params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!this.a.isVisible()) {
                    return;
                }
                this.a.w.notifyDataSetChanged();
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void E6(C20991016yP params, Throwable th) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!this.a.isVisible()) {
                    return;
                }
                this.a.w.notifyDataSetChanged();
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void Sd(LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                if (!this.a.isVisible()) {
                    return;
                }
                AnchorLinkUserCenter anchorLinkUserCenter = this.a.x;
                if (anchorLinkUserCenter != null) {
                    Iterator<User> it = anchorLinkUserCenter.e.iterator();
                    while (it.hasNext()) {
                        User next = it.next();
                        if (UserIdCompat.CC.compareEqual(next.getIdStr(), linkerMessage.mReply.getToUserId())) {
                            this.a.x.LLJ(next);
                        }
                    }
                    Iterator<User> it2 = this.a.x.f.iterator();
                    while (it2.hasNext()) {
                        User next2 = it2.next();
                        if (UserIdCompat.CC.compareEqual(next2.getIdStr(), linkerMessage.mReply.getToUserId())) {
                            this.a.x.LJIIIZ(next2);
                        }
                    }
                }
                this.a.w.notifyDataSetChanged();
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void p0(C20990216yH params, Throwable th) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!this.a.isVisible()) {
                    return;
                }
                this.a.w.notifyDataSetChanged();
                if (th instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) th;
                    int errorCode = apiServerException.getErrorCode();
                    if (errorCode == 31012) {
                        this.a.c.dismiss();
                    }
                    String errorMsg = apiServerException.getErrorMsg();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target:");
                    sb.append(params.LJII.getId());
                    C17NR.LIZ(errorCode, "invite_end", errorMsg, StringBuilderCache.release(sb));
                    return;
                }
                String message = th.getMessage();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("target:");
                sb2.append(params.LJII.getId());
                C17NR.LIZ(-1, "invite_end", message, StringBuilderCache.release(sb2));
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void b4(C20991016yP c20991016yP, AnchorApplyData anchorApplyData, long j) {
                super.b4(c20991016yP, anchorApplyData, j);
                if (!this.a.isVisible()) {
                    return;
                }
                AnchorLinkUserCenter anchorLinkUserCenter = this.a.x;
                if (anchorLinkUserCenter != null) {
                    anchorLinkUserCenter.LJFF(c20991016yP.LJII.getOwner());
                    this.a.x.LIZJ(4, "apply_success_callback");
                }
                this.a.w.notifyDataSetChanged();
                String strLIZ = UserListInviteType.LIZ(c20991016yP.LIZLLL, null);
                HashMap<String, String> map = new HashMap<>();
                map.put("anchor_connect_status", "0");
                map.put("invitee_id", String.valueOf(c20991016yP.LJII.getOwnerUserIdString()));
                map.put("invitee_status", "0");
                map.put("invitee_list", strLIZ);
                map.put("anchor_connection_type", "apply");
                map.put("source", "link_banner");
                map.put("connection_type", "game_anchor_connection");
                map.put("connection_sub_type", "manual_nlink");
                map.put("channel_id", String.valueOf(C17J1.LIZ()));
                map.put("is_oncemore", "0");
                map.put("invitee_connection_status", "live");
                map.put("from_room_status", "live");
                map.put("room_status", "live");
                map.put("invite_mode", "connection");
                this.a.BV(map);
                int i = c20991016yP.LIZLLL;
                if (i != 1 && i != 2 && i != 3 && i != 4 && i != 9 && i != 105) {
                    return;
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_invite", map, Room.class);
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void P9(C20990216yH c20990216yH, long j, LinkInviteResult linkInviteResult, AbstractC20957716t2 abstractC20957716t2) {
                boolean z;
                String str;
                C1445830ncQ c1445830ncQ;
                super.P9(c20990216yH, j, linkInviteResult, abstractC20957716t2);
                if (!this.a.isVisible()) {
                    return;
                }
                Room room = c20990216yH.LJII;
                if (room != null && room.getOwner() != null) {
                    InterfaceC1456630ntq.f2.getClass();
                    C1456640ntr.LIZ().Ya(room.getOwnerUserIdString(), "game_main_panel");
                    AnchorLinkUserCenter anchorLinkUserCenter = this.a.x;
                    if (anchorLinkUserCenter != null) {
                        anchorLinkUserCenter.LLILZLL(room.getOwner());
                    }
                }
                C17NR.LIZ(0, "invite_end", "", "");
                AnchorLinkUserCenter anchorLinkUserCenter2 = this.a.x;
                if (anchorLinkUserCenter2 != null) {
                    anchorLinkUserCenter2.LIZJ(4, "invite_success_callback");
                }
                this.a.w.notifyDataSetChanged();
                String strLIZ = UserListInviteType.LIZ(c20990216yH.LIZLLL, null);
                HashMap<String, String> map = new HashMap<>();
                map.put("anchor_connect_status", "0");
                map.put("connection_type", "game_anchor_connection");
                if (this.a.f4422t == 3) {
                    z = true;
                    str = "yes";
                } else {
                    z = false;
                    str = "no";
                }
                map.put("is_game_room", str);
                if (z) {
                    C1445830ncQ c1445830ncQ2 = this.a.y.gameCategoryInfo;
                    if (c1445830ncQ2 != null) {
                        map.put("inviter_game_name", c1445830ncQ2.LIZJ());
                    }
                    if (room != null && (c1445830ncQ = room.gameCategoryInfo) != null) {
                        map.put("invitee_game_name", c1445830ncQ.LIZJ());
                    }
                }
                map.put("invitee_id", String.valueOf(room.getOwnerUserIdString()));
                map.put("invitee_status", "0");
                map.put("invitee_list", strLIZ);
                map.put("channel_id", String.valueOf(C17J1.LIZ()));
                map.put("is_oncemore", "0");
                map.put("source", "link_banner");
                map.put("anchor_connection_type", "invite");
                map.put("from_room_status", "live");
                map.put("connection_sub_type", "");
                map.put("room_status", "live");
                map.put("invitee_connection_status", "live");
                map.put("invite_mode", "connection");
                this.a.BV(map);
                map.put("npk_link_type", "single");
                int i = c20990216yH.LIZLLL;
                if (i != 1 && i != 2 && i != 3 && i != 4 && i != 9 && i != 105) {
                    return;
                }
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_invite", map, Room.class);
            }
        };
        this.f4420J = new C21051717Jo() { // from class: X.17Kl
        };
    }

    @Override // X.C17K3
    public final View wV() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d413c, (ViewGroup) getView(), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.na4), new ACListenerS80S0100000_43(this, 6));
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        if (((Boolean) C671160QEd.LJIILJJIL.getValue(c671160QEd, C671160QEd.LIZIZ[12])).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00r_res_0x7f0aafaf).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._00r_res_0x7f0aafaf), new ACListenerS80S0100000_43(this, 7));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C17KR
    public final void zV(Throwable th) {
        if (!this.mStatusViewValid) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th);
    }

    public final int EV(int i) {
        if (i == 3) {
            InterfaceC1456630ntq.f2.getClass();
            if (C1456640ntr.LIZ() != null) {
                return 14;
            }
            return 7;
        }
        return 7;
    }

    public final void FV(C0ARV c0arv) {
        List<Room> list;
        C0ART c0art = c0arv.LJII;
        if (c0art != null && (list = c0art.LIZIZ) != null && list.size() > 0 && this.C) {
            C2359291HGy.LIZLLL().sendLog("livesdk_connection_campaign_banner_show", Room.class, C274780Aj3.class);
            this.C = false;
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_connection_tab_show", Room.class, C274780Aj3.class);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = this.g;
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setNestedScrollingEnabled(z);
            this.g.requestLayout();
        }
        if (this.A) {
            if (z) {
                if (!C671160QEd.LIZ.LIZ()) {
                    this.B.post(new ARunnableS379S0100000_43(this, 3));
                } else {
                    C0ARV c0arv = this.v;
                    if (c0arv != null) {
                        FV(c0arv);
                    } else {
                        this.D = true;
                    }
                }
                this.A = false;
                return;
            }
            return;
        }
        if (!z) {
        }
    }

    public final void BV(HashMap<String, String> map) {
        LinkerInfo linkerInfo;
        List<LinkedUserInfo> list;
        map.put("invite_type", "anchor");
        map.put("anchor_connect_status", "0");
        map.put("invitee_connect_cnt", "0");
        map.put("invitee_room_status", "live");
        RivalExtraInfo rivalExtraInfo = this.F;
        if (rivalExtraInfo != null && (linkerInfo = rivalExtraInfo.linkerInfo) != null && (list = linkerInfo.linkedUserInfos) != null && list.size() > 0) {
            map.put("connection_sub_type", "manual_nlink");
            map.put("invitee_connect_cnt", String.valueOf(this.F.linkerInfo.linkedUserInfos.size()));
            map.put("invitee_room_status", "connection");
        }
        map.put("audience_connect_cnt", "0");
    }

    public final void GV(C0ARV c0arv) {
        RivalExtraInfo rivalExtraInfo;
        Map<String, Long> map;
        LinkerDetail linkerDetail;
        String str;
        List<Long> list;
        LinkerInfo linkerInfo;
        List<LinkedUserInfo> list2;
        AnchorLinkmicUserSettings anchorLinkmicUserSettings;
        List<Room> list3 = c0arv.LIZ;
        if (list3 == null) {
            this.u = 0;
            c0arv.LIZIZ = null;
            return;
        }
        C21056117Lg c21056117Lg = this.G;
        Map<Long, RivalExtraInfo> map2 = c0arv.LIZLLL;
        c21056117Lg.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Room room : list3) {
            if (map2 != null) {
                rivalExtraInfo = map2.get(Long.valueOf(room.getId()));
            } else {
                rivalExtraInfo = null;
            }
            if ((rivalExtraInfo == null || (!rivalExtraInfo.anchorFolding() && ((anchorLinkmicUserSettings = rivalExtraInfo.anchorLinkmicUserSettings) == null || anchorLinkmicUserSettings.isTurnOn))) && room.getLinkMicInfo() == null && (((map = room.linkMap) == null || rivalExtraInfo == null || (linkerInfo = rivalExtraInfo.linkerInfo) == null || (list2 = linkerInfo.linkedUserInfos) == null || !map.containsKey("7") || list2.size() != 4) && ((linkerDetail = room.linkerDetail) == null || (list = linkerDetail.playModes) == null || !list.contains(3L)))) {
                Map<String, Long> map3 = room.linkMap;
                if (map3 != null && map3.containsKey("8")) {
                    LinkerDetail linkerDetail2 = room.linkerDetail;
                    if (linkerDetail2 == null || (str = linkerDetail2.functionType2) == null) {
                        str = "";
                    }
                    if (!TextUtils.equals(str, "new_audience")) {
                    }
                }
                arrayList.add(room);
            }
            arrayList2.add(room);
        }
        C263160ACx c263160ACx = new C263160ACx(CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2), arrayList.size());
        this.u = c263160ACx.LIZIZ;
        c0arv.LIZIZ = c263160ACx.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f1  */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17K4.onCreate(android.os.Bundle):void");
    }

    @Override // X.C17KR
    public final void AV(C0ARV c0arv) {
        if (!this.mStatusViewValid) {
            return;
        }
        if (this.E && c0arv.LJIIIIZZ == 1) {
            this.E = false;
        }
        GV(c0arv);
        this.v = c0arv;
        boolean zIsRefreshing = this.j.isRefreshing();
        if (this.j.isRefreshing()) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "ScreenLiveAnchorLinkUserListFragment_onFetchUserListDataSucceed");
            transmitHandler.postDelayed(new Runnable() { // from class: X.17KS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.j.stopRefresh();
                }
            }, 1000L);
        }
        this.g.b.clear();
        this.w.a = HV(c0arv, false);
        this.w.notifyDataSetChanged();
        this.l.setVisibility(8);
        C671160QEd c671160QEd = C671160QEd.LIZ;
        c671160QEd.getClass();
        ReadOnlyProperty readOnlyProperty = C671160QEd.LJI;
        KProperty<?>[] kPropertyArr = C671160QEd.LIZIZ;
        if ((((Number) readOnlyProperty.getValue(c671160QEd, kPropertyArr[4])).intValue() == 1 || ((Number) readOnlyProperty.getValue(c671160QEd, kPropertyArr[4])).intValue() == 3) && this.f4422t != 3) {
            this.n.setVisibility(0);
        } else {
            this.n.setVisibility(8);
        }
        C0ASA c0asa = c0arv.LJFF;
        if (c0asa != null) {
            if (!c0asa.content.isEmpty()) {
                this.o.setText(c0arv.LJFF.content);
            }
            ImageModel imageModel = c0arv.LJFF.backgroundImage;
            if (imageModel != null && imageModel.isValid()) {
                View view = this.n;
                Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(c0arv.LJFF.backgroundImage);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                ((InterfaceC918970Zue) observableLJIIJ.compose(new C945080aal()).as(C1634230sWI.LJFF(this.c.getLifecycleOwner()))).LIZJ(new AConsumerS115S0100000_28(view, 1), new AConsumerS182S0000000_19(0));
                this.o.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#809C4800"));
                this.p.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0869a3));
            }
        }
        if (!c671160QEd.LIZ() || this.D || zIsRefreshing) {
            FV(c0arv);
        }
    }

    public final void gk(Room room, int i) {
        String str;
        this.z.LIZ(new C20990916yO(EV(this.f4422t), room.getOwnerUserIdString(), C17J1.LIZ(), room.getOwner().getSecUid(), room.getId(), i, "click_item_cancel"));
        HashMap map = new HashMap();
        map.put("anchor_connect_status", ProfileManager.VERSION);
        map.put("connection_type", "anchor");
        map.put("channel_id", String.valueOf(C17J1.LIZ()));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        if (i == 0) {
            str = "livesdk_match_cancel_click";
        } else {
            str = "livesdk_connectapplycancel_click";
        }
        iLiveLoggerLIZLLL.sendLog(str, map, Room.class);
    }

    public final List<Object> HV(C0ARV c0arv, boolean z) {
        List<Room> list;
        List<Room> list2 = c0arv.LIZIZ;
        LinkedList linkedList = new LinkedList();
        C0ART c0art = c0arv.LJII;
        if (c0art != null && (list = c0art.LIZIZ) != null) {
            if (list.size() > 0) {
                C21055217Kx c21055217Kx = new C21055217Kx();
                c21055217Kx.LIZ = c0arv.LJII.LIZ;
                linkedList.add(c21055217Kx);
            }
            Iterator<Room> it = c0arv.LJII.LIZIZ.iterator();
            while (it.hasNext()) {
                linkedList.add(CV(it.next(), 9, c0arv.LIZLLL));
            }
        }
        if (list2 != null) {
            if (list2.size() > 0) {
                C21055217Kx c21055217Kx2 = new C21055217Kx();
                String str = c0arv.LJIIIZ;
                if (str != null && !str.isEmpty()) {
                    c21055217Kx2.LIZ = c0arv.LJIIIZ;
                } else {
                    c21055217Kx2.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119166);
                }
                linkedList.add(c21055217Kx2);
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119133);
            Iterator<Room> it2 = list2.iterator();
            int i = 0;
            while (true) {
                int i2 = 1;
                if (!it2.hasNext()) {
                    break;
                }
                Room next = it2.next();
                int i3 = this.u;
                if (i == i3 && i3 < list2.size()) {
                    C21053517Kg c21053517Kg = new C21053517Kg();
                    c21053517Kg.LIZ = strLJJIII;
                    linkedList.add(c21053517Kg);
                    break;
                }
                Map<Long, RivalExtraInfo> map = c0arv.LIZLLL;
                if (map != null && next != null && map.containsKey(Long.valueOf(next.getId())) && c0arv.LIZLLL.get(Long.valueOf(next.getId())) != null && c0arv.LIZLLL.get(Long.valueOf(next.getId())).serverInviteType == 105) {
                    i2 = 105;
                }
                linkedList.add(CV(next, i2, c0arv.LIZLLL));
                i++;
            }
            if (z) {
                C21053517Kg c21053517Kg2 = new C21053517Kg();
                c21053517Kg2.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a52c);
                c21053517Kg2.LIZIZ = true;
                linkedList.add(c21053517Kg2);
            }
        }
        List<Room> list3 = c0arv.LIZJ;
        if (list3 != null && list3.size() > 0) {
            C21055217Kx c21055217Kx3 = new C21055217Kx();
            c21055217Kx3.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119167);
            linkedList.add(c21055217Kx3);
            Iterator<Room> it3 = c0arv.LIZJ.iterator();
            while (it3.hasNext()) {
                linkedList.add(CV(it3.next(), 2, c0arv.LIZLLL));
            }
            linkedList.add(new Object() { // from class: X.106p
            });
        }
        if (linkedList.isEmpty()) {
            this.g.setVisibility(8);
            this.f4421m.setVisibility(0);
            this.j.setVisibility(8);
            return linkedList;
        }
        this.g.setVisibility(0);
        this.f4421m.setVisibility(8);
        this.j.setVisibility(0);
        return linkedList;
    }

    public final C17KP CV(Room room, int i, Map map) {
        if (this.f4422t == 3) {
            C17KP c17kp = new C17KP();
            c17kp.LIZ = room;
            c17kp.LIZJ = i;
            c17kp.LIZIZ = map;
            return c17kp;
        }
        return new C17KP();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3be6, viewGroup, false);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tfg);
        this.g = pkItemExposeRecyclerView;
        pkItemExposeRecyclerView.setInviteIconPanelType("anchor");
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.upc);
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecret() == 1) {
            this.h.setVisibility(0);
            C671160QEd c671160QEd = C671160QEd.LIZ;
            c671160QEd.getClass();
            String str = (String) C671160QEd.LJFF.getValue(c671160QEd, C671160QEd.LIZIZ[3]);
            if (!TextUtils.isEmpty(str) && getContext() != null) {
                this.h.setText(String.format(str, getContext().getResources().getString(R.string.__res_0x7f119d18)));
            }
        } else {
            this.h.setVisibility(8);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33k_res_0x7f0ac305);
        this.j = pkInviteUserListRefreshLayout;
        pkInviteUserListRefreshLayout.setRecyclerView(this.g);
        this.j.setFirstView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a06));
        if (LiveFlavorUtils.isDouyin) {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33i_res_0x7f0ac303);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uf3);
        } else {
            this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33j_res_0x7f0ac304);
            this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uf4);
        }
        this.k.setVisibility(0);
        this.l.setVisibility(0);
        this.f4421m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._18p_res_0x7f0ab734);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x2z);
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, new View.OnClickListener() { // from class: X.0mrq
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HashMap map = new HashMap();
                map.put("source", "link_banner");
                C2359291HGy.LIZLLL().sendLog("livesdk_connection_tab_search_click", map, Room.class, C274780Aj3.class);
            }
        });
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x9v);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ka__res_0x7f0a4648);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._31v_res_0x7f0ac2c0);
        if (this.f4422t == 3) {
            i = R.string.__res_0x7f11a2a5;
        } else {
            i = R.string.__res_0x7f11a2a4;
        }
        textView.setText(getText(i));
        this.s = Boolean.TRUE;
        this.j.setOnRefreshListener(new PkInviteUserListRefreshLayout.OnRefreshListener() { // from class: X.17KJ
            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onLoose() {
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onFinish() {
                C17K4 c17k4 = this.a;
                c17k4.s = Boolean.TRUE;
                c17k4.g.LJIJJLI();
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C17K4 c17k4 = this.a;
                ((C17KT) c17k4.e).LIZJ(c17k4.f4422t, true);
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onNormal() {
                if (this.a.s.booleanValue()) {
                    this.a.k.setVisibility(0);
                    this.a.s = Boolean.FALSE;
                }
            }
        });
        this.g.setLayoutManager(new LinearLayoutManager(getContext()));
        C849740XEz c849740XEz = new C849740XEz();
        this.w = c849740XEz;
        c849740XEz.LLLLJI(C21055217Kx.class, new C0XF0<C21055217Kx, C21052917Ka>() { // from class: X.17KG
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21055217Kx c21055217Kx) {
                C21052917Ka holder = (C21052917Ka) viewHolder;
                C21055217Kx item = c21055217Kx;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.a.setText(item.LIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C21052917Ka(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d2f, parent, false));
            }
        });
        this.w.LLLLJI(C192344106p.class, new C0XF0<C192344106p, C192343106o>() { // from class: X.106n
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C192344106p item) {
                C192343106o holder = (C192343106o) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                item.getClass();
                holder.a.setText((CharSequence) null);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C192343106o(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d2e, parent, false));
            }
        });
        this.w.LLLLJI(C192347106s.class, new C0XF0<C192347106s, C192346106r>() { // from class: X.106q
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C192347106s item) {
                C192346106r holder = (C192346106r) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                item.getClass();
                holder.a.setText((CharSequence) null);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C192346106r(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c8f, parent, false));
            }
        });
        this.w.LLLLJI(C21053517Kg.class, new C0XF0<C21053517Kg, C17KL>(this) { // from class: X.17KE
            public final C17LP b;
            public final boolean c;

            {
                Intrinsics.checkNotNullParameter(this, "listenr");
                this.b = this;
                this.c = true;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C17KL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d2d, parent, false), this.b, this.c);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21053517Kg c21053517Kg) {
                C17KL holder = (C17KL) viewHolder;
                C21053517Kg item = c21053517Kg;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                String str2 = item.LIZ;
                boolean z = item.LIZIZ;
                holder.a.setText(str2);
                if (z) {
                    holder.b.setImageResource(R.drawable.__res_0x7f087004);
                } else {
                    holder.b.setImageResource(R.drawable.__res_0x7f087005);
                }
            }
        });
        C849740XEz c849740XEz2 = this.w;
        final DataCenter dataCenter = this.q;
        c849740XEz2.LLLLJI(C17KP.class, new C0XF0<C17KP, C17K9>(this, dataCenter) { // from class: X.17K6
            public final InterfaceC21056717Lm b;
            public final DataCenter c;

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
                this.b = this;
                this.c = dataCenter;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C17K9(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d383e, parent, false), this.b, this.c);
            }

            /* JADX WARN: Removed duplicated region for block: B:105:0x0334  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r20, X.C17KP r21) {
                /*
                    Method dump skipped, instructions count: 824
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C17K6.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        this.j.setmIsDisable(false);
        this.g.setAdapter(this.w);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void UB(Room room, int i, RivalExtraInfo rivalExtraInfo, int i2) {
        String userId;
        Map<String, Long> map = room.linkMap;
        if (map != null && map.get(String.valueOf(7)) != null) {
            long jLongValue = room.linkMap.get(String.valueOf(7)).longValue();
            if (this.y != null) {
                if (room.getOwner() != null && room.getOwner().getUserIdCompat() != null) {
                    userId = room.getOwner().getUserIdCompat().getUserId();
                } else {
                    userId = "";
                }
                this.z.LIZLLL(new C20991016yP(EV(this.f4422t), this.y.getId(), room.getId(), i, room.getOwner().getSecUid(), userId, jLongValue, room, 0, ""));
            }
            this.F = rivalExtraInfo;
        }
    }

    public final void lN(Room room, int i, RivalExtraInfo rivalExtraInfo, int i2) {
        long j;
        if (rivalExtraInfo != null && rivalExtraInfo.gameInfo != null && room != null && this.f4422t == 3) {
            C1445830ncQ c1445830ncQ = room.gameCategoryInfo;
            if (c1445830ncQ == null) {
                c1445830ncQ = new C1445830ncQ();
                room.gameCategoryInfo = c1445830ncQ;
            }
            c1445830ncQ.LJI(rivalExtraInfo.gameInfo.gameName);
        }
        if (this.y != null && room != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("target:");
            sb.append(room.getId());
            sb.append(",uid:");
            sb.append(room.getOwnerUserIdString());
            C17NR.LIZ(0, "invite_start", "", StringBuilderCache.release(sb));
            InterfaceC21050717Je interfaceC21050717Je = this.z;
            int iEV = EV(this.f4422t);
            long id = this.y.getId();
            long id2 = room.getId();
            String ownerUserIdString = room.getOwnerUserIdString();
            String secUid = room.getOwner().getSecUid();
            if (this.f4422t == 3) {
                j = 1;
            } else {
                j = 0;
            }
            interfaceC21050717Je.LJFF(new C20990216yH(iEV, id, id2, i, ownerUserIdString, secUid, room, j));
        }
        this.F = rivalExtraInfo;
    }
}
