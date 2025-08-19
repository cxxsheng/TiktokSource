package com.bytedance.android.live.livepkaudience.dialog;

import X.AbstractC293880BXb;
import X.C05F3;
import X.C0BP1;
import X.C0BXM;
import X.C0BXV;
import X.C0XF0;
import X.C1621630sBy;
import X.C1686406cF;
import X.C1752906my;
import X.C2359291HGy;
import X.C267220ASn;
import X.C274780Aj3;
import X.C293900BXd;
import X.C293920BXf;
import X.C293930BXg;
import X.C294020BXp;
import X.C294040BXr;
import X.C294260BYn;
import X.C297250BeC;
import X.C311760C3v;
import X.C849740XEz;
import X.InterfaceC2276691DxA;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceApplyListFragment;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.livepkaudience.view.BaseRefreshLayout;
import com.bytedance.android.live.livepkaudience.view.PkOnlineFriendsCircleContainer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class BasePkAudienceApplyListFragment extends AbstractC293880BXb {
    public boolean A;
    public boolean C;
    public Room D;
    public boolean E;
    public final TransmitHandler F;
    public final boolean G;
    public BannerWidget H;
    public BaseRefreshLayout f;
    public View k;
    public RecyclerView l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f5984m;
    public LinearLayout n;
    public TextView o;
    public TextView p;
    public ImageView q;
    public TextView r;
    public PkOnlineFriendsCircleContainer s;

    /* renamed from: t, reason: collision with root package name */
    public C849740XEz f5985t;
    public DataCenter u;
    public ViewGroup v;
    public TextView w;
    public ImageView x;
    public final LinkedList<Object> g = new LinkedList<>();
    public final LinkedList<LinkPlayerInfo> h = new LinkedList<>();
    public boolean j = true;
    public String y = "";
    public int z = WaitingListType.UNKNOWN.ordinal();
    public final CompositeDisposable B = new CompositeDisposable();

    public void GV(int i) {
    }

    public void HV(boolean z, boolean z2) {
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/BasePkAudienceApplyListFragment";
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePkAudienceApplyListFragment";
    }

    @Override // X.AbstractC293330BUy
    public final String getTitle() {
        return "";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ((C0BXM) this.e).LIZLLL();
    }

    @Override // X.AbstractC293330BUy
    public final float uV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (!this.B.isDisposed()) {
            this.B.dispose();
        }
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.F, null);
        this.g.clear();
        this.h.clear();
        this.j = true;
        this.A = false;
    }

    public BasePkAudienceApplyListFragment() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BasePkAudienceApplyListFragment_<init>_handler");
        this.F = transmitHandler;
        this.G = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();
    }

    public final void FV() {
        int size;
        HashMap map = new HashMap();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null) {
            size = 0;
        } else {
            size = linkUserInfoCenter.LIZ().size();
        }
        map.put("apply_list_num", String.valueOf(size));
        map.put("refresh_type", "click_icon");
        C297250BeC.LJIIIZ(Integer.valueOf(C267220ASn.LIZ()), map);
        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_apply_panel_show", map, C274780Aj3.class, Room.class);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        BannerWidget bannerWidget;
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
        if (z && (bannerWidget = this.H) != null) {
            bannerWidget.Ig();
        }
    }

    @Override // X.AbstractC293880BXb
    public final void wV(boolean z) {
        String strLJJIII;
        TextView textView = this.r;
        if (textView != null) {
            if (z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d1b);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119d1a);
            }
            textView.setText(strLJJIII);
        }
    }

    @Override // X.AbstractC293880BXb
    public final void xV(boolean z) {
        if (z && !this.g.isEmpty()) {
            if (this.g.get(r1.size() - 1) instanceof C293920BXf) {
                this.g.removeLast();
            }
        }
    }

    public final List<Long> EV(List<? extends LinkPlayerInfo> list) {
        long j;
        String idString;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<? extends LinkPlayerInfo> it = list.iterator();
            while (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null && (idString = user.getIdString()) != null) {
                    j = KtExtFunsKt.parseLong(idString);
                } else {
                    j = 0;
                }
                arrayList.add(Long.valueOf(j));
            }
        }
        return arrayList;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String ownerUserIdString;
        super.onCreate(bundle);
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        this.D = currentRoom;
        if (currentRoom != null) {
            ownerUserIdString = currentRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        this.E = Intrinsics.areEqual(ownerUserIdString, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
    }

    @Override // X.AbstractC293880BXb
    public final void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        this.C = false;
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout = this.f5984m;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        HV(true, false);
    }

    @Override // X.AbstractC293880BXb
    public final void zV(List<? extends LinkPlayerInfo> linkPlayerInfos) {
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        GV(((ArrayList) linkPlayerInfos).size());
        if (Lists.isEmpty(linkPlayerInfos)) {
            ((C0BXM) this.e).LJ();
        } else {
            ((C0BXM) this.e).LJFF(this.z, "onCheckApplySuccessListNotEmpty", "", 20L, true);
        }
    }

    @Override // X.AbstractC293880BXb
    public final void AV(List<? extends LinkPlayerInfo> linkPlayerInfos) {
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        if (Lists.isEmpty(linkPlayerInfos)) {
            ((C0BXM) this.e).LJII();
        } else {
            this.C = false;
            LinearLayout linearLayout = this.f5984m;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            TextView textView = this.o;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
            }
            TextView textView2 = this.p;
            if (textView2 != null) {
                textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b66));
            }
            HV(false, true);
        }
        if (!this.A) {
            this.A = true;
            FV();
        }
    }

    @Override // X.AbstractC293880BXb
    public final void CV(C0BXV body) {
        User owner;
        Intrinsics.checkNotNullParameter(body, "body");
        LinearLayout linearLayout = this.f5984m;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        HV(false, true);
        Room room = this.D;
        if ((room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) || (!this.E && this.G)) {
            ImageView imageView = this.q;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer = this.s;
            if (pkOnlineFriendsCircleContainer != null) {
                pkOnlineFriendsCircleContainer.setVisibility(8);
                return;
            }
            return;
        }
        this.C = true;
        List<C1686406cF> list = body.LIZ;
        if (list != null) {
            if (Lists.isEmpty(list)) {
                ImageView imageView2 = this.q;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView = this.o;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
                }
            } else {
                ImageView imageView3 = this.q;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer2 = this.s;
                if (pkOnlineFriendsCircleContainer2 != null) {
                    pkOnlineFriendsCircleContainer2.LIZ(list);
                }
                PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer3 = this.s;
                if (pkOnlineFriendsCircleContainer3 != null) {
                    pkOnlineFriendsCircleContainer3.setVisibility(0);
                }
                TextView textView2 = this.o;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
                }
            }
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            textView3.setText(body.LIZIZ);
        }
        TextView textView4 = this.o;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
        }
        TextView textView5 = this.o;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 453)));
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        TextView textView2;
        PkAudienceApplyListPresenter pkAudienceApplyListPresenter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (BaseRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33k_res_0x7f0ac305);
        this.l = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weg);
        this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33h_res_0x7f0ac302);
        this.f5984m = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hsp);
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7__res_0x7f0a5234);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7j);
        this.q = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoe);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1o7_res_0x7f0ab424);
        this.s = (PkOnlineFriendsCircleContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jlh);
        C849740XEz c849740XEz = new C849740XEz();
        this.f5985t = c849740XEz;
        RecyclerView recyclerView = this.l;
        if (recyclerView != null) {
            recyclerView.setAdapter(c849740XEz);
        }
        RecyclerView recyclerView2 = this.l;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C849740XEz c849740XEz2 = this.f5985t;
        if (c849740XEz2 != null) {
            c849740XEz2.LLLLJI(C293920BXf.class, new C0XF0<C293920BXf, C293900BXd>() { // from class: X.0BXa
                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new C293900BXd(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cfb, parent, false));
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C293920BXf c293920BXf) {
                    C293900BXd holder = (C293900BXd) viewHolder;
                    C293920BXf item = c293920BXf;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    int i = item.LIZ;
                    if (i == 0) {
                        holder.a.setText(R.string.__res_0x7f11aaf6);
                    } else if (i == 1) {
                        holder.a.setText(R.string.__res_0x7f11aaf8);
                    } else {
                        holder.getClass();
                    }
                }
            });
        }
        C849740XEz c849740XEz3 = this.f5985t;
        if (c849740XEz3 != null) {
            T t2 = this.e;
            if (t2 instanceof PkAudienceApplyListPresenter) {
                pkAudienceApplyListPresenter = (PkAudienceApplyListPresenter) t2;
            } else {
                pkAudienceApplyListPresenter = null;
            }
            c849740XEz3.LLLLJI(C293930BXg.class, new C294040BXr(pkAudienceApplyListPresenter, this.g));
        }
        C849740XEz c849740XEz4 = this.f5985t;
        if (c849740XEz4 != null) {
            c849740XEz4.LLLLJI(C294260BYn.class, new C294020BXp());
        }
        C849740XEz c849740XEz5 = this.f5985t;
        if (c849740XEz5 != null) {
            c849740XEz5.setItems(this.g);
        }
        if (!this.E && this.G && (textView2 = this.o) != null) {
            textView2.setVisibility(8);
        }
        TextView textView3 = this.o;
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
        }
        Context context = getContext();
        if (context != null && (textView = this.o) != null) {
            textView.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f086550));
        }
        BaseRefreshLayout baseRefreshLayout = this.f;
        if (baseRefreshLayout != null) {
            baseRefreshLayout.setmIsDisable(false);
        }
        BaseRefreshLayout baseRefreshLayout2 = this.f;
        if (baseRefreshLayout2 != null) {
            baseRefreshLayout2.setOnRefreshListener(new InterfaceC2276691DxA() { // from class: X.0BXZ
                @Override // X.InterfaceC2276691DxA
                public final void onFinish() {
                }

                @Override // X.InterfaceC2276691DxA
                public final void onLoose() {
                }

                @Override // X.InterfaceC2276691DxA
                public final void onNormal() {
                    View view2 = this.LIZ.k;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }

                @Override // X.InterfaceC2276691DxA
                public final void onRefresh() {
                    int size;
                    this.LIZ.g.clear();
                    BasePkAudienceApplyListFragment basePkAudienceApplyListFragment = this.LIZ;
                    ((C0BXM) basePkAudienceApplyListFragment.e).LJFF(basePkAudienceApplyListFragment.z, "linkListDownRefresh", "", 20L, true);
                    HashMap map = new HashMap();
                    ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
                    if (linkUserInfoCenter == null) {
                        size = 0;
                    } else {
                        size = linkUserInfoCenter.LIZ().size();
                    }
                    map.put("apply_list_num", String.valueOf(size));
                    map.put("refresh_type", "draw");
                    C297250BeC.LJIIJ(map);
                    C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_apply_panel_show", map, C274780Aj3.class, Room.class);
                }
            });
        }
        RecyclerView recyclerView3 = this.l;
        if (recyclerView3 != null) {
            recyclerView3.addOnScrollListener(new ASListenerS2S0100000_6(this, 9));
        }
        this.w = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cli);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cgb);
        this.v = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a2k);
        this.H = new BannerWidget(((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom(), 21L, "apply_message_panel", null, new C0BP1() { // from class: X.0BXc
            @Override // X.C0BP1
            public final void LIZ(Map map, boolean z) {
            }

            @Override // X.C0BP1
            public final boolean LIZIZ() {
                return this.LIZ.getUserVisibleHint();
            }
        });
        WidgetManager.of(this, view).load(R.id.iu__res_0x7f0a3cdd, this.H);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39a8, viewGroup, false);
    }

    @Override // X.AbstractC293880BXb
    public final void BV(int i, String cursor, String reqSource, boolean z, int i2, List linkPlayerInfos) {
        LinkedList<Object> linkedList;
        View view;
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(reqSource, "reqSource");
        if (getView() == null) {
            return;
        }
        if (this.z == WaitingListType.UNKNOWN.ordinal()) {
            this.z = i2;
        }
        final BaseRefreshLayout baseRefreshLayout = this.f;
        if (baseRefreshLayout != null && baseRefreshLayout.e) {
            if (!HostEnv.LIZIZ() && (view = this.k) != null) {
                view.setVisibility(8);
            }
            this.F.postDelayed(new Runnable() { // from class: X.0BXe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    baseRefreshLayout.A.run();
                }
            }, 1000L);
        }
        this.C = false;
        if (Intrinsics.areEqual(reqSource, "anchorChangeSortType")) {
            this.g.clear();
        }
        boolean z2 = this.j;
        if (i > linkPlayerInfos.size() && z2) {
            if (!C311760C3v.LIZ(this.h) && !C311760C3v.LIZ(linkPlayerInfos)) {
                ArrayList arrayList = (ArrayList) EV(this.h);
                arrayList.retainAll(EV(linkPlayerInfos));
                if (arrayList.size() > 0) {
                    this.h.clear();
                }
            }
        } else {
            this.h.clear();
        }
        this.h.addAll(linkPlayerInfos);
        C849740XEz c849740XEz = this.f5985t;
        if (c849740XEz != null) {
            LinkedList<LinkPlayerInfo> linkedList2 = this.h;
            if (Lists.isEmpty(linkedList2)) {
                linkedList = this.g;
            } else {
                C293920BXf c293920BXf = new C293920BXf();
                this.g.clear();
                this.g.addAll(linkedList2);
                if (this.g.size() > 0) {
                    this.g.add(0, new C293930BXg());
                }
                if (!z) {
                    c293920BXf.LIZ = 1;
                } else {
                    c293920BXf.LIZ = 0;
                }
                if (!(this.g.getLast() instanceof C293920BXf)) {
                    this.g.add(c293920BXf);
                } else {
                    this.g.removeLast();
                    this.g.add(c293920BXf);
                }
                this.j = z;
                linkedList = this.g;
            }
            c849740XEz.a = linkedList;
        }
        C849740XEz c849740XEz2 = this.f5985t;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
        if (Lists.isEmpty(this.g)) {
            RecyclerView recyclerView = this.l;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout = this.f5984m;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.n;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            RecyclerView recyclerView2 = this.l;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.f5984m;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.n;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(8);
            }
        }
        HV(false, Lists.isEmpty(this.g));
        this.y = cursor;
        if (!this.A) {
            this.A = true;
            FV();
        }
    }
}
