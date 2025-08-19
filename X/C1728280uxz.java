package X;

import android.content.Context;
import com.bytedance.im.core.internal.utils.GsonUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728280uxz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema);
        sb.append("&is_reply_shoot_from_detail=1");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(BaseContent baseContent) {
        if (LJIIIIZZ(baseContent)) {
            return CommonExtKt.LJIIJJI(R.string.__res_0x7f113c38);
        }
        return CommonExtKt.LJIIJJI(R.string.__res_0x7f113c46);
    }

    public static boolean LJIIIIZZ(BaseContent baseContent) {
        StoryPictureContent storyPictureContent;
        if (!ABIMExchangeLocationSetting.LIZ() || !(baseContent instanceof StoryPictureContent) || (storyPictureContent = (StoryPictureContent) baseContent) == null || !storyPictureContent.isExchangeLocation()) {
            return false;
        }
        return true;
    }

    public static boolean LJI(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) GsonProtectorUtils.fromJson(GsonUtil.getGson(), msg.getContent(), ExchangeMediaContent.class);
        if (exchangeMediaContent == null) {
            return false;
        }
        if (!CommonExtKt.LJIILIIL(msg) && (!msg.isSelf() || !exchangeMediaContent.hasChangeableMedia())) {
            return false;
        }
        return true;
    }

    public static boolean LJII(String str) {
        if (str == null) {
            return true;
        }
        Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL(str, true);
        if (conversationLJIILL != null && conversationLJIILL.isGroupChat()) {
            return true;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(C1754620veT.LJ(str));
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "ChangeMediaUtility-isCanSendChangeMedia";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL != null && iMUserLJIILJJIL.getFollowStatus() == 2) {
            return true;
        }
        return false;
    }

    public static int LJ(BaseContent baseContent, boolean z) {
        if (LJIIIIZZ(baseContent)) {
            if (z) {
                return R.string.__res_0x7f11463e;
            }
            return R.string.__res_0x7f113c31;
        }
        if (z) {
            return R.string.__res_0x7f11463d;
        }
        return R.string.__res_0x7f113c33;
    }

    public static String LIZ(Object obj, String schema) {
        StoryPictureContent storyPictureContent;
        Intrinsics.checkNotNullParameter(schema, "schema");
        if ((obj instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) obj) != null && storyPictureContent.isExchangeLocation()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&exchange_location=1");
            return StringBuilderCache.release(sb);
        }
        return schema;
    }

    public static String LIZIZ(String schema, Message message) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (message != null && C20456814uR.LIZIZ(message)) {
            GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
            long jLIZLLL = GroupPFPHelper.LIZLLL(message);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(schema);
            sb.append("&pfp_group_batch_id=");
            sb.append(jLIZLLL);
            sb.append("&pfp_group_join_count=");
            sb.append(GroupPFPHelper.LJI(message));
            String strRelease = StringBuilderCache.release(sb);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_PFP;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("appendPFPGroupBatchInfo schema = ");
            sb2.append(strRelease);
            sb2.append("  batchId = ");
            sb2.append(jLIZLLL);
            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return strRelease;
        }
        return schema;
    }

    public static void LJFF(Context context, StoryPictureContent locationContent) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(locationContent, "locationContent");
        InterfaceC557320Lmh location = PlatformAbility.LIZIZ.getLocation();
        ShareLocationContent shareLocationContent = new ShareLocationContent();
        Double latitude = locationContent.getLatitude();
        double dDoubleValue2 = 0.0d;
        if (latitude != null) {
            dDoubleValue = latitude.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        shareLocationContent.setLatitude(dDoubleValue);
        Double longitude = locationContent.getLongitude();
        if (longitude != null) {
            dDoubleValue2 = longitude.doubleValue();
        }
        shareLocationContent.setLongitude(dDoubleValue2);
        shareLocationContent.setAwemePoiId(locationContent.getAwemePoiId());
        shareLocationContent.setPoiName(locationContent.getPoiName());
        shareLocationContent.setPoiAddress(locationContent.getPoiAddress());
        location.LIZ(context, shareLocationContent, "click_exchange_detail");
    }
}
