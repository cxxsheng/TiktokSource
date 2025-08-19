package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.model.MvModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Gqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432540Gqv {
    public static final boolean LIZIZ(C1342130kvA c1342130kvA) {
        Intrinsics.checkNotNullParameter(c1342130kvA, "<this>");
        MvModel mvModelLIZIZ = c1342130kvA.LIZIZ();
        if (mvModelLIZIZ != null) {
            return mvModelLIZIZ.isCollected();
        }
        TemplateResponseItem templateResponseItemLIZLLL = c1342130kvA.LIZLLL();
        if (templateResponseItemLIZLLL != null) {
            return templateResponseItemLIZLLL.isCollected();
        }
        return false;
    }

    public static final String LIZ(C1342130kvA c1342130kvA) {
        String mvId;
        Intrinsics.checkNotNullParameter(c1342130kvA, "<this>");
        MvModel mvModelLIZIZ = c1342130kvA.LIZIZ();
        if (mvModelLIZIZ == null || (mvId = mvModelLIZIZ.getMvId()) == null) {
            TemplateResponseItem templateResponseItemLIZLLL = c1342130kvA.LIZLLL();
            if (templateResponseItemLIZLLL != null) {
                return Long.valueOf(templateResponseItemLIZLLL.getId()).toString();
            }
            return null;
        }
        return mvId;
    }

    public static final void LIZJ(C1342130kvA c1342130kvA) {
        Intrinsics.checkNotNullParameter(c1342130kvA, "<this>");
        MvModel mvModelLIZIZ = c1342130kvA.LIZIZ();
        if (mvModelLIZIZ != null) {
            mvModelLIZIZ.setCollected(!mvModelLIZIZ.isCollected());
            return;
        }
        TemplateResponseItem templateResponseItemLIZLLL = c1342130kvA.LIZLLL();
        if (templateResponseItemLIZLLL == null) {
            return;
        }
        templateResponseItemLIZLLL.setCollected(!templateResponseItemLIZLLL.isCollected());
    }

    public static final boolean LIZLLL(C1342130kvA c1342130kvA, boolean z) {
        Intrinsics.checkNotNullParameter(c1342130kvA, "<this>");
        if (LIZIZ(c1342130kvA) != z) {
            LIZJ(c1342130kvA);
            return true;
        }
        return false;
    }

    public static final NewMvItem LJ(int i, C1342130kvA c1342130kvA) {
        JSONObject jSONObject;
        boolean z;
        long j;
        MvModel mvModelLIZIZ = c1342130kvA.LIZIZ();
        String str = "";
        if (mvModelLIZIZ != null) {
            String extra = mvModelLIZIZ.getExtra();
            if (extra != null && extra.length() != 0) {
                jSONObject = new JSONObject(mvModelLIZIZ.getExtra());
            } else {
                jSONObject = new JSONObject();
            }
            String strOptString = jSONObject.optString("template_picture_cover", "");
            String strOptString2 = jSONObject.optString("template_video_cover", "");
            String strOptString3 = jSONObject.optString("template_dynamic_cover");
            Video video = new Video();
            VideoUrlModel videoUrlModel = new VideoUrlModel();
            videoUrlModel.setH265(false);
            if (strOptString2 != null && strOptString2.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z && "https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/".length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/");
                sb.append(strOptString2);
                videoUrlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb)));
                videoUrlModel.setUrlKey(strOptString2);
                videoUrlModel.setUri(strOptString2);
                video.setPlayAddr(videoUrlModel);
            }
            video.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
            video.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(new ArrayList());
            if (!TextUtils.isEmpty(strOptString) && "https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/".length() > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/");
                sb2.append(strOptString);
                urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb2)));
            }
            urlModel.setFileHash(strOptString);
            urlModel.setWidth(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
            urlModel.setHeight(Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
            video.setCover(urlModel);
            if (strOptString3 != null && strOptString3.length() != 0 && "https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/".length() != 0) {
                UrlModel urlModel2 = new UrlModel();
                urlModel2.setUri(strOptString3);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/");
                sb3.append(strOptString3);
                urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(StringBuilderCache.release(sb3)));
                video.setDynamicCover(urlModel2);
            }
            int iOptInt = jSONObject.optInt("template_max_material", 0);
            int iOptInt2 = jSONObject.optInt("template_min_material", 0);
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new com.ss.android.ugc.effectmanager.common.model.UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            String name = mvModelLIZIZ.getName();
            if (name == null) {
                name = "";
            }
            effect.setName(name);
            String mvId = mvModelLIZIZ.getMvId();
            if (mvId == null) {
                mvId = "";
            }
            effect.setId(mvId);
            String mvId2 = mvModelLIZIZ.getMvId();
            if (mvId2 == null) {
                mvId2 = "";
            }
            effect.setEffect_id(mvId2);
            String hint = mvModelLIZIZ.getHint();
            if (hint == null) {
                hint = "";
            }
            effect.setHint(hint);
            effect.setSdk_extra("");
            effect.setExtra(mvModelLIZIZ.getExtra());
            Effect effect2 = new Effect(effect);
            video.setSourceId(effect2.getEffectId());
            String mvId3 = mvModelLIZIZ.getMvId();
            long jLongValue = 0;
            if (mvId3 != null) {
                j = Long.parseLong(mvId3);
            } else {
                j = 0;
            }
            boolean zLIZIZ = LIZIZ(c1342130kvA);
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf("https://lf26-effectcdn-tos.byteeffecttos.com/obj/ies.fe.effect/");
            Long userCount = mvModelLIZIZ.getUserCount();
            if (userCount != null) {
                jLongValue = userCount.longValue();
            }
            return new NewMvItem(0, j, video, zLIZIZ, new OldMvDataItem(effect2, listListOf, jLongValue, iOptInt, iOptInt2, null), null, new ArrayList(), "", false, null, null, null);
        }
        TemplateResponseItem templateResponseItemLIZLLL = c1342130kvA.LIZLLL();
        if (templateResponseItemLIZLLL == null) {
            return null;
        }
        long id = templateResponseItemLIZLLL.getId();
        Video video2 = templateResponseItemLIZLLL.getVideo();
        if (video2 == null) {
            return null;
        }
        boolean zIsCollected = templateResponseItemLIZLLL.isCollected();
        User author = templateResponseItemLIZLLL.getAuthor();
        Music music = templateResponseItemLIZLLL.getMusic();
        String title = templateResponseItemLIZLLL.getTitle();
        if (title == null) {
            title = "";
        }
        String description = templateResponseItemLIZLLL.getDescription();
        if (description == null) {
            description = "";
        }
        String templateUrl = templateResponseItemLIZLLL.getTemplateUrl();
        if (templateUrl == null) {
            templateUrl = "";
        }
        int fragmentCount = templateResponseItemLIZLLL.getFragmentCount();
        long usageAmount = templateResponseItemLIZLLL.getUsageAmount();
        String extra2 = templateResponseItemLIZLLL.getExtra();
        if (extra2 == null) {
            extra2 = "";
        }
        String sdkVersion = templateResponseItemLIZLLL.getSdkVersion();
        if (sdkVersion != null) {
            str = sdkVersion;
        }
        return new NewMvItem(i, id, video2, zIsCollected, null, new CutsameDataItem(author, music, title, description, templateUrl, fragmentCount, usageAmount, extra2, str, templateResponseItemLIZLLL.getItemType(), templateResponseItemLIZLLL.getMd5(), null, null, "not_set", "not_set", -1, null, null, null), new ArrayList(), "", false, null, null, null);
    }
}
