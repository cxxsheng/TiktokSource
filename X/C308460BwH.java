package X;

import Y.AObjectS184S0100000_49;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.empty.MultiLinkCommonEmptyMicSeatBasicLayer;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightPKProgressLayout;
import com.bytedance.android.live.liveinteract.revenue.fight.view.TeamFightTitleLayout;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308460BwH implements Observer<KVData> {
    public static final /* synthetic */ int r = 0;
    public final InterfaceC306620BtJ a;
    public final LinkMicRecyclerView b;
    public final ViewGroup c;
    public final View d;
    public final FrameLayout e;
    public final ViewGroup f;
    public final ViewGroup g;
    public final TeamFightPKProgressLayout h;
    public final TeamFightTitleLayout i;
    public final IRoom j;
    public final boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f1425m;
    public final CompositeDisposable n;
    public Disposable o;
    public Disposable p;
    public String q;

    public final void LIZ() {
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.p;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static boolean LIZLLL() {
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IUserAttr userUserAttr;
        List<Integer> adminPrivileges;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IUserAttr userUserAttr2;
        List<Integer> adminPrivileges2;
        boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (((iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService2.user()) != null && (userUserAttr2 = iMiddlewareUserCenterUser2.getUserUserAttr()) != null && (adminPrivileges2 = userUserAttr2.getAdminPrivileges()) != null && adminPrivileges2.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (userUserAttr = iMiddlewareUserCenterUser.getUserUserAttr()) != null && (adminPrivileges = userUserAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIIZILJ.LIZ)))) && zIsAdmin) {
            return true;
        }
        return false;
    }

    public static void LJ(MultiLinkCommonEmptyMicSeatBasicLayer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        if (C307660Buz.LIZLLL()) {
            View viewLJIIJJI = layer.LJIIJJI(R.id._0___res_0x7f0ab153);
            View viewLJIIJJI2 = layer.LJIIJJI(R.id._0_5_res_0x7f0ab14d);
            UIUtils.setViewVisibility(viewLJIIJJI, 8);
            UIUtils.setViewVisibility(viewLJIIJJI2, 0);
        }
        View viewLJIIJJI3 = layer.LJIIJJI(R.id._1bo_res_0x7f0ab204);
        if (viewLJIIJJI3 != null) {
            viewLJIIJJI3.setAlpha(0.0f);
        }
    }

    public static void LJI(C664580PvJ layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        View viewLJIIJJI = layer.LJIIJJI(R.id._1bo_res_0x7f0ab204);
        if (viewLJIIJJI != null) {
            viewLJIIJJI.setAlpha(0.0f);
        }
        View viewLJIIJJI2 = layer.LJIIJJI(R.id._1dq_res_0x7f0ab256);
        if (viewLJIIJJI2 != null) {
            viewLJIIJJI2.setAlpha(0.0f);
        }
        View viewLJIIJJI3 = layer.LJIIJJI(R.id._1aj_res_0x7f0ab1d7);
        if (viewLJIIJJI3 != null) {
            viewLJIIJJI3.setAlpha(0.0f);
        }
    }

    public final void LIZIZ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearTeamFightState fightShowing:");
        sb.append(this.l);
        sb.append(" reason:");
        sb.append(reason);
        ALogger.i("DynamicTeamFightViewManager", StringBuilderCache.release(sb));
        if (!this.l) {
            return;
        }
        LIZ();
        this.f.setVisibility(8);
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        this.h.setVisibility(8);
        this.h.LJI();
        this.l = false;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        C664430Pv4 c664430Pv4;
        KVData kVData = (KVData) obj;
        ViewGroup.LayoutParams layoutParams = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_multi_link_dynamic_layout_info_change") && this.e != null && (c664430Pv4 = (C664430Pv4) kVData.getData()) != null) {
            C666080Pxj c666080Pxj = c664430Pv4.LJ;
            Intrinsics.checkNotNull(c666080Pxj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.linkbase.DynamicFrameInfo");
            ViewGroup.LayoutParams layoutParams2 = this.e.getLayoutParams();
            if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                layoutParams = layoutParams2;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams != null) {
                int i = marginLayoutParams.topMargin;
                C666190Pxu c666190Pxu = c666080Pxj.LIZJ;
                if (i != c666190Pxu.LIZIZ || marginLayoutParams.height != c666190Pxu.LIZLLL) {
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-1, c666080Pxj.LIZJ.LIZLLL);
                    layoutParams3.topToTop = 0;
                    layoutParams3.leftToLeft = 0;
                    layoutParams3.rightToRight = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = c666080Pxj.LIZJ.LIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams3);
                }
            }
        }
    }

    public static void LJFF(C664700PvV layer, int i) {
        boolean z;
        ConstraintLayout.LayoutParams layoutParams;
        ConstraintLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(layer, "layer");
        if ((i - 1) % 4 < 2) {
            z = true;
        } else {
            z = false;
        }
        if (i != 0) {
            ViewGroup.LayoutParams layoutParams3 = null;
            if (z) {
                View viewLJIIJJI = layer.LJIIJJI(R.id._0_8_res_0x7f0ab178);
                if (viewLJIIJJI != null) {
                    layoutParams3 = viewLJIIJJI.getLayoutParams();
                }
                if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.leftToLeft = R.id.kaw;
                    layoutParams2.rightToRight = -1;
                    if (viewLJIIJJI != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJJI, layoutParams2);
                        return;
                    }
                    return;
                }
                return;
            }
            View viewLJIIJJI2 = layer.LJIIJJI(R.id._0_8_res_0x7f0ab178);
            if (viewLJIIJJI2 != null) {
                layoutParams3 = viewLJIIJJI2.getLayoutParams();
            }
            if (!(layoutParams3 instanceof ConstraintLayout.LayoutParams) || (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) == null) {
                return;
            }
            layoutParams.rightToRight = R.id.kaw;
            layoutParams.leftToLeft = -1;
            if (viewLJIIJJI2 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIIJJI2, layoutParams);
        }
    }

    public final void LIZJ(ILinkMicTeamFightInfo iLinkMicTeamFightInfo, String str) {
        if (this.l || C308510BwM.LJI(iLinkMicTeamFightInfo)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("首次创建团战:上报uiRenderStart from=");
        sb.append(str);
        ALogger.w("DynamicTeamFightViewManager", StringBuilderCache.release(sb));
        int i = C308960Bx5.LIZ;
        UIUtils.setViewVisibility(this.f, 0);
        UIUtils.setViewVisibility(this.g, 0);
        this.l = true;
        C308960Bx5.LIZIZ(this.h);
        LinkMicRecyclerView linkMicRecyclerView = this.b;
        if (linkMicRecyclerView != null) {
            int childCount = linkMicRecyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                Object objFindViewHolderForAdapterPosition = linkMicRecyclerView.findViewHolderForAdapterPosition(i2);
                if (objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) {
                    InterfaceC659280Pml interfaceC659280Pml = (InterfaceC659280Pml) objFindViewHolderForAdapterPosition;
                    C664680PvT c664680PvTLJIIJJI = interfaceC659280Pml.LJJJJJL().LJIIJJI();
                    if (c664680PvTLJIIJJI != null && (c664680PvTLJIIJJI instanceof C664700PvV)) {
                        LJFF((C664700PvV) c664680PvTLJIIJJI, i2);
                    }
                    C666550PyU c666550PyULJIIIIZZ = interfaceC659280Pml.LJJJJJL().LJIIIIZZ();
                    if (c666550PyULJIIIIZZ != null && (c666550PyULJIIIIZZ instanceof MultiLinkCommonEmptyMicSeatBasicLayer)) {
                        LJ((MultiLinkCommonEmptyMicSeatBasicLayer) c666550PyULJIIIIZZ);
                    }
                    C664490PvA c664490PvALJIJ = interfaceC659280Pml.LJJJJJL().LJIJ();
                    if (c664490PvALJIJ != null && (c664490PvALJIJ instanceof C664580PvJ)) {
                        LJI((C664580PvJ) c664490PvALJIJ);
                    }
                }
            }
        }
    }

    public C308460BwH(InterfaceC306620BtJ widget, LinkMicRecyclerView linkMicRecyclerView, ViewGroup rootView, DataCenter dataCenter) {
        boolean z;
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = widget;
        this.b = linkMicRecyclerView;
        this.c = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.nq9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.i4f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z1__res_0x7f0aa98b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._40l_res_0x7f0ac8d8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z2a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TeamFightPKProgressLayout teamFightPKProgressLayout = (TeamFightPKProgressLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.h = teamFightPKProgressLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.z2d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TeamFightTitleLayout teamFightTitleLayout = (TeamFightTitleLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.i = teamFightTitleLayout;
        IRoom iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.j = iRoomMiddlewareRoom;
        boolean zIsMiddlewareAnchor = DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false);
        this.k = zIsMiddlewareAnchor;
        this.n = new CompositeDisposable();
        this.q = "";
        teamFightPKProgressLayout.LJFF(zIsMiddlewareAnchor);
        if (!zIsMiddlewareAnchor && !LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        teamFightTitleLayout.b = z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(teamFightTitleLayout, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 334)));
        dataCenter.observe("data_multi_fight_profit_egg", new AObjectS184S0100000_49(this, 1));
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        if (iRoomMiddlewareRoom.isLiveTypeAudio()) {
            layoutParams2.matchConstraintPercentHeight = 0.379f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        } else {
            layoutParams2.matchConstraintPercentHeight = 0.333f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        }
        Integer numLJI = C309430Bxq.LJI();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (C668340Q3h.LJIIIIZZ(numLJI, 0, room != null ? room.getValue() : null)) {
            dataCenter.observe("data_multi_link_dynamic_layout_info_change", this, true);
        }
    }
}
