package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139830fes {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public int LJ;

    public final String LIZIZ() {
        if (this.LJ >= this.LIZJ.size()) {
            return "";
        }
        return this.LIZJ.get(this.LJ);
    }

    public final String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(File.separator);
        LIZIZ();
        sb.append(LIZJ(false));
        return StringBuilderCache.release(sb);
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(File.separator);
        LIZIZ();
        sb.append(LIZJ(true));
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        String str2 = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FileHelper.getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getPath());
        String str3 = File.separator;
        sb2.append(str3);
        sb2.append(str2);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(str3);
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            str = this.LIZIZ;
        } else {
            str = "default_activity";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final String LIZJ(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        if (z) {
            str = ".zip";
        } else {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public C1139830fes(String tag, String relativePath, List<String> zipUrl, String md5) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        Intrinsics.checkNotNullParameter(zipUrl, "zipUrl");
        Intrinsics.checkNotNullParameter(md5, "md5");
        this.LIZ = tag;
        this.LIZIZ = relativePath;
        this.LIZJ = zipUrl;
        this.LIZLLL = md5;
    }
}
