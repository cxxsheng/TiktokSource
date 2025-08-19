package com.bytedance.android.live.core.widget.layer;

import X.InterfaceC1572905z2;
import android.content.Context;
import com.bytedance.android.live.core.tetris.componentx.ability.AbilityCenter;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.GlobalElementType;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class MiddlewareBaseLayerContext extends LayerContext {
    public final DataCenter LIZLLL;
    public final InterfaceC1572905z2 LJ;
    public boolean LJFF;
    public MiddlewareRoomContext LJI;
    public final MiddlewareElements LJII;
    public IRoomContextService LJIIIIZZ;

    public static final class MiddlewareElements {
        public static final MiddlewareElements LIZ = new MiddlewareElements();
        public static final ElementType LIZIZ;
        public static final ElementType LIZJ;
        public static final ElementType LIZLLL;
        public static final ElementType LJ;
        public static final ElementType LJFF;
        public static final ElementType LJI;
        public static final ElementType LJII;
        public static final ElementType LJIIIIZZ;
        public static final ElementType LJIIIZ;
        public static final ElementType LJIIJ;
        public static final ElementType LJIIJJI;
        public static final ElementType LJIIL;
        public static final ElementType LJIILIIL;
        public static final ElementType LJIILJJIL;
        public static final ElementType LJIILL;
        public static final ElementType LJIILLIIL;
        public static final ElementType LJIIZILJ;
        public static final ElementType LJIJ;
        public static final ElementType LJIJI;
        public static final ElementType LJIJJ;
        public static final ElementType LJIJJLI;
        public static final ElementType LJIL;
        public static final ElementType LJJ;
        public static final ElementType LJJI;
        public static final ElementType LJJIFFI;
        public static final ElementType LJJII;
        public static final ElementType LJJIII;
        public static final ElementType LJJIIJ;
        public static final ElementType LJJIIJZLJL;
        public static final ElementType LJJIIZ;
        public static final ElementType LJJIIZI;
        public static final ElementType LJJIJ;
        public static final ElementType LJJIJIIJI;
        public static final ElementType LJJIJIIJIL;
        public static final ElementType LJJIJIL;
        public static final ElementType LJJIJL;
        public static final ElementType LJJIJLIJ;
        public static final ElementType LJJIL;
        public static final ElementType LJJIZ;
        public static final ElementType LJJJ;
        public static final ElementType LJJJI;
        public static final ElementType LJJJIL;
        public static final ElementType LJJJJ;
        public static final ElementType LJJJJI;
        public static final ElementType LJJJJIZL;
        public static final ElementType LJJJJJ;
        public static final ElementType LJJJJJL;
        public static final ElementType LJJJJL;
        public static final ElementType LJJJJLI;
        public static final ElementType LJJJJLL;
        public static final ElementType LJJJJZ;
        public static final ElementType LJJJJZI;
        public static final ElementType LJJJLIIL;
        public static final ElementType LJJJLL;
        public static final ElementType LJJJLZIJ;
        public static final ElementType LJJJZ;
        public static final ElementType LJJL;
        public static final ElementType LJJLI;
        public static final ElementType LJJLIIIIJ;
        public static final ElementType LJJLIIIJ;
        public static final ElementType LJJLIIIJILLIZJL;
        public static final ElementType LJJLIIIJJI;
        public static final ElementType LJJLIIIJJIZ;
        public static final ElementType LJJLIIIJL;
        public static final ElementType LJJLIIIJLJLI;
        public static final ElementType LJJLIIIJLLLLLLLZ;
        public static final ElementType LJJLIIJ;
        public static final ElementType LJJLIL;
        public static final ElementType LJJLJ;
        public static final ElementType LJJLJLI;
        public static final ElementType LJJLL;
        public static final ElementType LJJZ;
        public static final ElementType LJJZZI;
        public static final ElementType LJJZZIII;
        public static final ElementType LJL;
        public static final ElementType LJLI;
        public static final ElementType LJLIIIL;
        public static final ElementType LJLIIL;
        public static final ElementType LJLIL;
        public static final ElementType LJLILLLLZI;
        public static final ElementType LJLJI;
        public static final ElementType LJLJJI;
        public static final ElementType LJLJJL;
        public static final ElementType LJLJJLL;
        public static final ElementType LJLJL;
        public static final ElementType LJLJLJ;
        public static final ElementType LJLJLLL;
        public static final ElementType LJLL;
        public static final ElementType LJLLI;
        public static final ElementType LJLLILLLL;
        public static final ElementType LJLLJ;
        public static final ElementType LJLLL;
        public static final ElementType LJLLLL;
        public static final ElementType LJLLLLLL;
        public static final ElementType LJLZ;
        public static final ElementType LJZ;
        public static final ElementType LJZI;
        public static final ElementType LJZL;
        public static final ElementType LL;
        public static final ElementType LLD;
        public static final ElementType LLF;
        public static final ElementType LLFF;
        public static final ElementType LLFFF;
        public static final ElementType LLFII;
        public static final ElementType LLFZ;
        public static final ElementType LLI;
        public static final ElementType LLIFFJFJJ;
        public static final ElementType LLII;
        public static final ElementType LLIIII;
        public static final GlobalElementType LLIIIILZ;
        public static final GlobalElementType LLIIIJ;
        public static final ElementType LLIIIL;
        public static final ElementType LLIIIZ;
        public static final ElementType LLIIJI;
        public static final ElementType LLIIJLIL;
        public static final ElementType LLIIL;
        public static final ElementType LLIILII;
        public static final ElementType LLIILZL;
        public static final ElementType LLIIZ;
        public static final ElementType LLIL;
        public static final ElementType LLILII;
        public static final ElementType LLILIL;
        public static final ElementType LLILL;
        public static final ElementType LLILLIZIL;
        public static final ElementType LLILLJJLI;
        public static final ElementType LLILLL;
        public static final ElementType LLILZ;
        public static final ElementType LLILZIL;
        public static final ElementType LLILZLL;
        public static final ElementType LLIZ;
        public static final ElementType LLIZLLLIL;
        public static final ElementType LLJ;
        public static final ElementType LLJI;
        public static final ElementType LLJIJIL;
        public static final ElementType LLJILJIL;
        public static final ElementType LLJILJILJ;
        public static final ElementType LLJILLL;
        public static final ElementType LLJJ;
        public static final ElementType LLJJI;
        public static final ElementType LLJJIII;
        public static final ElementType LLJJIJI;
        public static final ElementType LLJJIJIIJIL;
        public static final ElementType LLJJIJIL;
        public static final ElementType LLJJJ;
        public static final ElementType LLJJJIL;
        public static final ElementType LLJJJJ;
        public static final ElementType LLJJJJJIL;
        public static final ElementType LLJJJJLIIL;
        public static final ElementType LLJJL;
        public static final ElementType LLJJLIIIJLLLLLLLZ;
        public static final ElementType LLJL;
        public static final ElementType LLJLIL;
        public static final ElementType LLJLILLLLZIIL;
        public static final ElementType LLJLL;
        public static final ElementType LLJLLIL;
        public static final ElementType LLJLLL;
        public static final ElementType LLJZ;
        public static final ElementType LLJZIJLIL;
        public static final ElementType LLL;
        public static final ElementType LLLF;
        public static final ElementType LLLFF;
        public static final ElementType LLLFFI;
        public static final ElementType LLLFZ;
        public static final ElementType LLLI;
        public static final ElementType LLLII;
        public static final ElementType LLLIIII;
        public static final ElementType LLLIIIIL;
        public static final ElementType LLLIIIL;
        public static final ElementType LLLIIL;
        public static final ElementType LLLIILIL;
        public static final ElementType LLLIL;
        public static final ElementType LLLILZ;
        public static final ElementType LLLILZJ;
        public static final ElementType LLLILZLLLI;
        public static final ElementType LLLIZZ;
        public static final ElementType LLLJ;
        public static final ElementType LLLJIL;
        public static final ElementType LLLJL;
        public static final ElementType LLLL;
        public static final ElementType LLLLII;
        public static final ElementType LLLLIIIILLL;
        public static final ElementType LLLLIIL;
        public static final ElementType LLLLIILL;
        public static final ElementType LLLLIILLL;
        public static final ElementType LLLLIL;
        public static final ElementType LLLLILI;
        public static final ElementType LLLLJ;
        public static final ElementType LLLLJI;
        public static final ElementType LLLLL;
        public static final ElementType LLLLLIL;
        public static final ElementType LLLLLILLIL;
        public static final ElementType LLLLLJIL;
        public static final ElementType LLLLLJLJLL;
        public static final ElementType LLLLLL;
        public static final ElementType LLLLLLIL;
        public static final ElementType LLLLLLJ;
        public static final ElementType LLLLLLL;
        public static final ElementType LLLLLLLLL;
        public static final ElementType LLLLLLLLLL;
        public static final ElementType LLLLLLLZIL;
        public static final ElementType LLLLLLZ;
        public static final ElementType LLLLLLZZ;
        public static final ElementType LLLLLZ;
        public static final ElementType LLLLLZIL;
        public static final ElementType LLLLLZL;
        public static final ElementType LLLLZ;
        public static final ElementType LLLLZI;
        public static final ElementType LLLLZIL;
        public static final ElementType LLLLZLL;
        public static final ElementType LLLLZLLIL;
        public static final ElementType LLLLZLLLI;
        public static final ElementType LLLZ;
        public static final ElementType LLLZI;
        public static final ElementType LLLZIIL;
        public static final ElementType LLLZIL;
        public static final ElementType LLLZL;
        public static final ElementType LLLZLL;
        public static final ElementType LLLZLZ;
        public static final ElementType LLLZZ;
        public static final ElementType LLLZZIL;
        public static final ElementType LLZ;
        public static final ElementType LLZIL;
        public static final ElementType LLZILL;
        public static final ElementType LLZL;
        public static final ElementType LLZLI;
        public static final ElementType LLZLL;
        public static final ElementType LLZLLIL;
        public static final ElementType LLZLLLL;
        public static final ElementType LLZZ;
        public static final ElementType LLZZJLIL;
        public static final ElementType LLZZLLIL;
        public static final ElementType LLZZZIL;
        public static final ElementType LLZZZZ;
        public static final ElementType a;
        public static final ElementType b;
        public static final ElementType c;
        public static final ElementType d;
        public static final ElementType e;
        public static final ElementType f;
        public static final ElementType g;
        public static final ElementType h;
        public static final ElementType i;
        public static final ElementType j;
        public static final ElementType k;
        public static final ElementType l;

        /* renamed from: m, reason: collision with root package name */
        public static final ElementType f5753m;
        public static final ElementType n;

        public final ElementType getAnchorAnnouncementHighlight() {
            return LJLLILLLL;
        }

        public final ElementType getAnchorAnnouncementHighlightService() {
            return LJLLI;
        }

        public final ElementType getAnchorAsr() {
            return LJIIZILJ;
        }

        public final ElementType getAnchorAvatar() {
            return LLLLZ;
        }

        public final ElementType getAnchorBizPanel() {
            return LLJLLIL;
        }

        public final ElementType getAnchorEffectStatus() {
            return LLLIIIL;
        }

        public final ElementType getAnchorFocusWidget() {
            return LJLLJ;
        }

        public final ElementType getAnchorInfoTetris() {
            return LLLLLLZ;
        }

        public final ElementType getAnchorPortraitRow2nd() {
            return LJJJJLL;
        }

        public final ElementType getAnchorSilenceStatus() {
            return LJJJJLI;
        }

        public final ElementType getAnchorStatusPanel() {
            return LLJLLL;
        }

        public final ElementType getAnchorStatusPanelEntrance() {
            return LJJJJJ;
        }

        public final ElementType getAnchorStickerContainer() {
            return LJLJJLL;
        }

        public final ElementType getAnimationLayerWidget() {
            return LJLJI;
        }

        public final ElementType getAudienceGameWidget() {
            return LJLJJL;
        }

        public final ElementType getAudienceMiniApp() {
            return g;
        }

        public final ElementType getAudienceMiniGame() {
            return i;
        }

        public final ElementType getAudienceSticker() {
            return LLLIZZ;
        }

        public final ElementType getAutoCar() {
            return LJLIL;
        }

        public final ElementType getBackToPreRoom() {
            return LLFZ;
        }

        public final ElementType getBanner() {
            return LLLZIIL;
        }

        public final ElementType getBottomPanelService() {
            return LLJIJIL;
        }

        public final ElementType getBrightnessVolume() {
            return LJLLLL;
        }

        public final ElementType getBroadcastGameWidget() {
            return LJLJJI;
        }

        public final ElementType getBroadcastToolbar() {
            return LJJIII;
        }

        public final ElementType getBusinessScreenBar() {
            return LLFFF;
        }

        public final ElementType getCarnivalManagerServiceWidget() {
            return LLZZJLIL;
        }

        public final ElementType getCastScreen() {
            return LLIIJLIL;
        }

        public final ElementType getCastScreenEntry() {
            return LLIL;
        }

        public final ElementType getCastScreenPortraitStreamMask() {
            return LLIIZ;
        }

        public final ElementType getCeremonyPrizeNoticeWidget() {
            return LJLJLLL;
        }

        public final ElementType getChannelComment() {
            return c;
        }

        public final ElementType getChannelEmptyContainer() {
            return e;
        }

        public final ElementType getChannelIMEmojiAnimPlayer() {
            return LJJL;
        }

        public final ElementType getChannelInvite() {
            return b;
        }

        public final ElementType getChannelLink() {
            return LLZZZZ;
        }

        public final ElementType getChannelLinkFloatWindow() {
            return LLZZZIL;
        }

        public final ElementType getChannelLinkSingleTab() {
            return a;
        }

        public final ElementType getChannelPageContainer() {
            return d;
        }

        public final ElementType getChatChannelAtmosphere() {
            return LJIILLIIL;
        }

        public final ElementType getClearMonitorServiceWidget() {
            return LLJJIJIIJIL;
        }

        public final ElementType getClearScreenWater() {
            return LJLJL;
        }

        public final ElementType getCloseRoom() {
            return LLLLIIL;
        }

        public final ElementType getComment() {
            return LJJIIJ;
        }

        public final ElementType getCommerceAnchorService() {
            return LJIIJ;
        }

        public final ElementType getCommonLottie() {
            return LJIL;
        }

        public final ElementType getCommonPopup() {
            return LJJIJL;
        }

        public final ElementType getCountdownTaskWidget() {
            return LLJJIJIL;
        }

        public final ElementType getDebugSocketCommunicationSw() {
            return LJJIZ;
        }

        public final ElementType getDebugTestInfo() {
            return LJJIL;
        }

        public final ElementType getDigAccessibility() {
            return LLLLZI;
        }

        public final ElementType getDigg() {
            return LLD;
        }

        public final ElementType getDiscovery() {
            return LLLLZLLIL;
        }

        public final ElementType getDragPlayerWidget() {
            return LJLIIIL;
        }

        public final ElementType getDraggableComponent() {
            return LLJLIL;
        }

        public final ElementType getDraggableServiceWidget() {
            return LLJLILLLLZIIL;
        }

        public final ElementType getDrawerEntrance() {
            return LJJJJIZL;
        }

        public final ElementType getDynamicDSLContainer() {
            return LLLLLZIL;
        }

        public final ElementType getEnterAnim() {
            return LLII;
        }

        public final ElementType getEpisodeInteractive() {
            return LLLLLZ;
        }

        public final ElementType getEpisodePlayEventNotify() {
            return LIZIZ;
        }

        public final ElementType getEpisodeSeekMessageService() {
            return LIZJ;
        }

        public final ElementType getExpPushServiceWidget() {
            return LLJLL;
        }

        public final ElementType getFansRankListAnimation() {
            return LLI;
        }

        public final ElementType getFirstShowPop() {
            return LLLL;
        }

        public final ElementType getFollowStatusService() {
            return LLIIJI;
        }

        public final ElementType getFullInterceptTouch() {
            return LLFII;
        }

        public final ElementType getFullScreen() {
            return LLLZIL;
        }

        public final ElementType getFullVideoButton() {
            return LLIIIZ;
        }

        public final ElementType getGestureGiftGuide() {
            return LJIJI;
        }

        public final ElementType getGift() {
            return LJIIL;
        }

        public final ElementType getGiftPreviewDebug() {
            return LJJJ;
        }

        public final ElementType getGuidePage() {
            return LJLJLJ;
        }

        public final ElementType getHighlight() {
            return LJ;
        }

        public final ElementType getIllegalLoading() {
            return LJLILLLLZI;
        }

        public final ElementType getImageRecognition() {
            return LJIJ;
        }

        public final ElementType getInLive() {
            return LLLLIIIILLL;
        }

        public final ElementType getIndustryIMServiceWidget() {
            return LJJLIIIJILLIZJL;
        }

        public final ElementType getInteractivityResource() {
            return LJJLI;
        }

        public final ElementType getKtvRoomAccess() {
            return LLILIL;
        }

        public final ElementType getLandscapeActivityInteraction() {
            return LIZLLL;
        }

        public final ElementType getLandscapeBlockComment() {
            return LLLLILI;
        }

        public final ElementType getLandscapeBottomBanner() {
            return LJLLLLLL;
        }

        public final ElementType getLandscapeBottomLeftContainer() {
            return LLJI;
        }

        public final ElementType getLandscapeCarnivalDanmaku() {
            return LLZZLLIL;
        }

        public final ElementType getLandscapeDiscovery() {
            return LLLLLLIL;
        }

        public final ElementType getLandscapeEpisodeInteractive() {
            return LLLLL;
        }

        public final ElementType getLandscapeLock() {
            return LJZ;
        }

        public final ElementType getLandscapeMask() {
            return LJJLIIIJJIZ;
        }

        public final ElementType getLandscapeMediaView() {
            return LLLLIL;
        }

        public final ElementType getLandscapeMoreLive() {
            return LLLLLL;
        }

        public final ElementType getLandscapeNavigator() {
            return LJJLIIIJJI;
        }

        public final ElementType getLandscapePublicScreenService() {
            return LJJLIIIJ;
        }

        public final ElementType getLandscapeQuickShotServiceWidget() {
            return LLLIIII;
        }

        public final ElementType getLandscapeRecordAndShot() {
            return LL;
        }

        public final ElementType getLandscapeRefreshView() {
            return LLLFF;
        }

        public final ElementType getLandscapeRoomTopNavigator() {
            return LLLLLIL;
        }

        public final ElementType getLandscapeTopRightBanner() {
            return LJJZ;
        }

        public final ElementType getLandscapeTopToolbar() {
            return LJLZ;
        }

        public final ElementType getLandscapeUserRank() {
            return LLLLLJLJLL;
        }

        public final ElementType getLinkmicSubtitle() {
            return LJFF;
        }

        public final ElementType getLiveBacktrack() {
            return LJI;
        }

        public final ElementType getLiveDetail() {
            return LLLI;
        }

        public final ElementType getLivePlayerControl() {
            return LLIZLLLIL;
        }

        public final ElementType getLiveProgressBar() {
            return LLIZ;
        }

        public final ElementType getLiveRecord() {
            return LJII;
        }

        public final ElementType getLiveThumb() {
            return LJIIIIZZ;
        }

        public final ElementType getLiveVisibilityControl() {
            return LJJJJI;
        }

        public final ElementType getLongPressPanelService() {
            return LLJJIJI;
        }

        public final ElementType getLongTouch() {
            return LLLZI;
        }

        public final ElementType getLynxAlphaPlayer() {
            return j;
        }

        public final ElementType getLynxTestWidget() {
            return LJLIIL;
        }

        public final ElementType getMatchHighLight() {
            return LLZLLIL;
        }

        public final ElementType getMatchLandGesture() {
            return LLZLI;
        }

        public final ElementType getMatchLandPlayControl() {
            return LLZLL;
        }

        public final ElementType getMatchLandVisibilityController() {
            return LLZL;
        }

        public final ElementType getMatchLandscapeCount() {
            return LLLLLILLIL;
        }

        public final ElementType getMatchLandscapeTabsServiceWidget() {
            return LLZZ;
        }

        public final ElementType getMediaToolbar() {
            return LJJII;
        }

        public final ElementType getMonkeyGame() {
            return LJIIJJI;
        }

        public final ElementType getMoreLive() {
            return LLLLZLLLI;
        }

        public final ElementType getMsgWindowCard() {
            return LLJJL;
        }

        public final ElementType getMultiCamera() {
            return LLLLLLZZ;
        }

        public final ElementType getMultiCameraLinkedRoomEntrance() {
            return LLLLJ;
        }

        public final ElementType getMultiCameraLinkedRoomPanel() {
            return LLZILL;
        }

        public final ElementType getMultiEffectWidget() {
            return LJL;
        }

        public final ElementType getNetSpeedMonitor() {
            return LJJJJL;
        }

        public final ElementType getNewGoldTaskEntrance() {
            return LLLFFI;
        }

        public final ElementType getOfficialInspectorWidget() {
            return LLJJ;
        }

        public final ElementType getOldBanner() {
            return LLLLLLLLL;
        }

        public final ElementType getOldLongTouch() {
            return LLLLLLL;
        }

        public final ElementType getOldShortTouch() {
            return LLLLLLJ;
        }

        public final ElementType getPaidLiveConversionContainer() {
            return LLILLJJLI;
        }

        public final ElementType getPaidLiveGesture() {
            return LLILLL;
        }

        public final ElementType getPaidLiveShareTicket() {
            return LLILZ;
        }

        public final ElementType getPaidLiveTicketCardPlaceHolder() {
            return LJJIIZ;
        }

        public final ElementType getPaidLiveTicketForTempWatch() {
            return LLILLIZIL;
        }

        public final ElementType getPaidPlayerTipServices() {
            return LJJIIZI;
        }

        public final ElementType getPaidScopeCheckServices() {
            return LJJIJ;
        }

        public final ElementType getPkBattlePropEffect() {
            return LJIJJLI;
        }

        public final ElementType getPkTray() {
            return LJIJJ;
        }

        public final ElementType getPlayerBottomLeftContainer() {
            return LLJ;
        }

        public final ElementType getPlayerExtraRender() {
            return LLILZIL;
        }

        public final ElementType getPlayerProgressBarTetris() {
            return LLILZLL;
        }

        public final GlobalElementType getPlayerShadow() {
            return LLIIIJ;
        }

        public final ElementType getPlayerTipsTetris() {
            return LLLIIIIL;
        }

        public final ElementType getPortraitBarrage() {
            return LLF;
        }

        public final ElementType getPortraitCarnivalBarrage() {
            return LLFF;
        }

        public final ElementType getPortraitCastScreenConnect() {
            return LLIIL;
        }

        public final ElementType getPortraitChatChannelService() {
            return LJJJLZIJ;
        }

        public final ElementType getPortraitCommonCardArea() {
            return LJJLIIJ;
        }

        public final ElementType getPortraitEpisodeInteractive() {
            return LLLLJI;
        }

        public final ElementType getPortraitMediaView() {
            return LLLLIILLL;
        }

        public final ElementType getPortraitPlayerGesture() {
            return LLIILZL;
        }

        public final ElementType getPortraitPublicScreen() {
            return LJJJJZ;
        }

        public final ElementType getPortraitRightBottomBanner() {
            return LJJLIIIJLLLLLLLZ;
        }

        public final ElementType getPortraitRoomTopNavigator() {
            return LLLLIILL;
        }

        public final ElementType getPortraitRow2ndDiscovery() {
            return LJJJJ;
        }

        public final ElementType getPortraitRow4th() {
            return LJJZZI;
        }

        public final ElementType getPortraitShortTermOperation() {
            return LJJLJLI;
        }

        public final ElementType getPortraitTopExtraOperation() {
            return LJJLL;
        }

        public final ElementType getPortraitVisibilityController() {
            return LLIILII;
        }

        public final ElementType getPosterShare() {
            return LLZLLLL;
        }

        public final ElementType getPrivateDebugInfoWidget() {
            return LJLI;
        }

        public final ElementType getProfileServiceWidget() {
            return LLJJJ;
        }

        public final ElementType getProfitInteractionDataWidget() {
            return LLJZ;
        }

        public final ElementType getProgressBar() {
            return LLIIIL;
        }

        public final ElementType getPromptDisplay() {
            return LJJLIIIJLJLI;
        }

        public final ElementType getPublicScreen() {
            return LLLLLZL;
        }

        public final ElementType getQuickShotAutoLayer() {
            return LJZL;
        }

        public final ElementType getQuickShotLayer() {
            return LJZI;
        }

        public final ElementType getRecordPublishProgress() {
            return LJJIJLIJ;
        }

        public final ElementType getRestoreView() {
            return LLLF;
        }

        public final ElementType getRightExternalCardPlaceHolder() {
            return LJJIIJZLJL;
        }

        public final ElementType getRightUserListTetris() {
            return LLLLLLLZIL;
        }

        public final ElementType getRoomEnterGuideAnim() {
            return LJJLJ;
        }

        public final ElementType getRoomNotify() {
            return LJLL;
        }

        public final ElementType getRoomPush() {
            return LLIFFJFJJ;
        }

        public final ElementType getRoomShadowPlayerBottom() {
            return LLJILJILJ;
        }

        public final ElementType getSandboxWaterMark() {
            return LJJJIL;
        }

        public final ElementType getScheduleClose() {
            return LLJJI;
        }

        public final ElementType getSeiMessage() {
            return LLIIII;
        }

        public final ElementType getShadowLivePlayerBottom() {
            return LLILL;
        }

        public final GlobalElementType getShadowPlayer() {
            return LLIIIILZ;
        }

        public final ElementType getShortTouch() {
            return LLLZ;
        }

        public final ElementType getStartLiveVisibilityTransform() {
            return LLJILLL;
        }

        public final ElementType getTaskFinishAnimation() {
            return LJJ;
        }

        public final ElementType getTempDraggableWindow() {
            return LLJJJJLIIL;
        }

        public final ElementType getTemplateEnterAnim() {
            return LLLZL;
        }

        public final ElementType getTitleTetris() {
            return LLLLLLLLLL;
        }

        public final ElementType getToolbar() {
            return LJJI;
        }

        public final ElementType getTopRightWindowCard() {
            return LLJL;
        }

        public final ElementType getTriangleService() {
            return LLJILJIL;
        }

        public final ElementType getUserCount() {
            return LLLLZLL;
        }

        public final ElementType getUserRank() {
            return LLLLZIL;
        }

        public final ElementType getVideoOrLinkCardShellService() {
            return LLJZIJLIL;
        }

        public final ElementType getVideoPlayControl() {
            return LJJIJIIJI;
        }

        public final ElementType getVrModeAudience() {
            return LLJJJJJIL;
        }

        public final ElementType getVsAnchorInfo() {
            return LLLLLJIL;
        }

        public final ElementType getVsLandscapeDrawerEntrance() {
            return LLLJ;
        }

        public final ElementType getVsLandscapeGestureGuide() {
            return LLLJL;
        }

        public final ElementType getVsLandscapeResetPlayerView() {
            return LLLJIL;
        }

        public final ElementType getVsLiveDetail() {
            return LLLFZ;
        }

        public final ElementType getVsMsgBoardService() {
            return LLLII;
        }

        public final ElementType getVsSelectEntry() {
            return LLJJIII;
        }

        public final ElementType getWelfareAnchorService() {
            return LJIIIZ;
        }

        public final ElementType getWishFinishGesture() {
            return LLJJJJ;
        }

        public final ElementType getXBridgeServiceWidget() {
            return LJJZZIII;
        }

        static {
            new ElementType("拍摄道具", "shootEffect");
            LIZIZ = new ElementType("节目首播播放事件提供", "episodePlayEventNotify");
            LIZJ = new ElementType("节目首播消息通道切换服务", "episodeSeekMessageService");
            LIZLLL = new ElementType("横屏互动组件", "landscapeActivityInteraction");
            LJ = new ElementType("高光容器（问答、评论上墙、预告）", "highlight");
            new ElementType("高光容器控制服务", "controlHighlightService");
            LJFF = new ElementType("观众连线实时字幕", "linkmicSubtitle");
            LJI = new ElementType("回溯录制", "liveBacktrack");
            LJII = new ElementType("录屏", "liveRecord");
            LJIIIIZZ = new ElementType("普通直播间拖动进度条提示信息", "liveThumb");
            LJIIIZ = new ElementType("主播公益服务", "welfareAnchorService");
            LJIIJ = new ElementType("主播电商服务", "commerceAnchorService");
            LJIIJJI = new ElementType("火山打猴子", "monkeyGame");
            LJIIL = new ElementType("礼物", "gift");
            LJIILIIL = new ElementType("礼物事件接收组件", "giftTouchReceive");
            LJIILJJIL = new ElementType("礼物特效信息展示组件", "giftEffectInfoLynx");
            LJIILL = new ElementType("礼物Lynx特效", "giftFrontSeatLayerEffect");
            LJIILLIIL = new ElementType("赛事直播间边看边聊氛围", "chatChannelAtmosphere");
            LJIIZILJ = new ElementType("主播口播转评论", "anchorAsr");
            LJIJ = new ElementType("图像识别", "iamgeRecognition");
            LJIJI = new ElementType("手势礼物引导", "gestureGiftGuide");
            LJIJJ = new ElementType("PK礼物微托盘", "pkTray");
            LJIJJLI = new ElementType("PK道具卡抽卡特效", "pkBattlePropEffect");
            LJIL = new ElementType("通用的 lottie 动画", "commonLottie");
            LJJ = new ElementType("主播任务完成动画", "taskFinishAnimation");
            LJJI = new ElementType("观众端Toolbar", "toolbar");
            LJJIFFI = new ElementType("无障碍唤起交互层按钮", "a11yInteractionCtl");
            LJJII = new ElementType("观众端媒体直播间Toolbar", "mediaToolbar");
            LJJIII = new ElementType("主播端 Toolbar", "broadcastToolbar");
            LJJIIJ = new ElementType("评论输入框", UGCMonitor.EVENT_COMMENT);
            new ElementType("语音评论响应点击事件外层容器", "commentTetris");
            LJJIIJZLJL = new ElementType("右侧外部卡片占位", "rightExternalCardPlaceHolder");
            new ElementType("竖屏第四行右侧容器占位", "topRightFourthRowPlaceHolder");
            LJJIIZ = new ElementType("售票讲解卡", "paidLiveTicketCardPlaceHolder");
            LJJIIZI = new ElementType("付费播放器提示条服务", "paidPlayerTipServices");
            LJJIJ = new ElementType("付费Scope检查服务", "paidScopeCheckServices");
            LJJIJIIJI = new ElementType("主播放映短视频", "videoPlayControl");
            LJJIJIIJIL = new ElementType("主播录屏监听", "screenRecordMonitor");
            LJJIJIL = new ElementType("主播互动特效音乐", "anchorKtvEffectMusic");
            LJJIJL = new ElementType("通用的5.5层容器", "commonPopup");
            new ElementType("小程序游戏控制器", "wminiGameControl");
            LJJIJLIJ = new ElementType("录屏发布进度", "recordPublishProgress");
            LJJIL = new ElementType("debug测试信息", "debugTestInfo");
            LJJIZ = new ElementType("triangle端通信服务", "debugSocketCommunicationSw");
            new ElementType("triangleDSL端预览服务", "debugDSLPreviewService");
            LJJJ = new ElementType("礼物特效预览", "giftPreviewDebug");
            new ElementType("Aio服务中枢对应widget", "aioDynamicCenterServiceDebug");
            LJJJI = new ElementType("营收生命周期获取widget, 无实际逻辑", "revenueLifecycleWidget");
            LJJJIL = new ElementType("水印", "sandboxWaterMark");
            LJJJJ = new ElementType("竖屏第二行左侧发现区", "portraitRow2ndDiscovery");
            LJJJJI = new ElementType("交互层元素显隐控制", "liveVisibilityControl");
            LJJJJIZL = new ElementType("观众端更多直播入口", "drawerEntrance");
            LJJJJJ = new ElementType("主播侧状态中心面板的入口", "anchorStatusPanelEntrance");
            LJJJJJL = new ElementType("主播侧状态中心面板的mock入口", "mockPanelEntrance");
            new ElementType("主播侧状态中心面板的入口数据的mock", "anchorStatusPanelEntranceMock");
            LJJJJL = new ElementType("主播端网络信号", "netSpeedMonitor");
            LJJJJLI = new ElementType("主播静音标识", "anchorSilenceStatus");
            LJJJJLL = new ElementType("主播端竖屏第二行", "anchorPortraitRow2nd");
            LJJJJZ = new ElementType("竖屏的公屏区", "portraitPublicScreen");
            LJJJJZI = new ElementType("直播间水印", "liveWaterMask");
            LJJJLIIL = new ElementType("主播异常检测", "anchorAnomalyDetection");
            LJJJLL = new ElementType("主播连屏音频异常评论检测", "anchorAudioAbnormalDetection");
            LJJJLZIJ = new ElementType("竖屏的频道服务", "portraitChatChannelService");
            LJJJZ = new ElementType("答题容器Widget", "answerQuestionService");
            LJJL = new ElementType("聊天频道IM互动表情动画播放器", "channelIMEmojiAnimPlayer");
            LJJLI = new ElementType("互动资源服务", "interactivityResource");
            LJJLIIIIJ = new ElementType("多机位服务", "interactivityMultiCamera");
            LJJLIIIJ = new ElementType("横屏的公屏服务组件", "landscapePublicScreenService");
            LJJLIIIJILLIZJL = new ElementType("IM服务", "industryIMServiceWidget");
            LJJLIIIJJI = new ElementType("横屏左上角返回", "landscapeNavigator");
            new ElementType("横屏第一行的直播标题", "live_title");
            new ElementType("竖屏第六行的直播标题", "live_title");
            LJJLIIIJJIZ = new ElementType("横屏下的头部和底部的背景遮罩", "landscapeMask");
            LJJLIIIJL = new ElementType("横屏顶部设备信息栏", "landscapeTopPhoneInfo");
            LJJLIIIJLJLI = new ElementType("提词器", "promptDisplay");
            LJJLIIIJLLLLLLLZ = new ElementType("竖屏右下banner", "portraitRightBottomBanner");
            new ElementType("横屏右下banner", "landscapeRightBottomBanner");
            LJJLIIJ = new ElementType("竖屏右下互动卡片容器", "portraitCommonCardArea");
            LJJLIL = new ElementType("可见性范围变更通知", "visibilityRangeChangeServiceWidget");
            new ElementType("桌面组件引导", "appWidgetGuide");
            LJJLJ = new ElementType("进房引导动画", "roomEnterGuideAnim");
            LJJLJLI = new ElementType("竖屏短触运营区", "portraitShortTermOperation");
            LJJLL = new ElementType("竖屏距离顶部布局的特殊控件", "portraitTopExtraOperation");
            LJJZ = new ElementType("横屏右上角活动Banner", "landscapeTopRightBanner");
            LJJZZI = new ElementType("竖屏第四行", "portraitRow4th");
            LJJZZIII = new ElementType("XBridgeEventCenter前端通信", "xBridgeServiceWidget");
            new ElementType("抖音极速版任务", "rapidTaskWidget");
            LJL = new ElementType("裸眼3D特效", "multiEffectWidget");
            new ElementType("火山TopRank", "topRankWidget");
            LJLI = new ElementType("观众端隐私信息", "privateDebugInfoWidget");
            LJLIIIL = new ElementType("你画我猜场景预览流小窗", "dragPlayerWidget");
            LJLIIL = new ElementType("lynx测试", "lynxTestWidget");
            LJLIL = new ElementType("懂车帝卡片相关", "autoCar");
            LJLILLLLZI = new ElementType("主播开播状态合规提醒", "illegalLoading");
            LJLJI = new ElementType("全屏动画的Widget", "animationLayerWidget");
            LJLJJI = new ElementType("主播游戏", "broadcastGameWidget");
            LJLJJL = new ElementType("观众端游戏", "audienceGameWidget");
            LJLJJLL = new ElementType("主播贴纸容器", "anchorStickerContainer");
            LJLJL = new ElementType("观众端清屏之后的水印", "clearScreenWater");
            LJLJLJ = new ElementType("看播侧引导页层", "guidePage");
            LJLJLLL = new ElementType("活动盛典通知", "ceremonyPrizeNoticeWidget");
            new ElementType("活动盛典通知", "ceremonyBorderWidget");
            LJLL = new ElementType("世界横幅通知", "roomNotify");
            new ElementType("主播评论ping", "anchorCommentPin");
            LJLLI = new ElementType("主播预告贴片服务", "anchorAnnouncementHighlightService");
            LJLLILLLL = new ElementType("主播预告贴片", "anchorAnnouncementHighlight");
            LJLLJ = new ElementType("主播调焦&曝光容器", "anchorFocusWidget");
            LJLLL = new ElementType("主播试播直播间服务", "anchorTrialWidget");
            LJLLLL = new ElementType("横屏亮度和音量", "brightnessVolume");
            LJLLLLLL = new ElementType("横屏小左下角的 banner", "landscapeBottomBanner");
            new ElementType("电商直播间横屏的小商品卡片", "landscapePromotionCard");
            LJLZ = new ElementType("横屏右上角 Toolbar", "landscapeTopToolbar");
            LJZ = new ElementType("横屏锁屏", "landscapeLock");
            LJZI = new ElementType("快拍截屏动画蒙层", "quickShotLayer");
            LJZL = new ElementType("快拍截屏自动监听动画蒙层", "quickShotAutoLayer");
            LL = new ElementType("快拍录屏和截屏", "landscapeRecordAndShot");
            LLD = new ElementType("点赞", "digg");
            LLF = new ElementType("竖屏弹幕", "portraitBarrage");
            LLFF = new ElementType("竖屏狂欢时刻弹幕", "portraitCarnivalBarrage");
            LLFFF = new ElementType("商业化压屏条", "businessScreenBar");
            LLFII = new ElementType("拦截触摸事件", "fullInterceptTouch");
            LLFZ = new ElementType("返回上一个直播间套娃", "backToPreRoom");
            LLI = new ElementType("粉丝团人气榜单：观众端飘心动画、人气王彩蛋动画", "fansRankListAnimation");
            LLIFFJFJJ = new ElementType("直播间吸底消息", "roomPush");
            LLII = new ElementType("入场动画", "enterAnim");
            LLIIII = new ElementType("小游戏直播间的 SEI 消息", "seiMessage");
            LLIIIILZ = new GlobalElementType("播放器的虚拟容器", "shadowPlayer");
            LLIIIJ = new GlobalElementType("播放器区域上下的阴影", "playerShadow");
            new ElementType("播放器水印", "watermark");
            LLIIIL = new ElementType("进度条区域", "progressBar");
            LLIIIZ = new ElementType("全屏按钮", "fullVideoButton");
            LLIIJI = new ElementType("关注服务", "followStatusService");
            new ElementType("付费会员消息服务", "paidLiveInfoService");
            LLIIJLIL = new ElementType("投屏", "castScreen");
            LLIIL = new ElementType("竖屏流投屏", "portraitCastScreenConnect");
            LLIILII = new ElementType("竖屏播控层显影控制", "portraitVisibilityController");
            LLIILZL = new ElementType("竖屏播放器区域点击事件", "portraitPlayerGesture");
            LLIIZ = new ElementType("竖屏流投屏流蒙层", "castScreenPortraitStreamMask");
            new ElementType("投屏loading", "castScreenLoading");
            LLIL = new ElementType("投屏入口", "castScreenEntry");
            LLILII = new ElementType("续播入口", "multiDeviceEntry");
            new ElementType("视频ktv进度条", "ktvChallengeProgressBar");
            LLILIL = new ElementType("歌房小卡片入口", "ktvRoomAccess");
            new ElementType("歌房推荐歌单卡片", "ktvPreviewSongsCard");
            LLILL = new ElementType("虚拟播放器下边缘到屏幕底部", "shadowLivePlayerBottom");
            LLILLIZIL = new ElementType("付费演出-试看门票", "paidLiveTicketForTempWatch");
            LLILLJJLI = new ElementType("付费试看转化组件通用", "paidLiveConversionContainer");
            LLILLL = new ElementType("付费试看手势处理", "paidLiveGesture");
            LLILZ = new ElementType("付费演出-金主助力票", "paidLiveShareTicket");
            new ElementType("付费播放tip服务", "paidPlayerTip");
            new ElementType("付费-试看组件容器", "paidConversionCard");
            LLILZIL = new ElementType("播放器副画面", "playerExtraRender");
            LLILZLL = new ElementType("播放器底部进度条区域", "playerProgressBarTetris");
            LLIZ = new ElementType("普通直播间进度条", "liveProgressBar");
            LLIZLLLIL = new ElementType("普通直播间播放暂停按钮", "livePlayerControl");
            LLJ = new ElementType("视屏流左下方电商容器", "playerBottomLeftContainer");
            LLJI = new ElementType("横屏左下角电商容器", "landscapeBottomLeftContainer");
            LLJIJIL = new ElementType("流底部面板打开服务", "bottomPanelService");
            LLJILJIL = new ElementType("TriangleDsl服务", "triangleService");
            LLJILJILJ = new ElementType("流高度获取组件", "roomShadowPlayerBottom");
            new ElementType("充值", "recharge");
            LLJILLL = new ElementType("直播间可见性范围历史拉取", "startLiveVisibilityTransform");
            LLJJ = new ElementType("官方巡查员主播侧右上角widget", "officialInspectorWidget");
            LLJJI = new ElementType("首播中的定时关闭widget", "scheduleClose");
            LLJJIII = new ElementType("VS选集入口", "vsSelectEntry");
            LLJJIJI = new ElementType("长按面板处理推荐直播间给粉丝", "longPressPanelService");
            LLJJIJIIJIL = new ElementType("清屏服务", "clearMonitorServiceWidget");
            LLJJIJIL = new ElementType("倒计时任务", "countdownTaskWidget");
            LLJJJ = new ElementType("个人资料卡服务", "profileServiceWidget");
            LLJJJIL = new ElementType("用户服务", "userServiceWidget");
            LLJJJJ = new ElementType("心愿单完成触发手势魔法", "wishFinishGesture");
            LLJJJJJIL = new ElementType("vr直播全景模式", "vrModeAudience");
            new ElementType("vr直播清屏模式下的手势操作", "vrClearGestureWidget");
            LLJJJJLIIL = new ElementType("可拖拽组件临时方案", "tempDraggableWindow");
            LLJJL = new ElementType("信息窗卡片区容器", "msgWindowCard");
            LLJJLIIIJLLLLLLLZ = new ElementType("左上角信息窗卡片区容器", "topLeftWindowCard");
            LLJL = new ElementType("右上角信息窗卡片区容器", "topRightWindowCard");
            LLJLIL = new ElementType("可拖拽组件", "draggableComponent");
            LLJLILLLLZIIL = new ElementType("可拖拽组件服务", "draggableServiceWidget");
            new ElementType("体验优化房间性能框架服务组件", "expRoomLauncherWidget");
            LLJLL = new ElementType("体验优化push服务组件", "expPushServiceWidget");
            LLJLLIL = new ElementType("主播经营面板", "anchorBizPanel");
            LLJLLL = new ElementType("主播状态中心面板", "anchorStatusPanel");
            LLJZ = new ElementType("主播连线扩展记值组件", "profitInteractionDataWidget");
            LLJZIJLIL = new ElementType("视频小窗、观众连线之类的能影响到右下角卡片展示的空壳儿卡片服务", "videoOrLinkCardShellService");
            LLL = new ElementType("提供前端获取话题埋点参数的服务", "liveTopicGetParamsMethodWidget");
            LLLF = new ElementType("放大画面场景下还原画面", "restoreView");
            LLLFF = new ElementType("横屏直播间刷新按钮", "refreshView");
            LLLFFI = new ElementType("抖音极速版宝箱新入口", "newGoldTaskEntrance");
            LLLFZ = new ElementType("节目直播介绍", "vsLiveDetail");
            LLLI = new ElementType("直播介绍", "liveDetail");
            new ElementType("预览流卡片展现条件监测服务", "previewCardConditionMonitor");
            LLLII = new ElementType("节目留言板服务", "vsMsgBoardService");
            LLLIIII = new ElementType("横屏截屏监测", "landscapeQuickShotServiceWidget");
            LLLIIIIL = new ElementType("播放器tips", "landscapePlayerTipsTetris");
            new ElementType("特权MP4播放器", "profitMp4Player");
            LLLIIIL = new ElementType("主播特效佩戴信息", "AnchorEffectStatusServiceWidget");
            LLLIIL = new ElementType("平台化黄点能力", "AnchorToolbarDotMessageWidget");
            LLLIILIL = new ElementType("主播互动工具信息上传", "InteractToolInfoUploadServiceWidget");
            LLLIL = new ElementType("主播互动工具性能调试组件", "InteractToolPerformanceWidget");
            LLLILZ = new ElementType("主播打开特效选择面板", "LiveStickerSelectServiceWidget");
            LLLILZJ = new ElementType("主播渲染礼物菜单特效", "LiveGiftMenuStickerServiceWidget");
            LLLILZLLLI = new ElementType("观众进房领取宠粉红包", "AudienceFansRedPacketWidget");
            LLLIZZ = new ElementType("嘉宾佩戴特效", "AudienceStickerServiceWidget");
            LLLJ = new ElementType("节目横屏更多节目/直播入口", "vsLandscapeDrawerEntrance");
            LLLJIL = new ElementType("节目横屏重置播放器画面", "vsLandscapeResetPlayerView");
            LLLJL = new ElementType("节目横屏手势引导", "");
            LLLL = new ElementType("首播pop", "firstShowPop");
            LLLLII = new ElementType("直播间宠物的容器", "live_pet_container");
            LLLLIIIILLL = new ElementType("直播中组件", "inLive");
            LLLLIIL = new ElementType("关闭直播间X号", "closeRoom");
            LLLLIILL = new ElementType("竖屏第一行", "portraitRoomTopNavigator");
            LLLLIILLL = new ElementType("旧的竖屏媒体头部组件", "portraitMediaView");
            LLLLIL = new ElementType("旧的横屏媒体头部组件", "landscapeMediaView");
            LLLLILI = new ElementType("横屏评论屏蔽", "landscapeBlockComment");
            LLLLJ = new ElementType("节目、赛事直播间多机位、锁链竖屏横流两种入口", "multiCameraLinkedRoomEntrance");
            LLLLJI = new ElementType("旧的竖屏节目互动组件", "portraitEpisodeInteractive");
            LLLLL = new ElementType("旧的横屏节目互动组件", "landscapeEpisodeInteractive");
            LLLLLIL = new ElementType("横屏导航栏", "landscapeRoomTopNavigator");
            LLLLLILLIL = new ElementType("旧的赛事/VS直播间第二行在线人数", "matchLandscapeCount");
            LLLLLJIL = new ElementType("VS主播信息", "vsAnchorInfo");
            LLLLLJLJLL = new ElementType("旧的横屏第二行在线人", "landscapeUserRank");
            LLLLLL = new ElementType("旧的横屏更多直播", "landscapeMoreLive");
            LLLLLLIL = new ElementType("旧的横屏发现区", "landscapeDiscovery");
            LLLLLLJ = new ElementType("旧的短触", "oldShortTouch");
            LLLLLLL = new ElementType("旧的长触", "oldLongTouch");
            LLLLLLLLL = new ElementType("旧的右上角banner", "oldBanner");
            LLLLLLLLLL = new ElementType("新组件市场标题栏", "media_title");
            LLLLLLLZIL = new ElementType("新组件市场在线人数", "media_count");
            LLLLLLZ = new ElementType("新组件市场主播信息区", "media_avator");
            LLLLLLZZ = new ElementType("节目、赛事直播间多机位、锁链竖屏横流两种入口", "multicam");
            LLLLLZ = new ElementType("融合互动组件", "interactive");
            LLLLLZIL = new ElementType("通用dsl加载容器", "dynamic_dsl");
            LLLLLZL = new ElementType("公屏", "public_screen");
            LLLLZ = new ElementType("主播头像", "anchor_avatar");
            LLLLZI = new ElementType("点赞无障碍", "dig_accessibility");
            LLLLZIL = new ElementType("麦序榜", "user_rank");
            LLLLZLL = new ElementType("普通直播间在线人数", "user_count");
            LLLLZLLIL = new ElementType("发现区", "discovery");
            LLLLZLLLI = new ElementType("更多直播", "more_live");
            LLLZ = new ElementType("短触", "short_touch");
            LLLZI = new ElementType("长触", "long_touch");
            LLLZIIL = new ElementType("banner", "banner");
            LLLZIL = new ElementType("全屏按钮", "full_screen");
            LLLZL = new ElementType("进场消息", "enter_anim");
            LLLZLL = new ElementType("互动插件可拖拽组件", "interact_draggable_component");
            LLLZLZ = new ElementType("互动工具服务组件", "interact_tools_service");
            LLLZZ = new ElementType("生活服务多机位服务", "liveMultiCameraService");
            LLLZZIL = new ElementType("生活服务多机位服务视角状态", "liveMultiCameraStatus");
            LLZ = new ElementType("伴侣抖音摄像头状态", "liveProDualDeviceStatus");
            LLZIL = new ElementType("外置相机开播组件", "liveExternalCamera");
            new ElementType("赛事直播间第一行", "portraitMatchRoomTopNavigator");
            new ElementType("赛事主播信息", "matchRoomAnchorInfo");
            LLZILL = new ElementType("节目、赛事直播间多机位、锁链竖屏面板", "multiCameraLinkedRoomPanel");
            new ElementType("赛事直播间聊天频道选择小窗的透明蒙层", "chatChannelPopupTopMask");
            LLZL = new ElementType("赛事直播横屏播控层显隐控制", "matchLandVisibilityController");
            LLZLI = new ElementType("赛事直播横屏手势", "matchLandGesture");
            LLZLL = new ElementType("赛事直播横屏播放", "matchLandPlayControl");
            new ElementType("横屏弹幕", "landscapeBarrage");
            LLZLLIL = new ElementType("高光时刻服务", "matchHighLight");
            LLZLLLL = new ElementType("海报分享", "posterShare");
            LLZZ = new ElementType("横屏多tab入口监测", "matchLandscapeTabsServiceWidget");
            LLZZJLIL = new ElementType("狂欢管理器", "carnivalManagerServiceWidget");
            LLZZLLIL = new ElementType("横屏弹幕狂欢", "landscapeCarnivalDanmaku");
            new ElementType("赛事无障碍点赞的入口", "matchDiggForA11y");
            LLZZZIL = new ElementType("边看边聊语音连线浮窗", "ChannelLinkFloatWindow");
            new ElementType("横屏边看边聊入口的GuideLine", "matchChatGuideLine");
            LLZZZZ = new ElementType("边看边聊麦克风状态", "channelLink");
            a = new ElementType("非多tab下的边看边聊麦克风状态", "channelLinkSingleTab");
            b = new ElementType("边看边聊邀请按钮", "channelInvite");
            c = new ElementType("边看边聊评论框", "channelComment");
            d = new ElementType("边看边聊频道展示区", "channelPageContainer");
            e = new ElementType("边看边聊引导页面", "channelEmptyContainer");
            f = new ElementType("主播端小程序", "anchorMiniApp");
            g = new ElementType("观众端小程序", "audienceMiniApp");
            h = new ElementType("主播端小游戏", "anchorMiniGame");
            i = new ElementType("观众端小游戏", "audienceMiniGame");
            j = new ElementType("特权特效播放使用的Lynx AlphaPlayer", "alphaPlayerLynx");
            new ElementType("赛事直播间横屏第一行标题", "matchLandscapeTitle");
            new ElementType("世界杯直播间礼物托盘", "giftTray");
            new ElementType("横屏弹幕狂欢服务", "landscapeCarnivalDanmakuService");
            new ElementType("赛事直播间多解说视角竖屏面板打开上方透明蒙层", "matchRoomCameraTopMask");
            new ElementType("赛事直播间多解说视角", "matchRoomMultiCamera");
            k = new ElementType("直播独立任务弹窗服务", "liveIndependentTask");
            new ElementType("红包容器", "liveRoomTopContainer");
            new ElementType("RapidLiveTaskWidget", "rapidLiveTask");
            new ElementType("懂车帝提供的留资入口", "bottomRightRetainConsult");
            l = new ElementType("外部注入返回", "external_left_back");
            f5753m = new ElementType("为注入组件提供uv信息的service", "injectUVServiceWidget");
            new ElementType("游戏直播贴纸组件", "gameSticker");
            n = new ElementType("新组件市场标题栏", "media_top_area");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.LayerContext
    public InterfaceC1572905z2 LIZ() {
        return this.LJ;
    }

    public final DataCenter getDataCenter() {
        return this.LIZLLL;
    }

    public final MiddlewareElements getElementList() {
        return this.LJII;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiddlewareBaseLayerContext(Context context, DataCenter dataCenter, AbilityCenter abilityCenter) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(abilityCenter, "abilityCenter");
        this.LIZLLL = dataCenter;
        this.LJ = abilityCenter;
        this.LJII = MiddlewareElements.LIZ;
    }
}
