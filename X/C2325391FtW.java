package X;

import android.text.SpannableStringBuilder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325391FtW extends AbstractC2325381FtV {
    public final String LIZIZ;
    public final SpannableStringBuilder LIZJ;
    public final C2324811Fsa LIZLLL;
    public final long LJ;
    public int LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ, this.LIZLLL, Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2325391FtW) {
            return CheckNpe.checkEqual(((C2325391FtW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendMsgData:%s,%s,%s,%s", LIZIZ());
    }

    @Override // X.AbstractC2325061Fsz
    public final long LIZ() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2325391FtW(String text, SpannableStringBuilder renderText, C2324811Fsa eventData, final long j) {
        new AbstractC2325061Fsz(j) { // from class: X.1FtV
        };
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZIZ = text;
        this.LIZJ = renderText;
        this.LIZLLL = eventData;
        this.LJ = j;
    }
}
