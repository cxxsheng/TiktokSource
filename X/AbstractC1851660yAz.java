package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.facebook.drawee.drawable.ScalingUtils;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ABIMSkyLightBirthdayModifyShow;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.DotInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1851660yAz extends SkylightVHComponent<C1851950yBS> implements InterfaceC1851850yBI {
    public RemoteImageView LJIIJJI;
    public final String LJIIL = "active_on";

    @Override // X.InterfaceC1851850yBI
    public C1851920yBP LJIILJJIL() {
        return null;
    }

    public abstract void LJLIIIL(RecommendFriendsInfo recommendFriendsInfo, Integer num);

    public String LJL() {
        return this.LJIIL;
    }

    @Override // X.AbstractC1852350yC6
    public void LJJLIIIJJIZ() {
        this.LJIIJJI = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.m_b_res_0x7f0a58e7);
        if (ABIMSkyLightBirthdayModifyShow.LIZ() && Intrinsics.areEqual(LJL(), "birthday")) {
            RemoteImageView remoteImageView = this.LJIIJJI;
            if (remoteImageView != null) {
                remoteImageView.setPadding(0, 0, 0, 0);
            }
        } else {
            RemoteImageView remoteImageView2 = this.LJIIJJI;
            if (remoteImageView2 != null) {
                remoteImageView2.setBackgroundResource(R.drawable.im_bg_session_list_user_avatar_icon);
            }
        }
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(this.LJIIJJI);
        C1720520ulT.LJ(4.0f, this.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    public final void LJJZZI(int i) {
        if (i == 2) {
            IMExtKt.LJIIL(UnitUtils.dp2px(14.5d), this.LJIIJJI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent, X.AbstractC1852350yC6
    public void LJJLIIIJILLIZJL(UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJLIIIJILLIZJL(from);
        RemoteImageView remoteImageView = this.LJIIJJI;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1851850yBI
    public final Pair<Boolean, String> LJJIJLIJ(RecommendFriendsInfo info) {
        long jLongValue;
        boolean online;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.LJIJJLI()) {
            UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
            info.LJJIIJZLJL(UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SESSION_HEARTBEAT, info.LJII()));
            GroupActiveInfo groupActiveInfoLJIIIZ = info.LJIIIZ();
            if (groupActiveInfoLJIIIZ != null) {
                online = groupActiveInfoLJIIIZ.getOnline();
            } else {
                online = false;
            }
            return new Pair<>(Boolean.valueOf(online), null);
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        String strLJIIL = info.LJIIL();
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        Long lLJIIJ = UserActiveStatusManager.LJIIJ(strLJIIL);
        if (lLJIIJ != null) {
            jLongValue = lLJIIJ.longValue();
        } else {
            jLongValue = 0;
        }
        if (!C195900iQ.LIZ) {
            info.LJJII(jLongValue);
        }
        return UserActiveStatusManager.LJJII(jLongValue);
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJLI, reason: merged with bridge method [inline-methods] */
    public void LJJZZIII(C1851950yBS state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        RemoteImageView remoteImageView = this.LJIIJJI;
        if (remoteImageView != null) {
            remoteImageView.setImageResource(R.drawable.im_ic_user_active_dark);
        }
        LJLIIL(state.LIZ, 0);
    }

    public void LJLIIL(RecommendFriendsInfo recommendFriendsInfo, Integer num) {
        Map<String, DotInfo> mapLJJLIIJ;
        DotInfo dotInfo;
        String strLJ;
        String strLIZJ;
        RemoteImageView remoteImageView;
        if (LJL() == null) {
            return;
        }
        TopOnlineLogic.Companion.getClass();
        RecommendUserResponse recommendUserResponse = TopOnlineLogic.recommendUserResponse;
        if (recommendUserResponse != null && (mapLJJLIIJ = recommendUserResponse.LJJLIIJ()) != null && (dotInfo = mapLJJLIIJ.get(LJL())) != null) {
            int iLIZLLL = dotInfo.LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL == 1 && (remoteImageView = this.LJIIJJI) != null) {
                    remoteImageView.setVisibility(8);
                    return;
                }
                return;
            }
            if (dotInfo.LIZJ() != null) {
                if (C1865790yXm.LJIILJJIL() && dotInfo.LIZ() != null) {
                    strLIZJ = dotInfo.LIZ();
                } else {
                    strLIZJ = dotInfo.LIZJ();
                }
                RemoteImageView remoteImageView2 = this.LJIIJJI;
                if (remoteImageView2 != null) {
                    remoteImageView2.setBackground(ContextCompat.getDrawable(LJJLIIIIJ().getContext(), R.drawable.im_bg_session_list_user_avatar_icon));
                }
                RemoteImageView remoteImageView3 = this.LJIIJJI;
                if (remoteImageView3 != null) {
                    Context context = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int iLJ = ZoomUtils.LJ(context, 4.0d);
                    Context context2 = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    int iLJ2 = ZoomUtils.LJ(context2, 4.0d);
                    Context context3 = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    int iLJ3 = ZoomUtils.LJ(context3, 4.0d);
                    Context context4 = LJJLIIIIJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    remoteImageView3.setPadding(iLJ, iLJ2, iLJ3, ZoomUtils.LJ(context4, 4.0d));
                }
                RemoteImageView remoteImageView4 = this.LJIIJJI;
                if (remoteImageView4 != null) {
                    Intrinsics.checkNotNullExpressionValue(LJJLIIIIJ().getContext(), "getContext(...)");
                    remoteImageView4.setImageDrawable(new C879350YUw(ZoomUtils.LJ(r2, 10.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ)));
                }
            } else if (dotInfo.LJ() != null) {
                if (C1865790yXm.LJIILJJIL() && dotInfo.LIZIZ() != null) {
                    strLJ = dotInfo.LIZIZ();
                } else {
                    strLJ = dotInfo.LJ();
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.LJIIJJI);
                frescoLoadParams.LIZLLL = strLJ;
                frescoLoadParams.setCallerId("interactive_vh");
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FIT_XY;
                ImFrescoHelper.loadFresco(frescoLoadParams);
            } else {
                LJLIIIL(recommendFriendsInfo, num);
                return;
            }
            RemoteImageView remoteImageView5 = this.LJIIJJI;
            if (remoteImageView5 == null) {
                return;
            }
            remoteImageView5.setVisibility(0);
            return;
        }
        LJLIIIL(recommendFriendsInfo, num);
    }
}
