package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.tools.cutsamemv.data.MvEffect;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.OldMvDataItem;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424720GeJ {
    public static final void LIZ(List<String> list, UrlModel urlModel) {
        if (!list.isEmpty() && urlModel.getUri() != null) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(list.get(0));
            sb.append(urlModel.getUri());
            arrayList.add(StringBuilderCache.release(sb));
            urlModel.setUrlList(arrayList);
        }
    }

    public static NewMvItem LIZJ(MvEffect mvEffect, List urlPrefixList) {
        Intrinsics.checkNotNullParameter(mvEffect, "<this>");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C2268221DjV.LIZIZ()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("mvtheme");
        sb.append(str);
        sb.append("mvres");
        sb.append(str);
        sb.append(mvEffect.getId());
        mvEffect.setUnzipPath(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(mvEffect.getUnzipPath());
        sb2.append(".zip");
        mvEffect.setZipPath(StringBuilderCache.release(sb2));
        LIZ(urlPrefixList, mvEffect.getFileUrl());
        LIZ(urlPrefixList, mvEffect.getIconUrl());
        NewMvItem newMvItemLIZIZ = LIZIZ(mvEffect, urlPrefixList, "", mvEffect.is_collected());
        newMvItemLIZIZ.getVideo().setDynamicCover(mvEffect.getDynamicCover());
        OldMvDataItem oldMvDataItem = newMvItemLIZIZ.getOldMvDataItem();
        if (oldMvDataItem != null) {
            oldMvDataItem.setUsageAmount(mvEffect.getUsageAmount());
        }
        OldMvDataItem oldMvDataItem2 = newMvItemLIZIZ.getOldMvDataItem();
        if (oldMvDataItem2 != null) {
            oldMvDataItem2.setAuthor(mvEffect.getAuthor());
        }
        return newMvItemLIZIZ;
    }

    public static final NewMvItem LIZIZ(Effect effect, List urlPrefixList, String mvRequestId, boolean z) {
        JSONObject jSONObject;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        Intrinsics.checkNotNullParameter(mvRequestId, "mvRequestId");
        if (effect.getExtra() == null) {
            jSONObject = new JSONObject();
        } else {
            jSONObject = new JSONObject(effect.getExtra());
        }
        String strOptString = jSONObject.optString("template_picture_cover", "");
        String strOptString2 = jSONObject.optString("template_video_cover", "");
        String strOptString3 = jSONObject.optString("template_dynamic_cover");
        Video video = new Video();
        VideoUrlModel videoUrlModel = new VideoUrlModel();
        videoUrlModel.setH265(false);
        if (!TextUtils.isEmpty(strOptString2) && (!urlPrefixList.isEmpty())) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((String) urlPrefixList.get(0));
            sb.append(strOptString2);
            arrayList.add(StringBuilderCache.release(sb));
            videoUrlModel.setUrlList(arrayList);
            videoUrlModel.setUrlKey(strOptString2);
            videoUrlModel.setUri(strOptString2);
            video.setPlayAddr(videoUrlModel);
        }
        video.setWidth(OpenOptimizeTakePhotoMaxW.OPTION_W);
        video.setHeight(OpenOptimizeTakePhotoMaxH.OPTION_H);
        video.setSourceId(effect.getEffectId());
        com.ss.android.ugc.aweme.base.model.UrlModel urlModel = new com.ss.android.ugc.aweme.base.model.UrlModel();
        urlModel.setUrlList(new ArrayList());
        if (!TextUtils.isEmpty(strOptString) && (!urlPrefixList.isEmpty()) && (urlList = urlModel.getUrlList()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) urlPrefixList.get(0));
            sb2.append(strOptString);
            urlList.add(StringBuilderCache.release(sb2));
        }
        urlModel.setFileHash(strOptString);
        urlModel.setWidth(Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
        urlModel.setHeight(Integer.valueOf(OpenOptimizeTakePhotoMaxH.OPTION_H));
        video.setCover(urlModel);
        if (!TextUtils.isEmpty(strOptString3) && (!urlPrefixList.isEmpty())) {
            com.ss.android.ugc.aweme.base.model.UrlModel urlModel2 = new com.ss.android.ugc.aweme.base.model.UrlModel();
            urlModel2.setUri(strOptString3);
            urlModel2.setUrlList(new ArrayList());
            List<String> urlList2 = urlModel2.getUrlList();
            if (urlList2 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append((String) urlPrefixList.get(0));
                sb3.append(strOptString3);
                urlList2.add(StringBuilderCache.release(sb3));
            }
            video.setDynamicCover(urlModel2);
        }
        return new NewMvItem(0, Long.parseLong(effect.getEffectId()), video, z, new OldMvDataItem(effect, urlPrefixList, 0L, jSONObject.optInt("template_max_material", 0), jSONObject.optInt("template_min_material", 0), null), null, new ArrayList(), mvRequestId, false, null, null, null);
    }
}
