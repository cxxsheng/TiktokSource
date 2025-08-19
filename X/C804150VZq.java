package X;

import android.os.SystemClock;
import com.ss.android.account.group_onekey.bean.GetTokenState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804150VZq {
    public volatile GetTokenState LIZ = GetTokenState.DEFAULT;
    public volatile AbstractC804180VZt LIZIZ;
    public volatile C804160VZr LIZJ;
    public volatile boolean LIZLLL;
    public final String LJ;

    public final int hashCode() {
        return Objects.hash(this.LJ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GetTokenCache:%s", this.LJ);
    }

    public final boolean LIZ() {
        int i;
        C804160VZr c804160VZr = this.LIZJ;
        if (c804160VZr == null || c804160VZr.LIZLLL.length() <= 0) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c804160VZr.LJII;
        if (Intrinsics.areEqual("share_login", c804160VZr.LJIIIZ)) {
            i = 300000;
        } else {
            i = 30000;
        }
        if (jElapsedRealtime >= i) {
            return false;
        }
        return true;
    }

    public C804150VZq(String str) {
        this.LJ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C804150VZq)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C804150VZq) obj).LJ}, new Object[]{this.LJ});
    }
}
