package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.1D3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253801D3f {
    public Boolean LIZIZ;
    public Integer LIZJ;
    public String LIZLLL;
    public Bundle LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJIIIIZZ;
    public String LIZ = "";
    public boolean LJII = true;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            enterMethod=");
        sb.append(this.LIZ);
        sb.append(",\n            isAnyDotShowing=");
        sb.append(this.LIZIZ);
        sb.append(",\n            dotStyle=");
        sb.append(this.LIZJ);
        sb.append(",\n            enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(",\n            currentAweme=");
        sb.append((Object) null);
        sb.append(",\n            bundle=");
        sb.append(this.LJ);
        sb.append(",\n            isClickMataBubble=");
        sb.append(this.LJFF);
        sb.append(",\n            isClickAvatar=");
        sb.append(this.LJI);
        sb.append(",\n            isRealEnter=");
        sb.append(this.LJII);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }
}
