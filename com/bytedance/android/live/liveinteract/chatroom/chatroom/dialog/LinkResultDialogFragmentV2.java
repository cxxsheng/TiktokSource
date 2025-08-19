package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import X.C0BK6;
import X.C0BP1;
import X.C0BP2;
import X.C0BP5;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C285720B1r;
import X.C291760BOx;
import X.C291770BOy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LiveAvatarCircleView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.LiveAvatarViewAnimManager;
import com.bytedance.android.live.liveinteract.view.MarqueeTextView;
import com.bytedance.android.live.livelink.api.multilink.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.model.AudienceLeaveSourceEnum;
import com.bytedance.android.livesdk.chatroom.model.IAudienceLeaveInfoResponse;
import com.bytedance.android.livesdk.chatroom.model.IAudienceRecommendRoomResponse;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.IUserInfoInLinkmic;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceRecommendItem;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class LinkResultDialogFragmentV2 extends LiveDialogFragment {
    public static long FETCH_DELAY_SEC;
    public static final long RECOVER_DELAY_SEC;
    public C12M5<IAudienceLeaveInfoResponse> audienceLeaveInfoResponse;
    public BannerWidget bannerWidget;
    public Boolean hasBanner;
    public int kickOutSource;
    public LinkmicAudienceRecommendItem linkmicAudienceRecommendItem;
    public long mAddFollowerCount;
    public C0BP1 mBannerCallback;
    public long mLinkDuration;
    public String mLinkmicUniqueId;
    public long mScoreBeyond;
    public static final C291760BOx Companion = new C291760BOx();
    public static final String TAG = "LinkResultDialogFragment";
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public String mFanTicket = "0";
    public int mLeaveSource = AudienceLeaveSourceEnum.AudienceLeave_Unknown.getValue();
    public final LiveAvatarViewAnimManager liveAvatarAnimManager = new LiveAvatarViewAnimManager();

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(ILeaveChannelResponse iLeaveChannelResponse, AudienceLeaveSourceEnum audienceLeaveSourceEnum, C0BP1 c0bp1) {
        Companion.getClass();
        return C291760BOx.LIZ(iLeaveChannelResponse, audienceLeaveSourceEnum, c0bp1);
    }

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(ILinkerKickOutContent iLinkerKickOutContent, AudienceLeaveSourceEnum audienceLeaveSourceEnum, C0BP1 c0bp1) {
        Companion.getClass();
        return C291760BOx.LIZIZ(iLinkerKickOutContent, audienceLeaveSourceEnum, c0bp1);
    }

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(LinkerSysKickOutContent linkerSysKickOutContent, AudienceLeaveSourceEnum audienceLeaveSourceEnum, C0BP1 c0bp1) {
        Companion.getClass();
        return C291760BOx.LIZJ(linkerSysKickOutContent, audienceLeaveSourceEnum, c0bp1);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/LinkResultDialogFragmentV2";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LinkResultDialogFragmentV2";
    }

    public static final String getTAG() {
        Companion.getClass();
        return TAG;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.clear();
    }

    private final void initListener() {
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C291770BOy.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 82), 39), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(39), 39)), this.compositeDisposable);
    }

    static {
        long j;
        ReadOnlyProperty readOnlyProperty = C0Q6W.Z3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        String str = (String) ((Map) readOnlyProperty.getValue(null, kPropertyArr[490])).get("fetch_delay");
        long j2 = 1000;
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 1000;
        }
        FETCH_DELAY_SEC = j;
        String str2 = (String) ((Map) readOnlyProperty.getValue(null, kPropertyArr[490])).get("recover_delay");
        if (str2 != null) {
            j2 = Long.parseLong(str2);
        }
        RECOVER_DELAY_SEC = j2;
    }

    public final void changeRecommendRoom() {
        LinkApi linkApi;
        Single<C12M5<IAudienceRecommendRoomResponse>> singleAudienceRecommendRoom;
        Disposable disposableSubscribe;
        LiveClient liveClient = LiveClient.get();
        if (liveClient != null && (linkApi = (LinkApi) liveClient.getService(LinkApi.class)) != null && (singleAudienceRecommendRoom = linkApi.audienceRecommendRoom(C309430Bxq.LJJJJZ())) != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Single<R> singleCompose = singleAudienceRecommendRoom.compose(new C945080aal());
            if (singleCompose != 0 && (disposableSubscribe = singleCompose.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 40), 39), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 81), 39))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
            }
        }
    }

    public final void initBasicView() {
        int i;
        if (this.mLinkDuration < 60) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2k3_res_0x7f0ab9ca);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mLinkDuration);
            sb.append(" 秒");
            textView.setText(StringBuilderCache.release(sb));
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id._2k3_res_0x7f0ab9ca);
            StringBuilder sb2 = StringBuilderCache.get();
            long j = this.mLinkDuration;
            long j2 = 60;
            long j3 = j / j2;
            if (j % j2 > 0) {
                i = 1;
            } else {
                i = 0;
            }
            sb2.append(j3 + i);
            sb2.append(" 分");
            textView2.setText(StringBuilderCache.release(sb2));
        }
        ((TextView) _$_findCachedViewById(R.id._1_g_res_0x7f0ab7a4)).setText(this.mFanTicket);
        ((TextView) _$_findCachedViewById(R.id._1l__res_0x7f0ab3ad)).setText(String.valueOf(this.mAddFollowerCount));
        if (((Boolean) C668970Q5s.k1.getValue(null, C668970Q5s.LIZ[347])).booleanValue()) {
            ((TextView) _$_findCachedViewById(R.id.btn_go_to_link)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f8f));
        } else {
            ((TextView) _$_findCachedViewById(R.id.btn_go_to_link)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f8e));
        }
    }

    public final void tryReportLinkResultPageShow() {
        String string;
        String addFanTicketStr;
        String addFanTicketStr2;
        Long scoreMoreThan;
        String string2;
        Long linkDuration;
        IAudienceLeaveInfoResponse iAudienceLeaveInfoResponse;
        if (this.mBannerCallback != null && this.hasBanner != null) {
            C12M5<IAudienceLeaveInfoResponse> c12m5 = this.audienceLeaveInfoResponse;
            IUserInfoInLinkmic userInfoInLinkmic = null;
            if (c12m5 != null && c12m5.LIZJ != null) {
                if (c12m5 != null && (iAudienceLeaveInfoResponse = c12m5.LIZJ) != null) {
                    userInfoInLinkmic = iAudienceLeaveInfoResponse.getUserInfoInLinkmic();
                }
                Pair[] pairArr = new Pair[4];
                String str = "";
                if (userInfoInLinkmic == null || (linkDuration = userInfoInLinkmic.getLinkDuration()) == null || (string = linkDuration.toString()) == null) {
                    string = "";
                }
                pairArr[0] = TuplesKt.to("link_duration", string);
                if (userInfoInLinkmic == null || (addFanTicketStr = userInfoInLinkmic.getAddFanTicketStr()) == null) {
                    addFanTicketStr = "";
                }
                pairArr[1] = TuplesKt.to("money", addFanTicketStr);
                if (userInfoInLinkmic == null || (addFanTicketStr2 = userInfoInLinkmic.getAddFanTicketStr()) == null) {
                    addFanTicketStr2 = "";
                }
                pairArr[2] = TuplesKt.to("new_fans_cnt", addFanTicketStr2);
                if (userInfoInLinkmic != null && (scoreMoreThan = userInfoInLinkmic.getScoreMoreThan()) != null && (string2 = scoreMoreThan.toString()) != null) {
                    str = string2;
                }
                pairArr[3] = TuplesKt.to("win_part", str);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                C0BP1 c0bp1 = this.mBannerCallback;
                if (c0bp1 != null) {
                    Boolean bool = this.hasBanner;
                    Intrinsics.checkNotNull(bool);
                    c0bp1.LIZ(mapMutableMapOf, bool.booleanValue());
                }
            }
        }
    }

    private final void initView() {
        IRoom value;
        long jLongValue;
        String idString;
        String text;
        IBaseUser anchor;
        Long roomId;
        LinkApi linkApi;
        Disposable disposableSubscribe;
        initBasicView();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.bannerWidget = new BannerWidget(value, 25L, "chat_effect_feedback_panel", null, new C0BP1() { // from class: X.0BOz
            @Override // X.C0BP1
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C0BP1
            public final void LIZ(Map map, boolean z) {
                this.LIZ.hasBanner = Boolean.valueOf(z);
                this.LIZ.tryReportLinkResultPageShow();
            }
        });
        WidgetManager.of(this, getView()).load(R.id.iu__res_0x7f0a3cdd, this.bannerWidget);
        LiveClient liveClient = LiveClient.get();
        String str = "";
        if (liveClient != null && (linkApi = (LinkApi) liveClient.getService(LinkApi.class)) != null) {
            long jLJJJJZ = C309430Bxq.LJJJJZ();
            String str2 = this.mLinkmicUniqueId;
            if (str2 == null) {
                str2 = "";
            }
            Single<C12M5<IAudienceLeaveInfoResponse>> singleAudienceLeaveInfo = linkApi.audienceLeaveInfo(jLJJJJZ, str2, this.mLeaveSource);
            if (singleAudienceLeaveInfo != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Single<R> singleCompose = singleAudienceLeaveInfo.compose(new C945080aal());
                if (singleCompose != 0 && (disposableSubscribe = singleCompose.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS889S0100000_5(this, 41), 39), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 83), 39))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.compositeDisposable);
                }
            }
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.btn_go_to_link);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 104));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.tv_link_change_room);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS43S0100000_6(this, 105));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xaq), new ACListenerS43S0100000_6(this, 106));
        LiveAvatarViewAnimManager liveAvatarViewAnimManager = this.liveAvatarAnimManager;
        ((ArrayList) liveAvatarViewAnimManager.LIZ).add(new C0BP2(_$_findCachedViewById(R.id.avatar_live_tag), _$_findCachedViewById(R.id.iv_recommend_room_avatar), (LiveAvatarCircleView) _$_findCachedViewById(R.id.circle_avatart_frame)));
        if (!((ArrayList) liveAvatarViewAnimManager.LIZ).isEmpty()) {
            AnimatorSet animatorSet = (AnimatorSet) liveAvatarViewAnimManager.LIZLLL.getValue();
            if (animatorSet != null) {
                animatorSet.play((Animator) liveAvatarViewAnimManager.LJ.getValue());
            }
            AnimatorSet animatorSet2 = (AnimatorSet) liveAvatarViewAnimManager.LIZLLL.getValue();
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
        LinkmicAudienceRecommendItem linkmicAudienceRecommendItem = this.linkmicAudienceRecommendItem;
        if (linkmicAudienceRecommendItem != null && (roomId = linkmicAudienceRecommendItem.getRoomId()) != null) {
            jLongValue = roomId.longValue();
        } else {
            jLongValue = 0;
        }
        LinkmicAudienceRecommendItem linkmicAudienceRecommendItem2 = this.linkmicAudienceRecommendItem;
        if (linkmicAudienceRecommendItem2 == null || (anchor = linkmicAudienceRecommendItem2.getAnchor()) == null || (idString = anchor.getIdString()) == null) {
            idString = "";
        }
        LinkmicAudienceRecommendItem linkmicAudienceRecommendItem3 = this.linkmicAudienceRecommendItem;
        if (linkmicAudienceRecommendItem3 != null && (text = linkmicAudienceRecommendItem3.getText()) != null) {
            str = text;
        }
        int i = this.mLeaveSource;
        int i2 = this.kickOutSource;
        HashMap map = new HashMap();
        map.put("to_room_id", String.valueOf(jLongValue));
        map.put("to_anchor_id", idString);
        map.put("recommend", str);
        map.put("connection_over_type", C0BK6.LIZ(i));
        map.put("connection_over_type_detail", C0BK6.LIZIZ(i, Integer.valueOf(i2)));
        map.put("user_type", "audience");
        map.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audience_breakpage_show", map, IRoom.class, C274780Aj3.class);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
            C0BP5.LIZIZ(window, 0, 14);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        long j;
        long j2;
        String string;
        int value;
        String string2;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c0d);
        Bundle arguments = getArguments();
        long j3 = 0;
        if (arguments != null) {
            j = arguments.getLong("KEY_LINK_DURATION", 0L);
        } else {
            j = 0;
        }
        this.mLinkDuration = j;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            j2 = arguments2.getLong("KEY_ADD_FOLLOWER_COUNT", 0L);
        } else {
            j2 = 0;
        }
        this.mAddFollowerCount = j2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            j3 = arguments3.getLong("KEY_SCORE_BEYOND", 0L);
        }
        this.mScoreBeyond = j3;
        Bundle arguments4 = getArguments();
        String str = "0";
        if (arguments4 != null && (string2 = arguments4.getString("KEY_FAN_TICKET", "0")) != null) {
            str = string2;
        }
        this.mFanTicket = str;
        Bundle arguments5 = getArguments();
        if (arguments5 != null) {
            string = arguments5.getString("KEY_LINK_LINKMIC_UNIQUE_ID");
        } else {
            string = null;
        }
        this.mLinkmicUniqueId = string;
        Bundle arguments6 = getArguments();
        if (arguments6 != null) {
            value = arguments6.getInt("KEY_LINK_LEAVE_SOURCE", AudienceLeaveSourceEnum.AudienceLeave_Unknown.getValue());
        } else {
            value = AudienceLeaveSourceEnum.AudienceLeave_Unknown.getValue();
        }
        this.mLeaveSource = value;
    }

    public final void handleRecommendRoomView(LinkmicAudienceRecommendItem linkmicAudienceRecommendItem) {
        IBaseUser anchor;
        IImageModel avatarThumb;
        long jLongValue;
        String idString;
        String text;
        IBaseUser anchor2;
        Long roomId;
        String text2;
        IBaseUser anchor3;
        IBaseUser anchor4;
        IAudienceLeaveInfoResponse iAudienceLeaveInfoResponse;
        C12M5<IAudienceLeaveInfoResponse> c12m5 = this.audienceLeaveInfoResponse;
        if (c12m5 != null && (iAudienceLeaveInfoResponse = c12m5.LIZJ) != null) {
            iAudienceLeaveInfoResponse.setLinkmicAudienceRecommendItem(linkmicAudienceRecommendItem);
        }
        this.linkmicAudienceRecommendItem = linkmicAudienceRecommendItem;
        String realNickName = null;
        if (linkmicAudienceRecommendItem != null && (anchor = linkmicAudienceRecommendItem.getAnchor()) != null && anchor.getRealNickName() != null) {
            UtilityKotlinExtentionsKt.LJIL(_$_findCachedViewById(R.id.kh_));
            UtilityKotlinExtentionsKt.LJIJI(_$_findCachedViewById(R.id.r_a_res_0x7f0a78ac));
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_recommend_room_avatar);
            if (linkmicAudienceRecommendItem != null && (anchor4 = linkmicAudienceRecommendItem.getAnchor()) != null) {
                avatarThumb = anchor4.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ImageUtil.LJIIL(imageView, avatarThumb);
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_room_recommend_name);
            if (textView != null) {
                if (linkmicAudienceRecommendItem != null && (anchor3 = linkmicAudienceRecommendItem.getAnchor()) != null) {
                    realNickName = anchor3.getRealNickName();
                }
                textView.setText(realNickName);
            }
            MarqueeTextView marqueeTextView = (MarqueeTextView) _$_findCachedViewById(R.id.tv_room_recommend_tips);
            if (marqueeTextView != null) {
                marqueeTextView.setFadingEdge(true);
            }
            MarqueeTextView marqueeTextView2 = (MarqueeTextView) _$_findCachedViewById(R.id.tv_room_recommend_tips);
            if (marqueeTextView2 != null) {
                marqueeTextView2.setInfinite(true);
            }
            MarqueeTextView marqueeTextView3 = (MarqueeTextView) _$_findCachedViewById(R.id.tv_room_recommend_tips);
            String str = "";
            if (marqueeTextView3 != null) {
                if (linkmicAudienceRecommendItem == null || (text2 = linkmicAudienceRecommendItem.getText()) == null) {
                    text2 = "";
                }
                marqueeTextView3.setOriginText(text2);
            }
            ((MarqueeTextView) _$_findCachedViewById(R.id.tv_room_recommend_tips)).LJIJJLI();
            LinkmicAudienceRecommendItem linkmicAudienceRecommendItem2 = this.linkmicAudienceRecommendItem;
            if (linkmicAudienceRecommendItem2 != null && (roomId = linkmicAudienceRecommendItem2.getRoomId()) != null) {
                jLongValue = roomId.longValue();
            } else {
                jLongValue = 0;
            }
            LinkmicAudienceRecommendItem linkmicAudienceRecommendItem3 = this.linkmicAudienceRecommendItem;
            if (linkmicAudienceRecommendItem3 == null || (anchor2 = linkmicAudienceRecommendItem3.getAnchor()) == null || (idString = anchor2.getIdString()) == null) {
                idString = "";
            }
            if (linkmicAudienceRecommendItem != null && (text = linkmicAudienceRecommendItem.getText()) != null) {
                str = text;
            }
            int i = this.mLeaveSource;
            int i2 = this.kickOutSource;
            HashMap map = new HashMap();
            map.put("to_room_id", String.valueOf(jLongValue));
            map.put("to_anchor_id", idString);
            map.put("recommend", str);
            map.put("connection_over_type", C0BK6.LIZ(i));
            map.put("connection_over_type_detail", C0BK6.LIZIZ(i, Integer.valueOf(i2)));
            map.put("user_id", ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
            MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audience_breakpage_room_show", map, IRoom.class, C274780Aj3.class);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initListener();
    }

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(ILinkerKickOutContent kickOutContent, AudienceLeaveSourceEnum liveSource) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(kickOutContent, "kickOutContent");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        return C291760BOx.LIZIZ(kickOutContent, liveSource, null);
    }

    public final void goUserRoom(Long l, IBaseUser iBaseUser) {
        if (l != null) {
            l.longValue();
            if (iBaseUser == null) {
                return;
            }
            dismiss();
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", "live_detail");
            bundle.putString("source", "link_result");
            bundle.putLong("from_room_id", C309430Bxq.LJJJJZ());
            bundle.putString("superior_page_from", "live_detail");
            bundle.putString("anchor_id", iBaseUser.getIdString());
            bundle.putString("enter_method", "link_result_page");
            bundle.putString("enter_from_merge", "live_detail");
            if (((Boolean) C668970Q5s.k1.getValue(null, C668970Q5s.LIZ[347])).booleanValue()) {
                bundle.putString("auto_link_mic", "true");
                bundle.putString("action", "apply");
                bundle.putInt("apply_type", LinkApplyType.LINK_FROM_LINK_RESULT.getValue());
            }
            RxBus.LIZJ().LIZ(new C285720B1r(l.longValue(), "live_detail", bundle));
        }
    }

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(ILeaveChannelResponse leaveChannelRsp, AudienceLeaveSourceEnum liveSource) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(leaveChannelRsp, "leaveChannelRsp");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        return C291760BOx.LIZ(leaveChannelRsp, liveSource, null);
    }

    @JvmStatic
    public static final LinkResultDialogFragmentV2 newInstance(LinkerSysKickOutContent sysKickOutContent, AudienceLeaveSourceEnum liveSource) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(sysKickOutContent, "sysKickOutContent");
        Intrinsics.checkNotNullParameter(liveSource, "liveSource");
        return C291760BOx.LIZJ(sysKickOutContent, liveSource, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gotoLynxContributionList(long r12, int r14) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkResultDialogFragmentV2.gotoLynxContributionList(long, int):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d39f7, viewGroup, false);
    }
}
