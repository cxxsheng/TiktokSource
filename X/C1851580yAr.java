package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMFixFetchUserANRSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.BaseInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.IconInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.TopWindowType;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "后续重构实验开启无问题后下掉此处实现")
/* renamed from: X.0yAr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851580yAr {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(BaseInfo baseInfo) {
        boolean z = baseInfo instanceof IconInfo;
        if (z) {
            IconInfo iconInfo = (IconInfo) baseInfo;
            if (iconInfo.LJJI() == TopWindowType.TogetherWatchLive.getType()) {
                return iconInfo.LJJ();
            }
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getMoment().LJJLIIIJLLLLLLLZ(baseInfo)) {
            if ((z && ((IconInfo) baseInfo).LJJI() == TopWindowType.CloseFriend.getType()) || (baseInfo instanceof RecommendFriendsInfo)) {
                return platformAbility.getMoment().LJJLJLI(baseInfo);
            }
            return null;
        }
        return null;
    }

    public static void LIZIZ(BaseInfo baseInfo, String eventType, String circleType, String circleSource, String uid) {
        String curUserId;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(circleType, "circleType");
        Intrinsics.checkNotNullParameter(circleSource, "circleSource");
        Intrinsics.checkNotNullParameter(uid, "uid");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        boolean z = baseInfo instanceof RecommendFriendsInfo;
        Integer numValueOf = null;
        if (z) {
            curUserId = ((RecommendFriendsInfo) baseInfo).LJIILLIIL(false);
        } else if (baseInfo instanceof IconInfo) {
            curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        } else {
            curUserId = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", "message");
        c1849320y7D.LJJIFFI("to_user_id", curUserId);
        if (z) {
            if (IMFixFetchUserANRSetting.LIZ()) {
                IMUser iMUserLJIIJJI = ((RecommendFriendsInfo) baseInfo).LJIIJJI("SkylightCellMob-getRelationTag");
                if (iMUserLJIIJJI != null) {
                    numValueOf = Integer.valueOf(iMUserLJIIJJI.getFollowStatus());
                }
            } else {
                IMUser iMUserLJIIJ = ((RecommendFriendsInfo) baseInfo).LJIIJ("SkylightCellMob-getRelationTag");
                if (iMUserLJIIJ != null) {
                    numValueOf = Integer.valueOf(iMUserLJIIJ.getFollowStatus());
                }
            }
        } else if (baseInfo instanceof IconInfo) {
            numValueOf = 0;
        }
        c1849320y7D.LJI(numValueOf, "relation_tag");
        c1849320y7D.LJJIFFI("circle_type", circleType);
        c1849320y7D.LJJIFFI("circle_source", circleSource);
        c1849320y7D.LJJIFFI("type", "circle");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        c1849320y7D.LJIL(platformAbility.getMoment().LJI() ? 1 : 0, "update_notice");
        c1849320y7D.LJJIFFI("moment_type", platformAbility.getMoment().LJJLIIIIJ(uid));
        c1849320y7D.LJIIZILJ(platformAbility.getMoment().LJJJZ(uid));
        C1866710yZG.LJFF(eventType, c1849320y7D.builder());
    }
}
