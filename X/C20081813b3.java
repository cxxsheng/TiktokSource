package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.model.MediaError;
import java.util.Objects;

/* renamed from: X.13b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20081813b3 extends C20065113Wc {
    public static final /* synthetic */ int LIZLLL = 0;
    public final String LIZIZ;
    public final MediaError LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20081813b3) {
            return CheckNpe.checkEqual(((C20081813b3) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String toString() {
        return CheckNpe.toStringFormat("FailEvent:%s,%s", LIZIZ());
    }

    @Override // X.C20065113Wc
    public final String LIZ() {
        return this.LIZIZ;
    }

    public C20081813b3(String str, MediaError mediaError) {
        super(str);
        this.LIZIZ = str;
        this.LIZJ = mediaError;
    }
}
