package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ContextExtKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.DotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "重构实验SkylightViewHolder需要同步")
/* renamed from: X.0yAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1851600yAt extends RecyclerView.ViewHolder {
    public static HashSet<String> s;
    public final CircleImageView a;
    public final RemoteImageView b;
    public final AppCompatTextView c;
    public final RemoteImageView d;
    public IconInfo e;
    public final RemoteImageView f;
    public final AppCompatTextView g;
    public final FrameLayout h;
    public final FrameLayout i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f3824m;
    public AbstractC1851800yBD n;
    public Pair<Integer, Integer> o;
    public final View p;
    public Object q;
    public Object r;

    public void o2() {
    }

    static {
        DefaultFlavorService.LIZIZ().LJJJLL();
    }

    public final boolean i2() {
        int iLJJI;
        Integer numValueOf;
        if (this.e == null || !this.l) {
            return false;
        }
        if (!k2()) {
            C1851220yAH c1851220yAH = C1851220yAH.LIZ;
            IconInfo iconInfo = this.e;
            if (iconInfo != null) {
                iLJJI = iconInfo.LJJI();
            } else {
                iLJJI = 0;
            }
            IconInfo iconInfo2 = this.e;
            if (iconInfo2 != null) {
                numValueOf = Integer.valueOf(iconInfo2.LJJIFFI());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            c1851220yAH.getClass();
            if (!C1851220yAH.LIZJ(iLJJI, 1, strValueOf)) {
                return false;
            }
        }
        return true;
    }

    public final boolean k2() {
        IconInfo iconInfo = this.e;
        if (iconInfo != null && iconInfo.LJJI() == TopWindowType.CloseFriend.getType()) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getMoment().LJJLIIIJJI() || (platformAbility.getMoment().LJJLIIIJJI() && platformAbility.getFriends().LIZ())) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q2(CircleImageView circleImageView) {
        List<String> urlList;
        List<String> urlList2;
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(new ArrayList());
        UrlModel avatarMedium = PlatformAbility.LIZIZ.getAccount().getCurUser().getAvatarMedium();
        if (avatarMedium != null) {
            urlList = avatarMedium.getUrlList();
        } else {
            urlList = null;
        }
        List listLIZ = C0G0D.LIZ(urlList);
        if (C1748690vUu.LIZIZ(listLIZ) && (urlList2 = urlModel.getUrlList()) != 0) {
            urlList2.add(CollectionsKt___CollectionsKt.first(listLIZ));
        }
        if (circleImageView != null) {
            circleImageView.setVisibility(0);
        }
        C0MOY.LIZ(circleImageView, urlModel, this.o.getFirst().intValue(), this.o.getSecond().intValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1851600yAt(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.o = new Pair<>(0, 0);
        this.a = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bed);
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4u9_res_0x7f0ac800);
        this.c = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ehv);
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.d = remoteImageView;
        RemoteImageView remoteImageView2 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wnj);
        this.f = remoteImageView2;
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_description);
        this.g = appCompatTextView;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4m8_res_0x7f0ac6bb);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l90);
        this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yiq);
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        if (remoteImageView2 != null) {
            remoteImageView2.setVisibility(8);
        }
        if (remoteImageView != null) {
            remoteImageView.setImageDrawable(SkinResourceManager.INSTANCE.getDotBackground(itemView.getContext(), R.drawable.im_bottom_tab_dot));
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(remoteImageView2);
        C1720520ulT.LIZJ(remoteImageView);
    }

    public void r2(AppCompatTextView appCompatTextView, String str) {
        if (appCompatTextView != null && str != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getMoment().LJIL()) {
                str = platformAbility.getMoment().LIZJ(str);
            }
            appCompatTextView.setText(str);
        }
    }

    public final void m2(RemoteImageView remoteImageView, IconInfo iconInfo) {
        DotInfo dotInfoLJIIIZ;
        AbstractC1851800yBD abstractC1851800yBD;
        Integer numLJFF;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        if (iconInfo != null && remoteImageView != null && (dotInfoLJIIIZ = iconInfo.LJIIIZ()) != null && dotInfoLJIIIZ.LIZLLL() == 1) {
            if (C1865790yXm.LJIILJJIL() && C1748690vUu.LIZ(iconInfo.LJIILL())) {
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
                frescoLoadParams.LIZLLL = iconInfo.LJIILL();
                frescoLoadParams.setCallerId("interactive_vh");
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                remoteImageView.setVisibility(0);
                ImFrescoHelper.loadFresco(frescoLoadParams);
                return;
            }
            if (C1748690vUu.LIZ(iconInfo.LJIILJJIL())) {
                FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(remoteImageView);
                frescoLoadParams2.LIZLLL = iconInfo.LJIILJJIL();
                frescoLoadParams2.setCallerId("interactive_vh");
                remoteImageView.setVisibility(0);
                frescoLoadParams2.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                ImFrescoHelper.loadFresco(frescoLoadParams2);
                return;
            }
            Integer numValueOf = null;
            if (this.e != null && (abstractC1851800yBD = this.n) != null && Integer.valueOf(abstractC1851800yBD.LJII()) != null) {
                IconInfo iconInfo2 = this.e;
                if (iconInfo2 != null) {
                    numValueOf = Integer.valueOf(iconInfo2.LJJI());
                }
                Intrinsics.checkNotNull(numValueOf);
                AbstractC1851800yBD abstractC1851800yBDLIZ = C1851400yAZ.LIZ(numValueOf.intValue());
                if (abstractC1851800yBDLIZ == null || (numLJFF = abstractC1851800yBDLIZ.LJFF()) == null) {
                    return;
                }
                int iIntValue = numLJFF.intValue();
                remoteImageView.setVisibility(0);
                remoteImageView.setImageResource(iIntValue);
                return;
            }
            C1707880uR5.LIZLLL(remoteImageView);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p2(final com.ss.android.ugc.aweme.base.ui.RemoteImageView r10, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo r11) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1851600yAt.p2(com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo):void");
    }

    public static void j2(C1851600yAt c1851600yAt, boolean z) {
        boolean z2;
        AbstractC1851800yBD abstractC1851800yBD;
        String strLJIIIZ;
        IconInfo iconInfo;
        int iLJJI;
        Integer numValueOf;
        String str;
        boolean z3;
        AbstractC1851800yBD abstractC1851800yBD2;
        InterfaceC1851930yBQ interfaceC1851930yBQLJI;
        AbstractC1851800yBD abstractC1851800yBD3;
        InterfaceC1851930yBQ interfaceC1851930yBQLJI2;
        String str2;
        String str3;
        IconInfo iconInfo2;
        c1851600yAt.getClass();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        AbstractC1851800yBD abstractC1851800yBD4 = c1851600yAt.n;
        if (abstractC1851800yBD4 != null && abstractC1851800yBD4.LJII() == TopWindowType.DEFAULT.getType()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str4 = "";
        if (!z2 ? (abstractC1851800yBD = c1851600yAt.n) == null || (strLJIIIZ = abstractC1851800yBD.LJIIIZ()) == null : (strLJIIIZ = c1851600yAt.f3824m) == null && ((iconInfo2 = c1851600yAt.e) == null || (strLJIIIZ = Integer.valueOf(iconInfo2.LJJI()).toString()) == null)) {
            strLJIIIZ = "";
        }
        if (!z) {
            HashSet<String> hashSet = s;
            if (hashSet != null && hashSet.contains(strLJIIIZ)) {
                return;
            }
            HashSet<String> hashSet2 = s;
            if (hashSet2 != null) {
                hashSet2.add(strLJIIIZ);
            }
        }
        IconInfo iconInfo3 = c1851600yAt.e;
        if ((iconInfo3 != null && C1851440yAd.LIZ(iconInfo3)) || ((iconInfo = c1851600yAt.e) != null && iconInfo.LJJI() == TopWindowType.SelfVisibleAvatar.getType())) {
            if (UserActiveStatusManager.LJIJJ()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("online_dot", str3);
            c1849320y7D.LJJIFFI("chat_type", "private");
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("type", "business");
        c1849320y7D2.LJJIFFI("awe_type", strLJIIIZ);
        c1849320y7D2.LJJIFFI("click_type", "cell");
        c1849320y7D2.LJIL(c1851600yAt.getAdapterPosition() + 1, "index");
        IconInfo iconInfo4 = c1851600yAt.e;
        if (iconInfo4 != null && iconInfo4.LJJI() == TopWindowType.SchoolInfo.getType()) {
            c1849320y7D2.LJJIFFI("to_user_id", PlatformAbility.LIZIZ.getAccount().getCurUserId());
            c1849320y7D2.LJIL(c1851600yAt.k ? 1 : 0, "has_update_circle");
        } else {
            IconInfo iconInfo5 = c1851600yAt.e;
            if (iconInfo5 != null && iconInfo5.LJJI() == TopWindowType.PromoteInfo.getType()) {
                String str5 = c1851600yAt.j;
                if (str5 != null) {
                    str4 = str5;
                }
                c1849320y7D2.LJJIFFI("activity_id", str4);
            } else {
                IconInfo iconInfo6 = c1851600yAt.e;
                if (iconInfo6 != null && iconInfo6.LJJI() == TopWindowType.TogetherWatchBigRoom.getType()) {
                    c1849320y7D2.LJJIFFI("awe_type", "co_play_watch");
                } else {
                    IconInfo iconInfo7 = c1851600yAt.e;
                    if (iconInfo7 != null && iconInfo7.LJJI() == TopWindowType.CloseFriend.getType()) {
                        C1851220yAH c1851220yAH = C1851220yAH.LIZ;
                        IconInfo iconInfo8 = c1851600yAt.e;
                        if (iconInfo8 != null) {
                            iLJJI = iconInfo8.LJJI();
                        } else {
                            iLJJI = 0;
                        }
                        IconInfo iconInfo9 = c1851600yAt.e;
                        if (iconInfo9 != null) {
                            numValueOf = Integer.valueOf(iconInfo9.LJJIFFI());
                        } else {
                            numValueOf = null;
                        }
                        String strValueOf = String.valueOf(numValueOf);
                        c1851220yAH.getClass();
                        if (C1851220yAH.LIZJ(iLJJI, 1, strValueOf)) {
                            c1849320y7D2.LJJIFFI("awe_type", "close_friend_self");
                        }
                    } else {
                        IconInfo iconInfo10 = c1851600yAt.e;
                        if (iconInfo10 != null && iconInfo10.LJJI() == TopWindowType.NearbyGroup.getType()) {
                            c1849320y7D2.LJIL(1, "is_nearby");
                        }
                    }
                }
            }
        }
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = c1851600yAt.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D2.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        c1849320y7D2.LJJIFFI("content_type", C1851580yAr.LIZ(c1851600yAt.e));
        if (z) {
            str = "online_board_cell_click";
        } else {
            str = "online_board_cell_show";
        }
        C1866710yZG.LJFF(str, c1849320y7D2.builder());
        IconInfo iconInfo11 = c1851600yAt.e;
        if (iconInfo11 != null && iconInfo11.LJJI() == TopWindowType.CloseFriend.getType()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && !PlatformAbility.LIZIZ.getMoment().LJJLIIIJLLLLLLLZ(c1851600yAt.e)) {
            C1849320y7D c1849320y7D3 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D3.LJJIFFI("enter_from", "message");
            if (!z) {
                str2 = "show";
            } else {
                str2 = "click";
            }
            c1849320y7D3.LJJIFFI("action_type", str2);
            C1866710yZG.LJFF("online_board_moment_publish_notice", c1849320y7D3.builder());
        }
        IconInfo iconInfo12 = c1851600yAt.e;
        if (iconInfo12 != null && iconInfo12.LJJI() == TopWindowType.CloseFriend.getType() && PlatformAbility.LIZIZ.getMoment().LJIILL()) {
            C1849320y7D c1849320y7D4 = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D4.LJJIFFI("action_type", "show");
            C1866710yZG.LJFF("online_board_icon", c1849320y7D4.builder());
        }
        if (z) {
            IconInfo iconInfo13 = c1851600yAt.e;
            if (iconInfo13 == null || (abstractC1851800yBD3 = c1851600yAt.n) == null || (interfaceC1851930yBQLJI2 = abstractC1851800yBD3.LJI()) == null) {
                return;
            }
            interfaceC1851930yBQLJI2.LIZ(iconInfo13);
            return;
        }
        IconInfo iconInfo14 = c1851600yAt.e;
        if (iconInfo14 == null || (abstractC1851800yBD2 = c1851600yAt.n) == null || (interfaceC1851930yBQLJI = abstractC1851800yBD2.LJI()) == null) {
            return;
        }
        interfaceC1851930yBQLJI.LIZIZ(iconInfo14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x040d  */
    /* JADX WARN: Type inference failed for: r2v112, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo r21, int r22) {
        /*
            Method dump skipped, instructions count: 1294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1851600yAt.h2(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo, int):void");
    }

    public final void l2(CircleImageView circleImageView, RemoteImageView remoteImageView, IconInfo iconInfo) {
        AbstractC1851800yBD abstractC1851800yBD;
        int iLJJI;
        Integer numValueOf;
        Integer numValueOf2;
        String strLIZLLL;
        if (iconInfo != null && (abstractC1851800yBD = this.n) != null) {
            String strLIZLLL2 = iconInfo.LIZLLL();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1851220yAH c1851220yAH = C1851220yAH.LIZ;
            IconInfo iconInfo2 = this.e;
            if (iconInfo2 != null) {
                iLJJI = iconInfo2.LJJI();
            } else {
                iLJJI = 0;
            }
            IconInfo iconInfo3 = this.e;
            if (iconInfo3 != null) {
                numValueOf = Integer.valueOf(iconInfo3.LJJIFFI());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            c1851220yAH.getClass();
            if (!abstractC1851800yBD.LJIILIIL(new C1851420yAb(circleImageView, remoteImageView, strLIZLLL2, context, C1851220yAH.LIZJ(iLJJI, 1, strValueOf), this.l, iconInfo)) && (numValueOf2 = Integer.valueOf(iconInfo.LIZJ())) != null) {
                if (numValueOf2.intValue() == 1) {
                    if (circleImageView != null) {
                        circleImageView.setVisibility(8);
                    }
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    if (C1865790yXm.LJIILJJIL() && C1748690vUu.LIZ(iconInfo.LJ())) {
                        strLIZLLL = iconInfo.LJ();
                    } else {
                        strLIZLLL = iconInfo.LIZLLL();
                    }
                    C1851220yAH c1851220yAH2 = C1851220yAH.LIZ;
                    Context context2 = this.itemView.getContext();
                    c1851220yAH2.getClass();
                    C1851220yAH.LJ(remoteImageView, strLIZLLL, context2);
                    return;
                }
                if (numValueOf2.intValue() == 2) {
                    if (circleImageView != null) {
                        circleImageView.setVisibility(0);
                    }
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(8);
                    }
                    q2(circleImageView);
                    return;
                }
                if (numValueOf2.intValue() != 0) {
                    return;
                }
                if (circleImageView != null) {
                    circleImageView.setVisibility(0);
                }
                if (remoteImageView != null) {
                    remoteImageView.setVisibility(8);
                }
                if (circleImageView == null) {
                    return;
                }
                circleImageView.p = true;
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(new ArrayList());
                if (i2()) {
                    q2(circleImageView);
                    return;
                }
                if (C1865790yXm.LJIILJJIL() && C1748690vUu.LIZ(iconInfo.LJ())) {
                    List<String> urlList = urlModel.getUrlList();
                    if (urlList != null) {
                        urlList.add(iconInfo.LJ());
                    }
                    C0MOY.LIZ(circleImageView, urlModel, this.o.getFirst().intValue(), this.o.getSecond().intValue());
                    return;
                }
                if (C1748690vUu.LIZ(iconInfo.LIZLLL())) {
                    List<String> urlList2 = urlModel.getUrlList();
                    if (urlList2 != null) {
                        urlList2.add(iconInfo.LIZLLL());
                    }
                    C0MOY.LIZ(circleImageView, urlModel, this.o.getFirst().intValue(), this.o.getSecond().intValue());
                    return;
                }
                if (this.l) {
                    q2(circleImageView);
                } else {
                    circleImageView.setVisibility(8);
                }
            }
        }
    }
}
