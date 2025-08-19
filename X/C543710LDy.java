package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;

/* renamed from: X.0LDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543710LDy {
    public ArrayList<C543650LDs> LIZ;
    public ArrayList<C543630LDq> LIZIZ;
    public ArrayList<C543640LDr> LIZJ;
    public C543680LDv LIZLLL;
    public C543690LDw LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickersObject{hashtagStickers=");
        sb.append(this.LIZ);
        sb.append(", mentionStickers=");
        sb.append(this.LIZIZ);
        sb.append(", customStickers=");
        sb.append(this.LIZJ);
        sb.append(", poiSticker=");
        sb.append(this.LIZLLL);
        sb.append(", quickFlashSticker=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(C0LE0 c0le0) {
        if (c0le0 == null || !c0le0.LIZ()) {
            return;
        }
        if (c0le0 instanceof C543650LDs) {
            if (this.LIZ == null) {
                this.LIZ = new ArrayList<>();
            }
            this.LIZ.add(c0le0);
            return;
        }
        if (c0le0 instanceof C543630LDq) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new ArrayList<>();
            }
            this.LIZIZ.add(c0le0);
        } else if (c0le0 instanceof C543640LDr) {
            if (this.LIZJ == null) {
                this.LIZJ = new ArrayList<>();
            }
            this.LIZJ.add(c0le0);
        } else if (c0le0 instanceof C543690LDw) {
            this.LJ = (C543690LDw) c0le0;
        } else if (c0le0 instanceof C543680LDv) {
            this.LIZLLL = (C543680LDv) c0le0;
        }
    }
}
