package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.ui.PkInviteUserListRefreshLayout;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.interactivity.medialink.dialog.ui.MediaLinkAnchorItemExposeRecyclerView;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17K5, reason: invalid class name */
/* loaded from: classes39.dex */
public class C17K5 extends AbstractC293630BWc implements InterfaceC21057017Lp, InterfaceC21055817Ld {
    public MediaLinkAnchorItemExposeRecyclerView f;
    public TextView g;
    public PkInviteUserListRefreshLayout h;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f4423m;
    public int n;
    public C0ARV p;
    public C849740XEz q;
    public C17JI r;
    public InterfaceC21050717Je u;
    public final TransmitHandler w;
    public final C20991116yQ x;
    public final C21048717Ik y;
    public final C17KN z;
    public int o = UserPublishActiveness.INVALID_VALUE;
    public final List<AnchorLinkUser> s = new ArrayList();

    /* renamed from: t, reason: collision with root package name */
    public final Room f4424t = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
    public boolean v = true;

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/interactivity/medialink/dialog/MediaAnchorLinkUserListFragment";
    }

    @Override // X.C0BW9, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MediaAnchorLinkUserListFragment";
    }

    @Override // X.C0BW9
    public final String getTitle() {
        return getString(R.string.__res_0x7f11a5e3);
    }

    @Override // X.C0BW9
    public final float vV() {
        return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.w, null);
        this.e.LIZ = null;
        C20991116yQ c20991116yQ = this.x;
        if (c20991116yQ != null) {
            c20991116yQ.LIZLLL(17, this.y);
        }
        C17JI c17ji = this.r;
        if (c17ji != null) {
            c17ji.LIZLLL(this.z);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        MediaLinkAnchorItemExposeRecyclerView mediaLinkAnchorItemExposeRecyclerView = this.f;
        if (mediaLinkAnchorItemExposeRecyclerView != null) {
            mediaLinkAnchorItemExposeRecyclerView.setNestedScrollingEnabled(true);
            this.f.requestLayout();
        }
        if (this.v) {
            C17JI c17ji = this.r;
            if (c17ji != null) {
                c17ji.LIZJ(4, "show_link_list_dialog");
            }
            ((AbstractC293620BWb) this.e).LIZJ(this.n, false);
            this.v = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.17Ik] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.17KN] */
    public C17K5() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "MediaAnchorLinkUserListFragment_<init>_mHandler");
        this.w = transmitHandler;
        C17I8.LIZ.getClass();
        this.x = C17I5.LIZ();
        this.y = new C21050217Iz() { // from class: X.17Ik
            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void b8(C20990916yO params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.q.notifyDataSetChanged();
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void Sd(LinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                for (User user : this.a.r.LLILII()) {
                    if (UserIdCompat.CC.compareEqual(user.getIdStr(), linkerMessage.mReply.getToUserId())) {
                        this.a.r.LLJ(user);
                    }
                }
                this.a.q.notifyDataSetChanged();
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void p0(C20990216yH params, Throwable th) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.q.notifyDataSetChanged();
                if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 31012) {
                    this.a.c.dismiss();
                }
            }

            @Override // X.C21050217Iz, X.InterfaceC20990816yN
            public final void P9(C20990216yH c20990216yH, long j, LinkInviteResult linkInviteResult, AbstractC20957716t2 abstractC20957716t2) {
                super.P9(c20990216yH, j, linkInviteResult, abstractC20957716t2);
                this.a.r.LLILZLL(c20990216yH.LJII.getOwner());
                this.a.r.LIZJ(4, "invite_success_callback");
                this.a.q.notifyDataSetChanged();
                C17IY.LJ(c20990216yH, c20990216yH.LJII);
            }
        };
        this.z = new C21051717Jo() { // from class: X.17KN
            @Override // X.C21051717Jo, X.C17JX
            public final void LJ(int i, List<AnchorLinkUser> list) {
                ((ArrayList) this.a.s).clear();
                ((ArrayList) this.a.s).addAll(list);
            }
        };
    }

    @Override // X.AbstractC293630BWc
    public final void AV(Throwable th) {
        if (!this.mStatusViewValid) {
            return;
        }
        ExceptionUtils.handleException(getContext(), th);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        T t2 = this.e;
        if (t2 != 0) {
            t2.LIZ = this;
        }
        InterfaceC306520Bt9.Y2.getClass();
        InterfaceC306520Bt9 interfaceC306520Bt9LIZ = C306510Bt8.LIZ();
        if (interfaceC306520Bt9LIZ instanceof InterfaceC21050917Jg) {
            this.u = ((InterfaceC21050917Jg) interfaceC306520Bt9LIZ).getLinkOutManager();
            C20991116yQ c20991116yQ = this.x;
            if (c20991116yQ != null) {
                c20991116yQ.LIZ(17, this.y);
            }
            C17JI linkUserCenter = C306510Bt8.LIZ().getLinkUserCenter();
            this.r = linkUserCenter;
            linkUserCenter.LJ(this.z);
        }
    }

    public final List<Object> CV(C0ARV c0arv) {
        LinkedList linkedList = new LinkedList();
        List<Room> list = c0arv.LIZ;
        if (list != null) {
            if (list.size() > 0) {
                C17L0 c17l0 = new C17L0();
                c17l0.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11a612);
                linkedList.add(c17l0);
            }
            Iterator<Room> it = c0arv.LIZ.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Room next = it.next();
                int i2 = this.o;
                if (i == i2 && i2 < c0arv.LIZ.size()) {
                    C21055417Kz c21055417Kz = new C21055417Kz();
                    c21055417Kz.LIZ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5d6, Integer.valueOf(c0arv.LIZ.size() - i));
                    linkedList.add(c21055417Kz);
                    break;
                }
                Map<Long, RivalExtraInfo> map = c0arv.LIZLLL;
                C17KQ c17kq = new C17KQ();
                c17kq.LIZ = next;
                c17kq.LIZJ = 1;
                c17kq.LIZIZ = map;
                linkedList.add(c17kq);
                i++;
            }
        }
        if (linkedList.isEmpty()) {
            this.f.setVisibility(8);
            this.l.setVisibility(0);
            this.h.setVisibility(8);
            return linkedList;
        }
        this.f.setVisibility(0);
        this.l.setVisibility(8);
        this.h.setVisibility(0);
        return linkedList;
    }

    @Override // X.AbstractC293630BWc
    public final void BV(C0ARV c0arv) {
        AnchorLinkmicUserSettings anchorLinkmicUserSettings;
        AnchorLinkmicUserSettings anchorLinkmicUserSettings2;
        if (!this.mStatusViewValid) {
            return;
        }
        List<Room> list = c0arv.LIZ;
        int i = 0;
        if (list != null && !Lists.isEmpty(list)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < c0arv.LIZ.size(); i2++) {
                Room room = c0arv.LIZ.get(i2);
                RivalExtraInfo rivalExtraInfo = c0arv.LIZLLL.get(Long.valueOf(room.getId()));
                if (rivalExtraInfo != null && (anchorLinkmicUserSettings2 = rivalExtraInfo.anchorLinkmicUserSettings) != null && !anchorLinkmicUserSettings2.isTurnOn) {
                    arrayList2.add(room);
                } else if (room.getLinkMicInfo() != null) {
                    arrayList2.add(room);
                } else {
                    Map<String, Long> map = room.linkMap;
                    if (map != null && map.containsKey(String.valueOf(17))) {
                        arrayList2.add(room);
                    } else {
                        arrayList.add(room);
                    }
                }
            }
            c0arv.LIZ.clear();
            c0arv.LIZ.addAll(arrayList);
            c0arv.LIZ.addAll(arrayList2);
        }
        List<Room> list2 = c0arv.LIZ;
        if (list2 != null && !Lists.isEmpty(list2)) {
            while (true) {
                if (i >= c0arv.LIZ.size()) {
                    break;
                }
                Room room2 = c0arv.LIZ.get(i);
                Map<Long, RivalExtraInfo> map2 = c0arv.LIZLLL;
                if (map2 != null) {
                    RivalExtraInfo rivalExtraInfo2 = map2.get(Long.valueOf(room2.getId()));
                    if (rivalExtraInfo2 != null && (anchorLinkmicUserSettings = rivalExtraInfo2.anchorLinkmicUserSettings) != null && !anchorLinkmicUserSettings.isTurnOn) {
                        this.o = i;
                        break;
                    }
                } else {
                    if (room2 == null) {
                        continue;
                    }
                    i++;
                }
                if (room2.getLinkMicInfo() != null) {
                    this.o = i;
                    break;
                }
                Map<String, Long> map3 = room2.linkMap;
                if (map3 != null && map3.containsKey(String.valueOf(17))) {
                    this.o = i;
                    break;
                }
                i++;
            }
            if (i == c0arv.LIZ.size()) {
                this.o = c0arv.LIZ.size();
            }
        }
        this.p = c0arv;
        if (this.h.isRefreshing()) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "MediaAnchorLinkUserListFragment_onFetchUserListDataSucceed");
            transmitHandler.postDelayed(new Runnable() { // from class: X.17KV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.h.stopRefresh();
                }
            }, 1000L);
        }
        this.f.b.clear();
        this.q.a = CV(c0arv);
        this.q.notifyDataSetChanged();
        this.k.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3f4d, viewGroup, false);
        this.f = (MediaLinkAnchorItemExposeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.upc);
        if (((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecret() == 1) {
            this.g.setVisibility(0);
            String value = C671180QEf.LIZ.getValue();
            if (!TextUtils.isEmpty(value) && getContext() != null) {
                this.g.setText(String.format(value, getContext().getResources().getString(R.string.__res_0x7f119d18)));
            }
        } else {
            this.g.setVisibility(8);
        }
        PkInviteUserListRefreshLayout pkInviteUserListRefreshLayout = (PkInviteUserListRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33k_res_0x7f0ac305);
        this.h = pkInviteUserListRefreshLayout;
        pkInviteUserListRefreshLayout.setRecyclerView(this.f);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._33i_res_0x7f0ac303);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uf3);
        this.j.setVisibility(0);
        this.k.setVisibility(0);
        this.l = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._18p_res_0x7f0ab734);
        this.f4423m = Boolean.TRUE;
        this.h.setOnRefreshListener(new PkInviteUserListRefreshLayout.OnRefreshListener() { // from class: X.17KK
            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onLoose() {
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onFinish() {
                C17K5 c17k5 = this.a;
                c17k5.f4423m = Boolean.TRUE;
                c17k5.f.LJIJJLI();
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C17K5 c17k5 = this.a;
                ((AbstractC293620BWb) c17k5.e).LIZJ(c17k5.n, true);
            }

            @Override // com.bytedance.android.live.ui.PkInviteUserListRefreshLayout.OnRefreshListener
            public final void onNormal() {
                if (this.a.f4423m.booleanValue()) {
                    this.a.j.setVisibility(0);
                    this.a.f4423m = Boolean.FALSE;
                }
            }
        });
        this.f.setLayoutManager(new LinearLayoutManager(getContext()));
        C849740XEz c849740XEz = new C849740XEz();
        this.q = c849740XEz;
        c849740XEz.LLLLJI(C17L0.class, new C0XF0<C17L0, C21053117Kc>() { // from class: X.17KH
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C17L0 c17l0) {
                C21053117Kc holder = (C21053117Kc) viewHolder;
                C17L0 item = c17l0;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.a.setText(item.LIZ);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C21053117Kc(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ce6, parent, false));
            }
        });
        this.q.LLLLJI(C21055417Kz.class, new C0XF0<C21055417Kz, C17KM>(this) { // from class: X.17KF
            public final InterfaceC21055817Ld b;
            public final boolean c;

            {
                Intrinsics.checkNotNullParameter(this, "listenr");
                this.b = this;
                this.c = false;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21055417Kz c21055417Kz) {
                C17KM holder = (C17KM) viewHolder;
                C21055417Kz item = c21055417Kz;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.a.setText(item.LIZ);
                holder.b.setImageResource(R.drawable.__res_0x7f087005);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C17KM(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ce5, parent, false), this.b, this.c);
            }
        });
        this.q.LLLLJI(C17KQ.class, new C0XF0<C17KQ, C17KD>(this) { // from class: X.17K8
            public final InterfaceC21057017Lp b;

            {
                Intrinsics.checkNotNullParameter(this, "mListener");
                this.b = this;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                return new C17KD(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f4f, parent, false), this.b);
            }

            /* JADX WARN: Removed duplicated region for block: B:102:0x02b5  */
            @Override // X.C0XF0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(androidx.recyclerview.widget.RecyclerView.ViewHolder r13, X.C17KQ r14) {
                /*
                    Method dump skipped, instructions count: 719
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C17K8.LIZIZ(androidx.recyclerview.widget.RecyclerView$ViewHolder, java.lang.Object):void");
            }
        });
        this.h.setmIsDisable(false);
        this.f.setAdapter(this.q);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
