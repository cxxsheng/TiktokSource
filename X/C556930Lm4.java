package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.huawei.searchabilitymanager.client.model.AttributeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556930Lm4 {

    @SerializedName("album_id")
    public final String LIZ;

    @SerializedName("media_id")
    public String LIZIZ;

    @SerializedName("media_type")
    public final int LIZJ;

    @SerializedName("conv_short_id")
    public final long LIZLLL;

    @SerializedName("uri")
    public final String LJ;

    @SerializedName(AttributeSet.CREATOR)
    public long LJFF;

    @SerializedName("create_time")
    public final long LJI;

    @SerializedName("order_time")
    public final long LJII;

    @SerializedName(UGCMonitor.TYPE_PHOTO)
    public C558590Lok LJIIIIZZ;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final C1752090vaO LJIIIZ;

    @SerializedName("media_source_info")
    public final C556920Lm3 LJIIJ;

    @SerializedName("privilege_info")
    public final C559090LpY LJIIJJI;

    @SerializedName("status")
    public final int LJIIL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LJI;
    }

    public final long LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final C556920Lm3 LJFF() {
        return this.LJIIJ;
    }

    public final C558590Lok LJI() {
        return this.LJIIIIZZ;
    }

    public final C559090LpY LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final C1752090vaO LJIIIZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIJ() {
        if (this.LJIIL == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        if (this.LIZJ == 2) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return String.valueOf(this.LIZIZ).hashCode();
    }

    public final C558590Lok LJII() {
        if (LJIIJJI()) {
            return this.LJIIIIZZ;
        }
        C1752090vaO c1752090vaO = this.LJIIIZ;
        if (c1752090vaO != null) {
            return c1752090vaO.LIZLLL();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        C556930Lm4 c556930Lm4;
        if ((obj instanceof C556930Lm4) && (c556930Lm4 = (C556930Lm4) obj) != null) {
            return Intrinsics.areEqual(c556930Lm4.LIZIZ, this.LIZIZ);
        }
        return false;
    }
}
