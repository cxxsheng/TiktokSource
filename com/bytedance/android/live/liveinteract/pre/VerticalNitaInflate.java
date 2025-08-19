package com.bytedance.android.live.liveinteract.pre;

import X.C0C3V;
import X.C668270Q3a;
import X.InterfaceC277280An5;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* loaded from: classes52.dex */
public final class VerticalNitaInflate {
    public static final SparseArray<List<InterfaceC277280An5>> LIZ = new SparseArray<>();
    public static final SparseArray<List<InterfaceC277280An5>> LIZIZ = new SparseArray<>();

    /* loaded from: classes8.dex */
    public enum Tag {
        GuestBattleQuickInteractView,
        SeatAnimationView,
        VideoEqualEmptyMicSeatBasicLayer,
        VideoEqualGuestMicSeatBasicLayer,
        VideoMicSeatStatusLayer,
        BattleVideoGuestMicSeatLayer,
        BattleVideoEqualGuestMicSeatLayer,
        SelfDisciplineMicSeatLayer,
        CVideoEqualGuestMicSeatBasicLayer_large,
        CVideoEqualGuestMicSeatBasicLayer,
        VideoEmptyMicSeatBasicLayer,
        VideoGuestMicSeatBasicLayer,
        EqualTalkRoomFeedView_container,
        BaseEqualTalkRoomAdapter_holder_empty,
        BaseEqualTalkRoomAdapter_holder_guest,
        CEqualTalkRoomAdapter_holder_empty,
        CEqualTalkRoomAdapter_holder_guest,
        CEqualTalkRoomAdapter_holder_guest_large,
        CommonMultiLinkFeedView_container,
        CVideoTalkRoomFeedView_container,
        CameraTalkRoomNewFeedView_container,
        VideoDynamicTalkRoomFeedView_container,
        VideoCameraRoomWindowAdapterV2_holder_empty,
        VideoCameraRoomWindowAdapterV2_holder_guest,
        VideoTeamFightFeedView_container,
        VideoTeamFightAdapter_holder_anchor,
        VideoTeamFightAdapter_holder_guest,
        VideoTeamFightAdapter_holder_empty,
        LinkRoomFightFeedView_container,
        LinkRoomFightAdapter_holder_guest,
        LinkRoomFightAdapter_holder_empty,
        LinkRoomFightBasicLayer,
        LinkRoomFightBusinessLayer,
        LinkRoomFightEmptyLayer,
        AudioRoomFeedView_container,
        LinkInRoomAudioGuestAdapter_holder_empty_3x3,
        LinkInRoomAudioGuestAdapter_holder_empty_1v8,
        LinkInRoomAudioGuestAdapter_holder_guest_3x3,
        LinkInRoomAudioGuestAdapter_holder_guest_1v8,
        MultiLinkVideoCommonWindowView,
        MultiLinkVideoGuestWidgetViewV2,
        MultiLinkVoiceCommonWindowView,
        MultiLinkRadioWidgetView,
        MultiLinkVoiceGuestWidgetView,
        MultiLinkDynamicTeamFightView,
        MultiLinkCommonGuestMicSeatBasicLayer,
        MultiLinkCommonEmptyMicSeatBasicLayer,
        MultiLinkCommonSpecialMicSeatBasicLayer,
        MultiLinkCommonGuestStatusLayer,
        MultiLinkMicSelfDisciplineLayer,
        MultiLinkMicSeatAnimLayer,
        MultiLinkVideoCommonThemedCompetitionBusinessLayer,
        MultiLinkDummyLayer,
        MultiLinkFixedFloatWindowFirstUserBasicLayer,
        MultiLinkDynamicFloatWindowFirstUserBasicLayer,
        MultiLinkFloatWindow1v8SmallGuestBasicLayer,
        MultiLinkDynamicFloatWindowEmptyLayer,
        MultiLinkDynamicFloatWindowEmptyLayerOld,
        MultiLinkDynamicFloatWindowFirstUserStatusLayer,
        MultiLinkFixedFloatWindowFirstUserStatusLayer,
        MultiLinkFloatWindow1v8SmallGuestStatusLayer,
        MultiLinkGameFunctionLayer,
        MultiLinkPCLandscapeMicSeatBasicLayer,
        MultiLinkAudioCommonGuestMicSeatBasicLayer,
        MultiLinkAudioCommonLargeGuestMicSeatBasicLayer,
        MultiLinkAudioCommonCPositionGuestMicSeatBasicLayer,
        MultiLinkAudioCommonFirstUserGuestMicSeatBasicLayer,
        MultiLinkAudioCommonFirstUserV2GuestMicSeatBasicLayer,
        MultiLinkAudioFirstUserVirtualAvatarMicSeatBasicLayer,
        MultiLinkAudioCommonFirstUserEnlargeStageMicSeatBasicLayer,
        MultiLinkAudioCommonGuestStatusLayer,
        MultiLinkAudioCommonLargeGuestMicSeatStatusLayer,
        MultiLinkAudioCommonCPositionGuestMicSeatStatusLayer,
        MultiLinkAudioCommonThemedCompetitionBusinessLayer,
        MultiLinkAudioCommonGuestAnimLayer,
        MultiLinkAudioCommonCPositionAnimLayer,
        MultiLinkAudioCommonVirtualAvatarAnimLayer,
        MultiLinkAudioCommonEmptyBasicLayer,
        MultiLinkAudioCommonLargeEmptyBasicLayer,
        MultiLinkAudioCommonCPositionEmptyBasicLayer,
        MultiLinkAudioCommonPreOnlineLayer,
        MultiLinkAudioCommonLargePreOnlineLayer,
        MultiLinkRadioMainSeatLayer,
        MultiLinkAudioCommonEnlargeStageGuestMicSeatBasicLayer,
        MultiLinkAudioCommonEnlargeStageAnimLayer,
        MultiLinkAudioCommonHamletAvatarGuestMicSeatBasicLayer,
        MultiLinkAudioCommonHamletAnimLayer,
        MultiLinkAudioCommonHamletEmptyBasicLayer,
        MultiLinkAudioCommonEnlargeStageEmptyBasicLayer,
        MultiLinkAudioHamletEmptyLargeLayer,
        MultiLinkHamletAvatarRevealUserInfoLayer,
        MultiLinkHamletAvatarUserInfoLayer,
        MultiLinkAvatarTalkoverPlaceHolderLayer,
        MultiLinkRequestSongAvatarMicSeatLayer,
        MultiLinkHamletMainUserAnimLayer
    }

    public static View LIZ(int i, Context context, ViewGroup viewGroup, String str, boolean z) throws Throwable {
        boolean zHasCachedView;
        IMiddlewareHostBusiness iMiddlewareHostBusiness;
        IMiddlewareHostBusiness iMiddlewareHostBusiness2;
        IMiddlewareHostBusiness iMiddlewareHostBusiness3 = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
        System.nanoTime();
        boolean zHasCachedView2 = false;
        if (!str.isEmpty() && (iMiddlewareHostBusiness2 = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) != null) {
            zHasCachedView = iMiddlewareHostBusiness2.hasCachedView(str, i);
        } else {
            zHasCachedView = false;
        }
        if (zHasCachedView && (context instanceof Activity) && iMiddlewareHostBusiness3 != null && !TextUtils.isEmpty(str)) {
            View viewTryGetPreLoadLiveLayouts = iMiddlewareHostBusiness3.tryGetPreLoadLiveLayouts(i, str, (Activity) context, viewGroup, Boolean.valueOf(z), Boolean.FALSE, null);
            C0C3V.LIZ.LIZIZ(str, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[layoutLoad] load ");
            sb.append(str);
            sb.append(" by nita");
            ALogger.i("VerticalNitaInflate", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Nita][layoutLoad] load ");
            sb2.append(str);
            sb2.append(" by nita");
            C668270Q3a.LIZ("VerticalNitaInflate", StringBuilderCache.release(sb2));
            return viewTryGetPreLoadLiveLayouts;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
        C0C3V.LIZ.LIZIZ(str, false);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[layoutLoad] load ");
        sb3.append(str);
        sb3.append(" by inflater");
        ALogger.i("VerticalNitaInflate", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[Nita][layoutLoad] load ");
        sb4.append(str);
        sb4.append(" by inflater,extra: hasCachedView=");
        if (!str.isEmpty() && (iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) != null) {
            zHasCachedView2 = iMiddlewareHostBusiness.hasCachedView(str, i);
        }
        sb4.append(zHasCachedView2);
        sb4.append(", context=");
        sb4.append(context);
        sb4.append(", hostBusiness=");
        sb4.append(iMiddlewareHostBusiness3);
        sb4.append(", nitaTag=");
        sb4.append(str);
        C668270Q3a.LIZ("VerticalNitaInflate", StringBuilderCache.release(sb4));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
