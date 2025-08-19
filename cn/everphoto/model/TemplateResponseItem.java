package cn.everphoto.model;

import X.C757400Tgd;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class TemplateResponseItem implements Serializable {
    public static final C757400Tgd Companion = new Object() { // from class: X.0Tgd
    };

    @SerializedName("author")
    public final User author;

    @SerializedName("client_key")
    public final String clientKey;

    @SerializedName("desc")
    public final String description;

    @SerializedName("effect_info")
    public final String[] effectInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("fragment_count")
    public final int fragmentCount;

    @SerializedName("template_id")
    public final long id;

    @SerializedName("is_collected")
    public final boolean isCollected;

    @SerializedName("is_dynamic_template")
    public final int isDynamicTemplate;

    @SerializedName("item_type")
    public final int itemType;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("music")
    public final Music music;

    @SerializedName("nle_template_md5")
    public final String nleTemplateMd5;

    @SerializedName("nle_template_url")
    public final String nleTemplateUrl;

    @SerializedName("sdk_version")
    public final String sdkVersion;

    @SerializedName("share_id")
    public final String shareId;

    @SerializedName("template_url")
    public final String templateUrl;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("usage_amount")
    public final long usageAmount;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video video;

    public final User getAuthor() {
        return this.author;
    }

    public final String getClientKey() {
        return this.clientKey;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String[] getEffectInfo() {
        return this.effectInfo;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getFragmentCount() {
        return this.fragmentCount;
    }

    public final long getId() {
        return this.id;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final String getNleTemplateMd5() {
        return this.nleTemplateMd5;
    }

    public final String getNleTemplateUrl() {
        return this.nleTemplateUrl;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final String getShareId() {
        return this.shareId;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final Video getVideo() {
        return this.video;
    }

    public final boolean isCollected() {
        return this.isCollected;
    }

    public final int isDynamicTemplate() {
        return this.isDynamicTemplate;
    }

    public final String getTemplateVersion() {
        String strOptString = new JSONObject(this.extra).optString("version");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    public final boolean isNLETemplateUrlEmpty() {
        if (this.nleTemplateUrl.length() == 0 || Intrinsics.areEqual(this.nleTemplateUrl, "not_set")) {
            return true;
        }
        return false;
    }

    public TemplateResponseItem() {
        this(-1L, null, null, null, "not_set", "not_set", "not_set", 0, 0L, "not_set", false, "not_set", -1, "not_set", null, null, "not_set", "not_set", 0, null);
    }

    public TemplateResponseItem(long j, User user, Music music, Video video, String title, String description, String templateUrl, int i, long j2, String extra, boolean z, String sdkVersion, int i2, String str, String str2, String str3, String nleTemplateUrl, String nleTemplateMd5, int i3, String[] strArr) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(nleTemplateUrl, "nleTemplateUrl");
        Intrinsics.checkNotNullParameter(nleTemplateMd5, "nleTemplateMd5");
        this.id = j;
        this.author = user;
        this.music = music;
        this.video = video;
        this.title = title;
        this.description = description;
        this.templateUrl = templateUrl;
        this.fragmentCount = i;
        this.usageAmount = j2;
        this.extra = extra;
        this.isCollected = z;
        this.sdkVersion = sdkVersion;
        this.itemType = i2;
        this.md5 = str;
        this.shareId = str2;
        this.clientKey = str3;
        this.nleTemplateUrl = nleTemplateUrl;
        this.nleTemplateMd5 = nleTemplateMd5;
        this.isDynamicTemplate = i3;
        this.effectInfo = strArr;
    }
}
