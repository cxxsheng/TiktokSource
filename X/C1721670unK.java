package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721670unK implements InterfaceC1721680unL {
    public int LIZ;
    public long LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public int LJ;
    public UrlModel LJFF;
    public String LJI;
    public String LJII;
    public AbstractC1722200uoB LJIIIIZZ;
    public InputPanelParams LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public Float LJIIZILJ;
    public String LJIJ;
    public Integer LJIJI;
    public String LJIJJ;
    public Map<String, String> LJIJJLI;
    public Map<String, String> LJIL;
    public List<? extends Map<String, String>> LJJ;
    public String LJJI;
    public C1721720unP LJJIFFI;
    public C1721850unc LJJII;
    public int LJJIII;
    public String LJJIIJ;

    public C1721670unK() {
        this(0);
    }

    public final long LIZ() {
        String str;
        long jLIZ = 0;
        if (this.LIZIZ < 0) {
            if (!Intrinsics.areEqual(this.LJJI, "edit_fast_reply")) {
                String str2 = this.LJIJ;
                if (str2 != null && str2.length() != 0) {
                    str = this.LJIJ;
                } else {
                    str = this.LJI;
                }
                jLIZ = C781040Udf.LIZ(str);
            }
            this.LIZIZ = jLIZ;
        }
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionBarData ");
        sb.append(hashCode());
        sb.append(" (channelType=");
        sb.append(this.LIZ);
        sb.append(", btnid='");
        sb.append(this.LIZJ);
        sb.append("', text='");
        sb.append(this.LJI);
        sb.append("', buttonType=");
        sb.append(this.LJIILJJIL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJI = str;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof C1721670unK)) {
            return LIZIZ((C1721670unK) obj);
        }
        return false;
    }

    public C1721670unK(int i) {
        this.LIZ = i;
        this.LIZIZ = -1L;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIJ = "";
        this.LJIJJ = "";
        this.LJJI = "";
        this.LJJIII = -1;
    }

    public final boolean LIZIZ(C1721670unK other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this.LJI, other.LJI) && Intrinsics.areEqual(this.LJFF, other.LJFF) && this.LJ == other.LJ && Intrinsics.areEqual(this.LJIJJLI, other.LJIJJLI) && Intrinsics.areEqual(this.LJJ, other.LJJ) && Intrinsics.areEqual(this.LJIIJ, other.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, other.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, other.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, other.LJIILIIL)) {
            return true;
        }
        return false;
    }
}
