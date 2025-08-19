package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1859580yNl extends AbstractC1859050yMu {

    @SerializedName("notice_group")
    public final int q;

    public abstract int LJJJJZ();

    public void LJJJLL(Object eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    public final int LJJJJZI() {
        return this.q;
    }

    public AbstractC1859580yNl() {
        this(0);
    }

    public AbstractC1859580yNl(int i) {
        this.q = i;
    }
}
