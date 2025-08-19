package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1BNJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNJ extends C1BNK {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1BOD LJII;

    @SerializedName("tab_icon_url")
    public C1BNE LJIIIIZZ;

    public final C1BOD LJIILIIL() {
        return this.LJII;
    }

    public final C1BNE LJIILJJIL() {
        return this.LJIIIIZZ;
    }

    public C1BNJ() {
        this(null, null);
    }

    public final C1BNJ LJIIL() {
        C1BOD c1bodLIZ;
        C1BOD c1bod = this.LJII;
        if (c1bod != null) {
            c1bodLIZ = c1bod.LIZ();
        } else {
            c1bodLIZ = null;
        }
        C1BNJ c1bnj = new C1BNJ(c1bodLIZ, null);
        c1bnj.LIZ = this.LIZ;
        c1bnj.LJIIJJI(LJFF());
        c1bnj.LJIIIZ(LIZLLL());
        c1bnj.LJIIJ(LJ());
        c1bnj.LJI(LIZ());
        c1bnj.LJIIIIZZ(LIZJ());
        return c1bnj;
    }

    @Override // X.C1BNK
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeBottomTabItem(");
        sb.append(super.toString());
        sb.append(", extra=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BNJ(C1BOD c1bod, C1BNE c1bne) {
        super(true, null, null, null, null, null, null);
        this.LJII = c1bod;
        this.LJIIIIZZ = c1bne;
    }
}
