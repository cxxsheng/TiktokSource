package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.config.MixMaterialEditOneClickFilm;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UCW, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UCW {
    public static final String LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (MixMaterialEditOneClickFilm.LIZ(creationData)) {
            return "edit_ai_video_upload";
        }
        if (!CreationReviewerExtKt.LIZIZ(creationData) && !CreationReviewerExtKt.LLLILZJ(creationData)) {
            return "edit_ai_upload";
        }
        return "album_ai_upload";
    }

    public static final boolean LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!Intrinsics.areEqual(str, "edit_ai_video_upload") && !Intrinsics.areEqual(str, "album_ai_upload") && !Intrinsics.areEqual(str, "edit_ai_upload")) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(CreationData creationData, String tabName) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        String strLJJJJJ = CreationReviewerExtKt.LJJJJJ(creationData, null);
        if (StringExtKt.isNotNullOrEmpty(strLJJJJJ)) {
            if (tabName.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJJJJJ);
                sb.append("_mainpanel_");
                sb.append(tabName);
                return StringBuilderCache.release(sb);
            }
            return strLJJJJJ;
        }
        if (tabName.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LIZ(creationData));
            sb2.append("_mainpanel_");
            sb2.append(tabName);
            return StringBuilderCache.release(sb2);
        }
        return LIZ(creationData);
    }
}
