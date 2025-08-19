package com.bytedance.android.livesdk.dislike;

import O.O;
import X.C04YG;
import X.C06SN;
import X.C078C;
import X.C07CJ;
import X.C07MS;
import X.C07MT;
import X.C07MU;
import X.C07MW;
import X.C07MX;
import X.C07MY;
import X.C07N7;
import X.C07NH;
import X.C07YI;
import X.C0HJM;
import X.C1408020mdR;
import X.C1460470o02;
import X.C1486070ofK;
import X.C1606010rmm;
import X.C1624610sGm;
import X.C1685906cA;
import X.C1771506py;
import X.C1781506ra;
import X.C1794906tk;
import X.C1797006u5;
import X.C18558078n;
import X.C1891007Mb;
import X.C1891107Mc;
import X.C1892407Mp;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C917970Zt2;
import X.InterfaceC1162704Zy;
import X.InterfaceC1484970odY;
import X.InterfaceC1787506sY;
import X.InterfaceC1892007Ml;
import X.InterfaceC20610315e6;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog;
import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.action.NotifyAction;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.layout.IMMoreContactDescItemLayout;
import com.bytedance.android.livesdk.dislike.preload.datamanager.LLPanelPreprocessor;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.model.DislikeConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserApi;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveHorizontalScrollView;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.model.ReportConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONArray;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class DislikeOptionsBottomDialog extends LiveDialogFragment {
    public static final C07N7 Companion = new Object() { // from class: X.07N7
    };
    public final Lazy HEIGHT_ITEM$delegate;
    public final Lazy HEIGHT_OFFSET$delegate;
    public final Lazy NARROW_SCREEN_LEFT_MARGIN$delegate;
    public final Lazy NARROW_SCREEN_MID_MARGIN$delegate;
    public final Lazy NARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT$delegate;
    public final Lazy RECT_BUTTON_DEFAULT_HEIGHT$delegate;
    public final Lazy SCROLL_MARGIN_BOTTOM_SOLID$delegate;
    public final Lazy SINGLE_BUTTON_HEIGHT$delegate;
    public final Lazy SOLID_BUTTON_BOTTOM_MARGIN$delegate;
    public final Lazy SOLID_BUTTON_BOTTOM_MARGIN_EMPTY$delegate;
    public final Lazy SOLID_BUTTON_TOP_MARGIN$delegate;
    public final Lazy SOLID_MID_MARGIN$delegate;
    public final Lazy SOLID_SIDE_MARGIN$delegate;
    public final List<View> adNotInterestedShowViewList;
    public final Bundle args;
    public DataCenter dataCenter;
    public boolean dismiss;
    public Disposable dispose;
    public boolean enableAdaptFold;
    public final String enterFrom;
    public final String enterSource;
    public boolean hasAdFeedback;
    public int imContactItemCount;
    public final Boolean isHideInteraction;
    public boolean isSendLog;
    public List<? extends C07MS> items;
    public ActionsManager mActionsManager;
    public JSONArray mAdCategoryDetail;
    public ILiveFeedbackManager mAdFeedbackManager;
    public JSONArray mAdFilterWords;
    public int mButtonLineNum;
    public RecyclerView mExpandItemRecycler;
    public int mExpectHeight;
    public LiveHorizontalScrollView mHorizontalScrollView;
    public boolean mIsRefreshData;
    public LiveHorizontalScrollView mLikeHorizontalScrollView;
    public List<LinearLayout> mLikeOptionsItemTargetLayouts;
    public boolean mNeedMoreFriendCell;
    public NotifyAction mNotifyAction;
    public C07MY mNotifyView;
    public int mOptionButtonHeight;
    public int mOptionButtonWidth;
    public LinearLayout mOptionsItemTargetLayout;
    public LinearLayout mOptionsView;
    public int mOriginButtonItemNum;
    public View mRootView;
    public int mScreenHeight;
    public int mScreenWidth;
    public LinearLayout mSecondOptionItemLayout;
    public C07MU mToMoreFriendItem;
    public final InterfaceC1484970odY panelInfoProvider;
    public LLPanelPreprocessor preProcessor;
    public List<? extends C07MS> preloadButtons;
    public List<? extends C07MS> preloadImContacts;
    public long pushStatus;
    public final Room room;
    public Fragment roomFrag;
    public C1771506py shareFansHelper;
    public RoomAuthStatus.Style shareStyle;
    public boolean shouldUseNewPanel;
    public Integer status;
    public boolean streamAutoAdapt;
    public boolean supportShowAndDismissCallback;
    public final Lazy viewRecycler$delegate;
    public C07MS watchLaterItem;

    public final void changeIsHideInteractLayout(boolean z) {
    }

    public final Bundle getArgs() {
        return this.args;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean getEnableAdaptFold() {
        return this.enableAdaptFold;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterSource() {
        return this.enterSource;
    }

    public final LLPanelPreprocessor getPreProcessor() {
        return this.preProcessor;
    }

    public final List<C07MS> getPreloadButtons() {
        return this.preloadButtons;
    }

    public final List<C07MS> getPreloadImContacts() {
        return this.preloadImContacts;
    }

    public final long getPushStatus() {
        return this.pushStatus;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final Fragment getRoomFrag() {
        return this.roomFrag;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean getShouldUseNewPanel() {
        return this.shouldUseNewPanel;
    }

    public final C07MS getWatchLaterItem() {
        return this.watchLaterItem;
    }

    public final Boolean isHideInteraction() {
        return this.isHideInteraction;
    }

    public DislikeOptionsBottomDialog() {
        this(null, null, null, null, null);
    }

    private final int getHEIGHT_ITEM() {
        return ((Number) this.HEIGHT_ITEM$delegate.getValue()).intValue();
    }

    private final int getHEIGHT_OFFSET() {
        return ((Number) this.HEIGHT_OFFSET$delegate.getValue()).intValue();
    }

    private final int getNARROW_SCREEN_LEFT_MARGIN() {
        return ((Number) this.NARROW_SCREEN_LEFT_MARGIN$delegate.getValue()).intValue();
    }

    private final int getNARROW_SCREEN_MID_MARGIN() {
        return ((Number) this.NARROW_SCREEN_MID_MARGIN$delegate.getValue()).intValue();
    }

    private final int getNARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT() {
        return ((Number) this.NARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT$delegate.getValue()).intValue();
    }

    private final int getRECT_BUTTON_DEFAULT_HEIGHT() {
        return ((Number) this.RECT_BUTTON_DEFAULT_HEIGHT$delegate.getValue()).intValue();
    }

    private final int getSCROLL_MARGIN_BOTTOM_SOLID() {
        return ((Number) this.SCROLL_MARGIN_BOTTOM_SOLID$delegate.getValue()).intValue();
    }

    private final int getSINGLE_BUTTON_HEIGHT() {
        return ((Number) this.SINGLE_BUTTON_HEIGHT$delegate.getValue()).intValue();
    }

    private final int getSOLID_BUTTON_BOTTOM_MARGIN() {
        return ((Number) this.SOLID_BUTTON_BOTTOM_MARGIN$delegate.getValue()).intValue();
    }

    private final int getSOLID_BUTTON_BOTTOM_MARGIN_EMPTY() {
        return ((Number) this.SOLID_BUTTON_BOTTOM_MARGIN_EMPTY$delegate.getValue()).intValue();
    }

    private final int getSOLID_BUTTON_TOP_MARGIN() {
        return ((Number) this.SOLID_BUTTON_TOP_MARGIN$delegate.getValue()).intValue();
    }

    private final C1891007Mb getViewRecycler() {
        return (C1891007Mb) this.viewRecycler$delegate.getValue();
    }

    public final int getSOLID_MID_MARGIN() {
        return ((Number) this.SOLID_MID_MARGIN$delegate.getValue()).intValue();
    }

    public final int getSOLID_SIDE_MARGIN() {
        return ((Number) this.SOLID_SIDE_MARGIN$delegate.getValue()).intValue();
    }

    private final int getExpandGridAreaHeight() {
        RecyclerView.Adapter adapter;
        RecyclerView recyclerView = this.mExpandItemRecycler;
        if (recyclerView != null && (adapter = recyclerView.getAdapter()) != null) {
            return (adapter.getItemCount() * getHEIGHT_ITEM()) + getSOLID_BUTTON_BOTTOM_MARGIN();
        }
        return 0;
    }

    private final float getExpectContactItemNum() {
        if (!C1892407Mp.LIZIZ() && !C1892407Mp.LIZJ()) {
            return 5.5f;
        }
        return 3.5f;
    }

    public final boolean enableAdFeedbackStyle() {
        ILiveFeedbackManager iLiveFeedbackManager;
        if (!isAdFeedbackMode() || (iLiveFeedbackManager = this.mAdFeedbackManager) == null || !iLiveFeedbackManager.enableOptionsStyle()) {
            return false;
        }
        return true;
    }

    private final LiveFeedbackParams getAdFeedbackParams() {
        if (!isAdFeedbackMode()) {
            return null;
        }
        LiveAdLog liveAdLogInst = LiveAdLog.inst();
        String creativeId = liveAdLogInst.getCreativeId();
        Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
        String adId = liveAdLogInst.getAdId();
        Intrinsics.checkNotNullExpressionValue(adId, "getAdId(...)");
        return new LiveFeedbackParams("long_press", creativeId, adId, liveAdLogInst.getLogExtra(), "live_ad");
    }

    private final void logDialogShow() {
        HashMap map = new HashMap();
        map.put("layer_show_page", "live_detail");
        map.put("event_page", "live_detail");
        C2359291HGy.LIZLLL().sendLog("livesdk_click_trans_layer", map, C274780Aj3.class, Room.class);
    }

    public final boolean isAdFeedbackMode() {
        String creativeId = LiveAdLog.inst().getCreativeId();
        Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
        if (creativeId.length() > 0) {
            if (this.mAdCategoryDetail.length() > 0 || this.mAdFilterWords.length() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void preParseAdFeedbackData() {
        HashMap map;
        Bundle bundle = this.args;
        if (bundle == null) {
            return;
        }
        Serializable serializable = bundle.getSerializable("extra_params_live_ad_enter_room");
        if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
            String str = (String) map.get("category_detail");
            String str2 = (String) map.get("new_filter_words");
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.mAdCategoryDetail = new JSONArray(str);
                }
                if (!TextUtils.isEmpty(str2)) {
                    this.mAdFilterWords = new JSONArray(str2);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.dis1.dis42", "pre1paadfeed", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public final void showAdFeedbackOptions() {
        ViewGroup.LayoutParams layoutParams;
        if (this.hasAdFeedback && this.imContactItemCount <= 1) {
            View view = this.mRootView;
            if (view != null) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = -2;
                }
            } else {
                layoutParams = null;
            }
            View view2 = this.mRootView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
            }
        }
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            Iterator it = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(UtilityKotlinExtentionsKt.LJII(linearLayout), new ALambdaS887S0100000_3(this, 744))).iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, (View) it.next());
            }
        }
        ILiveFeedbackManager iLiveFeedbackManager = this.mAdFeedbackManager;
        if (iLiveFeedbackManager != null) {
            iLiveFeedbackManager.showFeedbackView();
        }
    }

    public final void getNotifyStatus() {
        User owner;
        String idStr;
        String secUid;
        Long lValueOf;
        String idStr2;
        User owner2;
        User owner3;
        User owner4;
        User owner5;
        Room room = this.room;
        if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
            HashMap<String, String> map = new HashMap<>();
            Room room2 = this.room;
            String secUid2 = null;
            if (room2 != null && (owner5 = room2.getOwner()) != null) {
                idStr = owner5.getIdStr();
            } else {
                idStr = null;
            }
            map.put("target_uid", String.valueOf(idStr));
            Room room3 = this.room;
            if (room3 != null && (owner4 = room3.getOwner()) != null) {
                secUid = owner4.getSecUid();
            } else {
                secUid = null;
            }
            map.put("sec_target_uid", String.valueOf(secUid));
            map.put("packed_level", "2");
            map.put("request_from", "live_push_settings");
            Room room4 = this.room;
            if (room4 != null) {
                lValueOf = Long.valueOf(room4.getId());
            } else {
                lValueOf = null;
            }
            map.put("current_room_id", String.valueOf(lValueOf));
            Room room5 = this.room;
            if (room5 != null && (owner3 = room5.getOwner()) != null) {
                idStr2 = owner3.getIdStr();
            } else {
                idStr2 = null;
            }
            map.put("anchor_id", String.valueOf(idStr2));
            Room room6 = this.room;
            if (room6 != null && (owner2 = room6.getOwner()) != null) {
                secUid2 = owner2.getSecUid();
            }
            map.put("sec_anchor_id", String.valueOf(secUid2));
            this.dispose = ((UserApi) LiveClient.get().getService(UserApi.class)).queryUser(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 738), 496), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 739), 496));
        }
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setEnableAdaptFold(boolean z) {
        this.enableAdaptFold = z;
    }

    public final void setPreProcessor(LLPanelPreprocessor lLPanelPreprocessor) {
        this.preProcessor = lLPanelPreprocessor;
    }

    public final void setPreloadButtons(List<? extends C07MS> list) {
        this.preloadButtons = list;
    }

    public final void setPreloadImContacts(List<? extends C07MS> list) {
        this.preloadImContacts = list;
    }

    public final void setPushStatus(long j) {
        this.pushStatus = j;
    }

    public final void setRoomFrag(Fragment fragment) {
        this.roomFrag = fragment;
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setShouldUseNewPanel(boolean z) {
        this.shouldUseNewPanel = z;
    }

    public final void setWatchLaterItem(C07MS c07ms) {
        this.watchLaterItem = c07ms;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.dataCenter = dataCenter;
    }

    private final int getIMContactAreaHeight(int i) {
        return (int) (Math.min(i * 1.0f, getExpectContactItemNum()) * getHEIGHT_ITEM());
    }

    private final int getScrollViewHeightWhenNoContact(int i) {
        int solid_button_bottom_margin_empty;
        int solid_button_top_margin;
        if (i == 1) {
            solid_button_bottom_margin_empty = getSINGLE_BUTTON_HEIGHT() + getSOLID_BUTTON_BOTTOM_MARGIN_EMPTY();
            solid_button_top_margin = getSOLID_BUTTON_TOP_MARGIN();
        } else {
            solid_button_bottom_margin_empty = this.mOptionButtonHeight + getSOLID_BUTTON_BOTTOM_MARGIN_EMPTY();
            solid_button_top_margin = getSOLID_BUTTON_TOP_MARGIN();
        }
        return solid_button_bottom_margin_empty + solid_button_top_margin;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog instanceof LiveBottomSheetDialog) {
            ((LiveBottomSheetDialog) dialogOnCreateDialog).setLiveBottomSheetDismissProcessor(new C07NH() { // from class: X.07Mq
                @Override // X.C07NH
                public final boolean LIZ() {
                    Boolean value = new SSettingKey<Boolean>() { // from class: X.07N1
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    return value.booleanValue();
                }
            });
        }
        return dialogOnCreateDialog;
    }

    private final void addRecommendLiveItemView(List<C07MS> list) {
        ActionsManager actionsManager;
        C1797006u5 c1797006u5LJIJI;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if ((roomContextLIZLLL == null || (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.LongPressPanel, ItemIdentity.RECOMMEND_TO_FRIENDS.getKey())) && (actionsManager = this.mActionsManager) != null && (c1797006u5LJIJI = actionsManager.LJIJI(false)) != null) {
            list.add(c1797006u5LJIJI);
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.06Ts] */
    private final void addShareLiveToDailyItemView(List<C07MS> list) {
        final ActionsManager actionsManager = this.mActionsManager;
        if (actionsManager != null && C1794906tk.LIZ.getValue().LJ()) {
            final ?? r1 = new OptionAction(actionsManager) { // from class: X.06Ts
                public final ActionsManager LJ;

                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                public final LoginGuideScene LJFF() {
                    return C1766006p5.LIZJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(actionsManager);
                    Intrinsics.checkNotNullParameter(actionsManager, "actionManager");
                    this.LJ = actionsManager;
                }

                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                public final void LIZ(View v) {
                    Room room;
                    Intrinsics.checkNotNullParameter(v, "v");
                    if (LivePlatformPlayerManager.getCurrentClient() == null) {
                        ALogger.e("ShareLiveToDailyAction", "LivePlatformPlayerManager currentClient is null");
                    } else {
                        Room room2 = this.LJ.LIZIZ;
                        if (room2 != null) {
                            Map<String, String> map = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).getMap();
                            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class);
                            C1873907Fm c1873907Fm = new C1873907Fm(null);
                            C20675715oe c20675715oeBuildUponRoom = ShareParams.buildUponRoom(room2);
                            c20675715oeBuildUponRoom.LIZ = "share_to_story";
                            c20675715oeBuildUponRoom.LLI = new WeakReference<>(LivePlatformPlayerManager.getCurrentClient());
                            c20675715oeBuildUponRoom.LJLJL = map.get("enter_from_merge");
                            c20675715oeBuildUponRoom.LJLJJL = map.get("enter_method");
                            c20675715oeBuildUponRoom.LJLJJLL = "inner_long_press";
                            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() > 0 || ((room = this.LJ.LIZIZ) != null && room.getLiveRoomMode() == LiveRoomMode.Audio.getValue())) {
                                c20675715oeBuildUponRoom.LJLLL = false;
                            }
                            c1873907Fm.LIZLLL = c20675715oeBuildUponRoom.LIZ();
                            c1873907Fm.LIZIZ = C1295704vQ.LIZ(v.getContext());
                            iLiveShareService.share(c1873907Fm.LIZ(), "ShareLiveToDailyAction", LiveShareType.SHARE_DIRECT, new C1483850obk() { // from class: X.06Tt
                                @Override // X.C1483850obk, X.InterfaceC1440310nTW
                                public final void LIZIZ(String str, String str2, Map<String, List<String>> map2) {
                                }

                                @Override // X.C1483850obk, X.C14NT
                                public final void onSuccess(String str, String str2) {
                                }
                            });
                        }
                    }
                    Context context = v.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("share_to_story_type", "live_room");
                    linkedHashMap.put("enter_method", "live_room_inner_long_press");
                    linkedHashMap.put("enter_from", this.LJ.LIZJ);
                    ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).cacheMob(context, linkedHashMap);
                    iLiveLoggerLIZLLL.sendLogNoPrefix("click_share_to_diary", linkedHashMap, new Object[0]);
                }
            };
            final ItemType itemType = ItemType.SHARE_LIVE_TO_DAILY;
            list.add(new C07MS(itemType, r1) { // from class: X.06u6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(itemType, r1);
                    Intrinsics.checkNotNullParameter(r1, "optionAction");
                    Intrinsics.checkNotNullParameter(itemType, "identity");
                }
            });
        }
    }

    private final void safeDismiss(String str) {
        if (new SettingKey<Boolean>() { // from class: X.07Mw
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            try {
                dismiss();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.dis42", "safdis", "java/lang/Exception", ProfileManager.VERSION);
                new StringBuilder();
                SafetyGuard.ensureNotReachHere(e, O.C(str, " dismiss 异常"));
            }
        }
    }

    public final boolean canUseItem(String str) {
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.LongPressPanel, str)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setGravity(80);
            window.setLayout(-1, -2);
            C0HJM.LIZIZ(window);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 0.0f;
            window.setAttributes(attributes);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.06Tx] */
    private final void addShareFansItemView(List<C07MS> list) {
        C1771506py c1771506py;
        IHostBusiness iHostBusiness;
        Room room;
        String str;
        final ActionsManager actionsManager;
        InterfaceC1162704Zy<C078C> interfaceC1162704ZyIl1;
        C078C value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if ((roomContextLIZLLL == null || (interfaceC1162704ZyIl1 = roomContextLIZLLL.Il1()) == null || (value = interfaceC1162704ZyIl1.getValue()) == null || !value.f6(EXTERNAL_CONFIG_TYPE.LongPressPanel, ItemIdentity.SHARE_FANS.getKey())) && (c1771506py = this.shareFansHelper) != null && (iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class)) != null && iHostBusiness.isEnablePersonalRecommend() && (room = c1771506py.LIZ) != null && room.getRoomId() != 0) {
            Map<String, String> map = c1771506py.LIZ.anchorAbMap;
            if (map != null) {
                str = map.get("allow_shared_to_fans");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "true") && (actionsManager = this.mActionsManager) != null) {
                list.add(new C1685906cA(c1771506py, new OptionAction(actionsManager) { // from class: X.06Tx
                    public final ActionsManager LJ;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(actionsManager);
                        Intrinsics.checkNotNullParameter(actionsManager, "actionManager");
                        this.LJ = actionsManager;
                    }

                    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                    public final void LIZ(View v) {
                        C1771506py c1771506py2;
                        Intrinsics.checkNotNullParameter(v, "v");
                        Object tag = v.getTag();
                        if ((tag instanceof C1771506py) && (c1771506py2 = (C1771506py) tag) != null) {
                            RxBus.LIZJ().LIZ(new C1545505uc(5, this.LIZIZ, this.LJ.LIZJ, c1771506py2, false, 16));
                            C2359291HGy.LIZLLL().sendLog("livesdk_follower_share", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("share_platform", "long_press")), C274780Aj3.class, Room.class);
                        }
                    }
                }, ItemType.SHARE_FANS));
            }
        }
    }

    private final void notifyItemLayoutDismiss(ViewGroup viewGroup) {
        C07MY c07my;
        String str;
        if (viewGroup == null) {
            return;
        }
        for (View view : UtilityKotlinExtentionsKt.LJII(viewGroup)) {
            if ((view instanceof C07MY) && (c07my = (C07MY) view) != null && (str = c07my.d) != null && str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("long_press_dot_");
                sb.append(str);
                C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE), Boolean.TRUE);
            }
        }
    }

    private final List<C07MS> sortItemListIfWatchLater(List<C07MS> list) {
        if (this.watchLaterItem == null) {
            return list;
        }
        int i = -1;
        C07MS c07ms = null;
        int i2 = 0;
        int i3 = -1;
        for (Object obj : list) {
            int i4 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C07MS c07ms2 = (C07MS) obj;
            ItemType itemType = c07ms2.LIZ;
            if (itemType == ItemType.OPT_RECOMMEND) {
                i = i2;
                c07ms = c07ms2;
            }
            if (itemType == ItemType.FOLLOW || itemType == ItemType.UNFOLLOW) {
                i3 = i2;
            }
            i2 = i4;
        }
        if (i >= 0 && i3 >= 0 && i < i3) {
            list.remove(i);
            C07MS c07ms3 = this.watchLaterItem;
            if (c07ms3 != null) {
                list.add(i, c07ms3);
            }
            if (c07ms != null) {
                list.add(i3 + 1, c07ms);
            }
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ImageRecognitionButton imageRecognitionButtonLIZLLL;
        super.onCreate(bundle);
        setStyle(1, com.ss.android.ugc.aweme.R.style.__res_0x7f120b77);
        getNotifyStatus();
        Boolean value = new SSettingKey<Boolean>() { // from class: X.07Mz
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.streamAutoAdapt = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.07N0
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.supportShowAndDismissCallback = value2.booleanValue();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (imageRecognitionButtonLIZLLL = C1624610sGm.LIZLLL(dataCenter)) != null && imageRecognitionButtonLIZLLL.getScene() == 2) {
            ALogger.i("DislikeOptionsBottomDialog", "register btm page");
            BtmSDK.INSTANCE.registerBtmPageOnCreate(this, "a1128.b83869", (String) null);
        }
    }

    public final void sendLivePanelEvent(boolean z) {
        if (this.streamAutoAdapt) {
            if (z) {
                if (!this.dismiss) {
                    ALogger.i("DislikeOptionsBottomDialog", "send open LivePanelEvent");
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    LivePanelEvent livePanelEvent = new LivePanelEvent();
                    livePanelEvent.LIZ(LivePanelType.OLD_LONG_PRESS);
                    livePanelEvent.LIZIZ = "open";
                    livePanelEvent.LIZLLL = new WeakReference<>(getDialog());
                    livePanelEvent.LJ = com.ss.android.ugc.aweme.R.id.root;
                    rxBusLIZJ.LIZ(livePanelEvent);
                    return;
                }
                return;
            }
            ALogger.i("DislikeOptionsBottomDialog", "send close LivePanelEvent ");
            RxBus rxBusLIZJ2 = RxBus.LIZJ();
            LivePanelEvent livePanelEvent2 = new LivePanelEvent();
            livePanelEvent2.LIZ(LivePanelType.OLD_LONG_PRESS);
            livePanelEvent2.LIZIZ = "close";
            rxBusLIZJ2.LIZ(livePanelEvent2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        long id;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.dismiss = true;
        notifyItemLayoutDismiss(this.mOptionsItemTargetLayout);
        notifyItemLayoutDismiss(this.mSecondOptionItemLayout);
        List<LinearLayout> list = this.mLikeOptionsItemTargetLayouts;
        if (list != null) {
            Iterator<LinearLayout> it = list.iterator();
            while (it.hasNext()) {
                notifyItemLayoutDismiss(it.next());
            }
            list.clear();
        }
        Disposable disposable = this.dispose;
        if (disposable != null) {
            disposable.dispose();
        }
        sendLivePanelEvent(false);
        List<? extends C07MS> list2 = this.items;
        if (list2 != null) {
            for (C07MS c07ms : list2) {
                if (c07ms instanceof C07MU) {
                    OptionAction optionAction = c07ms.LIZIZ;
                    if (optionAction.LIZLLL) {
                        optionAction.LIZJ();
                    }
                }
            }
            this.items = null;
        }
        LLPanelPreprocessor lLPanelPreprocessor = this.preProcessor;
        if (lLPanelPreprocessor != null) {
            ((InterfaceC1892007Ml) lLPanelPreprocessor.LJIIJ.getValue()).LIZJ(false);
        }
        LinearLayout linearLayout = this.mOptionsView;
        if (linearLayout != null) {
            C1891007Mb viewRecycler = getViewRecycler();
            viewRecycler.getClass();
            viewRecycler.a.clear();
            viewRecycler.b.clear();
            viewRecycler.c.clear();
            viewRecycler.d.clear();
            if (viewRecycler.Yk1()) {
                viewRecycler.Zk1(linearLayout);
            }
        }
        this.imContactItemCount = 0;
        Room room = this.room;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(null, id);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(PanelName.LongPress, this.panelInfoProvider);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void displayMultipleRowItems(List<C07MS> list) {
        Context context;
        int i;
        C07MU c07mu;
        C07MU c07mu2;
        ActionsManager actionsManager = this.mActionsManager;
        if (actionsManager != null) {
            boolean z = this.mIsRefreshData;
            ArrayList arrayList = new ArrayList();
            if (DislikeConfigUtils.isMoreDislikeItemsOut() || (z && DislikeConfigUtils.isMoreDislikeItems())) {
                arrayList.add(actionsManager.LJFF());
                arrayList.add(actionsManager.LJ());
            } else {
                Boolean value = new SSettingKey<Boolean>() { // from class: X.07Mx
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                arrayList.add(actionsManager.LJI(value.booleanValue()));
            }
            int i2 = 1;
            if (DislikeConfigUtils.isFeedbackInLongPress(null)) {
                arrayList.add(actionsManager.LJIIJ());
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.filterNotNull(arrayList));
            if (mutableList == null || (context = getContext()) == null) {
                return;
            }
            mutableList.addAll(list);
            int i3 = 2;
            if (mutableList.size() % 2 == 0) {
                i = 4;
            } else {
                i = 3;
            }
            int size = (i - (mutableList.size() % i)) % i;
            if (mutableList.size() != 4) {
                i3 = i;
                if (1 <= size) {
                    while (true) {
                        final ActionsManager actionsManager2 = this.mActionsManager;
                        if (actionsManager2 != null) {
                            c07mu2 = new C07MU(new C1891107Mc(com.ss.android.ugc.aweme.R.drawable.__res_0x7f086ecc, com.ss.android.ugc.aweme.R.string.__res_0x7f119553, "", false, true, false, null, 96), new OptionAction(actionsManager2) { // from class: X.07Mu
                                @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
                                public final void LIZ(View v) {
                                    Intrinsics.checkNotNullParameter(v, "v");
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(actionsManager2);
                                    Intrinsics.checkNotNullParameter(actionsManager2, "actionsManager");
                                }
                            }, ItemType.BLANK_SPACE);
                        } else {
                            c07mu2 = null;
                        }
                        if (!(c07mu2 instanceof C07MS) || c07mu2 == null) {
                            break;
                        }
                        mutableList.add(c07mu2);
                        if (i2 == size) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            if (this.mLikeOptionsItemTargetLayouts == null) {
                this.mLikeOptionsItemTargetLayouts = new ArrayList();
            }
            int size2 = mutableList.size();
            KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            for (int i4 = 0; i4 < size2; i4++) {
                Object obj = mutableList.get(i4);
                if ((obj instanceof C07MU) && (c07mu = (C07MU) obj) != null) {
                    int i5 = i4 % i3;
                    if (i5 == 0) {
                        View viewInflate = getLayoutInflater().inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a20, (ViewGroup) null);
                        if ((viewInflate instanceof LiveHorizontalScrollView) && viewInflate != null) {
                            callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.wy7);
                            List<LinearLayout> list2 = this.mLikeOptionsItemTargetLayouts;
                            if (list2 != 0) {
                                list2.add(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                            }
                            LinearLayout linearLayout = this.mOptionsView;
                            if (linearLayout != null) {
                                linearLayout.addView(viewInflate);
                            }
                        }
                    }
                    LinearLayout linearLayout2 = (LinearLayout) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (linearLayout2 != null) {
                        insertItemIntoHorizontalScroll(c07mu, generateOptionButtonParams(this.mScreenWidth, i3, i5), context, linearLayout2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addOptionItemView(java.util.List<X.C07MS> r18) {
        /*
            Method dump skipped, instructions count: 1182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog.addOptionItemView(java.util.List):void");
    }

    private final void configExpandArea(RecyclerView recyclerView, final List<C07MT> list) {
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(new C07MX<C07MW>(list) { // from class: X.07MV
                public final List<C07MT> a;

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return ((ArrayList) this.a).size();
                }

                {
                    ArrayList arrayList = new ArrayList();
                    this.a = arrayList;
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                    Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a1a, viewGroup, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C07MW(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                    String strLJJIII;
                    String str;
                    TextView textView;
                    C07MW viewHolder2 = (C07MW) viewHolder;
                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                    C07MT item = (C07MT) ((ArrayList) this.a).get(i);
                    int size = ((ArrayList) this.a).size();
                    viewHolder2.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    ImageView imageView = viewHolder2.a;
                    if (imageView != null) {
                        imageView.setImageResource(item.LIZJ.LIZ);
                    }
                    TextView textView2 = viewHolder2.b;
                    if (textView2 != null) {
                        try {
                            strLJJIII = C1621630sBy.LJJIII(item.LIZJ.LIZIZ);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.ada.exp37", "bi", "java/lang/Exception", ProfileManager.VERSION);
                            SafetyGuard.ensureNotReachHere(e, "get desc text wrong!");
                            strLJJIII = "";
                        }
                        textView2.setText(strLJJIII);
                    }
                    C1891107Mc c1891107Mc = item.LIZJ;
                    if (c1891107Mc != null && (str = c1891107Mc.LIZJ) != null && str.length() > 0 && (textView = viewHolder2.b) != null) {
                        textView.setText(item.LIZJ.LIZJ);
                    }
                    View view = viewHolder2.itemView;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(item, 470));
                    }
                    item.LIZIZ.LIZLLL(AFLambdaS355S0000000_3.get$arr$(462));
                    if (i == 0) {
                        View view2 = viewHolder2.itemView;
                        if (view2 != null) {
                            view2.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f086355);
                            return;
                        }
                        return;
                    }
                    if (i == size - 1) {
                        View view3 = viewHolder2.itemView;
                        if (view3 == null) {
                            return;
                        }
                        view3.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f086356);
                        return;
                    }
                    View view4 = viewHolder2.itemView;
                    if (view4 == null) {
                        return;
                    }
                    view4.setBackgroundColor(-1);
                }
            });
        }
    }

    private final int getHorizontalScrollHeight(int i, int i2) {
        int scroll_margin_bottom_solid = (this.mOptionButtonHeight * this.mButtonLineNum) + (getSCROLL_MARGIN_BOTTOM_SOLID() * this.mButtonLineNum);
        if (i == 0) {
            return getScrollViewHeightWhenNoContact(i2);
        }
        return scroll_margin_bottom_solid;
    }

    private final void configOptionButtonSize(int i, int i2) {
        int solid_side_margin;
        if (i < 720) {
            this.mOptionButtonHeight = getNARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT();
            this.mOptionButtonWidth = getNARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT();
            return;
        }
        if (!C1892407Mp.LIZIZ() && i2 > 4) {
            solid_side_margin = (((i - getSOLID_SIDE_MARGIN()) - (getSOLID_MID_MARGIN() * 4)) * 6) / 25;
        } else {
            solid_side_margin = ((i - (getSOLID_SIDE_MARGIN() * 2)) - (getSOLID_MID_MARGIN() * 3)) / 4;
        }
        this.mOptionButtonWidth = solid_side_margin;
        this.mOptionButtonHeight = solid_side_margin;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r3 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.C07MS> getOptionItems(boolean r7, java.lang.Boolean r8) {
        /*
            r6 = this;
            boolean r0 = X.C1892407Mp.LIZIZ()
            java.lang.String r1 = "DislikeOptionsBottomDialog"
            r3 = 0
            if (r0 == 0) goto L46
            java.lang.String r0 = "button area has two lines"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r6.mActionsManager
            if (r0 == 0) goto L16
            java.util.List r3 = r0.LJJ(r8)
        L16:
            X.04YG r5 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r6.dataCenter
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r5, r4, r1, r0)
            if (r0 == 0) goto L3e
            X.04Zy r0 = r0.Il1()
            if (r0 == 0) goto L3e
            java.lang.Object r2 = r0.getValue()
            X.078C r2 = (X.C078C) r2
            if (r2 == 0) goto L3e
            if (r3 == 0) goto L40
            kotlin.jvm.internal.ALambdaS887S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 740(0x2e4, float:1.037E-42)
            r1.<init>(r2, r0)
            kotlin.collections.CollectionsKt.removeAll(r3, r1)
        L3d:
            return r3
        L3e:
            if (r3 != 0) goto L3d
        L40:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L46:
            boolean r0 = X.C1892407Mp.LIZJ()
            if (r0 == 0) goto L5a
            java.lang.String r0 = "one line with patch"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r6.mActionsManager
            if (r0 == 0) goto L16
            java.util.List r3 = r0.LJIL(r8)
            goto L16
        L5a:
            java.lang.String r0 = "keep current state"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r6.mActionsManager
            if (r0 == 0) goto L16
            java.util.List r3 = r0.LJIILIIL(r8, r7)
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog.getOptionItems(boolean, java.lang.Boolean):java.util.List");
    }

    private final void configTwoLineItems(List<C07MU> list, Context context) {
        List<C07MU> listTake = CollectionsKt___CollectionsKt.take(list, (int) Math.ceil(list.size() / 2.0d));
        List<C07MU> listTakeLast = CollectionsKt___CollectionsKt.takeLast(list, list.size() / 2);
        LinearLayout linearLayout = this.mSecondOptionItemLayout;
        int i = 0;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        int i2 = 0;
        for (C07MU c07mu : listTake) {
            int i3 = i2 + 1;
            OptionAction optionAction = c07mu.LIZIZ;
            if (optionAction != null) {
                optionAction.LIZLLL(AFLambdaS355S0000000_3.get$arr$(462));
            }
            insertItemIntoHorizontalScroll(c07mu, generateOptionButtonParams(this.mScreenWidth, listTake.size(), i2), context, this.mOptionsItemTargetLayout);
            i2 = i3;
        }
        for (C07MU c07mu2 : listTakeLast) {
            int i4 = i + 1;
            OptionAction optionAction2 = c07mu2.LIZIZ;
            if (optionAction2 != null) {
                optionAction2.LIZLLL(AFLambdaS355S0000000_3.get$arr$(462));
            }
            insertItemIntoHorizontalScroll(c07mu2, generateOptionButtonParams(this.mScreenWidth, listTakeLast.size(), i), context, this.mSecondOptionItemLayout);
            i = i4;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        ILiveFeedbackManager iLiveFeedbackManagerCreateFeedbackManager;
        Intrinsics.checkNotNullParameter(view, "view");
        this.dismiss = false;
        this.mRootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.root);
        this.mOptionsView = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.sov);
        InterfaceC1787506sY interfaceC1787506sY = new InterfaceC1787506sY() { // from class: com.bytedance.android.livesdk.dislike.DislikeOptionsBottomDialog.onViewCreated.1
            @Override // X.InterfaceC1787506sY
            public final void dismiss() {
                this.dismiss();
            }

            @Override // X.InterfaceC1787506sY
            public final Context getContext() {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return context;
            }

            @Override // X.InterfaceC1787506sY
            public final boolean LIZIZ() {
                ILiveFeedbackManager iLiveFeedbackManager;
                if (!this.isAdFeedbackMode() || (iLiveFeedbackManager = this.mAdFeedbackManager) == null || !iLiveFeedbackManager.enableOptionsStyle()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1787506sY
            public final void refreshData() {
                User owner = null;
                if (C1781506ra.LIZ.getValue().booleanValue()) {
                    Room room = this.getRoom();
                    if (room != null) {
                        owner = room.getOwner();
                    }
                    FollowUtil.LIZJ(owner, "DislikeOptionsBottomDialog-onViewCreated-2", this.getRoom(), true, new ALambdaS887S0100000_3(this, 741));
                    return;
                }
                this.addOptionItemView(true, null);
            }

            @Override // X.InterfaceC1787506sY
            public final void LIZ() {
                ViewGroup.LayoutParams layoutParams;
                DislikeOptionsBottomDialog dislikeOptionsBottomDialog = this;
                if (dislikeOptionsBottomDialog.hasAdFeedback && dislikeOptionsBottomDialog.imContactItemCount <= 1) {
                    View view2 = dislikeOptionsBottomDialog.mRootView;
                    if (view2 != null) {
                        layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -2;
                        }
                    } else {
                        layoutParams = null;
                    }
                    View view3 = this.mRootView;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                }
                DislikeOptionsBottomDialog dislikeOptionsBottomDialog2 = this;
                LinearLayout linearLayout = dislikeOptionsBottomDialog2.mOptionsView;
                if (linearLayout != null) {
                    Iterator it = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(UtilityKotlinExtentionsKt.LJII(linearLayout), new ALambdaS887S0100000_3(dislikeOptionsBottomDialog2, 742))).iterator();
                    while (it.hasNext()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, (View) it.next());
                    }
                }
                ILiveFeedbackManager iLiveFeedbackManager = this.mAdFeedbackManager;
                if (iLiveFeedbackManager != null) {
                    iLiveFeedbackManager.showFeedbackView();
                }
            }
        };
        Room room = this.room;
        String str = this.enterFrom;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.enterSource;
        if (str3 != null) {
            str2 = str3;
        }
        this.mActionsManager = new ActionsManager(interfaceC1787506sY, room, str, str2, this.dataCenter);
        LLPanelPreprocessor lLPanelPreprocessor = this.preProcessor;
        if (lLPanelPreprocessor != null) {
            this.mActionsManager = lLPanelPreprocessor.LJIIIZ;
        }
        this.mScreenWidth = UIUtils.getScreenWidth(getContext());
        if (FoldScreenUtils.LJ() && C917970Zt2.LIZIZ.getValue().getEnableExperience()) {
            this.mScreenWidth = UtilityKotlinExtentionsKt.LJIIJ(375);
        }
        this.mScreenHeight = UIUtils.getScreenHeight(getContext());
        this.shareFansHelper = new C1771506py(this.room);
        LiveFeedbackParams adFeedbackParams = getAdFeedbackParams();
        User owner = null;
        if (adFeedbackParams != null) {
            IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
            if (iHostLiveAd != null) {
                iLiveFeedbackManagerCreateFeedbackManager = iHostLiveAd.createFeedbackManager(adFeedbackParams);
            } else {
                iLiveFeedbackManagerCreateFeedbackManager = null;
            }
            this.mAdFeedbackManager = iLiveFeedbackManagerCreateFeedbackManager;
        }
        if (C1781506ra.LIZ.getValue().booleanValue()) {
            Room room2 = this.room;
            if (room2 != null) {
                owner = room2.getOwner();
            }
            FollowUtil.LIZJ(owner, "DislikeOptionsBottomDialog-onViewCreated-1", this.room, true, new ALambdaS887S0100000_3(this, 743));
        } else {
            addOptionItemView(false, null);
        }
        logDialogShow();
        IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
        if (iScreenRotateService != null) {
            iScreenRotateService.registerOnConfigChanged(this.dataCenter, new C07CJ() { // from class: X.07Mk
                @Override // X.C07CJ, X.C07N6
                public final void LIZIZ(int i) {
                    int screenWidth;
                    DislikeOptionsBottomDialog dislikeOptionsBottomDialog = this.LIZ;
                    if (i == 0) {
                        screenWidth = UtilityKotlinExtentionsKt.LJIIJ(375);
                    } else {
                        screenWidth = UIUtils.getScreenWidth(dislikeOptionsBottomDialog.getContext());
                    }
                    dislikeOptionsBottomDialog.mScreenWidth = screenWidth;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.util.List] */
    public final void addOptionItemView(boolean z, Boolean bool) {
        ?? optionItems;
        Object systemService;
        List mutableList;
        int iValueOf;
        RoomAuthStatus.Style style;
        Object next;
        ActionsManager actionsManager;
        C07MU c07muLJIILL;
        long roomId;
        User owner;
        RoomAuthStatus.Style style2;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
        RoomAuthStatus roomAuthStatus2;
        List<String> list;
        Vibrator vibrator;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        List<? extends C07MS> list2 = this.preloadButtons;
        if (list2 != null && (!list2.isEmpty())) {
            optionItems = new ArrayList(list2);
        } else {
            optionItems = getOptionItems(z, bool);
        }
        objectRef.element = optionItems;
        if (optionItems.size() == 0) {
            ALogger.i("DislikeOptionsBottomDialog", "options is empty, dismiss now");
            dismiss();
        }
        if (C1892407Mp.LIZIZ()) {
            this.mOriginButtonItemNum = ((List) objectRef.element).size();
            this.mButtonLineNum = 2;
        }
        this.mIsRefreshData = z;
        this.mExpectHeight = ((int) (getHEIGHT_ITEM() * 5.5f)) + getHEIGHT_OFFSET();
        Context context = getContext();
        if (context != null) {
            systemService = context.getSystemService("vibrator");
        } else {
            systemService = null;
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            vibrator.vibrate(15L);
        }
        ReportConfig value = C18558078n.LIZ.getValue();
        if (value != null && (list = value.longPressShowList) != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        if (DislikeConfigUtils.isHideShare() && mutableList != null) {
            mutableList.remove("message");
        }
        if (new SettingKey<Boolean>() { // from class: X.07Mv
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (TTLiveSDKContext.getHostService() == null) {
                SafetyGuard.ensureNotReachHere("长按面板获取 TTLiveSDKContext.getHostService() 为 null");
                safeDismiss("长按面板获取 TTLiveSDKContext.getHostService() 为 null");
                return;
            } else if (((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ() == null) {
                SafetyGuard.ensureNotReachHere("长按面板获取 TTLiveSDKContext.getHostService().user() 为 null");
                safeDismiss("长按面板获取 TTLiveSDKContext.getHostService().user() 为 null");
                return;
            }
        }
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            addShareLiveToDailyItemView((List) objectRef.element);
            addOptionItemView((List) objectRef.element);
            return;
        }
        ?? r0 = (List) objectRef.element;
        sortItemListIfWatchLater(r0);
        objectRef.element = r0;
        if (mutableList != null && !mutableList.contains("message")) {
            addOptionItemView((List) objectRef.element);
            return;
        }
        Room room = this.room;
        if (room != null && (roomAuthStatus2 = room.getRoomAuthStatus()) != null) {
            iValueOf = Integer.valueOf(roomAuthStatus2.showShare);
        } else {
            iValueOf = 0;
        }
        this.status = iValueOf;
        Room room2 = this.room;
        if (room2 != null && (roomAuthStatus = room2.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus.roomAuthSpecialStyle) != null) {
            style = roomAuthSpecialStyle.shareStyle;
        } else {
            style = null;
        }
        this.shareStyle = style;
        Integer num = this.status;
        if (num != null && num.intValue() == 2 && ((style2 = this.shareStyle) == null || style2.unableStyle == 0)) {
            addOptionItemView((List) objectRef.element);
            return;
        }
        Room room3 = this.room;
        if (room3 != null && (owner = room3.getOwner()) != null && owner.getSecret() == 1) {
            addOptionItemView((List) objectRef.element);
            C07YI c07yiLIZ = C1460470o02.LIZ(null, this.room.getRoomId());
            if (c07yiLIZ != null) {
                c07yiLIZ.Nl(PanelName.LongPress, this.panelInfoProvider);
            }
            sendLivePanelEvent(true);
            return;
        }
        if (LiveFlavorUtils.isDouyin) {
            addShareFansItemView((List) objectRef.element);
            addShareLiveToDailyItemView((List) objectRef.element);
            addRecommendLiveItemView((List) objectRef.element);
            List<? extends C07MS> list3 = this.preloadImContacts;
            if (list3 != null && (!list3.isEmpty())) {
                ((List) objectRef.element).addAll(list3);
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C07MS) next).LIZ == ItemType.MORE_FRIENDS) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C07MS c07ms = (C07MS) next;
                if (c07ms == null || !(c07ms instanceof C07MU) || (c07muLJIILL = (C07MU) c07ms) == null) {
                    Integer num2 = this.status;
                    if ((num2 == null || num2.intValue() != 2) && (actionsManager = this.mActionsManager) != null) {
                        c07muLJIILL = actionsManager.LJIILL();
                    } else {
                        c07muLJIILL = null;
                    }
                }
                this.mToMoreFriendItem = c07muLJIILL;
                addOptionItemView((List) objectRef.element);
                Room room4 = this.room;
                if (room4 != null) {
                    roomId = room4.getRoomId();
                } else {
                    roomId = 0;
                }
                C07YI c07yiLIZ2 = C1460470o02.LIZ(null, roomId);
                if (c07yiLIZ2 != null) {
                    c07yiLIZ2.Nl(PanelName.LongPress, this.panelInfoProvider);
                }
                sendLivePanelEvent(true);
                LivePanelsOptUtil.LIZLLL(this.dataCenter);
                return;
            }
            C1606010rmm.LIZIZ.user().loadRecentContact(25, new InterfaceC20610315e6() { // from class: X.07MZ
                @Override // X.InterfaceC20610315e6
                public final void onLoadError(Throwable th) {
                    long roomId2;
                    if (!this.LIZ.isAdded()) {
                        return;
                    }
                    this.LIZ.addOptionItemView(objectRef.element);
                    Room room5 = this.LIZ.getRoom();
                    if (room5 != null) {
                        roomId2 = room5.getRoomId();
                    } else {
                        roomId2 = 0;
                    }
                    C07YI c07yiLIZ3 = C1460470o02.LIZ(null, roomId2);
                    if (c07yiLIZ3 != null) {
                        c07yiLIZ3.Nl(PanelName.LongPress, this.LIZ.panelInfoProvider);
                    }
                    this.LIZ.sendLivePanelEvent(true);
                }

                @Override // X.InterfaceC20610315e6
                public final void onLoadSuccess(List<C1585380rFV> list4) {
                    DislikeOptionsBottomDialog dislikeOptionsBottomDialog;
                    ActionsManager actionsManager2;
                    long roomId2;
                    if (this.LIZ.isAdded() && (actionsManager2 = (dislikeOptionsBottomDialog = this.LIZ).mActionsManager) != null) {
                        Ref.ObjectRef<List<C07MS>> objectRef2 = objectRef;
                        if (list4 != null && (!list4.isEmpty())) {
                            if (dislikeOptionsBottomDialog.canUseItem(ItemIdentity.IM_MESSAGE.getKey())) {
                                for (C1585380rFV contact : list4) {
                                    List<C07MS> list5 = objectRef2.element;
                                    Intrinsics.checkNotNullParameter(contact, "contact");
                                    list5.add(new C1891507Mg(contact, new C06U3(actionsManager2, contact), ItemType.IM_MESSAGE));
                                }
                            }
                            Integer num3 = dislikeOptionsBottomDialog.status;
                            if ((num3 == null || num3.intValue() != 2) && dislikeOptionsBottomDialog.canUseItem(ItemIdentity.MORE_FRIENDS.getKey())) {
                                C07MU c07muLJIILL2 = actionsManager2.LJIILL();
                                objectRef2.element.add(c07muLJIILL2);
                                dislikeOptionsBottomDialog.mToMoreFriendItem = c07muLJIILL2;
                            }
                            C1606010rmm.LIZIZ.user().fetchActiveStatusList(dislikeOptionsBottomDialog, list4);
                        }
                        dislikeOptionsBottomDialog.addOptionItemView(objectRef2.element);
                        Room room5 = actionsManager2.LIZIZ;
                        if (room5 != null) {
                            roomId2 = room5.getRoomId();
                        } else {
                            roomId2 = 0;
                        }
                        C07YI c07yiLIZ3 = C1460470o02.LIZ(null, roomId2);
                        if (c07yiLIZ3 != null) {
                            c07yiLIZ3.Nl(PanelName.LongPress, dislikeOptionsBottomDialog.panelInfoProvider);
                        }
                        dislikeOptionsBottomDialog.sendLivePanelEvent(true);
                        LivePanelsOptUtil.LIZLLL(actionsManager2.LIZLLL);
                    }
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a19, viewGroup, false);
    }

    private final void insertSingleOptionIntoFirst(C07MU c07mu, Context context, LinearLayout linearLayout) {
        View viewInflate = getLayoutInflater().inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a22, linearLayout);
        if (viewInflate != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.icon);
            if (imageView != null) {
                imageView.setImageResource(c07mu.LIZJ.LIZ);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, com.ss.android.ugc.aweme.R.id.desc);
            if (textView != null) {
                textView.setText(context.getResources().getText(c07mu.LIZJ.LIZIZ));
                String str = c07mu.LIZJ.LIZJ;
                if (str != null && str.length() > 0) {
                    CharSequence text = c07mu.LIZJ.LIZJ;
                    if (text == null) {
                        text = textView.getText();
                    }
                    textView.setText(text);
                }
                TextPaint paint = textView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(c07mu, 177));
            if (this.supportShowAndDismissCallback) {
                OptionAction optionAction = c07mu.LIZIZ;
                if (optionAction.LIZLLL) {
                    optionAction.LIZLLL(AFLambdaS355S0000000_3.get$arr$(462));
                }
            }
        }
    }

    private final LinearLayout.LayoutParams generateOptionButtonParams(int i, int i2, int i3) {
        int narrow_screen_mid_margin;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = getSOLID_BUTTON_TOP_MARGIN();
        layoutParams.bottomMargin = getSOLID_BUTTON_BOTTOM_MARGIN();
        if (i < 720) {
            layoutParams.width = this.mOptionButtonWidth;
            layoutParams.height = this.mOptionButtonHeight;
            if (i3 == 0) {
                narrow_screen_mid_margin = getNARROW_SCREEN_LEFT_MARGIN();
            } else {
                narrow_screen_mid_margin = getNARROW_SCREEN_MID_MARGIN();
            }
            layoutParams.leftMargin = narrow_screen_mid_margin;
            return layoutParams;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3 && i2 != 4) {
                layoutParams.width = this.mOptionButtonWidth;
                layoutParams.height = getRECT_BUTTON_DEFAULT_HEIGHT();
                layoutParams.rightMargin = 0;
            } else if (C1892407Mp.LIZIZ() && this.mOriginButtonItemNum > 6) {
                layoutParams.width = this.mOptionButtonWidth;
                layoutParams.height = getRECT_BUTTON_DEFAULT_HEIGHT();
                layoutParams.rightMargin = 0;
            } else {
                layoutParams.width = 0;
                layoutParams.height = getRECT_BUTTON_DEFAULT_HEIGHT();
                layoutParams.weight = 1.0f;
            }
        } else {
            layoutParams.width = 0;
            layoutParams.height = getSINGLE_BUTTON_HEIGHT();
            layoutParams.gravity = 8388611;
            layoutParams.weight = 1.0f;
            layoutParams.rightMargin = getSOLID_SIDE_MARGIN();
        }
        if (i3 == 0) {
            layoutParams.leftMargin = getSOLID_SIDE_MARGIN();
            return layoutParams;
        }
        if (i3 == i2 - 1) {
            layoutParams.leftMargin = getSOLID_MID_MARGIN();
            layoutParams.rightMargin = getSOLID_SIDE_MARGIN();
            return layoutParams;
        }
        layoutParams.leftMargin = getSOLID_MID_MARGIN();
        return layoutParams;
    }

    private final void insertItemIntoHorizontalScroll(C07MU c07mu, LinearLayout.LayoutParams layoutParams, Context context, LinearLayout linearLayout) {
        C07MY c07myPoll;
        C1891007Mb viewRecycler = getViewRecycler();
        LinkedList<C07MY> linkedList = viewRecycler.b;
        String ownerUserIdString = null;
        if (viewRecycler.Yk1() && linkedList != null && (c07myPoll = linkedList.poll()) != null) {
            boolean z = LivePanelsOptUtil.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("使用了缓存：");
            sb.append(c07myPoll.getClass().getSimpleName());
            LivePanelsOptUtil.LIZJ(StringBuilderCache.release(sb));
            PoolUtilKt.removeParent(c07myPoll);
        } else {
            c07myPoll = null;
        }
        C07MY c07my = c07myPoll;
        if (c07my == null) {
            c07my = new C07MY(context);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c07my, new ACListenerS41S0100000_3(c07mu, 176));
        c07my.LIZ(c07mu.LIZJ);
        OptionAction optionAction = c07mu.LIZIZ;
        if (optionAction instanceof NotifyAction) {
            long j = this.pushStatus;
            if (j != 0) {
                ((NotifyAction) optionAction).LJFF = j;
                int iLIZ = C1408020mdR.LIZ(j);
                if (!this.isSendLog) {
                    Long lValueOf = Long.valueOf(this.pushStatus);
                    Room room = this.room;
                    if (room != null) {
                        ownerUserIdString = room.getOwnerUserIdString();
                    }
                    C1408020mdR.LIZJ(lValueOf, this.isSendLog, ownerUserIdString, "long_press");
                    this.isSendLog = true;
                }
                C1891107Mc c1891107Mc = c07mu.LIZJ;
                c07my.LIZ(new C1891107Mc(iLIZ, c1891107Mc.LIZIZ, c1891107Mc.LIZJ, c1891107Mc.LIZLLL, false, false, null, 112));
            }
            this.mNotifyView = c07my;
            this.mNotifyAction = (NotifyAction) c07mu.LIZIZ;
        }
        if (linearLayout != null) {
            linearLayout.addView(c07my, layoutParams);
        }
        if (this.supportShowAndDismissCallback) {
            OptionAction optionAction2 = c07mu.LIZIZ;
            if (optionAction2.LIZLLL) {
                optionAction2.LIZLLL(AFLambdaS355S0000000_3.get$arr$(462));
            }
        }
    }

    private final void insertMoreContactItemIntoLast(C07MU item, ViewGroup.LayoutParams layoutParams, Context context, LinearLayout linearLayout) {
        C06SN c06snPoll;
        Pair<Boolean, String> pair;
        TextView textView;
        C1891007Mb viewRecycler = getViewRecycler();
        LinkedList<C06SN> linkedList = viewRecycler.a;
        if (viewRecycler.Yk1() && linkedList != null && (c06snPoll = linkedList.poll()) != null) {
            boolean z = LivePanelsOptUtil.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("使用了缓存：");
            sb.append(c06snPoll.getClass().getSimpleName());
            LivePanelsOptUtil.LIZJ(StringBuilderCache.release(sb));
            PoolUtilKt.removeParent(c06snPoll);
        } else {
            c06snPoll = null;
        }
        C06SN c06sn = c06snPoll;
        if (c06sn != null) {
            PoolUtilKt.removeParent(c06sn);
        } else {
            c06sn = new C06SN(context);
        }
        Intrinsics.checkNotNullParameter(item, "item");
        c06sn.b = item.LIZIZ;
        IMMoreContactDescItemLayout iMMoreContactDescItemLayout = c06sn.a;
        C1891107Mc vo = item.LIZJ;
        iMMoreContactDescItemLayout.getClass();
        Intrinsics.checkNotNullParameter(vo, "vo");
        ImageView imageView = iMMoreContactDescItemLayout.b;
        if (imageView != null) {
            imageView.setImageResource(vo.LIZ);
        }
        TextView textView2 = iMMoreContactDescItemLayout.a;
        if (textView2 != null) {
            textView2.setText(iMMoreContactDescItemLayout.getContext().getResources().getText(vo.LIZIZ));
        }
        String str = vo.LIZJ;
        if (str != null && str.length() > 0 && (textView = iMMoreContactDescItemLayout.a) != null) {
            textView.setText(vo.LIZJ);
        }
        c06sn.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f086356);
        if (linearLayout != null) {
            linearLayout.addView(c06sn, layoutParams);
        }
        ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        if (iLiveShareService == null || (pair = iLiveShareService.getSharePanelMoreText()) == null) {
            pair = new Pair<>(Boolean.FALSE, "");
        }
        boolean zBooleanValue = pair.getFirst().booleanValue();
        String text = pair.getSecond();
        if (zBooleanValue) {
            Intrinsics.checkNotNullParameter(text, "text");
            IMMoreContactDescItemLayout iMMoreContactDescItemLayout2 = c06sn.a;
            TextView textView3 = iMMoreContactDescItemLayout2.a;
            if (textView3 != null) {
                textView3.setText(text);
            }
            TextView textView4 = iMMoreContactDescItemLayout2.a;
            if (textView4 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) textView4.getText());
                sb2.append(" 按钮");
                textView4.setContentDescription(StringBuilderCache.release(sb2));
            }
        }
    }

    public final void refreshData(boolean z, Boolean bool, List<? extends C07MS> buttons, List<? extends C07MS> contacts, C07MS c07ms) {
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.preloadButtons = buttons;
        this.preloadImContacts = contacts;
        this.watchLaterItem = c07ms;
        if (!isShowing()) {
            return;
        }
        addOptionItemView(z, bool);
    }

    public DislikeOptionsBottomDialog(Room room, String str, String str2, Boolean bool, Bundle bundle) {
        long pushStatus;
        User owner;
        FollowInfo followInfo;
        this.room = room;
        this.enterFrom = str;
        this.enterSource = str2;
        this.isHideInteraction = bool;
        this.args = bundle;
        this.SOLID_SIDE_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(287));
        this.SOLID_MID_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(286));
        this.SOLID_BUTTON_TOP_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(285));
        this.SOLID_BUTTON_BOTTOM_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 335));
        this.SOLID_BUTTON_BOTTOM_MARGIN_EMPTY$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(284));
        this.SINGLE_BUTTON_HEIGHT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(283));
        this.RECT_BUTTON_DEFAULT_HEIGHT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(282));
        this.NARROW_SCREEN_RECT_BUTTON_WIDTH_HEIGHT$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(281));
        this.NARROW_SCREEN_LEFT_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 332));
        this.NARROW_SCREEN_MID_MARGIN$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 333));
        this.SCROLL_MARGIN_BOTTOM_SOLID$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 334));
        this.HEIGHT_OFFSET$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(280));
        this.HEIGHT_ITEM$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(279));
        if (room != null && (owner = room.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            pushStatus = followInfo.getPushStatus();
        } else {
            pushStatus = 2;
        }
        this.pushStatus = pushStatus;
        this.mButtonLineNum = 1;
        this.mAdCategoryDetail = new JSONArray();
        this.mAdFilterWords = new JSONArray();
        this.adNotInterestedShowViewList = new ArrayList();
        this.viewRecycler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 336));
        this.panelInfoProvider = new InterfaceC1484970odY() { // from class: X.07Md
            @Override // X.InterfaceC1484970odY
            public final PanelName LIZIZ() {
                return PanelName.LongPress;
            }

            @Override // X.InterfaceC1484970odY
            public final int getUnionId() {
                return hashCode();
            }

            @Override // X.InterfaceC1484970odY
            public final void LIZ(final Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                final DislikeOptionsBottomDialog dislikeOptionsBottomDialog = this.LIZ;
                View view = dislikeOptionsBottomDialog.mRootView;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.07Mi
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int height;
                            Function1<Integer, Unit> function1 = continueAction;
                            View view2 = dislikeOptionsBottomDialog.mRootView;
                            if (view2 != null) {
                                height = view2.getHeight();
                            } else {
                                height = 0;
                            }
                            function1.invoke(Integer.valueOf(height));
                        }
                    });
                } else {
                    stopAction.invoke("root view is null");
                }
            }
        };
        setNoTitleAndCancelOutside(true);
        preParseAdFeedbackData();
        this.shouldUseNewPanel = C917970Zt2.LIZIZ.getValue().getEnableExperience() && FoldScreenUtils.LJFF();
        this.enableAdaptFold = getShouldUseNewPanel();
    }
}
