package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14OV, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OV {
    public final String LIZ;
    public final Context LIZIZ;
    public final ILiveWsListener LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Long.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14OV) {
            return CheckNpe.checkEqual(((C14OV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Config:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C14OV(String url, Context context, ILiveWsListener listener, long j, boolean z, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = url;
        this.LIZIZ = context;
        this.LIZJ = listener;
        this.LIZLLL = j;
        this.LJ = z;
        this.LJFF = i;
    }
}
