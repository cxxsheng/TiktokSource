package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.IMAwemeShareCardWithAuthorInfo;
import com.ss.android.ugc.aweme.im.bullet.bean.AwemeInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0MhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC579560MhT extends AbstractC579130Mgm<BaseContent> {
    @Override // X.AbstractC579130Mgm
    public final BaseContent LJFF(SharePackage input, C1847130y3g shareContext) {
        JSONObject jSONObjectOptJSONObject;
        Aweme awemeExtractAwemeFromSharePackage;
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        String string = input.getExtras().getString("im_extra");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            if (jSONObject.optInt("msgType") != 110 || (jSONObjectOptJSONObject = jSONObject.optJSONObject("msgContent")) == null) {
                return null;
            }
            ImBulletViewContent imBulletViewContent = (ImBulletViewContent) GsonUtil.LIZLLL(GsonUtil.LJIIJ(jSONObjectOptJSONObject), ImBulletViewContent.class);
            if (IMAwemeShareCardWithAuthorInfo.LIZ() && (awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(input)) != null) {
                IMModuleTag iMModuleTag = IMModuleTag.SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommonBulletParser:parseBaseContent:repairAwemeInfo shareItemType=");
                sb.append(input.getItemType());
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (imBulletViewContent != null) {
                    AwemeInfo awemeInfo = new AwemeInfo();
                    awemeInfo.setAuthorUid(awemeExtractAwemeFromSharePackage.getAuthorUid());
                    imBulletViewContent.repairAwemeInfo(awemeInfo);
                }
            }
            if (IMShareVideoSupportMarkTimeExp.LIZ() && input.getExtras().getBoolean("is_select_mark_time_share")) {
                if (imBulletViewContent != null) {
                    AwemeInfo awemeInfo2 = new AwemeInfo();
                    awemeInfo2.setShareWithTime(Integer.valueOf(input.getExtras().getInt("share_with_timestamp", -1)));
                    imBulletViewContent.repairAwemeInfo(awemeInfo2);
                    imBulletViewContent.setShareId(input.getExtras().getString("share_id"));
                }
            } else if (imBulletViewContent != null) {
                imBulletViewContent.setShareId(input.getExtras().getString("share_id"));
            }
            return imBulletViewContent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pip1.fac.biz.bul.com321", "pabascon2", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            return null;
        }
    }
}
