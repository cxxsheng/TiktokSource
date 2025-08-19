package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.1AzC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201511AzC {
    public String LIZ = "";
    public Bitmap LIZIZ = null;
    public String LIZJ = "视频标题加载失败";
    public String LIZLLL = "昵称加载失败";
    public boolean LJ = false;
    public boolean LJFF = false;
    public boolean LJI = false;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            NotificationParams(");
        sb.append(hashCode());
        sb.append(") {\n                coverBitmap=");
        sb.append(this.LIZIZ);
        sb.append(",\n                description=");
        sb.append(this.LIZJ);
        sb.append(",\n                authorName=");
        sb.append(this.LIZLLL);
        sb.append(",\n                canPlayPrev=");
        sb.append(this.LJ);
        sb.append(",\n                canPlayNext=");
        sb.append(this.LJFF);
        sb.append(",\n                isPlaying=");
        sb.append(this.LJI);
        sb.append("\n            }\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }
}
