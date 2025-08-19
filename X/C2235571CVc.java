package X;

import android.text.TextPaint;
import android.text.style.CharacterStyle;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2235571CVc extends CharacterStyle {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2235571CVc) {
            return CheckNpe.checkEqual(((C2235571CVc) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxMentionSpan:%s,%s", LIZ());
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
    }

    public C2235571CVc(String name, String symbol) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.LIZ = name;
        this.LIZIZ = symbol;
    }
}
