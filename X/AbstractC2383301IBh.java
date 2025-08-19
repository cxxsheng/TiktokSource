package X;

import com.google.gson.annotations.SerializedName;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IBh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2383301IBh extends C2383291IBg {

    @SerializedName("primary_key")
    public String LJIIIZ;

    @SerializedName("type")
    public final String LJIIJ;

    public abstract String LJIIJJI();

    public final String LJIIL() {
        return this.LJIIIZ;
    }

    public final String LJIILIIL() {
        return this.LJIIJ;
    }

    public AbstractC2383301IBh() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LJIIIZ = string;
        this.LJIIJ = LJIIJJI();
    }

    public final void LJIILJJIL(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIIIZ = str;
    }
}
