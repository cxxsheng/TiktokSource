package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0zdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1907740zdR {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;

    public final String toString() {
        String str;
        String str2;
        if (this.LJIIIIZZ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Element{left=");
            sb.append(this.LIZ);
            sb.append(", right=");
            sb.append(this.LIZIZ);
            sb.append(", top=");
            sb.append(this.LIZJ);
            sb.append(", bottom=");
            sb.append(this.LIZLLL);
            sb.append(", result= ");
            if (this.LJIIIZ == 1) {
                str2 = "validate";
            } else {
                str2 = "invalidate";
            }
            sb.append(str2);
            sb.append(", className='");
            sb.append(this.LJ);
            sb.append('\'');
            sb.append('}');
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Element{left=");
        sb2.append(this.LIZ);
        sb2.append(", right=");
        sb2.append(this.LIZIZ);
        sb2.append(", top=");
        sb2.append(this.LIZJ);
        sb2.append(", bottom=");
        sb2.append(this.LIZLLL);
        sb2.append(", alpha=");
        sb2.append(this.LJFF);
        sb2.append(", scaleX=");
        sb2.append(this.LJI);
        sb2.append(", scaleY=");
        sb2.append(this.LJII);
        sb2.append(", visibility=");
        if (this.LJIIIIZZ == 4) {
            str = "invisible";
        } else {
            str = "gone";
        }
        sb2.append(str);
        sb2.append(", className='");
        sb2.append(this.LJ);
        sb2.append('\'');
        sb2.append('}');
        return StringBuilderCache.release(sb2);
    }
}
