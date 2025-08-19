package X;

import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;

/* renamed from: X.0vCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737230vCQ {
    public static String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileUtils.getFilesDirPath(PlatformAbility.LIZIZ.getApplication().getApplicationContext()));
        sb.append("/im_resources/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ());
        sb.append(str);
        sb.append("/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(Resources resources) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZJ(resources.getType()));
        sb.append(LJ(resources.getId(), resources.getVersion()));
        sb.append(".zip");
        return StringBuilderCache.release(sb);
    }

    public static String LJ(long j, String str) {
        String strReplace;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("_");
        if (str == null) {
            strReplace = "";
        } else {
            strReplace = str.replace(".", "_");
        }
        sb.append(strReplace);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(long j, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(LIZJ(str));
        sb2.append(LJ(j, str2));
        sb.append(StringBuilderCache.release(sb2));
        sb.append("/");
        sb.append(j);
        return StringBuilderCache.release(sb);
    }
}
