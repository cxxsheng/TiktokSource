package X;

import Y.AObjectS157S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bd.im.model.IIMShareCallback;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.im.platform.aweme.feed.sharedalbum.SharedAlbumDataExtension;
import com.im.platform.aweme.feed.sharedalbum.SharedAlbumFeedParam;
import com.im.platform.aweme.feed.sharedalbum.SharedAlbumUIExtension;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailFeedDataExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.aweme.feed.long_press_panel.LongPressPanelLauncher;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LongPressPanelOccasion;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory;
import com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.im.abtest.IMVideoPlayCacheConfigExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ctu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249191Ctu implements InterfaceC1848850y6S {
    public static final C2249191Ctu LIZ = new C2249191Ctu();
    public static final int LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    @Override // X.InterfaceC1848850y6S
    public final void LJI() {
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIIJZLJL() {
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIJIIJI() {
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIJIL() {
    }

    @Override // X.InterfaceC1848850y6S
    public final C19DI LJIILJJIL() {
        return C19DI.LIZIZ;
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJIILLIIL() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJJ() {
        return LJ;
    }

    @Override // X.InterfaceC1848850y6S
    public final C934170aJA LJJIFFI() {
        return C934170aJA.LIZ;
    }

    @Override // X.InterfaceC1848850y6S
    public final int LJJII() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIIZ() {
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJJIJIIJIL() {
        return LIZJ;
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LIZIZ() {
        return C1349370l6q.LIZIZ().LIZIZ();
    }

    @Override // X.InterfaceC1848850y6S
    public final void LIZJ() {
        EventBusWrapper.post(new C1681610tki());
    }

    static {
        UnslidableGeckoHelper.LIZ();
        LIZIZ = -1;
        LIZJ = "long_press";
        LIZLLL = "click_share_button";
        LJ = "main_architecture";
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJII(Aweme aweme) {
        return C1390260mAn.LIZIZ(aweme);
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LJIILL(Aweme aweme) {
        return C21602919Zo.LIZIZ(aweme);
    }

    @Override // X.InterfaceC1848850y6S
    public final String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C1279010jHM.LIZ(context);
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1390260mAn.LJII(C1390260mAn.LJI(aweme), 16);
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJIJI(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CommonFeedServiceImpl.LJJJ().LJIJJ().observeForever(new AObjectS157S0100000_19(callback, (Function1<? super Boolean, Unit>) 5));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0hzh] */
    @Override // X.InterfaceC1848850y6S
    public final C1229620hzh LJIJJ(FragmentActivity activity) {
        VideoItemParams videoItemParams;
        final InterfaceC2209508eQ onCommentTransYStartListener;
        final OnShowHeightChangeListener onShowHeightChangeListener;
        final InterfaceC1058140dX7 onPanelTransYStartListener;
        FeedItemFragmentVM feedItemVM;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        Float fValueOf;
        FeedItemFragmentVM feedItemVM2;
        MutableLiveData<VideoScalingParams> mutableLiveData2;
        VideoScalingParams value;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object objTryGetCurVideoItemParams = CommonFeedServiceImpl.LJJJ().tryGetCurVideoItemParams(activity);
        final InterfaceC1058130dX6 onPanelHeightChangeListener = null;
        if ((objTryGetCurVideoItemParams instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) objTryGetCurVideoItemParams) != null) {
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate != null && (feedItemVM = contentConsumptionViewHolderDelegate.getFeedItemVM()) != null && (mutableLiveData = feedItemVM.d5) != null && mutableLiveData.getValue() != null) {
                ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate2 = videoItemParams.mContentConsumptionViewHolderDelegate;
                if (contentConsumptionViewHolderDelegate2 != null && (feedItemVM2 = contentConsumptionViewHolderDelegate2.getFeedItemVM()) != null && (mutableLiveData2 = feedItemVM2.d5) != null && (value = mutableLiveData2.getValue()) != null) {
                    fValueOf = Float.valueOf(value.getShowHeight());
                } else {
                    fValueOf = null;
                }
                if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                    IMLog.i("feed video has scaled, ignore");
                }
            }
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate3 = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate3 != null) {
                onCommentTransYStartListener = contentConsumptionViewHolderDelegate3.getOnCommentTransYStartListener(null);
            } else {
                onCommentTransYStartListener = null;
            }
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate4 = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate4 != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate4.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(15));
            } else {
                onShowHeightChangeListener = null;
            }
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate5 = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate5 != null) {
                onPanelTransYStartListener = contentConsumptionViewHolderDelegate5.getOnPanelTransYStartListener(null);
            } else {
                onPanelTransYStartListener = null;
            }
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate6 = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate6 != null) {
                onPanelHeightChangeListener = contentConsumptionViewHolderDelegate6.getOnPanelHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(14));
            }
            return new InterfaceC1752780vbV() { // from class: X.0hzh
                @Override // X.InterfaceC1752780vbV
                public final void onShowHeightChange(float f, float f2) {
                    if (GeneralVideoScalingSettings.LIZ()) {
                        C21588719Uc c21588719Uc = new C21588719Uc(f, f2, PanelType.IM_HALF_CHAT);
                        InterfaceC1058130dX6 interfaceC1058130dX6 = onPanelHeightChangeListener;
                        if (interfaceC1058130dX6 != null) {
                            interfaceC1058130dX6.LIZ(c21588719Uc);
                            return;
                        }
                        return;
                    }
                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                    if (onShowHeightChangeListener2 == null) {
                        return;
                    }
                    onShowHeightChangeListener2.onShowHeightChange(f, f2);
                }

                @Override // X.InterfaceC1752780vbV
                public final boolean LIZ(float f, float f2) {
                    if (GeneralVideoScalingSettings.LIZ()) {
                        C21589719Um c21589719Um = new C21589719Um(f, f2, 0, PanelType.IM_HALF_CHAT, true);
                        InterfaceC1058140dX7 interfaceC1058140dX7 = onPanelTransYStartListener;
                        if (interfaceC1058140dX7 == null) {
                            return false;
                        }
                        return interfaceC1058140dX7.LIZ(c21589719Um);
                    }
                    InterfaceC2209508eQ interfaceC2209508eQ = onCommentTransYStartListener;
                    if (interfaceC2209508eQ == null) {
                        return false;
                    }
                    return interfaceC2209508eQ.LIZIZ(f, f2, 0);
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJIIZILJ(Aweme aweme, String str) {
        return C1301740js1.LIZ(MobTracker.INSTANCE, str, aweme);
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LJFF(Aweme aweme, String str) {
        C784120Uid c784120Uid = TagReverseConfig.LIZ;
        return TagReverseConfig.LIZ(TagReverseType.TAG_REVERSE_ID, "reverse_exp_load_share", str, aweme);
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LJIIIIZZ(Aweme aweme, String str) {
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        return BottomActionReverseConfig.LIZIZ(aweme, 8, str, "unread_video_im");
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIII(final Context context, final String str) {
        if (context != null && (context instanceof FragmentActivity)) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0jmH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Activity activityLIZ = C1220130hkO.LIZ(context);
                    if (activityLIZ != null) {
                        ((C1298190jmI) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1298190jmI.class)).a.setValue(str);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJ(FragmentActivity fragmentActivity, boolean z) {
        InterceptVideoPlayImpl.LIZJ().LIZIZ(z, "", "HalfChatFeedScaleHelper", fragmentActivity, false, false, null);
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LJIJJLI(Message message, String str) {
        if (message == null) {
            return false;
        }
        return LJIIL(null, C1729600v07.LJIIIIZZ(message), String.valueOf(message.getIndex()), str);
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJIILIIL(InterfaceC559030LpS builder, Object target) {
        InterfaceC1067450dm8 interfaceC1067450dm8LIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target instanceof Bundle) {
            interfaceC1067450dm8LIZ = C1082900eB3.LIZ((Bundle) target);
        } else if (!(target instanceof InterfaceC1067450dm8)) {
            return;
        } else {
            interfaceC1067450dm8LIZ = (InterfaceC1067450dm8) target;
        }
        C1068800doJ.LJFF((EventMapBuilder) builder.LJIJ(), interfaceC1067450dm8LIZ, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJI(Object target, JSONObject jsonObject) throws JSONException {
        InterfaceC1067450dm8 interfaceC1067450dm8LIZ;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target instanceof Bundle) {
            interfaceC1067450dm8LIZ = C1082900eB3.LIZ((Bundle) target);
        } else if (target instanceof InterfaceC1067450dm8) {
            interfaceC1067450dm8LIZ = (InterfaceC1067450dm8) target;
        } else {
            return;
        }
        InterfaceC1067480dmB.h1.getClass();
        InterfaceC1067450dm8 interfaceC1067450dm8LIZJ = C1067490dmC.LIZJ(interfaceC1067450dm8LIZ);
        List trackGroups = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(trackGroups, "trackGroups");
        for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZIZ(interfaceC1067450dm8LIZJ, trackGroups)).entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!jsonObject.has(str)) {
                if (value instanceof String) {
                    jsonObject.put(str, value);
                } else {
                    jsonObject.put(str, String.valueOf(value));
                }
            }
        }
    }

    @Override // X.InterfaceC1848850y6S
    public final String LJIIIZ(Context context, String name, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        return C521200KPj.LIZ(context, name, z);
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIJ(String str, C2250871Cwc awemeConsumer, String targetTabIndex) {
        Intrinsics.checkNotNullParameter(awemeConsumer, "awemeConsumer");
        Intrinsics.checkNotNullParameter(targetTabIndex, "targetTabIndex");
        EventBusWrapper.postSticky(new C1024730cfE(str, awemeConsumer, targetTabIndex));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[PHI: r10
      0x0044: PHI (r10v2 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String) binds: [B:18:0x0042, B:16:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC1848850y6S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(com.ss.android.ugc.aweme.im.service.model.IMContact r20, android.content.Context r21, com.ss.android.ugc.aweme.sharer.ui.SharePackage r22) {
        /*
            r19 = this;
            com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceImpl r1 = com.ss.android.ugc.aweme.feed.long_press_panel.takemessage.TakeMessageServiceFactory.LIZ()
            r1.getClass()
            r3 = r20
            if (r3 == 0) goto L67
            com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager r5 = new com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager
            r6 = 0
            com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = r1.LIZIZ()
            r2 = r22
            com.ss.android.ugc.aweme.feed.model.Aweme r7 = r0.extractAwemeFromSharePackage(r2)
            java.lang.String r12 = ""
            if (r2 == 0) goto L2e
            android.os.Bundle r4 = r2.getExtras()
            if (r4 == 0) goto L2e
            com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey r0 = com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey.enterFrom
            java.lang.String r0 = r0.getValue()
            java.lang.String r8 = r4.getString(r0, r12)
            if (r8 != 0) goto L2f
        L2e:
            r8 = r12
        L2f:
            java.lang.String r9 = ""
            if (r2 == 0) goto L41
            android.os.Bundle r4 = r2.getExtras()
            if (r4 == 0) goto L41
            java.lang.String r0 = "enter_method"
            java.lang.String r10 = r4.getString(r0, r12)
            if (r10 != 0) goto L44
        L41:
            r10 = r12
            if (r2 == 0) goto L53
        L44:
            android.os.Bundle r4 = r2.getExtras()
            if (r4 == 0) goto L53
            java.lang.String r0 = "scene"
            java.lang.String r0 = r4.getString(r0, r12)
            if (r0 == 0) goto L53
            r12 = r0
        L53:
            java.lang.String r13 = ""
            java.lang.String r14 = ""
            r18 = 3584(0xe00, float:5.022E-42)
            r0 = r5
            r11 = r21
            r15 = r6
            r16 = r6
            r17 = r6
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r1.LIZLLL(r3, r11, r2, r0)
        L67:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249191Ctu.LJJIIJ(com.ss.android.ugc.aweme.im.service.model.IMContact, android.content.Context, com.ss.android.ugc.aweme.sharer.ui.SharePackage):void");
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJIIJJI(Context context, C0LT2 syncAdapter, C0LVD params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(syncAdapter, "syncAdapter");
        Intrinsics.checkNotNullParameter(params, "params");
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = params.LIZIZ;
        c0lkr.LJI = "message";
        c0lkr.LJII = "click_message";
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(3);
        c0lkr.LJIIIIZZ = businessExtra;
        EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.LIZIZ);
        SharedAlbumFeedParam sharedAlbumFeedParam = new SharedAlbumFeedParam();
        sharedAlbumFeedParam.setAid(params.LIZ);
        sharedAlbumFeedParam.setImConversationId(params.LIZIZ);
        sharedAlbumFeedParam.setEventRefer("chat");
        sharedAlbumFeedParam.setImChatType("group");
        sharedAlbumFeedParam.setFrom("from_shared_album");
        sharedAlbumFeedParam.setFromSharedAlbum(true);
        SessionInfo.Companion.getClass();
        sharedAlbumFeedParam.setSessionInfo(SessionInfo.Companion.LIZJ(context, enterChatParamsV2LIZ, null, conversationLJII));
        HashMap<String, String> map = new HashMap<>();
        Map<String, String> map2 = params.LIZJ;
        if (map2 != null) {
            map.putAll(map2);
        }
        sharedAlbumFeedParam.setLogExtra(map);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
        detailFeedRouterBuildRoute.feedParam(sharedAlbumFeedParam);
        detailFeedRouterBuildRoute.withParam(DetailFeedUIExtension.class.getCanonicalName(), SharedAlbumUIExtension.class);
        detailFeedRouterBuildRoute.withParam(DetailFeedDataExtension.class.getCanonicalName(), SharedAlbumDataExtension.class);
        C0M2K.LIZJ(detailFeedRouterBuildRoute, "key_detail_feed_data_inject", syncAdapter);
        View view = params.LIZLLL;
        if (view != null) {
            detailFeedRouterBuildRoute.withBundleAnimation(ActivityOptionsCompat.LIZJ(view, (int) view.getX(), (int) view.getY(), view.getWidth(), view.getHeight()).toBundle());
        }
        detailFeedRouterBuildRoute.open();
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJIJ(Context context, String str, String str2, JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(context, str, str2);
        if (interfaceC1067450dm8LIZIZ != null) {
            LIZ.LJJI(interfaceC1067450dm8LIZIZ, jsonObject);
        }
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJIIJ(Context context, Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
        builder.LIZJ(aweme);
        builder.LJII("chat_setting");
        builder.LJIIIIZZ("long_press");
        builder.LIZLLL(R.style.__res_0x7f1208c7);
        builder.LJIILIIL(z2);
        builder.LJIIL(z);
        LongPressPanelLauncher.LIZIZ(context, new LongPressDialogConfig(builder), LongPressPanelOccasion.EXTRA_PREVIEW_CARD);
    }

    @Override // X.InterfaceC1848850y6S
    public final boolean LJIIL(Aweme aweme, String str, String str2, String str3) {
        long jLongValue;
        if (str2 == null) {
            IMModuleTag iMModuleTag = IMModuleTag.VIDEO_CACHE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(str3);
            sb.append("]preRequestVideo: indexItemId is null");
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        if (aweme == null && (aweme = PlatformAbility.LIZIZ.getAweme().getAwemeById(str)) == null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.VIDEO_CACHE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(str3);
            sb2.append("]preRequestVideo: aid=");
            sb2.append(str);
            sb2.append(" not found");
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            return false;
        }
        Aweme aweme2 = new Aweme();
        aweme2.setAwemeType(13);
        aweme2.setAid(str2);
        aweme2.setForwardItem(aweme);
        Long lLIZ = ((C0BI5) IMVideoPlayCacheConfigExp.LIZIZ.getValue()).LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 800;
        }
        C13S7.LJIIJ(jLongValue, aweme2);
        IMModuleTag iMModuleTag3 = IMModuleTag.VIDEO_CACHE;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append('[');
        sb3.append(str3);
        sb3.append("]preRequestVideo: ");
        sb3.append(aweme.getAid());
        sb3.append(", index: ");
        sb3.append(str2);
        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
        return true;
    }

    @Override // X.InterfaceC1848850y6S
    public final void LJJIJL(List<IMContact> contactList, String str, Context context, SharePackage sharePackage, IIMShareCallback iIMShareCallback, ITipParams iTipParams, Function1<? super Boolean, Unit> function1) {
        IImShareCallback iImShareCallback;
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        TakeMessageServiceImpl takeMessageServiceImplLIZ = TakeMessageServiceFactory.LIZ();
        if (iIMShareCallback instanceof IImShareCallback) {
            iImShareCallback = (IImShareCallback) iIMShareCallback;
        } else {
            iImShareCallback = null;
        }
        takeMessageServiceImplLIZ.LJIIIIZZ(contactList, str, context, sharePackage, iImShareCallback, iTipParams, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x026d  */
    @Override // X.InterfaceC1848850y6S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(android.content.Intent r24, android.content.Context r25, com.ss.android.ugc.aweme.feed.model.Aweme r26, java.lang.String r27, android.view.View r28, java.lang.String r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, com.bytedance.im.core.model.Message r33, java.lang.String r34, java.lang.String r35, boolean r36, boolean r37, java.lang.Object r38, android.os.Bundle r39) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2249191Ctu.LJIL(android.content.Intent, android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, android.view.View, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.bytedance.im.core.model.Message, java.lang.String, java.lang.String, boolean, boolean, java.lang.Object, android.os.Bundle):void");
    }
}
