package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.homepage.multitabs.ui.maintabconfig.DragType;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1BNy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208231BNy extends C1BNK {

    @SerializedName("movable")
    public boolean LJII;

    @SerializedName("drag_type")
    public Integer LJIIIIZZ;

    @SerializedName("is_show")
    public boolean LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C1BNU LJIIJ;

    public final C1BNU LJIILIIL() {
        return this.LJIIJ;
    }

    public final boolean LJIILJJIL() {
        return this.LJII;
    }

    public final boolean LJIILL() {
        return this.LJIIIZ;
    }

    public C2208231BNy() {
        this(false, null, true, null);
    }

    public final DragType LJIIL() {
        C2208241BNz c2208241BNz = DragType.Companion;
        Integer num = this.LJIIIIZZ;
        boolean z = this.LJII;
        c2208241BNz.getClass();
        DragType dragType = DragType.FIXED;
        int typeValue = dragType.getTypeValue();
        if (num == null || num.intValue() != typeValue) {
            DragType dragType2 = DragType.LIMITED;
            int typeValue2 = dragType2.getTypeValue();
            if (num == null || num.intValue() != typeValue2) {
                DragType dragType3 = DragType.FREE;
                int typeValue3 = dragType3.getTypeValue();
                if (num == null) {
                    if (z) {
                        return dragType2;
                    }
                } else if (num.intValue() == typeValue3) {
                    return dragType3;
                }
            }
            return dragType2;
        }
        return dragType;
    }

    @Override // X.C1BNK
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        sb.append(super.toString());
        sb.append(", movable=");
        sb.append(this.LJII);
        sb.append(", dragTypeValue=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isShow=");
        sb.append(this.LJIIIZ);
        sb.append("}, extra=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJIILLIIL(C1BNU c1bnu) {
        this.LJIIJ = c1bnu;
    }

    public C2208231BNy(boolean z, Integer num, boolean z2, C1BNU c1bnu) {
        super(true, null, null, null, null, null, null);
        this.LJII = z;
        this.LJIIIIZZ = num;
        this.LJIIIZ = z2;
        this.LJIIJ = c1bnu;
    }
}
