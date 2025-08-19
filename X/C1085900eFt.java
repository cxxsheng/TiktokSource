package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.FeedSelfseeNoticeModel;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeClickParamsGroup;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085900eFt extends C1094140eTB {
    public final Aweme b;
    public final String c;

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        AwemeStatus status;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (this.b.getAwemeControl().canShare() && !ComplianceServiceProvider.teenModeService().isEnableShowTeenageTip(R.string.__res_0x7f118a82)) {
            IMProxy.get().getShareService().LJIIZILJ(this.b.getAid());
            if (!C1085920eFv.LIZ(this, context, this.b, this.c)) {
                return;
            }
            Aweme aweme = this.b;
            if (aweme != null) {
                status = aweme.getStatus();
            } else {
                status = null;
            }
            if (status != null) {
                AwemeStatus status2 = this.b.getStatus();
                Intrinsics.checkNotNull(status2);
                if (status2.isSelfSee()) {
                    C1016840cSV c1016840cSV = new C1016840cSV(context, this.b.getAid());
                    c1016840cSV.bindModel(new FeedSelfseeNoticeModel());
                    c1016840cSV.sendRequest(this.b.getAid());
                    return;
                }
            }
            HashMap map = new HashMap();
            map.put("schema_type", 1);
            map.put("enter_from", this.c);
            map.put("object_id", sharePackage.getIdentifier());
            map.put("click_area", "qr_code");
            map.put("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
            C1093370eRw.LIZIZ(map);
            HashMap<? extends String, ? extends String> map2 = new HashMap<>();
            map2.put("enter_from", this.c);
            map2.put("author_id", this.b.getAuthorUid());
            String aid = this.b.getAid();
            if (aid == null) {
                aid = "";
            }
            map2.put("group_id", aid);
            map2.put("qr_code_type", "shaped");
            if (this.b.isForwardAweme()) {
                if (this.b.getForwardItem() != null) {
                    Aweme forwardItem = this.b.getForwardItem();
                    Intrinsics.checkNotNull(forwardItem);
                    String authorUid = forwardItem.getAuthorUid();
                    if (authorUid == null) {
                        authorUid = "";
                    }
                    map2.put("from_user_id", authorUid);
                    Aweme forwardItem2 = this.b.getForwardItem();
                    Intrinsics.checkNotNull(forwardItem2);
                    String aid2 = forwardItem2.getAid();
                    if (aid2 == null) {
                        aid2 = "";
                    }
                    map2.put("from_group_id", aid2);
                    Aweme forwardItem3 = this.b.getForwardItem();
                    Intrinsics.checkNotNull(forwardItem3);
                    String forwardItemId = forwardItem3.getForwardItemId();
                    if (forwardItemId == null) {
                        forwardItemId = "";
                    }
                    map2.put("repost_from_group_id", forwardItemId);
                    Aweme forwardItem4 = this.b.getForwardItem();
                    Intrinsics.checkNotNull(forwardItem4);
                    String forwardUserId = forwardItem4.getForwardUserId();
                    if (forwardUserId == null) {
                        forwardUserId = "";
                    }
                    map2.put("repost_from_user_id", forwardUserId);
                }
                map2.put("is_reposted", ProfileManager.VERSION);
                String forwardUserId2 = this.b.getForwardUserId();
                if (forwardUserId2 == null) {
                    forwardUserId2 = "";
                }
                map2.put("forward_user_id", forwardUserId2);
                String forwardGroupId = this.b.getForwardGroupId();
                if (forwardGroupId == null) {
                    forwardGroupId = "";
                }
                map2.put("forward_group_id", forwardGroupId);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(map2);
            eventMapBuilderNewBuilder.appendParam("platform", "scan");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.action.AwemeQrCodeAction", "com.ss.android.ugc.aweme.share.improve.action.AwemeQrCodeAction", "execute", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
            Aweme aweme2 = this.b;
            Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
            C1084000eCp c1084000eCp = new C1084000eCp();
            if (aweme2 != null) {
                c1084000eCp.LJ = aweme2.getAid();
                aweme2.getAuthorUid();
                c1084000eCp.LIZ = CommandServiceImpl.LIZJ().LIZIZ(aweme2);
                c1084000eCp.LIZJ = aweme2.getDesc();
                if (aweme2.getAuthor() == null) {
                    c1084000eCp.LIZLLL = "";
                } else {
                    c1084000eCp.LIZLLL = aweme2.getAuthor().getNickname();
                }
                c1084000eCp.LJIIIIZZ = ShareProxyService.shareService().parseAweme(C1280360jJX.LIZIZ(activityLIZIZ), aweme2, 0, "", "");
                if (aweme2.getVideo() != null && aweme2.getVideo().getCover() != null && !CollectionUtils.isEmpty(aweme2.getVideo().getCover().getUrlList())) {
                    aweme2.getVideo().getCover().getUrlList().get(0);
                    c1084000eCp.LIZIZ = aweme2.getVideo().getCover().getUrlList();
                }
                if (aweme2.isForwardAweme() && aweme2.getForwardItem() != null && aweme2.getForwardItem().getVideo() != null && aweme2.getForwardItem().getVideo().getCover() != null && !CollectionUtils.isEmpty(aweme2.getForwardItem().getVideo().getCover().getUrlList())) {
                    c1084000eCp.LIZ = 19;
                    c1084000eCp.LIZJ = activityLIZIZ.getString(R.string.__res_0x7f113300, aweme2.getForwardItem().getAuthor().getNickname(), aweme2.getDesc());
                    if (aweme2.getForwardItem().getVideo() != null && !CollectionUtils.isEmpty(aweme2.getForwardItem().getVideo().getCover().getUrlList())) {
                        aweme2.getForwardItem().getVideo().getCover().getUrlList().get(0);
                    }
                }
            }
            c1084000eCp.LJIIIIZZ.getExtras().putSerializable("mob_data", map2);
            c1084000eCp.LJIIIIZZ.getExtras().putString("from_group_id", sharePackage.getExtras().getString("from_group_id"));
            String strLIZLLL = C1027220cjF.LIZIZ().getShareService().LIZLLL(this.b, "click", this.c);
            if (strLIZLLL != null) {
                c1084000eCp.LJIIIIZZ.getExtras().putString("ecom_share_track_params", strLIZLLL);
            }
            sharePackage.getExtras().putInt("SHARE_QR_TYPE", 1 % C1094560eTr.LIZ.size());
            new QrCodeSharePlatformAction(CommandServiceImpl.LIZJ().LIZIZ(this.b), sharePackage, null, ShareQrCodeClickParamsGroup.INSTANCE, 4).execute(context, sharePackage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1085900eFt(Aweme aweme, String enterFrom, boolean z) {
        super(enterFrom, z);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b = aweme;
        this.c = enterFrom;
    }
}
