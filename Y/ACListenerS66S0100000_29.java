package Y;

import X.AbstractC1363220lTB;
import X.AbstractC2194381Anh;
import X.C0LKR;
import X.C0SYF;
import X.C0X1W;
import X.C0XNL;
import X.C10XR;
import X.C1111104Gc;
import X.C11F6;
import X.C11F7;
import X.C1351240l9r;
import X.C1359570lNI;
import X.C1359590lNK;
import X.C1359650lNQ;
import X.C1361270lQ2;
import X.C1362040lRH;
import X.C1362570lS8;
import X.C1362630lSE;
import X.C1362700lSL;
import X.C1363180lT7;
import X.C1363340lTN;
import X.C1363590lTm;
import X.C1363600lTn;
import X.C1363620lTp;
import X.C1365630lX4;
import X.C1366270lY6;
import X.C1366280lY7;
import X.C1366390lYI;
import X.C1366790lYw;
import X.C1366840lZ1;
import X.C1367020lZJ;
import X.C1367030lZK;
import X.C1367060lZN;
import X.C1367070lZO;
import X.C1367100lZR;
import X.C1367150lZW;
import X.C1371730lgu;
import X.C1372070lhS;
import X.C1372310lhq;
import X.C1375450lmu;
import X.C1377430lq6;
import X.C1377470lqA;
import X.C1377580lqL;
import X.C1378250lrQ;
import X.C1381690lwy;
import X.C1382360ly3;
import X.C1392610mEa;
import X.C1393200mFX;
import X.C1393250mFc;
import X.C1393260mFd;
import X.C1393310mFi;
import X.C1393360mFn;
import X.C1393660mGH;
import X.C1393800mGV;
import X.C1394050mGu;
import X.C1401450mSq;
import X.C1402190mU2;
import X.C1402410mUO;
import X.C1402880mV9;
import X.C1403000mVL;
import X.C1416260mqj;
import X.C1431600nFT;
import X.C1431870nFu;
import X.C1431930nG0;
import X.C1621630sBy;
import X.C16H1;
import X.C1754270vdu;
import X.C17K7;
import X.C1810960x7L;
import X.C1814130xCS;
import X.C1817500xHt;
import X.C18RH;
import X.C1901220zSv;
import X.C1D5L;
import X.C1DRD;
import X.C1DSB;
import X.C1G45;
import X.C1G59;
import X.C20686915qS;
import X.C20788216Gf;
import X.C2189291AfU;
import X.C2191621AjF;
import X.C2193281Alv;
import X.C2193331Am0;
import X.C2193351Am2;
import X.C2193411Am8;
import X.C2193431AmA;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C2194581Ao1;
import X.C2306361F9j;
import X.C261090A4y;
import X.C443340HJx;
import X.C505910Jly;
import X.C738060SqX;
import X.C8389039k;
import X.InterfaceC1360600lOx;
import X.InterfaceC1367050lZM;
import X.InterfaceC1367120lZT;
import X.InterfaceC1372250lhk;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1393520mG3;
import X.InterfaceC1399770mQ8;
import X.InterfaceC1399780mQ9;
import X.InterfaceC1400690mRc;
import X.InterfaceC1401630mT8;
import X.InterfaceC1403590mWI;
import X.InterfaceC1432340nGf;
import X.InterfaceC2166308Ty;
import X.InterfaceC2193541AmL;
import X.InterfaceC2260331DSi;
import X.InterfaceC290640BKp;
import X.InterfaceC701040RVb;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import cn.everphohto.template_base.textedit.controller.PlayerTextEditController;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveSearchPkFragment;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.tab.TabSelectorView;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.cameramovement.LiveCameraMovementDialog;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerPreviewStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.FeedShareInterPanelContainer;
import com.bytedance.android.xr.fusion.feedshare.FeedShareDataItemModel;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.widget.dialog.FeedShareEmojiDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.IMomentPageFloorViewModel;
import com.ss.android.ugc.aweme.closefriends.moment3.page.ability.MomentCloseFriendsManagerAbilityImp;
import com.ss.android.ugc.aweme.closefriends.moment3.utils.MomentDeleteUtils;
import com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.CloseFriendsWidgetIconRedDotBeat;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.collect.ICollectClickListener;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.SongListPlaylist;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.InterceptorRecyclerView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.widget.MDLyricsSeekIndicatorView;
import com.ss.android.ugc.aweme.dsp.publish.LunaMusicAnchorSelectViewModel;
import com.ss.android.ugc.aweme.dsp.publish.PublishLunaMusicAnchorSelectFragment;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.DisLikeAwemeLayout;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDDatePickerDialog;
import com.ss.android.ugc.aweme.livenoticesticker.widget.datepicker.LiveCDNumberPicker;
import com.ss.android.ugc.aweme.livenoticesticker.widget.productnoticepicker.ProductNoticePickerDialog;
import com.ss.android.ugc.aweme.minigame.merge.views.AppbrandLiveWindow;
import com.ss.android.ugc.aweme.miniluna.DspType;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.minilunaplayer.views.CollectionToastManager;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.playpause.PlayPauseDelegate;
import com.ss.android.ugc.aweme.mix.refactor.detail.viewpresenter.CompilationDetailTitlePresenter;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.queue.PlayMode;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletTabSwitchCardTypeExp;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumPageActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import com.ss.android.ugc.aweme.services.social.closefriends.CloseFriendsMobParams;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import com.ss.android.ugc.aweme.setting.CameraPositionConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.live.service.ForecastItem;
import com.ss.android.ugc.aweme.sticker.live.utils.LiveNoticeEconomyMobUtil;
import com.ss.android.ugc.aweme.sticker.slideslip.SlideSlipBottomStickerScene;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.template.text.TextLayerInputLayout;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyListView;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.InternalBeautyPanel;
import com.ss.android.ugc.aweme.tools.beauty.views.ComposerBeautyViewImpl;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDoingScene;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransQRCodeScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.SelectAudioTrackSubtitles;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleEditLayout;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleItemEditText;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneMobUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewEventType;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewLoadState;
import com.ss.android.ugc.tools.infosticker.view.api.StickerViewPageType;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.MarqueeTextView;
import com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS111S1200000_29;
import kotlin.jvm.internal.ALambdaS148S0400000_29;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.ALambdaS205S1100000_29;
import kotlin.jvm.internal.ALambdaS59S0500000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ACListenerS66S0100000_29 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$16(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws JSONException {
        C1351240l9r.uV((C1351240l9r) aCListenerS66S0100000_29.l0);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
        }
    }

    public ACListenerS66S0100000_29(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$18(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1351240l9r c1351240l9r = (C1351240l9r) aCListenerS66S0100000_29.l0;
        int i = C1351240l9r.S;
        c1351240l9r.back(true);
    }

    public static final void onClick$28(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        DisLikeAwemeLayout disLikeAwemeLayout = (DisLikeAwemeLayout) aCListenerS66S0100000_29.l0;
        InterfaceC2166308Ty interfaceC2166308Ty = disLikeAwemeLayout.c;
        if (interfaceC2166308Ty != null && disLikeAwemeLayout.p) {
            interfaceC2166308Ty.LIZ();
        }
    }

    public static final void onClick$0(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1367030lZK c1367030lZK = (C1367030lZK) aCListenerS66S0100000_29.l0;
        InterfaceC1367050lZM interfaceC1367050lZM = c1367030lZK.c.k;
        if (interfaceC1367050lZM != null) {
            interfaceC1367050lZM.loadMore();
        }
        C1367020lZJ c1367020lZJ = c1367030lZK.a;
        if (c1367020lZJ != null) {
            c1367020lZJ.c = false;
        }
    }

    public static final void onClick$1(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$0(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$10(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$9(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$11(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$10(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$12(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$11(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$13(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$12(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$14(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$13(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$15(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$14(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$17(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1351240l9r c1351240l9r = (C1351240l9r) aCListenerS66S0100000_29.l0;
        int i = C1351240l9r.S;
        c1351240l9r.back(true);
        c1351240l9r.UV();
        c1351240l9r.YV();
    }

    public static final void onClick$19(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$15(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$2(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$1(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$20(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$16(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$21(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$17(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$22(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$18(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$23(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$19(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$24(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$20(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$25(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$21(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$26(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$22(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$27(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$23(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$29(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$24(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$3(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$2(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$30(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1366840lZ1 c1366840lZ1 = (C1366840lZ1) aCListenerS66S0100000_29.l0;
        FragmentActivity activity = c1366840lZ1.getActivity();
        if (activity != null) {
            C1375450lmu.LIZJ(activity).Zk1().observe(activity, new AObserverS259S0100000_29(c1366840lZ1, 89));
        }
    }

    public static final void onClick$31(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$25(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$32(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$26(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$34(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$27(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$35(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$28(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$36(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$29(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$37(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$30(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$38(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$31(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$39(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$32(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$4(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$3(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$40(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$33(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$41(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$34(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$42(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$35(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$43(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$36(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$44(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$37(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$45(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$38(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$46(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$39(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$47(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$40(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$48(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$41(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$49(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$42(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$5(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$4(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$50(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$43(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$51(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$44(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$52(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$45(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$53(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$46(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$54(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$47(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$55(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$48(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$56(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$49(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$57(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$50(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$58(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$51(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$59(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$52(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$6(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$5(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$60(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$53(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$61(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$54(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$62(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$55(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$63(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$56(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$64(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$57(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$65(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$58(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$66(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$59(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$67(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$60(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$68(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$61(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$69(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$62(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$7(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$6(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$70(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$63(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$71(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$64(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$72(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$65(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$73(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$66(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$75(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1416260mqj c1416260mqj = (C1416260mqj) aCListenerS66S0100000_29.l0;
        if (c1416260mqj.getActivity() != null) {
            c1416260mqj.getActivity().finish();
        }
    }

    public static final void onClick$8(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$7(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$9(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS66S0100000_29, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS66S0100000_29.class.getName());
            LIZ$8(aCListenerS66S0100000_29, view);
        }
    }

    public static final void onClick$33(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        AppbrandLiveWindow appbrandLiveWindow = (AppbrandLiveWindow) aCListenerS66S0100000_29.l0;
        appbrandLiveWindow.getClass();
        if (ABManager.getInstance().getBooleanValue(true, "live_mg_enable_small_window_back", 31744, false)) {
            appbrandLiveWindow.LIZ(true);
            appbrandLiveWindow.LJFF(new C1363180lT7(appbrandLiveWindow, "back"));
        }
    }

    public static void LIZ$0(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1378250lrQ c1378250lrQ = ((PlayerTextEditController) aCListenerS66S0100000_29.l0).LJIILJJIL;
        PlayerTextEditExtraView playerTextEditExtraView = c1378250lrQ.LIZ;
        String simpleName = null;
        if (playerTextEditExtraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
            playerTextEditExtraView = null;
        }
        playerTextEditExtraView.LIZIZ(false, c1378250lrQ.LIZIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$1(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ((ScreenLiveSearchPkFragment) aCListenerS66S0100000_29.l0).CV();
        T t2 = ((ScreenLiveSearchPkFragment) aCListenerS66S0100000_29.l0).e;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.bgbroadcast.game.link.presenter.ScreenLiveLinkSearchPresenter");
        ((C17K7) t2).LJIIIZ();
        EditText editText = ((ScreenLiveSearchPkFragment) aCListenerS66S0100000_29.l0).j;
        String simpleName = null;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.lin.ui.ScreenLiveSearchPkFragment$initTopViewOnCreateView$2", "com_bytedance_android_live_broadcast_bgbroadcast_game_link_ui_ScreenLiveSearchPkFragment$initTopViewOnCreateView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1362630lSE c1362630lSE = (C1362630lSE) aCListenerS66S0100000_29.l0;
        AbstractC1363220lTB abstractC1363220lTB = c1362630lSE.LJI;
        if (abstractC1363220lTB != null) {
            abstractC1363220lTB.setConfig(c1362630lSE.LJ);
        }
        c1362630lSE.LIZ(c1362630lSE.LJI, c1362630lSE.LJII);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.LyricsManager$initLongLyricsView$1$1", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_LyricsManager$initLongLyricsView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1362630lSE c1362630lSE = (C1362630lSE) aCListenerS66S0100000_29.l0;
        AbstractC1363220lTB abstractC1363220lTB = c1362630lSE.LJI;
        if (abstractC1363220lTB != null) {
            abstractC1363220lTB.setConfig(c1362630lSE.LJ);
        }
        c1362630lSE.LIZ(c1362630lSE.LJI, c1362630lSE.LJII);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.LyricsManager$initLongLyricsView$1$2", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_LyricsManager$initLongLyricsView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        MiniLunaCommonParams miniLunaCommonParamsLIZ;
        PageContext pageContextLJIILIIL;
        C2193351Am2 c2193351Am2 = (C2193351Am2) aCListenerS66S0100000_29.l0;
        c2193351Am2.getClass();
        InterfaceC2193541AmL interfaceC2193541AmL = c2193351Am2.a;
        String simpleName = null;
        if (interfaceC2193541AmL != null && (pageContextLJIILIIL = interfaceC2193541AmL.LJIILIIL()) != null) {
            miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContextLJIILIIL, DspType.MINI);
        } else {
            miniLunaCommonParamsLIZ = null;
        }
        MiniLunaLoggerUtil.LJJIIJ(miniLunaCommonParamsLIZ, c2193351Am2.LIZ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView$setDataSource$13", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$setDataSource$13_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        InternalBeautyListView internalBeautyListView = (InternalBeautyListView) aCListenerS66S0100000_29.l0;
        ComposerBeauty composerBeauty = internalBeautyListView.LJIIL;
        if (composerBeauty != null) {
            internalBeautyListView.LJJ(composerBeauty);
        }
        ((InternalBeautyListView) aCListenerS66S0100000_29.l0).LJJI();
        InterfaceC1393520mG3 interfaceC1393520mG3 = ((InternalBeautyListView) aCListenerS66S0100000_29.l0).LIZLLL.LIZIZ;
        if (interfaceC1393520mG3 != null) {
            interfaceC1393520mG3.LJFF();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.im.v.InternalBeautyListView$initAlbumView$1", "com_ss_android_ugc_aweme_tools_beauty_impl_view_InternalBeautyListView$initAlbumView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        ((DraftTransQRCodeScene) aCListenerS66S0100000_29.l0).LLJJL(true);
        ((DraftTransQRCodeScene) aCListenerS66S0100000_29.l0).LLJJIJIIJIL().Fl1(((DraftTransQRCodeScene) aCListenerS66S0100000_29.l0).c);
        DraftTransManager.LIZ().LJI("click_qrcode");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransQRCodeScene$initListener$1", "com_ss_android_ugc_aweme_tools_draftui_drafttrans_ui_DraftTransQRCodeScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        ISocialExpressService iSocialExpressServiceSocialExpressService;
        IMomentPageFloorViewModel iMomentPageFloorViewModelLJIILIIL = ((C1401450mSq) aCListenerS66S0100000_29.l0).n.LJIILIIL();
        if (Intrinsics.areEqual(iMomentPageFloorViewModelLJIILIIL.u81().getValue(), Boolean.TRUE)) {
            iMomentPageFloorViewModelLJIILIIL.FL(IMomentPageFloorViewModel.SelectedFloorReason.FEED_CAMERA_ICON);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iSocialExpressServiceSocialExpressService = orNull.socialExpressService()) != null) {
                iSocialExpressServiceSocialExpressService.mobOnCloseFriendsEntryClicked(new CloseFriendsMobParams(System.currentTimeMillis(), "inner_list_icon_click"));
            }
            InterfaceC1403590mWI interfaceC1403590mWIBs = iMomentPageFloorViewModelLJIILIIL.bs(IMomentPageFloorViewModel.FLOOR.PAGE_SEC_FLOOR);
            if (interfaceC1403590mWIBs != null) {
                interfaceC1403590mWIBs.scrollToTop();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.it.q.bo.MomentBottomBarCameraPresenter$initView$1", "com_ss_android_ugc_aweme_closefriends_moment3_item_quick_bottombar_MomentBottomBarCameraPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        InterfaceC1400690mRc interfaceC1400690mRc;
        String strLJIIJJI;
        C1365630lX4 c1365630lX4 = (C1365630lX4) aCListenerS66S0100000_29.l0;
        InterfaceC1400690mRc interfaceC1400690mRc2 = c1365630lX4.a.LJI;
        String simpleName = null;
        if (interfaceC1400690mRc2 instanceof InterfaceC1401630mT8) {
            if (interfaceC1400690mRc2 != null) {
                if (!(interfaceC1400690mRc2 instanceof InterfaceC1401630mT8)) {
                    interfaceC1400690mRc = null;
                } else {
                    interfaceC1400690mRc = interfaceC1400690mRc2;
                }
                InterfaceC1401630mT8 interfaceC1401630mT8 = (InterfaceC1401630mT8) interfaceC1400690mRc;
                if (interfaceC1401630mT8 != null && (strLJIIJJI = interfaceC1400690mRc2.LJIIJJI()) != null) {
                    if (MomentDeleteUtils.LIZJ(interfaceC1401630mT8.getPublishModel())) {
                        DuxToast.showText(c1365630lX4.getView().getContext(), R.string.__res_0x7f112d67);
                    } else {
                        MomentDeleteUtils.LIZ(interfaceC1401630mT8.getPublishModel(), new ALambdaS205S1100000_29(c1365630lX4, strLJIIJJI, 3));
                        C1402410mUO.LJI(c1365630lX4.a.LJFF, c1365630lX4.j);
                    }
                }
            }
        } else {
            Aweme aweme = c1365630lX4.l;
            if (aweme != null) {
                if (!NetworkUtils.isNetworkAvailable(c1365630lX4.getQContext().context())) {
                    c1365630lX4.Y(R.string.__res_0x7f112e40);
                } else if (!c1365630lX4.n) {
                    c1365630lX4.n = true;
                    String aid = aweme.getAid();
                    if (aid == null) {
                        aid = "";
                    }
                    C1402880mV9 c1402880mV9 = c1365630lX4.a.LIZ;
                    if (c1402880mV9 != null) {
                        c1402880mV9.g.setValue(aid);
                    }
                    MomentDeleteUtils.LIZIZ(new ALambdaS111S1200000_29(c1365630lX4, aweme, aid, 1), aid, new ALambdaS860S0100000_29(c1365630lX4, 182));
                    C1402410mUO.LJI(c1365630lX4.W(aweme), c1365630lX4.j);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.it.q.mor.CloseFriendsFeedDeletePresenter$doDeleteAction$1", "com_ss_android_ugc_aweme_closefriends_moment3_item_quick_more_CloseFriendsFeedDeletePresenter$doDeleteAction$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        Function1<View, Unit> onCameraTopRightBtnClick;
        T value = ((C1403000mVL) aCListenerS66S0100000_29.l0).LJIILIIL().u81().getValue();
        Boolean bool = Boolean.TRUE;
        String simpleName = null;
        if (!Intrinsics.areEqual(value, bool)) {
            ITopNavigationBarViewModel iTopNavigationBarViewModel = ((C1403000mVL) aCListenerS66S0100000_29.l0).f;
            if (iTopNavigationBarViewModel != null && (onCameraTopRightBtnClick = iTopNavigationBarViewModel.getOnCameraTopRightBtnClick()) != null) {
                Intrinsics.checkNotNull(view);
                onCameraTopRightBtnClick.invoke(view);
            }
        } else {
            MomentCloseFriendsManagerAbilityImp momentCloseFriendsManagerAbilityImpLIZJ = ((C1403000mVL) aCListenerS66S0100000_29.l0).LJIILJJIL().LIZJ();
            C1403000mVL c1403000mVL = (C1403000mVL) aCListenerS66S0100000_29.l0;
            momentCloseFriendsManagerAbilityImpLIZJ.LIZ(c1403000mVL.c, Intrinsics.areEqual(c1403000mVL.LJIILIIL().u81().getValue(), bool), null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPageTopBarComponent$initTopBarViews$3", "com_ss_android_ugc_aweme_closefriends_moment3_page_component_MomentPageTopBarComponent$initTopBarViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        DuxImageView duxImageView;
        int i;
        if (((C1403000mVL) aCListenerS66S0100000_29.l0).e != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
            if (C8389039k.LIZ() && CloseFriendsWidgetIconRedDotBeat.LJ.LIZIZ()) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("unread_dot", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("close_friends_widget_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView", "com.ss.android.ugc.aweme.closefriends.moment.view.TopNavigationBarView", "mobFeedWidgetIconClick", "()V", "0");
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", ((C1403000mVL) aCListenerS66S0100000_29.l0).LJIIJ().getEnterFrom());
        bundle.putString("enter_method", C1402190mU2.LIZ("feedWidgetIcon"));
        bundle.putString("guideEnterFrom", "feedWidgetIcon");
        bundle.putInt("widgetGuideType", 0);
        ((C1403000mVL) aCListenerS66S0100000_29.l0).LJIILJJIL().LIZLLL().LIZ(((C1403000mVL) aCListenerS66S0100000_29.l0).getContext(), bundle, true);
        TopNavigationBarView topNavigationBarView = ((C1403000mVL) aCListenerS66S0100000_29.l0).e;
        if (topNavigationBarView != null && (duxImageView = topNavigationBarView.f) != null) {
            duxImageView.setVisibility(8);
        }
        CloseFriendsWidgetIconRedDotBeat.LJ.getClass();
        ((C1D5L) CloseFriendsWidgetIconRedDotBeat.LJFF.getValue()).trigger();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPageTopBarComponent$initTopBarViews$2", "com_ss_android_ugc_aweme_closefriends_moment3_page_component_MomentPageTopBarComponent$initTopBarViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C10XR c10xr;
        C10XR c10xr2 = ((PocketDetailFragment) aCListenerS66S0100000_29.l0).p;
        if (c10xr2 != null && c10xr2.isShowing() && (c10xr = ((PocketDetailFragment) aCListenerS66S0100000_29.l0).p) != null) {
            c10xr.LIZLLL();
        }
        ((PocketDetailFragment) aCListenerS66S0100000_29.l0).EV();
        ((PocketDetailFragment) aCListenerS66S0100000_29.l0).xV().scrollToTop();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.poc.PocketDetailFragment$initTopView$1", "com_ss_android_ugc_aweme_detail_pocket_PocketDetailFragment$initTopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        PlayMode playMode;
        int i;
        PlayMode playMode2;
        C1363600lTn c1363600lTn = (C1363600lTn) aCListenerS66S0100000_29.l0;
        ICollectClickListener iCollectClickListener = c1363600lTn.b;
        if (iCollectClickListener != null) {
            C1363620lTp c1363620lTp = c1363600lTn.e;
            if (c1363620lTp != null) {
                PlayMode playMode3 = c1363620lTp.LIZIZ;
                if (playMode3 == null) {
                    i = -1;
                } else {
                    i = C1363590lTm.LIZ[playMode3.ordinal()];
                    if (i == 1) {
                        ImageView imageView = c1363600lTn.d;
                        if (imageView != null) {
                            imageView.setImageResource(R.drawable.__res_0x7f08457c);
                        }
                        playMode2 = PlayMode.SHUFFLE;
                    }
                    Intrinsics.checkNotNullParameter(playMode2, "<set-?>");
                    c1363620lTp.LIZIZ = playMode2;
                }
                if (i != 2) {
                    if (i != 3) {
                        ImageView imageView2 = c1363600lTn.d;
                        if (imageView2 != null) {
                            imageView2.setImageResource(R.drawable.__res_0x7f084570);
                        }
                        playMode2 = PlayMode.LIST_LOOP;
                    } else {
                        ImageView imageView3 = c1363600lTn.d;
                        if (imageView3 != null) {
                            imageView3.setImageResource(R.drawable.__res_0x7f08458f);
                        }
                        playMode2 = PlayMode.SINGLE_LOOP;
                    }
                } else {
                    ImageView imageView4 = c1363600lTn.d;
                    if (imageView4 != null) {
                        imageView4.setImageResource(R.drawable.__res_0x7f084570);
                    }
                    playMode2 = PlayMode.LIST_LOOP;
                }
                Intrinsics.checkNotNullParameter(playMode2, "<set-?>");
                c1363620lTp.LIZIZ = playMode2;
            }
            C1363620lTp c1363620lTp2 = c1363600lTn.e;
            if (c1363620lTp2 == null || (playMode = c1363620lTp2.LIZIZ) == null) {
                playMode = PlayMode.LIST_LOOP;
            }
            iCollectClickListener.gs(playMode);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.col.CollectSongTitleHolder$bindData$1", "com_ss_android_ugc_aweme_dsp_collect_CollectSongTitleHolder$bindData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        Boolean boolValueOf;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL3;
        AbstractC1363220lTB abstractC1363220lTB = (AbstractC1363220lTB) aCListenerS66S0100000_29.l0;
        MDLyricsSeekIndicatorView mDLyricsSeekIndicatorView = abstractC1363220lTB.l;
        String simpleName = null;
        if (mDLyricsSeekIndicatorView != null) {
            abstractC1363220lTB.j = mDLyricsSeekIndicatorView.getSeekTime();
            InterfaceC2193541AmL interfaceC2193541AmL2 = abstractC1363220lTB.d;
            if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL3 = interfaceC2193541AmL2.LJLLLL()) != null) {
                AbstractC2194381Anh.LJJIIZ(abstractC2194381AnhLJLLLL3, abstractC1363220lTB.j);
            }
            InterfaceC2193541AmL interfaceC2193541AmL3 = abstractC1363220lTB.d;
            if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL3.LJLLLL()) != null && (playbackStateLIZ = abstractC2194381AnhLJLLLL2.LIZ()) != null) {
                boolValueOf = Boolean.valueOf(playbackStateLIZ.isPlayingState());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && (interfaceC2193541AmL = abstractC1363220lTB.d) != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) != null) {
                abstractC2194381AnhLJLLLL.play(null);
            }
        }
        ((AbstractC1363220lTB) aCListenerS66S0100000_29.l0).LJFF();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.MDAbsLyricsView$initView$2", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_MDAbsLyricsView$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$22(Y.ACListenerS66S0100000_29 r6, android.view.View r7) {
        /*
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog r1 = (com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog) r1
            boolean r0 = r1.mEnablePlayModeSwitch
            r4 = 0
            if (r0 == 0) goto L6e
            X.1Asx r0 = r1.playController
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.player.queue.PlayMode r3 = r0.getPlayMode()
        L11:
            java.lang.Object r5 = r6.l0
            com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog r5 = (com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog) r5
            X.1AfP r0 = r5.getPlaylistType()
            boolean r0 = r0.LIZIZ()
            r2 = 1
            if (r0 == 0) goto L65
            if (r3 == 0) goto L62
            int[] r1 = X.C1363540lTh.LIZ
            int r0 = r3.ordinal()
            r1 = r1[r0]
            if (r1 == r2) goto L5f
            r0 = 2
            if (r1 == r0) goto L5c
            r0 = 3
            if (r1 != r0) goto L62
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.LIST_LOOP
        L34:
            X.1Asx r1 = r5.playController
            if (r1 == 0) goto L3b
            r1.LJJI(r0, r2)
        L3b:
            X.1Asx r1 = r5.playController
            if (r1 == 0) goto L5a
            X.1Ao1 r3 = r1.getCurrent()
        L43:
            boolean r1 = r3 instanceof X.C2194521Anv
            if (r1 == 0) goto L6e
            X.1Anv r3 = (X.C2194521Anv) r3
            if (r3 == 0) goto L6e
            X.1Asx r1 = r5.playController
            com.ss.android.ugc.aweme.player.player.PageContext r2 = r1.LJJIIJ()
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.player.player.PageContext
            if (r1 != 0) goto L56
            r2 = r4
        L56:
            com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil.LJJ(r0, r3, r2)
            goto L6e
        L5a:
            r3 = r4
            goto L43
        L5c:
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.SHUFFLE
            goto L34
        L5f:
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.SINGLE_LOOP
            goto L34
        L62:
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.LIST_LOOP
            goto L34
        L65:
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.SINGLE_LOOP
            if (r3 != r0) goto L34
            com.ss.android.ugc.aweme.player.queue.PlayMode r0 = com.ss.android.ugc.aweme.player.queue.PlayMode.LIST_LOOP
            goto L34
        L6c:
            r3 = r4
            goto L11
        L6e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lba
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto Lc6
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lba
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lba
            if (r0 == 0) goto Lc6
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lba
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lba
            r2.<init>()     // Catch: java.lang.Exception -> Lba
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lba
            r2.append(r0)     // Catch: java.lang.Exception -> Lba
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lba
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lba
            r2.append(r0)     // Catch: java.lang.Exception -> Lba
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lba
            if (r7 == 0) goto La7
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lba
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lba
        La7:
            r2.append(r4)     // Catch: java.lang.Exception -> Lba
            r2.append(r1)     // Catch: java.lang.Exception -> Lba
            r2.append(r3)     // Catch: java.lang.Exception -> Lba
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lba
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lba
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lba
            return
        Lba:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ds.pla9.queuedialog.MDPlayQueueDialog$initPlayMode$playModeListener$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_dsp_playpage_queuedialog_MDPlayQueueDialog$initPlayMode$playModeListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS66S0100000_29.LIZ$22(Y.ACListenerS66S0100000_29, android.view.View):void");
    }

    public static void LIZ$23(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String string;
        String simpleName;
        Editable text;
        EditText editText = ((PublishLunaMusicAnchorSelectFragment) aCListenerS66S0100000_29.l0).o;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        ((PublishLunaMusicAnchorSelectFragment) aCListenerS66S0100000_29.l0).IV(PublishLunaMusicAnchorSelectFragment.Companion.PageStatus.LOADING);
        if (TextUtils.isEmpty(string)) {
            LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV = ((PublishLunaMusicAnchorSelectFragment) aCListenerS66S0100000_29.l0).HV();
            if (lunaMusicAnchorSelectViewModelHV != null) {
                lunaMusicAnchorSelectViewModelHV.Yk1();
            }
        } else {
            LunaMusicAnchorSelectViewModel lunaMusicAnchorSelectViewModelHV2 = ((PublishLunaMusicAnchorSelectFragment) aCListenerS66S0100000_29.l0).HV();
            if (lunaMusicAnchorSelectViewModelHV2 != null) {
                lunaMusicAnchorSelectViewModelHV2.al1(1L, string);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pu.PublishLunaMusicAnchorSelectFragment$initSearchPart$8", "com_ss_android_ugc_aweme_dsp_publish_PublishLunaMusicAnchorSelectFragment$initSearchPart$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        PlaybackState playbackStateLIZ;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL2;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL3;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL4;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL5;
        aCListenerS66S0100000_29.getClass();
        C1362700lSL c1362700lSL = InterfaceC2193541AmL.s0;
        InterfaceC2193541AmL interfaceC2193541AmL2 = ((C2193351Am2) aCListenerS66S0100000_29.l0).a;
        c1362700lSL.getClass();
        String simpleName = null;
        if (C1362700lSL.LIZ(interfaceC2193541AmL2)) {
            InterfaceC2193541AmL interfaceC2193541AmL3 = ((C2193351Am2) aCListenerS66S0100000_29.l0).a;
            if (interfaceC2193541AmL3 != null && (abstractC2194381AnhLJLLLL5 = interfaceC2193541AmL3.LJLLLL()) != null) {
                playbackStateLIZ = abstractC2194381AnhLJLLLL5.LIZ();
            } else {
                playbackStateLIZ = null;
            }
            if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
                InterfaceC2193541AmL interfaceC2193541AmL4 = ((C2193351Am2) aCListenerS66S0100000_29.l0).a;
                if (interfaceC2193541AmL4 != null && (abstractC2194381AnhLJLLLL4 = interfaceC2193541AmL4.LJLLLL()) != null) {
                    abstractC2194381AnhLJLLLL4.pause(null);
                }
                ((C2193351Am2) aCListenerS66S0100000_29.l0).setPlayBtnStatusImmediately(PlaybackState.PLAYBACK_STATE_PAUSED);
            } else if (playbackStateLIZ == PlaybackState.PLAYBACK_STATE_PAUSED) {
                InterfaceC2193541AmL interfaceC2193541AmL5 = ((C2193351Am2) aCListenerS66S0100000_29.l0).a;
                if (interfaceC2193541AmL5 != null && (abstractC2194381AnhLJLLLL3 = interfaceC2193541AmL5.LJLLLL()) != null) {
                    abstractC2194381AnhLJLLLL3.LJJIIJZLJL(null);
                }
            } else {
                InterfaceC2193541AmL interfaceC2193541AmL6 = ((C2193351Am2) aCListenerS66S0100000_29.l0).a;
                if (interfaceC2193541AmL6 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL6.LJLLLL()) != null && abstractC2194381AnhLJLLLL.LIZJ() && (interfaceC2193541AmL = ((C2193351Am2) aCListenerS66S0100000_29.l0).a) != null && (abstractC2194381AnhLJLLLL2 = interfaceC2193541AmL.LJLLLL()) != null) {
                    abstractC2194381AnhLJLLLL2.play(null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.MDLunaPlayerView$1$1", "com_ss_android_ugc_aweme_minilunaplayer_MDLunaPlayerView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1431870nFu c1431870nFu = ((LiveCameraMovementDialog) aCListenerS66S0100000_29.l0).stickerUIViewModel;
        String simpleName = null;
        if (c1431870nFu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerUIViewModel");
            c1431870nFu = null;
        }
        if (Intrinsics.areEqual(c1431870nFu.g.getValue(), Boolean.TRUE)) {
            ToastUtil.centerToast("当前特效不支持关闭运镜");
        } else {
            C1431930nG0 c1431930nG0 = ((LiveCameraMovementDialog) aCListenerS66S0100000_29.l0).stickerRenderViewModel;
            if (c1431930nG0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerRenderViewModel");
                c1431930nG0 = null;
            }
            c1431930nG0.Zk1().removeCurrentPanelSticker(c1431930nG0.e, "LiveCommonStickerRenderViewModelclearRenderSticker");
            c1431930nG0.f.setValue(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.cameramovement.LiveCameraMovementDialog$initView$2", "com_bytedance_android_live_effect_cameramovement_LiveCameraMovementDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        AbstractC2194381Anh abstractC2194381Anh;
        C1363340lTN c1363340lTN = (C1363340lTN) ((PlayPauseDelegate) aCListenerS66S0100000_29.l0).LIZJ;
        if (c1363340lTN != null && (abstractC2194381Anh = c1363340lTN.e) != null) {
            PlaybackState playbackStateLIZ = abstractC2194381Anh.LIZ();
            if (playbackStateLIZ != null && playbackStateLIZ.isPlayingState()) {
                abstractC2194381Anh.pause(new C18RH("lyrics_pause"));
            } else {
                abstractC2194381Anh.play(new C18RH("PLAY_FROM_LYRIC"));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lon6.playpause.PlayPauseDelegate$initPlayPauseIcon$1", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_longlyrics_playpause_PlayPauseDelegate$initPlayPauseIcon$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C10XR c10xr;
        if (((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LJFF == 0 && !NoDoubleClickUtils.isDoubleClick(view)) {
            C10XR c10xr2 = ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LJ;
            if (c10xr2 != null && c10xr2.isShowing() && (c10xr = ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LJ) != null) {
                c10xr.LIZLLL();
            }
            ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LIZJ.bV();
            String strLJI = ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LIZJ.LJI();
            String str = ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LIZJ.r9().LIZLLL;
            String str2 = ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LIZJ.r9().LIZ;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam(MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_from", strLJI), TuplesKt.to("previous_page", str), TuplesKt.to("compilation_id", str2)));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_compilation_head", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "com.ss.android.ugc.aweme.mix.ext.MixEventExtensionKt", "clickCompilationHeadEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            ((CompilationDetailTitlePresenter) aCListenerS66S0100000_29.l0).LIZJ.wr(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.re.de.viewpresenter.CompilationDetailTitlePresenter$bindMixInfo$1", "com_ss_android_ugc_aweme_mix_refactor_detail_viewpresenter_CompilationDetailTitlePresenter$bindMixInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1DSB.LIZIZ(((MusicPanelContentView) aCListenerS66S0100000_29.l0).LJJIL, "recommend");
        ((MusicPanelContentView) aCListenerS66S0100000_29.l0).getClass();
        MusicPanelContentView musicPanelContentView = (MusicPanelContentView) aCListenerS66S0100000_29.l0;
        StyleTabLayout styleTabLayout = musicPanelContentView.LJFF;
        if (styleTabLayout != null) {
            styleTabLayout.selectTab(styleTabLayout.getTabAt(((ArrayList) musicPanelContentView.LJIIL).indexOf(0)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.MusicPanelContentView$initTabs$1$1$1", "com_ss_android_ugc_aweme_music_uipack_panel_list_MusicPanelContentView$initTabs$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1DSB.LIZIZ(((MusicPanelContentView) aCListenerS66S0100000_29.l0).LJJIL, "hot");
        ((MusicPanelContentView) aCListenerS66S0100000_29.l0).getClass();
        MusicPanelContentView musicPanelContentView = (MusicPanelContentView) aCListenerS66S0100000_29.l0;
        StyleTabLayout styleTabLayout = musicPanelContentView.LJFF;
        if (styleTabLayout != null) {
            styleTabLayout.selectTab(styleTabLayout.getTabAt(((ArrayList) musicPanelContentView.LJIIL).indexOf(1)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.MusicPanelContentView$initTabs$1$2$1", "com_ss_android_ugc_aweme_music_uipack_panel_list_MusicPanelContentView$initTabs$1$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1DSB.LIZIZ(((MusicPanelContentView) aCListenerS66S0100000_29.l0).LJJIL, "recent");
        ((MusicPanelContentView) aCListenerS66S0100000_29.l0).getClass();
        MusicPanelContentView musicPanelContentView = (MusicPanelContentView) aCListenerS66S0100000_29.l0;
        StyleTabLayout styleTabLayout = musicPanelContentView.LJFF;
        if (styleTabLayout != null) {
            styleTabLayout.selectTab(styleTabLayout.getTabAt(((ArrayList) musicPanelContentView.LJIIL).indexOf(3)));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.pa.lis.MusicPanelContentView$initTabs$1$4$1", "com_ss_android_ugc_aweme_music_uipack_panel_list_MusicPanelContentView$initTabs$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        PlayletTabContainerFragment playletTabContainerFragment = (PlayletTabContainerFragment) aCListenerS66S0100000_29.l0;
        ObjectAnimator duration = ObjectAnimator.ofFloat(playletTabContainerFragment.v, "translationY", 0.0f, playletTabContainerFragment.HV()).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        final PlayletTabContainerFragment playletTabContainerFragment2 = (PlayletTabContainerFragment) aCListenerS66S0100000_29.l0;
        TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.0lXF
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                C1B22 c1b22GV = playletTabContainerFragment2.GV();
                if (c1b22GV != null) {
                    c1b22GV.eW(true);
                }
                PlayletTabContainerFragment playletTabContainerFragment3 = playletTabContainerFragment2;
                playletTabContainerFragment3.r = true;
                View view2 = playletTabContainerFragment3.u;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                PlayletTabContainerFragment playletTabContainerFragment4 = playletTabContainerFragment2;
                View view3 = playletTabContainerFragment4.u;
                if (view3 != null) {
                    view3.setTranslationY(playletTabContainerFragment4.HV());
                }
                View view4 = playletTabContainerFragment2.s;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
                C1B22 c1b22GV2 = playletTabContainerFragment2.GV();
                if (c1b22GV2 != null) {
                    c1b22GV2.cW(true);
                }
                ((Keva) playletTabContainerFragment2.z.getValue()).storeBoolean("playlet_tab_container_skylight_show", true);
                playletTabContainerFragment2.SV(false);
            }
        });
        duration.start();
        PlayletCinemaFragment playletCinemaFragment = ((PlayletTabContainerFragment) aCListenerS66S0100000_29.l0).n;
        if (playletCinemaFragment != null) {
            playletCinemaFragment.HV(true);
        }
        if (PlayletTabSwitchCardTypeExp.LIZ()) {
            PlayletTabContainerFragment playletTabContainerFragment3 = (PlayletTabContainerFragment) aCListenerS66S0100000_29.l0;
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(playletTabContainerFragment3.f11651t, "translationY", 0.0f, playletTabContainerFragment3.HV()).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            final PlayletTabContainerFragment playletTabContainerFragment4 = (PlayletTabContainerFragment) aCListenerS66S0100000_29.l0;
            TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.0lXC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    View view2 = playletTabContainerFragment4.f11651t;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    PlayletTabLogger.LIZJ();
                }
            });
            duration2.start();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.tab.PlayletTabContainerFragment$initSkyLight$2", "com_ss_android_ugc_aweme_playlet_tab_PlayletTabContainerFragment$initSkyLight$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        PoiBundle poiBundle;
        PoiAlbumParams poiAlbumParams;
        PoiDetail poiDetail;
        PoiStruct poiStruct;
        PoiAlbumParams poiAlbumParams2;
        C16H1 c16h1 = ((PoiAlbumPageActivity) aCListenerS66S0100000_29.l0).c;
        String simpleName = null;
        if (c16h1 != null && (poiAlbumParams2 = c16h1.j) != null) {
            poiBundle = poiAlbumParams2.getPoiBundle();
        } else {
            poiBundle = null;
        }
        C16H1 c16h12 = ((PoiAlbumPageActivity) aCListenerS66S0100000_29.l0).c;
        if (c16h12 != null && (poiAlbumParams = c16h12.j) != null && (poiDetail = poiAlbumParams.getPoiDetail()) != null && (poiStruct = poiDetail.poiStruct) != null) {
            C20686915qS.LIZLLL((PoiAlbumPageActivity) aCListenerS66S0100000_29.l0, poiStruct, poiBundle, poiDetail.poiExtension, false, null, null);
            C20788216Gf.LIZLLL("album_page_share", poiBundle, ((PoiAlbumPageActivity) aCListenerS66S0100000_29.l0).c);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pho28.v.PoiAlbumPageActivity$initListener$4", "com_ss_android_ugc_aweme_poi_photopage_view_PoiAlbumPageActivity$initListener$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$39(Y.ACListenerS66S0100000_29 r5, android.view.View r6) {
        /*
            java.lang.Object r1 = r5.l0
            X.0lNl r1 = (X.C1359860lNl) r1
            X.0lNr r2 = r1.f
            r4 = 0
            if (r2 == 0) goto L18
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r6)
            if (r0 != 0) goto L8c
            X.0lNk r1 = r1.a
            if (r1 == 0) goto L18
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r2.LIZ
            r1.LIZIZ(r0)
        L18:
            java.lang.Object r1 = r5.l0
            X.0lNl r1 = (X.C1359860lNl) r1
            X.0lNr r0 = r1.f
            if (r0 == 0) goto L8c
            com.ss.android.ugc.effectmanager.effect.model.Effect r3 = r0.LIZ
            if (r3 == 0) goto L8c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel r0 = r1.b
            if (r0 == 0) goto L8a
            androidx.lifecycle.MutableLiveData<X.0lgi> r0 = r0.j
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r0.getValue()
            X.0lgi r0 = (X.AbstractC1371610lgi) r0
            if (r0 == 0) goto L8a
            java.lang.String r1 = r0.LIZ
        L39:
            java.lang.String r0 = r3.getEffectId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L68
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131829658(0x7f11239a, float:1.9292291E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            java.lang.String r0 = r3.getName()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L64:
            X.C1463905hS.LIZ(r6, r0)
            goto L8c
        L68:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131829675(0x7f1123ab, float:1.9292326E38)
            java.lang.String r0 = r1.getString(r0)
            r2.append(r0)
            java.lang.String r0 = r3.getName()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            goto L64
        L8a:
            r1 = r4
            goto L39
        L8c:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Ld8
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Ld8
            if (r0 == 0) goto Le4
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Ld8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Ld8
            r2.<init>()     // Catch: java.lang.Exception -> Ld8
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Ld8
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> Ld8
            r2.append(r0)     // Catch: java.lang.Exception -> Ld8
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Ld8
            if (r6 == 0) goto Lc5
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> Ld8
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Ld8
        Lc5:
            r2.append(r4)     // Catch: java.lang.Exception -> Ld8
            r2.append(r1)     // Catch: java.lang.Exception -> Ld8
            r2.append(r3)     // Catch: java.lang.Exception -> Ld8
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Ld8
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Ld8
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Ld8
            return
        Ld8:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.fea.tex.tem.TextTemplateItemHolder$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_template_TextTemplateItemHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Le4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS66S0100000_29.LIZ$39(Y.ACListenerS66S0100000_29, android.view.View):void");
    }

    public static void LIZ$4(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        LoadingStatusView loadingStatusView = (LoadingStatusView) ((LiveStickerDialog) aCListenerS66S0100000_29.l0)._$_findCachedViewById(R.id.uje);
        if (loadingStatusView != null) {
            loadingStatusView.LIZLLL();
        }
        InterfaceC1432340nGf liveStickerComposerPresenter = ((LiveStickerDialog) aCListenerS66S0100000_29.l0).getLiveStickerComposerPresenter();
        LiveStickerDialog liveStickerDialog = (LiveStickerDialog) aCListenerS66S0100000_29.l0;
        liveStickerComposerPresenter.z4(liveStickerDialog.panel, liveStickerDialog.maxTabSize, liveStickerDialog.fetchPanelInfoListener);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.LiveStickerDialog$initStatusView$1", "com_bytedance_android_live_effect_sticker_ui_LiveStickerDialog$initStatusView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        int iLLLLL;
        ((SlideSlipBottomStickerScene) aCListenerS66S0100000_29.l0).vibrate();
        Pair<Effect, String> pairAssembleCurrentEffectData = ((SlideSlipBottomStickerScene) aCListenerS66S0100000_29.l0).assembleCurrentEffectData();
        if (pairAssembleCurrentEffectData != null) {
            SlideSlipBottomStickerScene slideSlipBottomStickerScene = (SlideSlipBottomStickerScene) aCListenerS66S0100000_29.l0;
            SlipEffect slipEffect = slideSlipBottomStickerScene.f12815Y;
            if (slipEffect != null) {
                iLLLLL = slideSlipBottomStickerScene.getSlideSlipAdapter().LLLLL(slipEffect, true) + 1;
            } else {
                iLLLLL = -1;
            }
            slideSlipBottomStickerScene.a.a(pairAssembleCurrentEffectData.getSecond(), iLLLLL, pairAssembleCurrentEffectData.getFirst());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.SlideSlipBottomStickerScene$initListener$1", "com_ss_android_ugc_aweme_sticker_slideslip_SlideSlipBottomStickerScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        int iLLLLL;
        ((C2306361F9j) aCListenerS66S0100000_29.l0).vibrate();
        Pair<Effect, String> pairAssembleCurrentEffectData = ((C2306361F9j) aCListenerS66S0100000_29.l0).assembleCurrentEffectData();
        if (pairAssembleCurrentEffectData != null) {
            C2306361F9j c2306361F9j = (C2306361F9j) aCListenerS66S0100000_29.l0;
            SlipEffect slipEffect = c2306361F9j.p;
            if (slipEffect != null) {
                iLLLLL = c2306361F9j.LLLII().LLLLL(slipEffect, true) + 1;
            } else {
                iLLLLL = -1;
            }
            c2306361F9j.S.a(pairAssembleCurrentEffectData.getSecond(), iLLLLL, pairAssembleCurrentEffectData.getFirst());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.re.RecordSlideScene$initListener$1", "com_ss_android_ugc_aweme_sticker_slideslip_refactor_RecordSlideScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$42(Y.ACListenerS66S0100000_29 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$Template r0 = (com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.Template) r0
            com.ss.android.ugc.aweme.sticker.text.CategoryTabLayout r0 = r0.LJIILL
            r4 = 0
            if (r0 == 0) goto L24
            X.0llw r0 = r0.getCurSelectedTab()
            if (r0 == 0) goto L24
            java.lang.Object r2 = r0.LIZ
            boolean r0 = r2 instanceof com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel
            if (r0 == 0) goto L24
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$Template r1 = (com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.Template) r1
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel r2 = (com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel) r2
            r1.LJI(r2)
            goto L2b
        L24:
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3$Template r0 = (com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3.Template) r0
            r0.LJII(r4)
        L2b:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L77
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L83
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L77
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L77
            if (r0 == 0) goto L83
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L77
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L77
            r2.<init>()     // Catch: java.lang.Exception -> L77
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L77
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L77
            r2.append(r0)     // Catch: java.lang.Exception -> L77
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L77
            if (r6 == 0) goto L64
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L77
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L77
        L64:
            r2.append(r4)     // Catch: java.lang.Exception -> L77
            r2.append(r1)     // Catch: java.lang.Exception -> L77
            r2.append(r3)     // Catch: java.lang.Exception -> L77
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L77
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L77
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L77
            return
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.st.tex.TextStickerInputLayoutV3$Template$checkViewInit$providers$3$1$1"
            java.lang.String r2 = "com_ss_android_ugc_aweme_sticker_text_TextStickerInputLayoutV3$Template$checkViewInit$providers$3$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS66S0100000_29.LIZ$42(Y.ACListenerS66S0100000_29, android.view.View):void");
    }

    public static void LIZ$43(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        ((TextLayerInputLayout) aCListenerS66S0100000_29.l0).LIZJ();
        InterfaceC1360600lOx inputLayoutListener = ((TextLayerInputLayout) aCListenerS66S0100000_29.l0).getInputLayoutListener();
        if (inputLayoutListener != null) {
            ((TextLayerInputLayout) aCListenerS66S0100000_29.l0).getMInputLayer();
            ((TextLayerInputLayout) aCListenerS66S0100000_29.l0).getMEditText().getText();
            inputLayoutListener.LIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tem.tex.TextLayerInputLayout$initView$2$1", "com_ss_android_ugc_aweme_template_text_TextLayerInputLayout$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        BeautyModeListView beautyModeListView = (BeautyModeListView) aCListenerS66S0100000_29.l0;
        beautyModeListView.LJIJ.setVisibility(0);
        beautyModeListView.LJIJJLI.setVisibility(0);
        beautyModeListView.LJIJI.setVisibility(4);
        beautyModeListView.LJIL.setVisibility(0);
        beautyModeListView.LJJ.setVisibility(4);
        beautyModeListView.LJJII.setVisibility(0);
        beautyModeListView.LJJIIJZLJL.notifyDataSetChanged();
        ((BeautyModeListView) aCListenerS66S0100000_29.l0).LIZLLL.LIZLLL(false);
        ((BeautyModeListView) aCListenerS66S0100000_29.l0).LIZLLL.LIZJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.im.v.BeautyModeListView$initModeCategoryView$1", "com_ss_android_ugc_aweme_tools_beauty_impl_view_BeautyModeListView$initModeCategoryView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        if (!((C1393260mFd) aCListenerS66S0100000_29.l0).LIZLLL.LJII()) {
            InterfaceC1393520mG3 interfaceC1393520mG3 = ((C1393260mFd) aCListenerS66S0100000_29.l0).LIZLLL.LIZJ;
            if (interfaceC1393520mG3 != null) {
                interfaceC1393520mG3.LJIIIZ();
            }
            C1393260mFd c1393260mFd = (C1393260mFd) aCListenerS66S0100000_29.l0;
            Context context = c1393260mFd.LIZ;
            c1393260mFd.LIZJ.getClass();
            c1393260mFd.LJIIIZ(context);
            C1393250mFc c1393250mFc = c1393260mFd.LIZLLL;
            C1394050mGu c1394050mGu = c1393250mFc.LIZLLL;
            String selectedCategoryName = c1393250mFc.LIZ.LJJIJL();
            c1394050mGu.getClass();
            Intrinsics.checkNotNullParameter(selectedCategoryName, "selectedCategoryName");
            InterfaceC1393130mFQ interfaceC1393130mFQ = c1394050mGu.LIZ;
            if (interfaceC1393130mFQ != null) {
                interfaceC1393130mFQ.LIZIZ(selectedCategoryName);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.im.v.InternalBeautyResetView$initClearBtn$1", "com_ss_android_ugc_aweme_tools_beauty_impl_view_InternalBeautyResetView$initClearBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ComposerBeautyViewImpl composerBeautyViewImpl = (ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0;
        ComposerBeauty composerBeauty = composerBeautyViewImpl.D;
        if (composerBeauty != null) {
            composerBeautyViewImpl.setBeautyShowDot(composerBeauty);
        }
        ComposerBeautyViewImpl composerBeautyViewImpl2 = (ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0;
        composerBeautyViewImpl2.i.setVisibility(0);
        composerBeautyViewImpl2.A.notifyDataSetChanged();
        composerBeautyViewImpl2.LIZ(true);
        composerBeautyViewImpl2.E = false;
        ComposerBeautyViewImpl.LIZJ(composerBeautyViewImpl2, composerBeautyViewImpl2.C, false, false, 22);
        InterfaceC1393130mFQ interfaceC1393130mFQ = composerBeautyViewImpl2.d;
        if (interfaceC1393130mFQ != null) {
            interfaceC1393130mFQ.LJIIIZ(composerBeautyViewImpl2.F);
        }
        String simpleName = null;
        composerBeautyViewImpl2.F = null;
        InterfaceC1393520mG3 beautyOnInteractListener = ((ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0).getBeautyOnInteractListener();
        if (beautyOnInteractListener != null) {
            beautyOnInteractListener.LJFF();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.ComposerBeautyViewImpl$initAlbumView$1", "com_ss_android_ugc_aweme_tools_beauty_views_ComposerBeautyViewImpl$initAlbumView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        aCListenerS66S0100000_29.getClass();
        DraftTransManager.LIZ().LIZIZ(((ArrayList) ((DraftTransDoingScene) aCListenerS66S0100000_29.l0).g).size());
        ((DraftTransDoingScene) aCListenerS66S0100000_29.l0).LLJJL();
        DraftTransViewModel draftTransViewModelLLJJIJIIJIL = ((DraftTransDoingScene) aCListenerS66S0100000_29.l0).LLJJIJIIJIL();
        Context contextRequireSceneContext = ((DraftTransDoingScene) aCListenerS66S0100000_29.l0).requireSceneContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
        draftTransViewModelLLJJIJIIJIL.Kl1(contextRequireSceneContext);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransDoingScene$initListener$2", "com_ss_android_ugc_aweme_tools_draftui_drafttrans_ui_DraftTransDoingScene$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        StickerPreviewStatus stickerPreviewStatus;
        InterfaceC701040RVb interfaceC701040RVb;
        C1431600nFT c1431600nFT = ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).stickerPreviewViewModel;
        String simpleName = null;
        if (c1431600nFT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
            c1431600nFT = null;
        }
        C1361270lQ2 value = c1431600nFT.g.getValue();
        if (value != null) {
            stickerPreviewStatus = value.LIZ;
        } else {
            stickerPreviewStatus = null;
        }
        StickerPreviewStatus stickerPreviewStatus2 = StickerPreviewStatus.None;
        if (stickerPreviewStatus != stickerPreviewStatus2) {
            C1431600nFT c1431600nFT2 = ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).stickerPreviewViewModel;
            if (c1431600nFT2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
                c1431600nFT2 = null;
            }
            c1431600nFT2.dl1(stickerPreviewStatus2, null, MapsKt__MapsKt.emptyMap(), null);
        } else {
            StickerRenderViewModel stickerRenderViewModel = ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).stickerRenderViewModel;
            if (stickerRenderViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerRenderViewModel");
                stickerRenderViewModel = null;
            }
            ((ILiveEffectComposerManager) stickerRenderViewModel.h.getValue()).removeCurrentPanelSticker(stickerRenderViewModel.e, "ApplyStickerInterceptor");
            Sticker value2 = stickerRenderViewModel.g.getValue();
            if (value2 != null && (interfaceC701040RVb = stickerRenderViewModel.f) != null) {
                interfaceC701040RVb.LIZLLL(value2);
            }
            stickerRenderViewModel.g.setValue(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogV2$initCommonView$1", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_LiveStickerDialogV2$initCommonView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        aCListenerS66S0100000_29.getClass();
        DraftTransManager.LIZ().LJFF(((ArrayList) ((C1382360ly3) aCListenerS66S0100000_29.l0).LLJJIJIIJIL().s).size());
        ((C1382360ly3) aCListenerS66S0100000_29.l0).LLJJIJIIJIL().kl1();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ui.DraftTransStartScene$initListener$1", "com_ss_android_ugc_aweme_tools_draftui_drafttrans_ui_DraftTransStartScene$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        SlotsType slotsType;
        String currentLanguage;
        String simpleName;
        SlotsType slotsType2 = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ;
        Intrinsics.checkNotNullParameter(slotsType2, "<this>");
        int i = C1371730lgu.LIZ[slotsType2.ordinal()];
        if (i != 1) {
            if (i == 2) {
                slotsType = SlotsType.ORIGINAL;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            slotsType = SlotsType.MUSIC;
        }
        LanguageData languageData = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJLI.get(slotsType);
        if (languageData == null || (currentLanguage = languageData.getCurrentLanguage()) == null) {
            currentLanguage = "mandarin";
        }
        ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIJ.invoke(slotsType, currentLanguage);
        ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJJLIIIJJI.invoke("pending", slotsType, "switch");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initChangeSlotsBtn$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initChangeSlotsBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        SlotsType slotsType = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ;
        SlotsType slotsType2 = SlotsType.ORIGINAL;
        if (slotsType != slotsType2) {
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIJJLI.invoke(slotsType2);
            View view2 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).I.getValue();
            if (view2 != null) {
                view2.setSelected(true);
            }
            MarqueeTextView marqueeTextView = (MarqueeTextView) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).f13511J.getValue();
            if (marqueeTextView != null) {
                marqueeTextView.setMarqueeEnable(true);
            }
            View view3 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).K.getValue();
            if (view3 != null) {
                view3.setSelected(false);
            }
            MarqueeTextView marqueeTextView2 = (MarqueeTextView) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).L.getValue();
            if (marqueeTextView2 != null) {
                marqueeTextView2.setMarqueeEnable(false);
            }
            View view4 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).M.getValue();
            if (view4 != null) {
                view4.setEnabled(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIL);
            }
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJJLIIIJJI.invoke(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).Q, slotsType2, "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initChooseAudioView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initChooseAudioView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        SlotsType slotsType = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ;
        SlotsType slotsType2 = SlotsType.MUSIC;
        if (slotsType != slotsType2) {
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIJJLI.invoke(slotsType2);
            View view2 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).I.getValue();
            if (view2 != null) {
                view2.setSelected(false);
            }
            MarqueeTextView marqueeTextView = (MarqueeTextView) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).f13511J.getValue();
            if (marqueeTextView != null) {
                marqueeTextView.setMarqueeEnable(false);
            }
            View view3 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).K.getValue();
            if (view3 != null) {
                view3.setSelected(true);
            }
            MarqueeTextView marqueeTextView2 = (MarqueeTextView) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).L.getValue();
            if (marqueeTextView2 != null) {
                marqueeTextView2.setMarqueeEnable(true);
            }
            View view4 = (View) ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).M.getValue();
            if (view4 != null) {
                view4.setEnabled(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJJ);
            }
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJJLIIIJJI.invoke(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).Q, slotsType2, "click");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initChooseAudioView$3", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initChooseAudioView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        NewInfiniSubtitleScene newInfiniSubtitleScene = (NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0;
        TextStickerEditText.FillMode[] fillModeArr = NewInfiniSubtitleScene.y2;
        newInfiniSubtitleScene.LLLLLZ(false);
        NewInfiniSubtitleScene newInfiniSubtitleScene2 = (NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0;
        UtteranceWithWords utteranceWithWords = newInfiniSubtitleScene2.L0;
        String simpleName = null;
        if (utteranceWithWords != null) {
            UtteranceWithWords utteranceWithWords2 = (UtteranceWithWords) CollectionsKt___CollectionsKt.getOrNull(newInfiniSubtitleScene2.getUiStates().getState().LJII, newInfiniSubtitleScene2.H0);
            if (utteranceWithWords2 != null) {
                utteranceWithWords2.setText(utteranceWithWords.getText());
                utteranceWithWords2.setWords(utteranceWithWords.getWords());
                utteranceWithWords2.setHighlight(utteranceWithWords.getHighlight());
            }
            newInfiniSubtitleScene2.getUiActions().LJJIJIL.invoke(utteranceWithWords);
            C1372070lhS c1372070lhS = newInfiniSubtitleScene2.q;
            if (c1372070lhS == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleContentAdapter");
                c1372070lhS = null;
            }
            c1372070lhS.notifyItemChanged(newInfiniSubtitleScene2.H0);
        }
        LinearLayout linearLayout = newInfiniSubtitleScene2.f13513X;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editSingleSubtitleLayout");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
        SubtitleItemEditText subtitleItemEditText = newInfiniSubtitleScene2.f13514Y;
        if (subtitleItemEditText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("editView");
            subtitleItemEditText = null;
        }
        KeyboardUtils.dismissKeyboard(subtitleItemEditText);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initEditSingleSubtitleView$3", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initEditSingleSubtitleView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws Resources.NotFoundException {
        int iLIZLLL = ((C1G45) aCListenerS66S0100000_29.l0).LIZLLL(8);
        ViewPager viewPager = ((C1G45) aCListenerS66S0100000_29.l0).k;
        String simpleName = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        if (viewPager.getCurrentItem() == iLIZLLL) {
            C1G45 c1g45 = (C1G45) aCListenerS66S0100000_29.l0;
            final View viewInflate = LayoutInflater.from(c1g45.a).inflate(R.layout.__res_0x7f0d0617, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_desc)).setText(CameraPositionConfig.INSTANCE.getConfig().getNoticeContent());
            Context context = c1g45.a;
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LJIILIIL = new InterfaceC2260331DSi() { // from class: X.0T9f
                @Override // X.InterfaceC2260331DSi
                public final void LIZ(Dialog dialog) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                }

                @Override // X.InterfaceC2260331DSi
                public final void LIZIZ(Context context2, FrameLayout parentView) {
                    Intrinsics.checkNotNullParameter(context2, "context");
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    parentView.addView(viewInflate);
                }
            };
            c1drd.LIZIZ("知道了", new DialogInterface.OnClickListener() { // from class: X.0lkl
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            });
            CreativeStyleDialogFactory.LIZ(context, 6004, c1drd).show();
        } else {
            ViewPager viewPager2 = ((C1G45) aCListenerS66S0100000_29.l0).k;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager2 = null;
            }
            viewPager2.setCurrentItem(iLIZLLL, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.InfiniTagPanel$initViewPager$2$1$1", "com_ss_android_ugc_aweme_tools_infini_tag_InfiniTagPanel$initViewPager$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        aCListenerS66S0100000_29.getClass();
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LIZIZ(true);
        DuxBasicPanel duxBasicPanel = ((InfiniVoiceCloneComponent) aCListenerS66S0100000_29.l0).g;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        C738060SqX c738060SqX = ((InfiniVoiceCloneComponent) aCListenerS66S0100000_29.l0).f;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        c738060SqX.getClass();
        Keva keva = c738060SqX.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_shown_voice_clone_authorize_");
        sb.append(curUserId);
        keva.storeBoolean(StringBuilderCache.release(sb), true);
        ((InfiniVoiceCloneComponent) aCListenerS66S0100000_29.l0).show();
        C1G59.LIZJ(C1901220zSv.LIZIZ, "点击去录制");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS66S0100000_29.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.voi4.InfiniVoiceCloneComponent$showVoiceCloneAuthorizationPanel$recordButton$1$1", "com_ss_android_ugc_aweme_tools_infini_voiceclone_InfiniVoiceCloneComponent$showVoiceCloneAuthorizationPanel$recordButton$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        boolean zLJII;
        String json;
        C1393250mFc c1393250mFcLIZIZ;
        C1393310mFi c1393310mFi = ((EditBeautyScene) aCListenerS66S0100000_29.l0).LLJJIJIIJIL().b;
        EditPageBeautyInfo editPageBeautyInfo = c1393310mFi.LIZLLL;
        c1393310mFi.LIZJ = editPageBeautyInfo;
        if (editPageBeautyInfo != null) {
            Keva keva = C1392610mEa.LIZ;
            editPageBeautyInfo.setBeautyPanelType(C1392610mEa.LIZIZ(BeautyCategoryGender.FEMALE.getFlag()));
        }
        EditPageBeautyInfo editPageBeautyInfo2 = c1393310mFi.LIZJ;
        InternalBeautyPanel internalBeautyPanel = ((EditBeautyScene) aCListenerS66S0100000_29.l0).e;
        String simpleName = null;
        if ((internalBeautyPanel instanceof InternalBeautyPanel) && internalBeautyPanel != null && (c1393250mFcLIZIZ = internalBeautyPanel.LIZIZ()) != null) {
            zLJII = c1393250mFcLIZIZ.LJII();
        } else {
            zLJII = true;
        }
        Function1<? super String, Unit> function1 = ((EditBeautyScene) aCListenerS66S0100000_29.l0).j;
        if (function1 != null) {
            if (zLJII) {
                json = "";
            } else {
                json = GsonProtectorUtils.toJson(new Gson(), editPageBeautyInfo2);
            }
            Intrinsics.checkNotNull(json);
            function1.invoke(json);
        }
        InternalBeautyPanel internalBeautyPanel2 = ((EditBeautyScene) aCListenerS66S0100000_29.l0).e;
        if (internalBeautyPanel2 != null) {
            internalBeautyPanel2.hide();
        }
        C1393660mGH c1393660mGH = ((EditBeautyScene) aCListenerS66S0100000_29.l0).l;
        if (c1393660mGH != null) {
            c1393660mGH.LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.bea.im.EditBeautyScene$initView$2", "com_ss_android_ugc_gamora_editor_beauty_impl_EditBeautyScene$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        StickerPreviewStatus stickerPreviewStatus;
        C1431600nFT c1431600nFT = ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).stickerPreviewViewModel;
        String simpleName = null;
        if (c1431600nFT == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
            c1431600nFT = null;
        }
        C1361270lQ2 value = c1431600nFT.g.getValue();
        if (value != null) {
            stickerPreviewStatus = value.LIZ;
        } else {
            stickerPreviewStatus = null;
        }
        StickerPreviewStatus stickerPreviewStatus2 = StickerPreviewStatus.None;
        if (stickerPreviewStatus != stickerPreviewStatus2) {
            C1431600nFT c1431600nFT2 = ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).stickerPreviewViewModel;
            if (c1431600nFT2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stickerPreviewViewModel");
                c1431600nFT2 = null;
            }
            c1431600nFT2.dl1(stickerPreviewStatus2, null, MapsKt__MapsKt.emptyMap(), null);
        } else {
            ((LiveStickerDialogV2) aCListenerS66S0100000_29.l0).hide();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.LiveStickerDialogV2$initCommonView$2", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_LiveStickerDialogV2$initCommonView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1359650lNQ c1359650lNQ = (C1359650lNQ) aCListenerS66S0100000_29.l0;
        String simpleName = null;
        if (c1359650lNQ.LJIILIIL == 1) {
            EditText editText = c1359650lNQ.LJIIJ;
            if (editText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                editText = null;
            }
            c1359650lNQ.LJII(editText.getText().toString());
            c1359650lNQ.LIZ();
            c1359650lNQ.LIZLLL();
        } else {
            EditText editText2 = c1359650lNQ.LJIIJ;
            if (editText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                editText2 = null;
            }
            Editable text = editText2.getText();
            if (text != null && text.length() != 0) {
                EditText editText3 = c1359650lNQ.LJIIJ;
                if (editText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText3 = null;
                }
                editText3.setText("");
                View view2 = c1359650lNQ.LJIIJJI;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearQueryButton");
                    view2 = null;
                }
                view2.setVisibility(8);
                c1359650lNQ.LIZJ().Jg();
                c1359650lNQ.LIZJ().Kg();
                c1359650lNQ.LIZJ().I7();
            } else {
                c1359650lNQ.LJ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.mai.InfoStickerSearchPanelView$initObserver$4", "com_ss_android_ugc_tools_infosticker_view_internal_main_InfoStickerSearchPanelView$initObserver$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        C1359590lNK c1359590lNK = (C1359590lNK) aCListenerS66S0100000_29.l0;
        c1359590lNK.hide();
        c1359590lNK.LJJIIZ.onNext(new C1359570lNI(StickerViewEventType.STICKER_LOAD, StickerViewPageType.MAIN, null, null, null, 0, null, null, null, null, null, 0, null, StickerViewLoadState.CANCEL, 8188));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.main1.InfoStickerNewView$initOutsideTouch$1", "com_ss_android_ugc_tools_infosticker_view_internal_main1_InfoStickerNewView$initOutsideTouch$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        aCListenerS66S0100000_29.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SwitchFontModeDialog switchFontModeDialog = (SwitchFontModeDialog) aCListenerS66S0100000_29.l0;
            switchFontModeDialog.exitMethod = "click_close";
            C0X1W.LIZ(switchFontModeDialog);
            C11F6.a.getClass();
            C11F7.LIZ(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dialog dismiss by ");
            sb.append(((SwitchFontModeDialog) aCListenerS66S0100000_29.l0).exitMethod);
            ALog.i("LargeFontModeDialog", StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS66S0100000_29.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.di.SwitchFontModeDialog$initView$1", "com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String simpleName;
        aCListenerS66S0100000_29.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            SwitchFontModeDialog switchFontModeDialog = (SwitchFontModeDialog) aCListenerS66S0100000_29.l0;
            switchFontModeDialog.exitMethod = "get_it";
            C0X1W.LIZ(switchFontModeDialog);
            C11F6.a.getClass();
            C11F7.LIZ(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Dialog dismiss by ");
            sb.append(((SwitchFontModeDialog) aCListenerS66S0100000_29.l0).exitMethod);
            ALog.i("LargeFontModeDialog", StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS66S0100000_29.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.di.SwitchFontModeDialog$initView$3", "com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1372310lhq c1372310lhq = ((SubtitleEditLayout) aCListenerS66S0100000_29.l0).g;
        String simpleName = null;
        if (c1372310lhq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq = null;
        }
        c1372310lhq.LLLLIL();
        SubtitleEditLayout subtitleEditLayout = (SubtitleEditLayout) aCListenerS66S0100000_29.l0;
        InterfaceC1372250lhk interfaceC1372250lhk = subtitleEditLayout.h;
        if (interfaceC1372250lhk != null) {
            C1372310lhq c1372310lhq2 = subtitleEditLayout.g;
            if (c1372310lhq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
                c1372310lhq2 = null;
            }
            interfaceC1372250lhk.LIZLLL(c1372310lhq2.a);
        }
        ((SubtitleEditLayout) aCListenerS66S0100000_29.l0).LIZIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleEditLayout$initView$2", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleEditLayout$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String roomId;
        String strLIZ;
        ServerRoom serverRoom;
        ((FeedShareInterPanelContainer) aCListenerS66S0100000_29.l0).LJIILL();
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = ((FeedShareInterPanelContainer) aCListenerS66S0100000_29.l0).LJJIJL;
        String simpleName = null;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrFeedShareSceneManager.a.getClass();
        FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
        if (feedShareDataItemModel != null) {
            strLIZ = feedShareDataItemModel.LIZ();
        } else {
            strLIZ = null;
        }
        C1817500xHt.LJIIIZ(roomId, "vertical", strLIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.FeedShareInterPanelContainer$findView$1", "com_bytedance_android_xr_fusion_FeedShareInterPanelContainer$findView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String roomId;
        String strLIZ;
        ServerRoom serverRoom;
        ((C1810960x7L) aCListenerS66S0100000_29.l0).LJIILL();
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = ((C1810960x7L) aCListenerS66S0100000_29.l0).LJJIIZ;
        String simpleName = null;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        XrFeedShareSceneManager.a.getClass();
        FeedShareDataItemModel feedShareDataItemModel = XrFeedShareSceneManager.u;
        if (feedShareDataItemModel != null) {
            strLIZ = feedShareDataItemModel.LIZ();
        } else {
            strLIZ = null;
        }
        C1817500xHt.LJIIIZ(roomId, "vertical", strLIZ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.ChatInterPanelContainer$findView$1", "com_bytedance_android_xr_fusion_ChatInterPanelContainer$findView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void onClick$74(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1367060lZN c1367060lZN = (C1367060lZN) aCListenerS66S0100000_29.l0;
        int adapterPosition = c1367060lZN.getAdapterPosition();
        if (adapterPosition != -1) {
            FilterBean filterBean = (FilterBean) c1367060lZN.e.f3277m.get(adapterPosition);
            boolean zLJIIJJI = C0SYF.LJIIJJI(filterBean, c1367060lZN.e.u);
            if (!zLJIIJJI) {
                c1367060lZN.e.u.LJIIZILJ(filterBean);
            }
            C1367070lZO c1367070lZO = c1367060lZN.e;
            InterfaceC1367120lZT interfaceC1367120lZT = c1367070lZO.q;
            if (interfaceC1367120lZT != null) {
                FilterBean filterBean2 = (FilterBean) c1367070lZO.f3277m.get(adapterPosition);
                C1367070lZO c1367070lZO2 = c1367060lZN.e;
                for (int i = 0; i <= adapterPosition; i++) {
                    TextUtils.equals(((FilterBean) c1367070lZO2.f3277m.get(i)).getName(), "LINE");
                }
                c1367070lZO2.getClass();
                C1367150lZW c1367150lZW = ((C1367100lZR) interfaceC1367120lZT).LIZ;
                if (zLJIIJJI) {
                    c1367150lZW.l = null;
                    C505910Jly.Zk1(c1367150lZW.e, filterBean2);
                } else {
                    c1367150lZW.l = filterBean2;
                    C505910Jly c505910Jly = (C505910Jly) ViewModelProviders.of(c1367150lZW.e).get(C505910Jly.class);
                    if (c505910Jly.c == null) {
                        c505910Jly.c = new MutableLiveData<>();
                    }
                    c505910Jly.c.postValue(filterBean2);
                }
            }
            c1367060lZN.b.LJIIJJI(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$16(Y.ACListenerS66S0100000_29 r10, android.view.View r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS66S0100000_29.LIZ$16(Y.ACListenerS66S0100000_29, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$17(Y.ACListenerS66S0100000_29 r5, android.view.View r6) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS66S0100000_29.LIZ$17(Y.ACListenerS66S0100000_29, android.view.View):void");
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [X.0lS8, X.0lTB, android.view.View] */
    public static void LIZ$18(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ViewParent parent;
        C2194581Ao1 current;
        PageContext pageContextLJIILIIL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        ViewParent parent2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        aCListenerS66S0100000_29.getClass();
        C2194581Ao1 c2194581Ao1 = ((C1362630lSE) aCListenerS66S0100000_29.l0).LIZIZ;
        String simpleName = null;
        if (!(c2194581Ao1 instanceof C2194521Anv)) {
            c2194581Ao1 = null;
        }
        if (!C2193281Alv.LIZJ(c2194581Ao1)) {
            C1362630lSE c1362630lSE = (C1362630lSE) aCListenerS66S0100000_29.l0;
            C1362570lS8 c1362570lS8 = c1362630lSE.LJII;
            if (c1362570lS8 != null) {
                parent = c1362570lS8.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, c1362630lSE.LJII);
            }
            if (c1362630lSE.LJII == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, c1362630lSE.LJFF.LJIJJLI);
                c1362630lSE.LJIIIIZZ = layoutParams;
                layoutParams.topMargin = c1362630lSE.LJFF.LJIJI;
                final Context context = c1362630lSE.LIZ;
                ?? r4 = new AbstractC1363220lTB(context) { // from class: X.0lS8
                    @Override // X.AbstractC1363220lTB
                    public Class<? extends C1363190lT8> getViewModelClass() {
                        return C1362610lSC.class;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.AbstractC1363220lTB, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.longl.MDLongLyricsView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_longl_MDLongLyricsView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.AbstractC1363220lTB, X.InterfaceC1362530lS4
                    public void setConfig(C1362470lRy config) {
                        ViewGroup.LayoutParams layoutParams2;
                        Intrinsics.checkNotNullParameter(config, "config");
                        super.setConfig(config);
                        getLayoutParams().height = config.LIZJ();
                        InterceptorRecyclerView mLyricsRlv = getMLyricsRlv();
                        if (mLyricsRlv != null && (layoutParams2 = mLyricsRlv.getLayoutParams()) != null) {
                            layoutParams2.height = config.LIZJ();
                        }
                    }

                    @Override // android.view.View
                    public final void onConfigurationChanged(Configuration configuration) {
                        final int iIntValue;
                        super.onConfigurationChanged(configuration);
                        C1362470lRy mConfig = getMConfig();
                        Intrinsics.checkNotNull(mConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playpage.playerview.common.lyrics.config.LongLyricsConfig");
                        ((C1362620lSD) mConfig).LJIILJJIL();
                        setConfig(getMConfig());
                        Integer mCurIndicateIndex = getMCurIndicateIndex();
                        if (mCurIndicateIndex != null) {
                            iIntValue = mCurIndicateIndex.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        final InterceptorRecyclerView mLyricsRlv = getMLyricsRlv();
                        if (mLyricsRlv != null) {
                            RecyclerView.Adapter adapter = mLyricsRlv.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemChanged(0);
                                adapter.notifyItemChanged(adapter.getItemCount() - 1);
                            }
                            TimonTransmit.android_view_View_post(mLyricsRlv, new Runnable() { // from class: X.0lS9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Integer numLJ = LJ(iIntValue);
                                    if (numLJ != null) {
                                        mLyricsRlv.scrollBy(0, numLJ.intValue());
                                    }
                                }
                            });
                        }
                    }

                    @Override // X.AbstractC1363220lTB
                    public final Integer LJ(int i) {
                        ArrayList<C1362540lS5> arrayList;
                        RecyclerView.LayoutManager layoutManager;
                        LinearLayoutManager linearLayoutManager;
                        View viewFindViewByPosition;
                        int i2;
                        int iLJ = getMConfig().LJ();
                        C1362500lS1 mAdapter = getMAdapter();
                        if (mAdapter != null && (arrayList = mAdapter.c) != null) {
                            InterceptorRecyclerView mLyricsRlv = getMLyricsRlv();
                            if (mLyricsRlv != null) {
                                layoutManager = mLyricsRlv.getLayoutManager();
                            } else {
                                layoutManager = null;
                            }
                            if (!(layoutManager instanceof LinearLayoutManager) || (linearLayoutManager = (LinearLayoutManager) layoutManager) == null) {
                                return null;
                            }
                            int iLIZLLL = (int) (iLJ + (getMConfig().LIZLLL() * 0.5f));
                            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            if (iFindFirstVisibleItemPosition >= arrayList.size() || i >= arrayList.size() || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition)) == null) {
                                return null;
                            }
                            int iAbs = Math.abs(viewFindViewByPosition.getTop());
                            int i3 = 0;
                            if (iFindFirstVisibleItemPosition > 0) {
                                List<C1362540lS5> listSubList = arrayList.subList(0, iFindFirstVisibleItemPosition);
                                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                                Iterator<T> it = listSubList.iterator();
                                while (it.hasNext()) {
                                    iAbs += ((C1362540lS5) it.next()).LIZJ;
                                }
                            }
                            int i4 = iAbs + iLIZLLL;
                            if (i > 0) {
                                List<C1362540lS5> listSubList2 = arrayList.subList(0, i + 1);
                                Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
                                int i5 = 0;
                                for (Object obj : listSubList2) {
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    C1362540lS5 c1362540lS5 = (C1362540lS5) obj;
                                    if (i5 == i) {
                                        i2 = (int) (c1362540lS5.LIZJ / 2.0f);
                                    } else {
                                        i2 = c1362540lS5.LIZJ;
                                    }
                                    i3 += i2;
                                    i5 = i6;
                                }
                            }
                            return Integer.valueOf(i3 - i4);
                        }
                        return null;
                    }
                };
                c1362630lSE.LJII = r4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, c1362630lSE.LJIIIIZZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r4, new ACListenerS66S0100000_29(c1362630lSE, 23));
                r4.setItemClickListener(new ACListenerS66S0100000_29(c1362630lSE, 24));
            }
            C1362570lS8 c1362570lS82 = c1362630lSE.LJII;
            if (c1362570lS82 != null) {
                InterfaceC2193541AmL interfaceC2193541AmL = c1362630lSE.LIZJ;
                if (interfaceC2193541AmL != null) {
                    c1362570lS82.setPlayPage(interfaceC2193541AmL);
                }
                c1362630lSE.LJFF.LJIILJJIL();
                c1362570lS82.setConfig(c1362630lSE.LJFF);
                View view2 = c1362630lSE.LIZLLL;
                if (view2 != null) {
                    parent2 = view2.getParent();
                } else {
                    parent2 = null;
                }
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    viewGroup.addView(c1362570lS82);
                }
                c1362570lS82.setDataSource(c1362630lSE.LIZIZ);
            }
            c1362630lSE.LIZ(c1362630lSE.LJII, c1362630lSE.LJI);
            InterfaceC2193541AmL interfaceC2193541AmL2 = c1362630lSE.LIZJ;
            if (interfaceC2193541AmL2 != null && (abstractC2194381AnhLJLLLL = interfaceC2193541AmL2.LJLLLL()) != null) {
                current = abstractC2194381AnhLJLLLL.getCurrent();
            } else {
                current = null;
            }
            if ((current instanceof C2194521Anv) && current != null) {
                InterfaceC2193541AmL interfaceC2193541AmL3 = c1362630lSE.LIZJ;
                if (interfaceC2193541AmL3 != null) {
                    pageContextLJIILIIL = interfaceC2193541AmL3.LJIILIIL();
                } else {
                    pageContextLJIILIIL = null;
                }
                HashMap mapLJ = MusicLoggerUtil.LJ(pageContextLJIILIIL, current);
                mapLJ.put("page", "dsp");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("view_lyrics", mapLJ, "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDspLongLyricsShow", "(Lcom/ss/android/ugc/aweme/player/player/PageContext;Lcom/ss/android/ugc/aweme/dsp/playerservice/datasource/MDDataSource;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.com.lyr1.LyricsManager$init$1$1", "com_ss_android_ugc_aweme_dsp_playpage_playerview_common_lyrics_LyricsManager$init$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1377430lq6 c1377430lq6 = ((C1377580lqL) aCListenerS66S0100000_29.l0).LJ;
        if (c1377430lq6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1377430lq6 = null;
        }
        Intrinsics.checkNotNull(view);
        c1377430lq6.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c1377430lq6.Yk1();
        C1377470lqA c1377470lqA = c1377430lq6.j;
        if (c1377470lqA != null) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = view.getContext();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZLLL = c1377470lqA.LIZ;
            c0lkr.LIZIZ = c1377470lqA.LIZIZ;
            c0lkr.LJI = "online_board";
            c0lkr.LJII = "click_online_board_keyboard";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setAutoFocus(true);
            c0lkr.LJIIIIZZ = businessExtra;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c1377430lq6.i);
            c0lkr.LIZIZ(linkedHashMap);
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
            c1377430lq6.c.setValue(new Object());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS66S0100000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.pa.InteractivePanel$observeUiState$1", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_panel_InteractivePanel$observeUiState$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String str;
        aCListenerS66S0100000_29.getClass();
        view.setBackgroundResource(R.drawable.__res_0x7f080c06);
        Context context = ((LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String stringValue = SettingsManager.getInstance().getStringValue("live_add_goods_scheme", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Fmerch_picking%2Findex.html%3Ffrom_live_sticker%3D1%26intercept_back%3D1%26from_picked%3D0&hide_nav_bar=1&trans_status_bar=0&web_bg_color=ffffffff&hide_loading=0&forbid_right_back=1&status_bar_bg_color=white&status_bar_color=black");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LiveCDDatePickerDialog liveCDDatePickerDialog = (LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0;
        String eventName = liveCDDatePickerDialog.xBridgeEventName;
        ShortVideoContext shortVideoContext = liveCDDatePickerDialog.editModel;
        List<Long> promotionsIds = liveCDDatePickerDialog.currentDatePickerDialogData.LJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(promotionsIds, "promotionsIds");
        HashMap map = (HashMap) LiveNoticeEconomyMobUtil.LIZIZ(Uri.parse(stringValue));
        if (map.containsKey("url")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C443340HJx.LIZ(stringValue));
            sb.append('?');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("user_key=");
            sb2.append(eventName);
            String strRelease2 = StringBuilderCache.release(sb2);
            String str2 = null;
            if (shortVideoContext != null) {
                str = shortVideoContext.C1;
                str2 = shortVideoContext.F;
            } else {
                str = null;
            }
            String strLJIILJJIL = LiveNoticeEconomyMobUtil.LJIILJJIL(str, str2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((String) map.get("url"));
            String str3 = (String) map.get("url");
            if (str3 == null) {
                str3 = "";
            }
            sb3.append(LiveNoticeEconomyMobUtil.LIZ(str3));
            map.put("url", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) map.get("url"));
            sb4.append("enter_from=trailer_prop");
            sb4.append('&');
            sb4.append(strRelease2);
            sb4.append('&');
            sb4.append(strLJIILJJIL);
            map.put("url", StringBuilderCache.release(sb4));
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append((String) entry.getKey());
                sb5.append('=');
                sb5.append(Uri.encode((String) entry.getValue()));
                sb5.append('&');
                strRelease = StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append(LiveNoticeEconomyMobUtil.LJIILL(promotionsIds));
            stringValue = StringBuilderCache.release(sb6);
        }
        C1366790lYw.LIZ(context, stringValue);
        LiveNoticeEconomyMobUtil.LIZJ(((LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).editModel, "store");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS66S0100000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.dat58.LiveCDDatePickerDialog$initProductNoticeView$2", "com_ss_android_ugc_aweme_livenoticesticker_widget_datepicker_LiveCDDatePickerDialog$initProductNoticeView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ForecastItem forecastItem;
        String str;
        String str2;
        LiveCDNumberPicker liveCDNumberPicker = ((ProductNoticePickerDialog) aCListenerS66S0100000_29.l0).productNoticePicker;
        String simpleName = null;
        if (liveCDNumberPicker != null) {
            int currentPosition = liveCDNumberPicker.getCurrentPosition();
            ProductNoticePickerDialog productNoticePickerDialog = (ProductNoticePickerDialog) aCListenerS66S0100000_29.l0;
            List<ForecastItem> appointmentList = productNoticePickerDialog.appointmentList.getAppointmentList();
            if (appointmentList != null && (forecastItem = appointmentList.get(currentPosition)) != null) {
                Context context = productNoticePickerDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String stringValue = SettingsManager.getInstance().getStringValue("live_show_appointment_goods_scheme", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Frelating_promotion%2Findex.html&hide_nav_bar=1&trans_status_bar=0&web_bg_color=ffffffff&hide_loading=0&status_bar_bg_color=white&status_bar_color=black");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                String eventName = productNoticePickerDialog.xBridgeEventName;
                String forecastId = forecastItem.getForecastId();
                String str3 = "";
                if (forecastId == null) {
                    forecastId = "";
                }
                ShortVideoContext shortVideoContext = productNoticePickerDialog.editModel;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                HashMap map = (HashMap) LiveNoticeEconomyMobUtil.LIZIZ(Uri.parse(stringValue));
                if (map.containsKey("url")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C443340HJx.LIZ(stringValue));
                    sb.append('?');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user_key=");
                    sb2.append(eventName);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("appointment_id=");
                    sb3.append(forecastId);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    if (shortVideoContext != null) {
                        str = shortVideoContext.C1;
                        str2 = shortVideoContext.F;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    String strLJIILJJIL = LiveNoticeEconomyMobUtil.LJIILJJIL(str, str2);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((String) map.get("url"));
                    String str4 = (String) map.get("url");
                    if (str4 != null) {
                        str3 = str4;
                    }
                    sb4.append(LiveNoticeEconomyMobUtil.LIZ(str3));
                    map.put("url", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) map.get("url"));
                    sb5.append("enter_from=trailer_prop");
                    sb5.append('&');
                    sb5.append(strRelease2);
                    sb5.append('&');
                    sb5.append(strRelease3);
                    sb5.append('&');
                    sb5.append(strLJIILJJIL);
                    map.put("url", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append("url=");
                    sb6.append(Uri.encode((String) map.get("url")));
                    stringValue = StringBuilderCache.release(sb6);
                    map.remove("url");
                    for (Map.Entry entry : map.entrySet()) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(stringValue);
                        sb7.append('&');
                        sb7.append((String) entry.getKey());
                        sb7.append('=');
                        sb7.append(Uri.encode((String) entry.getValue()));
                        stringValue = StringBuilderCache.release(sb7);
                    }
                }
                C1366790lYw.LIZ(context, stringValue);
                InterfaceC1399770mQ8 callback = productNoticePickerDialog.getCallback();
                if (callback != null) {
                    callback.LIZ(forecastItem.getLiveStartTime() * 1000);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(System.currentTimeMillis());
                sb8.append(",2,");
                sb8.append(aCListenerS66S0100000_29.toString());
                sb8.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb8.append(simpleName);
                sb8.append(',');
                sb8.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb8.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.livenoticesticker.w.productnoticepicker.ProductNoticePickerDialog$initView$1", "com_ss_android_ugc_aweme_livenoticesticker_widget_productnoticepicker_ProductNoticePickerDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C2193431AmA c2193431AmA;
        C2193431AmA c2193431AmA2;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        Object objCreateFailure;
        MutableLiveData<C2193331Am0> mutableLiveData;
        C2193331Am0 value;
        TrackPlayable trackPlayable;
        final C2193411Am8 c2193411Am8 = (C2193411Am8) aCListenerS66S0100000_29.l0;
        Intrinsics.checkNotNull(view);
        String simpleName = null;
        if (!c2193411Am8.LJII && (((c2193431AmA = (C2193431AmA) c2193411Am8.LIZJ) == null || (trackPlayable = c2193431AmA.e) == null || !C2194531Anw.LJIIZILJ(trackPlayable)) && ((c2193431AmA2 = (C2193431AmA) c2193411Am8.LIZJ) == null || (mutableLiveData = c2193431AmA2.d) == null || (value = mutableLiveData.getValue()) == null || value.LJ))) {
            if (!AccountProxyService.userService().isLogin()) {
                Toast toast = DuxToast.lastShownToast.get();
                if (toast != null) {
                    toast.cancel();
                }
                try {
                    objCreateFailure = view.getContext().getResources().getString(R.string.__res_0x7f115bfd);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min7.vie3.lyr1.lon6.col.lon7", "hclcol1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                String str = (String) objCreateFailure;
                if (str != null) {
                    DuxToast.showText(view.getContext(), str);
                }
            } else {
                final boolean z = !c2193411Am8.LJFF;
                if (z) {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(c2193411Am8.LJ, "scaleX", 1.0f, 0.7f, 1.1f, 1.0f);
                } else {
                    objectAnimatorOfFloat = ObjectAnimator.ofFloat(c2193411Am8.LJ, "scaleX", 1.0f, 1.1f, 0.7f, 1.0f);
                }
                if (z) {
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c2193411Am8.LJ, "scaleY", 1.0f, 0.7f, 1.1f, 1.0f);
                } else {
                    objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c2193411Am8.LJ, "scaleY", 1.0f, 1.1f, 0.7f, 1.0f);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.collect.LongLyricCollectAndMoreDelegate$getCollectViewAnimation$1$1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        c2193411Am8.LJII = false;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        c2193411Am8.LJII = true;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        C2193331Am0 value2;
                        int i;
                        PageContext pageContext;
                        String string;
                        Object objLJIILIIL;
                        String str2;
                        AbstractC2194381Anh abstractC2194381Anh;
                        String str3;
                        PageContext pageContext2;
                        MDPageKey mDPageKey;
                        MiniLunaPlayParams miniLunaPlayParams;
                        MiniLunaPlayParams miniLunaPlayParams2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (!z) {
                            ImageView imageView = c2193411Am8.LJ;
                            if (imageView != null) {
                                imageView.setImageResource(R.drawable.__res_0x7f084563);
                            }
                        } else {
                            ImageView imageView2 = c2193411Am8.LJ;
                            if (imageView2 != null) {
                                imageView2.setImageResource(R.drawable.__res_0x7f08455f);
                            }
                        }
                        final C2193411Am8 c2193411Am82 = c2193411Am8;
                        C2193431AmA c2193431AmA3 = (C2193431AmA) c2193411Am82.LIZJ;
                        if (c2193431AmA3 != null) {
                            final boolean z2 = z;
                            Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.collect.LongLyricCollectAndMoreDelegate$getCollectViewAnimation$1$1$onAnimationEnd$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                                    boolean zBooleanValue = bool.booleanValue();
                                    boolean zBooleanValue2 = bool2.booleanValue();
                                    if (zBooleanValue) {
                                        if (z2 && zBooleanValue2 && c2193411Am82.LIZIZ.getContext() != null) {
                                            CollectionToastManager.LIZ.getValue().getClass();
                                            CollectionToastManager.LIZ();
                                        }
                                    } else if (!z2) {
                                        ImageView imageView3 = c2193411Am82.LJ;
                                        if (imageView3 != null) {
                                            imageView3.setImageResource(R.drawable.__res_0x7f084563);
                                        }
                                    } else {
                                        ImageView imageView4 = c2193411Am82.LJ;
                                        if (imageView4 != null) {
                                            imageView4.setImageResource(R.drawable.__res_0x7f08455f);
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            };
                            TrackPlayable trackPlayable2 = c2193431AmA3.e;
                            if (trackPlayable2 != null && (value2 = c2193431AmA3.d.getValue()) != null) {
                                boolean z3 = value2.LIZIZ;
                                if (z3) {
                                    i = value2.LIZJ - 1;
                                } else {
                                    i = value2.LIZJ + 1;
                                }
                                C2193331Am0 c2193331Am0 = new C2193331Am0(true, !z3, i, 1.0f, true, trackPlayable2);
                                AbstractC2194381Anh abstractC2194381Anh2 = c2193431AmA3.c;
                                SongListPlaylist songListPlaylist = null;
                                if (abstractC2194381Anh2 != null) {
                                    pageContext = abstractC2194381Anh2.b;
                                } else {
                                    pageContext = null;
                                }
                                MiniLunaCommonParams miniLunaCommonParamsLIZ = C2189291AfU.LIZ(pageContext, DspType.MINI);
                                HashMap map = new HashMap();
                                map.put("group_type", C2194531Anw.LJ(trackPlayable2));
                                map.put("group_id", trackPlayable2.getPlayId());
                                map.put("song_id", trackPlayable2.getOriginalID());
                                map.put("media_type", C2194531Anw.LJII(trackPlayable2).getServerValue());
                                map.put("collect_type", "click_heart_from_player");
                                String strLJI = C2194531Anw.LJI(trackPlayable2);
                                String str4 = "";
                                if (strLJI == null) {
                                    strLJI = "";
                                }
                                map.put("lyric_type", strLJI);
                                Integer numLJFF = C2194531Anw.LJFF(trackPlayable2);
                                if (numLJFF == null || (string = numLJFF.toString()) == null) {
                                    string = "";
                                }
                                map.put("with_translation", string);
                                AbstractC2194381Anh abstractC2194381Anh3 = c2193431AmA3.c;
                                if (abstractC2194381Anh3 != null) {
                                    objLJIILIIL = abstractC2194381Anh3.LJIILIIL();
                                } else {
                                    objLJIILIIL = null;
                                }
                                if ((objLJIILIIL instanceof SongListPlaylist) && (songListPlaylist = (SongListPlaylist) objLJIILIIL) != null) {
                                    str2 = "playlist";
                                } else {
                                    str2 = "user";
                                }
                                map.put("from_group_type", str2);
                                if ((songListPlaylist == null || (str3 = songListPlaylist.LJIILIIL) == null) && ((abstractC2194381Anh = c2193431AmA3.c) == null || (pageContext2 = abstractC2194381Anh.b) == null || (mDPageKey = pageContext2.b) == null || (str3 = C2191621AjF.LIZJ(mDPageKey).LIZLLL) == null)) {
                                    str3 = "";
                                }
                                map.put("from_group_id", str3);
                                String requestId = value2.LJFF.getRequestId();
                                if (requestId != null) {
                                    str4 = requestId;
                                }
                                map.put("request_id", str4);
                                c2193431AmA3.d.postValue(c2193331Am0);
                                if (z3) {
                                    AbstractC2194381Anh abstractC2194381Anh4 = c2193431AmA3.c;
                                    if (abstractC2194381Anh4 == null || (miniLunaPlayParams2 = abstractC2194381Anh4.LJIIJJI()) == null) {
                                        miniLunaPlayParams2 = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
                                    }
                                    MiniLunaLoggerUtil.LJI(miniLunaCommonParamsLIZ, miniLunaPlayParams2, new HashMap());
                                    C2194531Anw.LJIL(trackPlayable2, new ALambdaS148S0400000_29(miniLunaCommonParamsLIZ, (MiniLunaCommonParams) c2193431AmA3, (C2193431AmA) map, (HashMap<String, String>) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 3), new ALambdaS107S0400000_29(miniLunaCommonParamsLIZ, (MiniLunaCommonParams) c2193431AmA3, (C2193431AmA) map, (HashMap<String, String>) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 6), 2);
                                } else {
                                    AbstractC2194381Anh abstractC2194381Anh5 = c2193431AmA3.c;
                                    if (abstractC2194381Anh5 == null || (miniLunaPlayParams = abstractC2194381Anh5.LJIIJJI()) == null) {
                                        miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
                                    }
                                    MiniLunaLoggerUtil.LJIIIIZZ(miniLunaCommonParamsLIZ, miniLunaPlayParams, new HashMap());
                                    C2194531Anw.LIZ(trackPlayable2, new ALambdaS59S0500000_29(miniLunaCommonParamsLIZ, (MiniLunaCommonParams) c2193431AmA3, (C2193431AmA) map, (HashMap<String, String>) trackPlayable2, (TrackPlayable) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 1), new ALambdaS107S0400000_29(miniLunaCommonParamsLIZ, (MiniLunaCommonParams) c2193431AmA3, (C2193431AmA) map, (HashMap<String, String>) function2, (Function2<? super Boolean, ? super Boolean, Unit>) 7), 6);
                                }
                            }
                        }
                        c2193411Am8.LJII = false;
                    }
                });
                animatorSet.setDuration(400L);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                c2193411Am8.LJIIIIZZ = animatorSet;
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LongLyricCollectAndMoreDelegate_playCollectAnimation");
                transmitHandler.post(new Runnable() { // from class: X.0lTs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AnimatorSet animatorSet2 = c2193411Am8.LJIIIIZZ;
                        if (animatorSet2 != null) {
                            animatorSet2.start();
                        }
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.lyr1.lon6.col.LongLyricCollectAndMoreDelegate$initCollectView$1", "com_ss_android_ugc_aweme_minilunaplayer_views_lyrics_longlyrics_collect_LongLyricCollectAndMoreDelegate$initCollectView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        aCListenerS66S0100000_29.getClass();
        view.setBackgroundResource(R.drawable.__res_0x7f080c05);
        Context context = ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String stringValue = SettingsManager.getInstance().getStringValue("live_add_goods_scheme", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Fmerch_picking%2Findex.html%3Ffrom_live_sticker%3D1%26intercept_back%3D1%26from_picked%3D0&hide_nav_bar=1&trans_status_bar=0&web_bg_color=ffffffff&hide_loading=0&forbid_right_back=1&status_bar_bg_color=white&status_bar_color=black");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog liveCDDatePickerDialog = (com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0;
        String eventName = liveCDDatePickerDialog.xBridgeEventName;
        String stickerID = liveCDDatePickerDialog.getStickerID();
        String creationID = ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).getCreationID();
        List<Long> promotionsIds = ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).currentDatePickerDialogData.LJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(promotionsIds, "promotionsIds");
        HashMap map = (HashMap) LiveNoticeEconomyMobUtil.LIZIZ(Uri.parse(stringValue));
        if (map.containsKey("url")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C443340HJx.LIZ(stringValue));
            sb.append('?');
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("user_key=");
            sb2.append(eventName);
            String strRelease2 = StringBuilderCache.release(sb2);
            String strLJIILJJIL = LiveNoticeEconomyMobUtil.LJIILJJIL(stickerID, creationID);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((String) map.get("url"));
            String str = (String) map.get("url");
            if (str == null) {
                str = "";
            }
            sb3.append(LiveNoticeEconomyMobUtil.LIZ(str));
            map.put("url", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) map.get("url"));
            sb4.append("enter_from=trailer_prop");
            sb4.append('&');
            sb4.append(strRelease2);
            sb4.append('&');
            sb4.append(strLJIILJJIL);
            map.put("url", StringBuilderCache.release(sb4));
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append((String) entry.getKey());
                sb5.append('=');
                sb5.append(Uri.encode((String) entry.getValue()));
                sb5.append('&');
                strRelease = StringBuilderCache.release(sb5);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease);
            sb6.append(LiveNoticeEconomyMobUtil.LJIILL(promotionsIds));
            stringValue = StringBuilderCache.release(sb6);
        }
        C1366790lYw.LIZ(context, stringValue);
        LiveNoticeEconomyMobUtil.LIZLLL(((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).getStickerID(), ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDDatePickerDialog) aCListenerS66S0100000_29.l0).getCreationID(), "store");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS66S0100000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.dat58.LiveCDDatePickerDialog$initProductNoticeView$2", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_datepicker_LiveCDDatePickerDialog$initProductNoticeView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ForecastItem forecastItem;
        com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.datepicker.LiveCDNumberPicker liveCDNumberPicker = ((com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker.ProductNoticePickerDialog) aCListenerS66S0100000_29.l0).productNoticePicker;
        String simpleName = null;
        if (liveCDNumberPicker != null) {
            int currentPosition = liveCDNumberPicker.getCurrentPosition();
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker.ProductNoticePickerDialog productNoticePickerDialog = (com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.livenotice.productnoticepicker.ProductNoticePickerDialog) aCListenerS66S0100000_29.l0;
            List<ForecastItem> appointmentList = productNoticePickerDialog.appointmentList.getAppointmentList();
            if (appointmentList != null && (forecastItem = appointmentList.get(currentPosition)) != null) {
                Context context = productNoticePickerDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String stringValue = SettingsManager.getInstance().getStringValue("live_show_appointment_goods_scheme", "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Flf-webcast-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F10181%2Fgecko%2Fresource%2Fecom_webcast_legacy_aweme%2Fhtml%2Fpages%2Frelating_promotion%2Findex.html&hide_nav_bar=1&trans_status_bar=0&web_bg_color=ffffffff&hide_loading=0&status_bar_bg_color=white&status_bar_color=black");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                String eventName = productNoticePickerDialog.xBridgeEventName;
                String forecastId = forecastItem.getForecastId();
                String str = "";
                if (forecastId == null) {
                    forecastId = "";
                }
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                HashMap map = (HashMap) LiveNoticeEconomyMobUtil.LIZIZ(Uri.parse(stringValue));
                if (map.containsKey("url")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C443340HJx.LIZ(stringValue));
                    sb.append('?');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("user_key=");
                    sb2.append(eventName);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("appointment_id=");
                    sb3.append(forecastId);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    String strLJIILJJIL = LiveNoticeEconomyMobUtil.LJIILJJIL(null, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((String) map.get("url"));
                    String str2 = (String) map.get("url");
                    if (str2 != null) {
                        str = str2;
                    }
                    sb4.append(LiveNoticeEconomyMobUtil.LIZ(str));
                    map.put("url", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) map.get("url"));
                    sb5.append("enter_from=trailer_prop");
                    sb5.append('&');
                    sb5.append(strRelease2);
                    sb5.append('&');
                    sb5.append(strRelease3);
                    sb5.append('&');
                    sb5.append(strLJIILJJIL);
                    map.put("url", StringBuilderCache.release(sb5));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease);
                    sb6.append("url=");
                    sb6.append(Uri.encode((String) map.get("url")));
                    stringValue = StringBuilderCache.release(sb6);
                    map.remove("url");
                    for (Map.Entry entry : map.entrySet()) {
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(stringValue);
                        sb7.append('&');
                        sb7.append((String) entry.getKey());
                        sb7.append('=');
                        sb7.append(Uri.encode((String) entry.getValue()));
                        stringValue = StringBuilderCache.release(sb7);
                    }
                }
                C1366790lYw.LIZ(context, stringValue);
                InterfaceC1399780mQ9 callback = productNoticePickerDialog.getCallback();
                if (callback != null) {
                    callback.LIZ(forecastItem.getLiveStartTime() * 1000);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(System.currentTimeMillis());
                sb8.append(",2,");
                sb8.append(aCListenerS66S0100000_29.toString());
                sb8.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb8.append(simpleName);
                sb8.append(',');
                sb8.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb8.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.int3.liv570.productnoticepicker.ProductNoticePickerDialog$initView$1", "com_ss_android_ugc_aweme_shortvideo_edit_infosticker_interact_livenotice_productnoticepicker_ProductNoticePickerDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        ComposerBeauty next;
        ComposerBeauty next2;
        String simpleName = null;
        if (((ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0).getSource().LJJJJIZL().getUseResetAll()) {
            InterfaceC1393520mG3 beautyOnInteractListener = ((ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0).getBeautyOnInteractListener();
            if (beautyOnInteractListener != null) {
                beautyOnInteractListener.LJIIIZ();
            }
            ComposerBeautyViewImpl composerBeautyViewImpl = (ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0;
            final C1393200mFX c1393200mFX = composerBeautyViewImpl.I;
            Context context = composerBeautyViewImpl.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1393200mFX.getClass();
            c1393200mFX.LIZIZ.getViewConfig().getClass();
            C1393800mGV c1393800mGV = new C1393800mGV();
            c1393800mGV.LIZ = context;
            String string = context.getString(R.string.__res_0x7f110cfa);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1393800mGV.LIZIZ = string;
            String string2 = context.getString(R.string.__res_0x7f110cf7);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            c1393800mGV.LIZJ = string2;
            String string3 = context.getString(R.string.__res_0x7f110cf8);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            c1393800mGV.LIZLLL = string3;
            String string4 = context.getString(R.string.__res_0x7f110cf9);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            c1393800mGV.LJ = string4;
            c1393800mGV.LJFF = new InterfaceC290640BKp() { // from class: X.0mG5
                @Override // X.InterfaceC290640BKp
                public final void LIZ() {
                    InterfaceC1393520mG3 beautyOnInteractListener2 = c1393200mFX.LIZIZ.getBeautyOnInteractListener();
                    if (beautyOnInteractListener2 != null) {
                        beautyOnInteractListener2.LJIIJ();
                    }
                    InterfaceC1393130mFQ beautyBuried = c1393200mFX.LIZIZ.getBeautyBuried();
                    if (beautyBuried != null) {
                        beautyBuried.LJFF("confirm", c1393200mFX.LIZ.LJJIJL());
                    }
                    c1393200mFX.LIZLLL();
                }

                @Override // X.InterfaceC290640BKp
                public final void LIZIZ() {
                    InterfaceC1393520mG3 beautyOnInteractListener2 = c1393200mFX.LIZIZ.getBeautyOnInteractListener();
                    if (beautyOnInteractListener2 != null) {
                        beautyOnInteractListener2.LJIILJJIL();
                    }
                    InterfaceC1393130mFQ beautyBuried = c1393200mFX.LIZIZ.getBeautyBuried();
                    if (beautyBuried != null) {
                        beautyBuried.LJFF("cancel", c1393200mFX.LIZ.LJJIJL());
                    }
                }
            };
            C1393360mFn.LIZ(c1393800mGV);
            InterfaceC1393130mFQ beautyBuried = c1393200mFX.LIZIZ.getBeautyBuried();
            if (beautyBuried != null) {
                beautyBuried.LIZIZ(c1393200mFX.LIZ.LJJIJL());
            }
        } else {
            C1393200mFX c1393200mFX2 = ((ComposerBeautyViewImpl) aCListenerS66S0100000_29.l0).I;
            if (c1393200mFX2.LIZIZ.getCurSelectAlbumBeauty() != null || c1393200mFX2.LIZIZ.getCurSelectAlbumBeauty() != null) {
                ComposerBeautyViewImpl composerBeautyViewImpl2 = c1393200mFX2.LIZIZ;
                boolean z = composerBeautyViewImpl2.E;
                if (z) {
                    Iterator<ComposerBeauty> it = composerBeautyViewImpl2.getAlbumAdapter().d.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(next2, c1393200mFX2.LIZIZ.getCurSelectAlbumBeauty())) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty = next2;
                    if (composerBeauty != null) {
                        C1393200mFX.LJII(c1393200mFX2, composerBeauty);
                        InterfaceC1393130mFQ beautyBuried2 = c1393200mFX2.LIZIZ.getBeautyBuried();
                        if (beautyBuried2 != null) {
                            beautyBuried2.LJI(composerBeauty);
                        }
                        c1393200mFX2.LIZ.LJJJJL(composerBeauty);
                    }
                } else if (!z) {
                    Iterator<ComposerBeauty> it2 = composerBeautyViewImpl2.getCategoryAdapter().d.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(next, c1393200mFX2.LIZIZ.getCurSelectBeauty())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty2 = next;
                    if (composerBeauty2 != null) {
                        C1393200mFX.LJII(c1393200mFX2, composerBeauty2);
                        InterfaceC1393130mFQ beautyBuried3 = c1393200mFX2.LIZIZ.getBeautyBuried();
                        if (beautyBuried3 != null) {
                            beautyBuried3.LJI(composerBeauty2);
                        }
                        c1393200mFX2.LIZ.LJJJJL(composerBeauty2);
                        int iIndexOf = c1393200mFX2.LIZIZ.getCategoryAdapter().d.indexOf(composerBeauty2);
                        if (iIndexOf >= 0 && iIndexOf < c1393200mFX2.LIZIZ.getCategoryAdapter().d.size()) {
                            c1393200mFX2.LIZIZ.getCategoryAdapter().LLLLIL(composerBeauty2);
                        }
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.bea.vie3.ComposerBeautyViewImpl$initProgressBarAndClearBtn$1", "com_ss_android_ugc_aweme_tools_beauty_views_ComposerBeautyViewImpl$initProgressBarAndClearBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        String originalLanguage;
        LinearLayout linearLayout = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).R;
        String simpleName = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mandarinCheckBox");
            linearLayout = null;
        }
        Object tag = linearLayout.getTag(R.id.zf6);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
        String str = "mandarin";
        if (Intrinsics.areEqual(tag, NewInfiniSubtitleScene.P2)) {
            if (SelectAudioTrackSubtitles.LIZIZ()) {
                ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIJ.invoke(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ, "mandarin");
            } else {
                ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).LLLL();
                ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIL.invoke("mandarin");
            }
        } else if (SelectAudioTrackSubtitles.LIZIZ()) {
            SlotsType slotsType = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ;
            LanguageData languageData = ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJLI.get(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIJJ);
            if (languageData != null && (originalLanguage = languageData.getOriginalLanguage()) != null) {
                str = originalLanguage;
            }
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIJ.invoke(slotsType, str);
        } else {
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).LLLLIILL();
            ((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiActions().LJIL.invoke(((NewInfiniSubtitleScene) aCListenerS66S0100000_29.l0).getUiStates().getState().LJIIJJI);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleScene$initTranslateCheckbox$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleScene$initTranslateCheckbox$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$64(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1372310lhq c1372310lhq = ((SubtitleEditLayout) aCListenerS66S0100000_29.l0).g;
        String simpleName = null;
        if (c1372310lhq == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subtitleAdapter");
            c1372310lhq = null;
        }
        c1372310lhq.LLLLIL();
        SubtitleEditLayout subtitleEditLayout = (SubtitleEditLayout) aCListenerS66S0100000_29.l0;
        if (subtitleEditLayout.l.size() == subtitleEditLayout.f13523m.size()) {
            int size = subtitleEditLayout.l.size();
            for (int i = 0; i < size; i++) {
                if (!Intrinsics.areEqual(subtitleEditLayout.l.get(i).getText(), subtitleEditLayout.f13523m.get(i).getText())) {
                    SubtitleEditLayout subtitleEditLayout2 = (SubtitleEditLayout) aCListenerS66S0100000_29.l0;
                    Context context = subtitleEditLayout2.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1DRD c1drd = new C1DRD();
                    c1drd.LIZ.LIZIZ = subtitleEditLayout2.getContext().getString(R.string.__res_0x7f11073d);
                    c1drd.LIZ(subtitleEditLayout2.getContext().getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0lhm
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                        }
                    });
                    c1drd.LIZIZ(subtitleEditLayout2.getContext().getString(R.string.__res_0x7f111e60), new ACListenerS553S0100000_29(subtitleEditLayout2, 18));
                    CreativeStyleDialogFactory.LIZ(context, 6001, c1drd).show();
                    break;
                }
            }
            InterfaceC1372250lhk interfaceC1372250lhk = ((SubtitleEditLayout) aCListenerS66S0100000_29.l0).h;
            if (interfaceC1372250lhk != null) {
                interfaceC1372250lhk.onCancel();
            }
            ((SubtitleEditLayout) aCListenerS66S0100000_29.l0).LIZIZ();
        } else {
            SubtitleEditLayout subtitleEditLayout22 = (SubtitleEditLayout) aCListenerS66S0100000_29.l0;
            Context context2 = subtitleEditLayout22.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1DRD c1drd2 = new C1DRD();
            c1drd2.LIZ.LIZIZ = subtitleEditLayout22.getContext().getString(R.string.__res_0x7f11073d);
            c1drd2.LIZ(subtitleEditLayout22.getContext().getString(R.string.__res_0x7f110cca), new DialogInterface.OnClickListener() { // from class: X.0lhm
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                }
            });
            c1drd2.LIZIZ(subtitleEditLayout22.getContext().getString(R.string.__res_0x7f111e60), new ACListenerS553S0100000_29(subtitleEditLayout22, 18));
            CreativeStyleDialogFactory.LIZ(context2, 6001, c1drd2).show();
            break;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleEditLayout$initView$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleEditLayout$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$66(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) {
        C1377430lq6 c1377430lq6 = (C1377430lq6) aCListenerS66S0100000_29.l0;
        Intrinsics.checkNotNull(view);
        c1377430lq6.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c1377430lq6.Yk1();
        C1377470lqA c1377470lqA = c1377430lq6.j;
        if (c1377470lqA != null) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            Context context = view.getContext();
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZLLL = c1377470lqA.LIZ;
            c0lkr.LIZIZ = c1377470lqA.LIZIZ;
            c0lkr.LJI = "online_board";
            c0lkr.LJII = "click_online_board_cell";
            EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
            businessExtra.setAutoFocus(false);
            c0lkr.LJIIIIZZ = businessExtra;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c1377430lq6.i);
            c0lkr.LIZIZ(linkedHashMap);
            iChatRoomServiceLIZIZ.LJJLIIIJJI(context, c0lkr.LIZ(), null);
            c1377430lq6.c.setValue(new Object());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS66S0100000_29.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.highlight.HeaderItemBuilder$applySelected$1$1", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_highlight_HeaderItemBuilder$applySelected$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws JSONException {
        String roomId;
        ServerRoom serverRoom;
        Collection collection;
        FeedShareInterPanelContainer feedShareInterPanelContainer = (FeedShareInterPanelContainer) aCListenerS66S0100000_29.l0;
        FeedShareEmojiDialog feedShareEmojiDialog = feedShareInterPanelContainer.LJJIZ;
        String simpleName = null;
        if (feedShareEmojiDialog != null) {
            ImageView anchorView = feedShareInterPanelContainer.LJIJJ;
            if (anchorView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emojiView");
                anchorView = null;
            }
            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
            C1362040lRH c1362040lRH = feedShareEmojiDialog.LJI;
            if (c1362040lRH != null && (collection = c1362040lRH.a) != null) {
                if (((ArrayList) collection).size() > 12) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) feedShareEmojiDialog.LJFF.getValue(), new LinearLayout.LayoutParams(-1, C1814130xCS.LIZ(130).intValue()));
                    View view2 = (View) feedShareEmojiDialog.LJ.getValue();
                    if (view2 != null) {
                        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) feedShareEmojiDialog.LJFF.getValue(), new LinearLayout.LayoutParams(-1, C1814130xCS.LIZ(112).intValue()));
                    View view3 = (View) feedShareEmojiDialog.LJ.getValue();
                    int iIntValue = C1814130xCS.LIZ(14).intValue();
                    if (view3 != null) {
                        ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = iIntValue;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                    }
                }
                View view4 = (View) feedShareEmojiDialog.LJFF.getValue();
                int iIntValue2 = C1814130xCS.LIZ(8).intValue();
                if (view4 != null) {
                    ViewGroup.LayoutParams layoutParams3 = view4.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.leftMargin = iIntValue2;
                    marginLayoutParams.setMarginStart(iIntValue2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams3);
                }
                View view5 = (View) feedShareEmojiDialog.LJFF.getValue();
                int iIntValue3 = C1814130xCS.LIZ(8).intValue();
                if (view5 != null) {
                    ViewGroup.LayoutParams layoutParams4 = view5.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams2.rightMargin = iIntValue3;
                    marginLayoutParams2.setMarginEnd(iIntValue3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams4);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(anchorView, feedShareEmojiDialog.LIZJ);
            feedShareEmojiDialog.getContentView().measure(0, 0);
            feedShareEmojiDialog.getContentView().getMeasuredWidth();
            int measuredHeight = feedShareEmojiDialog.getContentView().getMeasuredHeight();
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(anchorView, iArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(feedShareEmojiDialog, anchorView, 0, -iArr[0], (iArr[1] - measuredHeight) - C1814130xCS.LIZ(10).intValue());
            feedShareEmojiDialog.LIZIZ(true);
        }
        String str = C1817500xHt.LIZ;
        XrRoomInfo xrRoomInfo = ((FeedShareInterPanelContainer) aCListenerS66S0100000_29.l0).LJJIJL;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (roomId != null) {
            try {
                jSONObject.put("room_id", roomId);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcoplclempane", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        C1817500xHt.LJJIIZI("livesdk_click_emoji_panel", jSONObject);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.fus.FeedShareInterPanelContainer$initEmojiPanelView$1", "com_bytedance_android_xr_fusion_FeedShareInterPanelContainer$initEmojiPanelView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS66S0100000_29 aCListenerS66S0100000_29, View view) throws Throwable {
        C261090A4y c261090A4y;
        String simpleName;
        final TabSelectorView tabSelectorView = (TabSelectorView) aCListenerS66S0100000_29.l0;
        if (tabSelectorView.c) {
            tabSelectorView.LIZIZ();
        } else {
            tabSelectorView.c = true;
            tabSelectorView.b.setRotation(180.0f);
            Context context = tabSelectorView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Activity activityLIZ = ContextExtKt.LIZ(context);
            if (activityLIZ != null && (c261090A4y = tabSelectorView.d) != null) {
                DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
                boolean z = false;
                builder.setUseDefaultView(false);
                builder.setBgColor(C1621630sBy.LJ(R.color.white));
                builder.LJJIIJZLJL = true;
                builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                Context context2 = tabSelectorView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C1366280lY7 c1366280lY7 = new C1366280lY7(context2);
                List<String> list = c261090A4y.a;
                if (list != null) {
                    for (String str : list) {
                        c1366280lY7.LIZIZ.add(new C1366390lYI(null, str, new ALambdaS154S1100000_29(tabSelectorView, str, 0), TextUtils.equals(str, c261090A4y.c)));
                    }
                }
                final C1366270lY6 c1366270lY6 = new C1366270lY6(c1366280lY7.LIZ);
                c1366270lY6.j = c1366280lY7.LIZIZ;
                c1366270lY6.setPressedWithArrow(false);
                c1366270lY6.setAdaptLargeFont((Boolean) null);
                c1366270lY6.setLimitLargeFontScale(false);
                c1366270lY6.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1366270lY6, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                Iterator<C1366390lYI> it = c1366270lY6.j.iterator();
                final int i = 0;
                while (it.hasNext()) {
                    C1366390lYI next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    final C1366390lYI c1366390lYI = next;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1366270lY6.getContext()), R.layout.__res_0x7f0d4188, c1366270lY6, z);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                    PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    popoverMenuLinearLayout.setForceLight(true);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.jqf);
                    DuxRadio duxRadio = (DuxRadio) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.ubq);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                    List<ViewGroup> list2 = c1366270lY6.l;
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    ((ArrayList) list2).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new View.OnClickListener() { // from class: X.04lR
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, ViewOnClickListenerC1233804lR.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1233804lR viewOnClickListenerC1233804lR, View view2) {
                            String simpleName2;
                            boolean z2;
                            C1366270lY6 c1366270lY62 = c1366270lY6;
                            int i3 = i;
                            for (Map.Entry entry : ((LinkedHashMap) c1366270lY62.k).entrySet()) {
                                int iIntValue = ((Number) entry.getKey()).intValue();
                                DuxRadio duxRadio2 = (DuxRadio) entry.getValue();
                                if (i3 == iIntValue) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                duxRadio2.setChecked(z2);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1233804lR.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName2 = null;
                                    } else {
                                        simpleName2 = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName2);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.tab.TabPopoverFilterMenuView$addPopoverItems$1$1", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_view_tab_TabPopoverFilterMenuView$addPopoverItems$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    if (i == 0) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                    }
                    if (c1366270lY6.j.size() == 1) {
                        popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.ONLY_ONE);
                    } else if (i == 0) {
                        popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                    } else if (i == c1366270lY6.j.size() - 1) {
                        popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                    }
                    c1366270lY6.LIZJ(popoverMenuLinearLayout);
                    CharSequence charSequence = c1366390lYI.LIZ;
                    if (charSequence != null) {
                        textView.setText(charSequence);
                    }
                    Typeface typeface = c1366390lYI.LIZLLL;
                    if (typeface != null) {
                        textView.setTypeface(typeface);
                    }
                    duxRadio.setChecked(c1366390lYI.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(duxRadio, new CompoundButton.OnCheckedChangeListener() { // from class: X.0lYJ
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                            Function1<? super Integer, Unit> function1;
                            if (z2 && (function1 = c1366390lYI.LIZJ) != null) {
                                function1.invoke(Integer.valueOf(i));
                            }
                        }
                    });
                    C1381690lwy.LIZJ(duxRadio, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FE2C55")));
                    c1366270lY6.k.put(Integer.valueOf(i), duxRadio);
                    Intrinsics.checkNotNull(duxRadio);
                    if (c1366270lY6.getAdaptLargeFont()) {
                        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                        if (layoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            float f = 14;
                            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                            duxRadio.setAdaptLargeFont(Boolean.TRUE);
                            ViewGroup.LayoutParams layoutParams2 = duxRadio.getLayoutParams();
                            if (layoutParams2 != null) {
                                layoutParams2.width = -2;
                                layoutParams2.height = -2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxRadio, layoutParams2);
                            } else {
                                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    }
                    if (c1366270lY6.getLimitLargeFontScale()) {
                        Intrinsics.checkNotNull(textView);
                        C1111104Gc.LIZJ(textView, 15.0f);
                        duxRadio.setLimitLargeFontScale(true);
                    }
                    c1366270lY6.addView(popoverMenuLinearLayout);
                    i = i2;
                    z = false;
                }
                c1366270lY6.setElevation(100.0f);
                builder.setView(c1366270lY6);
                builder.LIZ(80);
                DuxPopover duxPopoverBuild = builder.build();
                duxPopoverBuild.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0lYK
                    @Override // android.widget.PopupWindow.OnDismissListener
                    public final void onDismiss() {
                        TabSelectorView tabSelectorView2 = tabSelectorView;
                        tabSelectorView2.c = false;
                        tabSelectorView2.b.setRotation(0.0f);
                    }
                });
                tabSelectorView.e = duxPopoverBuild;
                PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, tabSelectorView, 80, true, 0.0f, 0, C1621630sBy.LIZJ(10.0f), false);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS66S0100000_29.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.tab.TabSelectorView$bindSelectorData$1", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_view_tab_TabSelectorView$bindSelectorData$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
