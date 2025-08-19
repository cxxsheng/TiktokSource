package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244810Ap implements C10CR {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C10CI LIZ;

    @SerializedName("card_style")
    public int LIZIZ;

    @SerializedName("data_type")
    public final int LIZJ;

    @SerializedName("card_data")
    public final Object LIZLLL;

    @SerializedName("card_grid_config")
    public C109V LJ;

    @SerializedName("card_type")
    public Integer LJFF;

    @SerializedName("enable_light")
    public Integer LJI;

    @SerializedName("cover_label_info")
    public final C19247810Bt LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.C10CR
    public final void LIZ() {
        this.LJIIIIZZ = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardNativeBean(extra=");
        sb.append(this.LIZ);
        sb.append(", cardStyle=");
        sb.append(this.LIZIZ);
        sb.append(", dataType=");
        sb.append(this.LIZJ);
        sb.append(", cardData=");
        sb.append(this.LIZLLL);
        sb.append(", cardGridConfig=");
        sb.append(this.LJ);
        sb.append(", cardType=");
        sb.append(this.LJFF);
        sb.append(", enableLight=");
        sb.append(this.LJI);
        sb.append(", coverLabels=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C10CR
    public final boolean LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final Object LIZJ() {
        return this.LIZLLL;
    }

    public final C109V LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJFF;
    }

    public final C19247810Bt LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJI;
    }

    public final C10CI LJIIIZ() {
        return this.LIZ;
    }

    public C19244810Ap() {
        this(null, 0, 0, null, null, null, 0, null);
    }

    public final int hashCode() {
        int iHashCode;
        int i = ((this.LIZIZ * 31) + this.LIZJ) * 31;
        Object obj = this.LIZLLL;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        return i + iHashCode;
    }

    public final void LJIIJ(C109V c109v) {
        this.LJ = c109v;
    }

    public final void LJIIJJI(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIL(Integer num) {
        this.LJFF = num;
    }

    public final void LJIILIIL(Integer num) {
        this.LJI = num;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C19244810Ap.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.CardNativeBean");
        C19244810Ap c19244810Ap = (C19244810Ap) obj;
        if (this.LIZIZ == c19244810Ap.LIZIZ && this.LIZJ == c19244810Ap.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19244810Ap.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C19244810Ap(C10CI c10ci, int i, int i2, Object obj, C109V c109v, Integer num, Integer num2, C19247810Bt c19247810Bt) {
        this.LIZ = c10ci;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = obj;
        this.LJ = c109v;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = c19247810Bt;
    }
}
