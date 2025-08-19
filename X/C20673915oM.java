package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.LiveShareRedPacketTitleExperiment;
import com.ss.android.ugc.aweme.feed.share.LiveShareDirectParams;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveAdapterChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareToThirdAppAction;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.channel.LiveSaveQrCodeModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.OutsideShareChannelModel;
import com.ss.android.ugc.aweme.share.QrCodeShareChannelModel;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.VsCopyLinkChannel;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ext.WeiboChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20673915oM {
    public static final /* synthetic */ int LIZ = 0;

    public static ShareParams LIZIZ(AbstractC1082920eB5 abstractC1082920eB5) {
        Intrinsics.checkNotNullParameter(abstractC1082920eB5, "<this>");
        SharePackage sharePackageLIZIZ = abstractC1082920eB5.LIZIZ();
        Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        return ((LiveSharePackage) sharePackageLIZIZ).a;
    }

    public static C1087030eHi LJFF(C1087030eHi c1087030eHi, C20675215oZ commonModel, final C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IIMService iIMServiceLJIILLIIL = ShareDependServiceImpl.LJJLIIIJ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && iIMServiceLJIILLIIL.isImReduction()) {
            return c1087030eHi;
        }
        ImChannel imChannel = new ImChannel(4, commonModel.LIZIZ(), "", 0);
        imChannel.LIZ(new Callback() { // from class: X.14No
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                int shareStatus = ((RelationPanelData) obj).getShareStatus();
                if (shareStatus != 1) {
                    if (shareStatus != 2) {
                        if (shareStatus != 3) {
                            callback.LIZ(new Throwable("unknow error"));
                            return;
                        } else {
                            LiveSharePackage.f.LJIIL();
                            callback.LIZ(new Throwable("im share cancel"));
                            return;
                        }
                    }
                    callback.LIZ(new Throwable("im share failed"));
                    return;
                }
                LiveSharePackage.Companion companion = LiveSharePackage.f;
                if (!(LiveSharePackage.g instanceof InterfaceC1440310nTW)) {
                    callback.onSuccess("chat_merge", "link");
                }
                companion.LJIIL();
            }
        });
        C1087030eHi.LIZIZ(c1087030eHi, imChannel);
        return c1087030eHi;
    }

    public static void LJII(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OutsideShareChannelModel outsideShareChannelModelLIZ = LIZ(new QQChannel(), LIZIZ(commonModel), commonModel);
        if (outsideShareChannelModelLIZ.LJI()) {
            c1087030eHi.LIZ(-1, outsideShareChannelModelLIZ);
        }
    }

    public static void LJIIIZ(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OutsideShareChannelModel outsideShareChannelModelLIZ = LIZ(new QzoneChannel(), LIZIZ(commonModel), commonModel);
        if (outsideShareChannelModelLIZ.LJI()) {
            c1087030eHi.LIZ(-1, outsideShareChannelModelLIZ);
        }
    }

    public static void LJIIJJI(C1087030eHi c1087030eHi, C20675215oZ commonModel, final C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ShareParams shareParamsLIZIZ = LIZIZ(commonModel);
        if (shareParamsLIZIZ.getShowVipIM()) {
            C1087030eHi.LIZLLL(c1087030eHi, new SheetAction(shareParamsLIZIZ, callback) { // from class: X.15oW
                public final ShareParams a;
                public final C14NT b;

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean dismissForDisableAction() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean enable() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int iconId() {
                    return R.drawable.__res_0x7f086ccd;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String key() {
                    return "vip_im";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int labelId() {
                    return R.string.__res_0x7f1181de;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String labelText() {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int thinIconId() {
                    return R.drawable.__res_0x7f086ccd;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean badge() {
                    return this.a.getShowVipIMRedDot();
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void setLabel(TextView textView) {
                    C0M60.LIZ(this, textView);
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onFirstVisibleToUser(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onIconViewAttachedToWindow(ImageView iconView) {
                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                }

                {
                    Intrinsics.checkNotNullParameter(shareParamsLIZIZ, "shareParams");
                    this.a = shareParamsLIZIZ;
                    this.b = callback;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void execute(Context context, SharePackage sharePackage) {
                    ILiveService liveService;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    if (!TextUtils.isEmpty(this.a.getVipIMUri()) && (liveService = TTLiveService.getLiveService()) != null) {
                        liveService.handleSchema(context, Uri.parse(this.a.getVipIMUri()));
                    }
                    C14NT c14nt = this.b;
                    if (c14nt != null) {
                        c14nt.onSuccess("vip_im", "link");
                    }
                }
            });
        }
    }

    public static void LJIIL(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OutsideShareChannelModel outsideShareChannelModelLIZ = LIZ(new WechatChannel(), LIZIZ(commonModel), commonModel);
        if (outsideShareChannelModelLIZ.LJI()) {
            c1087030eHi.LIZ(-1, outsideShareChannelModelLIZ);
        }
    }

    public static void LJIILIIL(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OutsideShareChannelModel outsideShareChannelModelLIZ = LIZ(new WechatMomentChannel(), LIZIZ(commonModel), commonModel);
        if (outsideShareChannelModelLIZ.LJI()) {
            c1087030eHi.LIZ(-1, outsideShareChannelModelLIZ);
        }
    }

    public static void LJIILJJIL(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        OutsideShareChannelModel outsideShareChannelModelLIZ = LIZ(new WeiboChannel(null, null, 3, null), LIZIZ(commonModel), commonModel);
        if (outsideShareChannelModelLIZ.LJI()) {
            c1087030eHi.LIZ(-1, outsideShareChannelModelLIZ);
        }
    }

    public static void LIZJ(C1087030eHi c1087030eHi, final AbstractC1082920eB5 commonModel, boolean z) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        ShareParams shareParamsLIZIZ = LIZIZ(commonModel);
        String broadcastRedPacketSchema = shareParamsLIZIZ.getBroadcastRedPacketSchema();
        final boolean z2 = true;
        final boolean z3 = false;
        if (broadcastRedPacketSchema != null && broadcastRedPacketSchema.length() > 0) {
            if (z) {
                c1087030eHi.LIZ(-1, new LiveAdapterChannelModel(R.drawable.__res_0x7f086cc1, R.drawable.__res_0x7f086cc2, new SheetAction(commonModel, z2) { // from class: X.15oN
                    public final AbstractC1082920eB5 a;
                    public final boolean b;

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "live_anchor_group_red_envelope";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f118103;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return iconId();
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        if (this.b) {
                            return R.drawable.__res_0x7f086cc1;
                        }
                        return R.drawable.__res_0x7f086cc0;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        C2051007tx c2051007tx = LiveShareRedPacketTitleExperiment.LIZ;
                        String strLIZ = ((C2051007tx) LiveShareRedPacketTitleExperiment.LIZIZ.getValue()).LIZ();
                        if (!StringUtilKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118103);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            return strLJJIII;
                        }
                        return strLIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C20675815of.LIZIZ(this.a.LIZIZ(), "live_anchor_group_red_envelope");
                    }

                    {
                        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
                        this.a = commonModel;
                        this.b = z2;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        String broadcastRedPacketSchema2 = C20673915oM.LIZIZ(this.a).getBroadcastRedPacketSchema();
                        if (broadcastRedPacketSchema2 != null && broadcastRedPacketSchema2.length() != 0) {
                            LiveOuterService.LLLLLLIL().getLive().handleSchema(context, Uri.parse(C20673915oM.LIZIZ(this.a).getBroadcastRedPacketSchema()));
                            ShareParams shareParamsLIZIZ2 = C20673915oM.LIZIZ(this.a);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("room_id", String.valueOf(shareParamsLIZIZ2.getRoomId()));
                            String ownerId = shareParamsLIZIZ2.getOwnerId();
                            ownerId.toString();
                            linkedHashMap.put("anchor_id", ownerId);
                            String enterFrom = shareParamsLIZIZ2.getEnterFrom();
                            if (enterFrom == null) {
                                enterFrom = "";
                            }
                            linkedHashMap.put("enter_from", enterFrom);
                            linkedHashMap.put("params_for_special", "tppp");
                            LiveOuterService.LLLLLLIL().LLILZ().logEvent(false, "livesdk_author_redpacket_entrance_click", "", linkedHashMap);
                            C20675815of.LIZ(this.a.LIZIZ(), "live_anchor_group_red_envelope");
                        }
                    }
                }));
            } else {
                C1087030eHi.LIZLLL(c1087030eHi, new SheetAction(commonModel, z3) { // from class: X.15oN
                    public final AbstractC1082920eB5 a;
                    public final boolean b;

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean badge() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean dismissForDisableAction() {
                        return false;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final boolean enable() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String key() {
                        return "live_anchor_group_red_envelope";
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int labelId() {
                        return R.string.__res_0x7f118103;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int thinIconId() {
                        return iconId();
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final int iconId() {
                        if (this.b) {
                            return R.drawable.__res_0x7f086cc1;
                        }
                        return R.drawable.__res_0x7f086cc0;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final String labelText() {
                        C2051007tx c2051007tx = LiveShareRedPacketTitleExperiment.LIZ;
                        String strLIZ = ((C2051007tx) LiveShareRedPacketTitleExperiment.LIZIZ.getValue()).LIZ();
                        if (!StringUtilKt.isNotNullOrEmpty(strLIZ) || strLIZ == null) {
                            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118103);
                            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                            return strLJJIII;
                        }
                        return strLIZ;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void setLabel(TextView textView) {
                        C0M60.LIZ(this, textView);
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onIconViewAttachedToWindow(ImageView iconView) {
                        Intrinsics.checkNotNullParameter(iconView, "iconView");
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void onFirstVisibleToUser(Context context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        C20675815of.LIZIZ(this.a.LIZIZ(), "live_anchor_group_red_envelope");
                    }

                    {
                        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
                        this.a = commonModel;
                        this.b = z3;
                    }

                    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                    public final void execute(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        String broadcastRedPacketSchema2 = C20673915oM.LIZIZ(this.a).getBroadcastRedPacketSchema();
                        if (broadcastRedPacketSchema2 != null && broadcastRedPacketSchema2.length() != 0) {
                            LiveOuterService.LLLLLLIL().getLive().handleSchema(context, Uri.parse(C20673915oM.LIZIZ(this.a).getBroadcastRedPacketSchema()));
                            ShareParams shareParamsLIZIZ2 = C20673915oM.LIZIZ(this.a);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("room_id", String.valueOf(shareParamsLIZIZ2.getRoomId()));
                            String ownerId = shareParamsLIZIZ2.getOwnerId();
                            ownerId.toString();
                            linkedHashMap.put("anchor_id", ownerId);
                            String enterFrom = shareParamsLIZIZ2.getEnterFrom();
                            if (enterFrom == null) {
                                enterFrom = "";
                            }
                            linkedHashMap.put("enter_from", enterFrom);
                            linkedHashMap.put("params_for_special", "tppp");
                            LiveOuterService.LLLLLLIL().LLILZ().logEvent(false, "livesdk_author_redpacket_entrance_click", "", linkedHashMap);
                            C20675815of.LIZ(this.a.LIZIZ(), "live_anchor_group_red_envelope");
                        }
                    }
                });
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("room_id", String.valueOf(shareParamsLIZIZ.getRoomId()));
            String ownerId = shareParamsLIZIZ.getOwnerId();
            ownerId.toString();
            linkedHashMap.put("anchor_id", ownerId);
            String enterFrom = shareParamsLIZIZ.getEnterFrom();
            if (enterFrom == null) {
                enterFrom = "";
            }
            linkedHashMap.put("enter_from", enterFrom);
            linkedHashMap.put("params_for_special", "tppp");
            LiveOuterService.LLLLLLIL().LLILZ().logEvent(false, "livesdk_author_redpacket_entrance_show", "", linkedHashMap);
        }
    }

    public static void LIZLLL(C1087030eHi c1087030eHi, C20675215oZ commonModel, C14NT callback) {
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ShareChannelModel shareChannelModelLIZ = C1093430eS2.LIZ(commonModel, ChannelKey.share_to_daily.getValue());
        if ((shareChannelModelLIZ instanceof ShareChannelModel) && shareChannelModelLIZ != null) {
            SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
            if ((!(sharePackageLIZIZ instanceof LiveSharePackage) || (liveSharePackage = (LiveSharePackage) sharePackageLIZIZ) == null || (shareParams = liveSharePackage.a) == null || !shareParams.isSubCamera()) && shareChannelModelLIZ.LJI()) {
                c1087030eHi.LIZ(-1, shareChannelModelLIZ);
            }
        }
    }

    public static void LJIIJ(C1087030eHi c1087030eHi, C20675215oZ commonModel, final C14NT callback) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ShareParams shareParamsLIZIZ = LIZIZ(commonModel);
        if (TTLiveService.getLiveService() != null) {
            ILiveService liveService = TTLiveService.getLiveService();
            Intrinsics.checkNotNull(liveService);
            Object liveSettingValue = liveService.getLiveSettingValue("live_enable_more_bottom_tool", Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(liveSettingValue, "getLiveSettingValue(...)");
            zBooleanValue = ((Boolean) liveSettingValue).booleanValue();
        } else {
            zBooleanValue = false;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        String ownerId = shareParamsLIZIZ.getOwnerId();
        ownerId.toString();
        if (!Intrinsics.areEqual(curUserId, ownerId) && !zBooleanValue) {
            C1087030eHi.LIZLLL(c1087030eHi, new AbstractC1085520eFH(shareParamsLIZIZ, callback) { // from class: X.15ox
                public final ShareParams b;
                public final C14NT c;

                {
                    Intrinsics.checkNotNullParameter(shareParamsLIZIZ, "param");
                    Intrinsics.checkNotNullParameter(callback, "shareCallback");
                    this.b = shareParamsLIZIZ;
                    this.c = callback;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void execute(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    if (!this.c.LIZJ(this.b)) {
                        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(new Pair("room_id", String.valueOf(this.b.getRoomId())));
                        Uri.Builder builderAppendQueryParameter = new Uri.Builder().appendQueryParameter("object_id", String.valueOf(this.b.getRoomId()));
                        String ownerId2 = this.b.getOwnerId();
                        ownerId2.toString();
                        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("owner_id", ownerId2).appendQueryParameter("report_type", "live");
                        if (!mapMapOf.isEmpty()) {
                            for (Map.Entry entry : mapMapOf.entrySet()) {
                                builderAppendQueryParameter2.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        ComplianceServiceProvider.reportService().LIZIZ(C1280360jJX.LIZIZ(context), builderAppendQueryParameter2);
                        ComplianceServiceProvider.reportService().LIZLLL("", "live", String.valueOf(this.b.getRoomId()), this.b.getUserIdStr(), String.valueOf(this.b.getRoomId()));
                    }
                }
            });
        }
    }

    public static OutsideShareChannelModel LIZ(IntentChannel intentChannel, ShareParams shareParams, C20675215oZ c20675215oZ) {
        int i;
        SharePackage sharePackageLIZIZ = c20675215oZ.LIZIZ();
        Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackageLIZIZ;
        OutsideShareChannelModel outsideShareChannelModel = new OutsideShareChannelModel(intentChannel);
        if (C207487161a.LIZIZ(intentChannel, liveSharePackage.e)) {
            outsideShareChannelModel.x = 4;
            return outsideShareChannelModel;
        }
        if (shareParams.getRoomId() == 0 && shareParams.getShareScene() != ShareScene.PRE_LIVE && !C20675515oc.LIZ(shareParams)) {
            outsideShareChannelModel.x = 5;
            return outsideShareChannelModel;
        }
        ShareSubScene shareSubScene = shareParams.getShareSubScene();
        if (shareSubScene == null) {
            i = -1;
        } else {
            i = C1617870s5u.LIZ[shareSubScene.ordinal()];
        }
        if (i != 1 && i != 2) {
            Lazy<Map<String, String>> lazy = CommandSharePlatformChannel.g;
            outsideShareChannelModel.LJJIIJZLJL(C1094370eTY.LIZ(liveSharePackage.e));
        } else {
            LiveShareDirectParams liveShareDirectParams = LiveShareDirectParams.INSTANCE;
            if (liveShareDirectParams != null) {
                outsideShareChannelModel.w = liveShareDirectParams;
                outsideShareChannelModel.x = 0;
            }
        }
        if ((shareParams.getShareSubScene() == ShareSubScene.LiveMatchMoment && c20675215oZ.LIZIZ().getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), true)) || shareParams.getShareSubScene() == ShareSubScene.LiveQuickShot || shareParams.getShareSubScene() == ShareSubScene.LiveQuickRecord) {
            outsideShareChannelModel.y = false;
        }
        return outsideShareChannelModel;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LJIIIIZZ(C1087030eHi c1087030eHi, AbstractC1082920eB5 commonModel, final C14NT callback) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ShareParams shareParamsLIZIZ = LIZIZ(commonModel);
        if (shareParamsLIZIZ.getShareScene() == ShareScene.REPLAY) {
            return;
        }
        if (commonModel.LJI() != 35 && commonModel.LJI() != 49) {
            String strLJFF = commonModel.LJFF();
            switch (strLJFF.hashCode()) {
                case -1798998836:
                    if (strLJFF.equals("qr_code_review")) {
                        c1087030eHi.LIZJ(-1, new LiveSaveQrCodeModel(commonModel));
                        break;
                    }
                    break;
                case -295391729:
                    if (strLJFF.equals("qr_code_channel")) {
                        final int iLIZLLL = LiveSharePackage.Companion.LIZLLL(shareParamsLIZIZ);
                        final SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
                        LIZIZ(commonModel).isAnchor();
                        if (!(callback instanceof Object)) {
                            callback = null;
                        }
                        final C20662215mT c20662215mT = new C20662215mT(callback);
                        c1087030eHi.LIZ(-1, new LiveAdapterChannelModel(R.drawable.__res_0x7f086c76, R.drawable.__res_0x7f086c77, new QrCodeSharePlatformAction(iLIZLLL, sharePackageLIZIZ, c20662215mT) { // from class: X.0eU3
                            @Override // com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction, X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final int iconId() {
                                return R.drawable.__res_0x7f086c76;
                            }

                            @Override // com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction, X.C1094140eTB, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void onFirstVisibleToUser(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                C20675815of.LIZIZ(this.c, "qr_code");
                            }

                            @Override // com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction, com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void execute(Context context, SharePackage sharePackage) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                super.execute(context, sharePackage);
                                C20675815of.LIZ(sharePackage, "qr_code");
                            }

                            {
                                Intrinsics.checkNotNullParameter(sharePackageLIZIZ, "sharePackage");
                            }
                        }));
                        break;
                    }
                    break;
                case 459011371:
                    if (strLJFF.equals("qr_poster")) {
                        C1087030eHi.LIZLLL(c1087030eHi, new SheetAction(callback) { // from class: X.15oY
                            public final C14NT a;

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final boolean badge() {
                                return false;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final boolean dismissForDisableAction() {
                                return false;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final boolean enable() {
                                return true;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final int iconId() {
                                return R.drawable.__res_0x7f085930;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final String key() {
                                return "poster";
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final int labelId() {
                                return R.string.__res_0x7f11810e;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final String labelText() {
                                return "";
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final int thinIconId() {
                                return R.drawable.__res_0x7f085930;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void setLabel(TextView textView) {
                                C0M60.LIZ(this, textView);
                            }

                            {
                                this.a = callback;
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void onFirstVisibleToUser(Context context) {
                                Intrinsics.checkNotNullParameter(context, "context");
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void onIconViewAttachedToWindow(ImageView iconView) {
                                Intrinsics.checkNotNullParameter(iconView, "iconView");
                            }

                            @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                            public final void execute(Context context, SharePackage sharePackage) {
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                                C14NT c14nt = this.a;
                                if (c14nt != null) {
                                    c14nt.onSuccess("platform_poster", "shareType_poster");
                                }
                            }
                        });
                        break;
                    }
                    break;
                case 563217739:
                    if (strLJFF.equals("qr_code")) {
                        Lazy<Map<String, String>> lazy = QrCodeSharePlatformAction.f;
                        ShareQrCodeParams shareQrCodeParamsLIZ = C1094350eTW.LIZ(commonModel.LJI());
                        if (shareQrCodeParamsLIZ != null) {
                            c1087030eHi.LIZJ(-1, new QrCodeShareChannelModel(shareQrCodeParamsLIZ));
                            break;
                        }
                    }
                    break;
            }
            return;
        }
        int iLIZLLL2 = LiveSharePackage.Companion.LIZLLL(shareParamsLIZIZ);
        SharePackage sharePackageLIZIZ2 = commonModel.LIZIZ();
        if (!(callback instanceof Object)) {
            callback = null;
        }
        QrCodeSharePlatformAction qrCodeSharePlatformAction = new QrCodeSharePlatformAction(iLIZLLL2, sharePackageLIZIZ2, new C20662215mT(callback), null, 8);
        if (commonModel.LIZIZ().getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
            c1087030eHi.LIZ(-1, new AdapterChannelModel(qrCodeSharePlatformAction));
        } else {
            C1087030eHi.LIZLLL(c1087030eHi, qrCodeSharePlatformAction);
        }
    }

    public static void LJ(C1087030eHi c1087030eHi, C20675215oZ commonModel, Activity activity, C14NT callback) {
        String str;
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final ShareParams shareParamsLIZIZ = LIZIZ(commonModel);
        commonModel.LIZIZ();
        DouPlusEntry douPlusEntry = shareParamsLIZIZ.getDouPlusEntry();
        int i = commonModel.LJIIIIZZ;
        if (i != 31 && i != 35 && douPlusEntry.hasDouPlusEntry && douPlusEntry.enableShareEntry && !shareParamsLIZIZ.isAnchor()) {
            C1087030eHi.LIZLLL(c1087030eHi, new SheetAction(shareParamsLIZIZ) { // from class: X.15oO
                public final ShareParams a;

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean badge() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean dismissForDisableAction() {
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final boolean enable() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int iconId() {
                    return R.drawable.__res_0x7f086cc3;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String key() {
                    return "live_dou_plus";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int labelId() {
                    return R.string.__res_0x7f1125ae;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final String labelText() {
                    return "";
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final int thinIconId() {
                    return R.drawable.__res_0x7f086cc3;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void setLabel(TextView textView) {
                    C0M60.LIZ(this, textView);
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onFirstVisibleToUser(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void onIconViewAttachedToWindow(ImageView iconView) {
                    Intrinsics.checkNotNullParameter(iconView, "iconView");
                }

                {
                    Intrinsics.checkNotNullParameter(shareParamsLIZIZ, "shareParams");
                    this.a = shareParamsLIZIZ;
                }

                @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
                public final void execute(Context context, SharePackage sharePackage) {
                    String str2;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    ILiveDouPlusService iLiveDouPlusServiceLLILZ = LiveOuterService.LLLLLLIL().LLILZ();
                    HashMap map = new HashMap();
                    String ownerId = this.a.getOwnerId();
                    ownerId.toString();
                    map.put("sec_anchor_id", ownerId);
                    iLiveDouPlusServiceLLILZ.showDouPlusDialog(context, map, this.a.getDouPlusEntry().douPlusEntry, null);
                    ShareParams shareParams = this.a;
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    String ownerId2 = shareParams.getOwnerId();
                    ownerId2.toString();
                    boolean z = !Intrinsics.areEqual(curUserId, ownerId2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("entrance_type", "share_panel");
                    linkedHashMap.put("pay_mode", "dou_not_iap");
                    if (z) {
                        str2 = "my_group";
                    } else {
                        str2 = "other_group";
                    }
                    linkedHashMap.put("serving_type", str2);
                    linkedHashMap.put("room_id", String.valueOf(shareParams.getRoomId()));
                    String ownerId3 = shareParams.getOwnerId();
                    ownerId3.toString();
                    linkedHashMap.put("anchor_id", ownerId3);
                    linkedHashMap.put("enter_from", "live");
                    LiveOuterService.LLLLLLIL().LLILZ().logEvent(false, "click_live_dou_plus", "", linkedHashMap);
                }
            });
            String curUserId = AccountProxyService.userService().getCurUserId();
            String ownerId = shareParamsLIZIZ.getOwnerId();
            ownerId.toString();
            boolean z = !Intrinsics.areEqual(curUserId, ownerId);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("entrance_type", "share_panel");
            linkedHashMap.put("pay_mode", "dou_not_iap");
            if (z) {
                str = "my_group";
            } else {
                str = "other_group";
            }
            linkedHashMap.put("serving_type", str);
            linkedHashMap.put("room_id", String.valueOf(shareParamsLIZIZ.getRoomId()));
            String ownerId2 = shareParamsLIZIZ.getOwnerId();
            ownerId2.toString();
            linkedHashMap.put("anchor_id", ownerId2);
            linkedHashMap.put("enter_from", "live");
            LiveOuterService.LLLLLLIL().LLILZ().logEvent(false, "show_live_dou_plus", "", linkedHashMap);
        }
    }

    public static void LJI(C1087030eHi c1087030eHi, AbstractC1082920eB5 commonModel, C14NT callback, boolean z) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(commonModel);
        int iLJI = commonModel.LJI();
        if (iLJI != 31) {
            if (iLJI != 35) {
                if (z) {
                    int iLJI2 = commonModel.LJI();
                    SharePackage sharePackageLIZIZ = commonModel.LIZIZ();
                    LIZIZ(commonModel).isAnchor();
                    c1087030eHi.LIZ(-1, new LiveAdapterChannelModel(R.drawable.__res_0x7f086cca, R.drawable.__res_0x7f086ccb, new LiveShareToThirdAppAction(iLJI2, sharePackageLIZIZ)));
                    return;
                }
                Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
                ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(commonModel.LJI());
                if (shareLinkParamsLIZ == null) {
                    shareLinkParamsLIZ = new ShareLinkParams();
                }
                c1087030eHi.LIZJ(-1, new LinkShareChannelModel(shareLinkParamsLIZ));
                return;
            }
            if (commonModel.LIZIZ().getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                C1087030eHi.LIZIZ(c1087030eHi, new VsCopyLinkChannel(commonModel.LIZIZ()));
            } else {
                C1087030eHi.LIZLLL(c1087030eHi, new LinkSharePlatformAction(commonModel.LJI(), commonModel.LIZIZ(), null, null, 12));
            }
        }
    }
}
