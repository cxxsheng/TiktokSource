package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.1AzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201501AzB {
    public Bitmap LIZ = null;
    public String LIZIZ = "视频标题加载失败";
    public String LIZJ = "昵称加载失败";
    public boolean LIZLLL = false;
    public boolean LJ = false;
    public boolean LJFF = false;
    public boolean LJI = false;
    public boolean LJII = false;
    public final int LJIIIIZZ = 0;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            NotificationParams(");
        sb.append(hashCode());
        sb.append(") {\n                coverBitmap=");
        sb.append(this.LIZ);
        sb.append(",\n                description=");
        sb.append(this.LIZIZ);
        sb.append(",\n                authorName=");
        sb.append(this.LIZJ);
        sb.append(",\n                canPlayPrev=");
        sb.append(this.LIZLLL);
        sb.append(",\n                canPlayNext=");
        sb.append(this.LJ);
        sb.append(",\n                canPlayPrevious = ");
        sb.append(this.LJFF);
        sb.append(",\n                canPlayNext = ");
        sb.append(this.LJ);
        sb.append(",\n                isPlaying=");
        sb.append(this.LJII);
        sb.append(",\n                progress=");
        sb.append(this.LJIIIIZZ);
        sb.append("\n            }\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }
}
