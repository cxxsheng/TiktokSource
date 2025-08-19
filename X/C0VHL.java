package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.TPLoginMethod;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VHL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHL {
    public final Context LIZ;
    public final int LIZIZ;
    public final JSONObject LIZJ;
    public final BaseLoginMethod LIZLLL;
    public final InterfaceC799370VHg LJ;
    public final Bundle LJFF;
    public final Runnable LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VHL)) {
            return false;
        }
        C0VHL c0vhl = (C0VHL) obj;
        return Intrinsics.areEqual(this.LIZ, c0vhl.LIZ) && this.LIZIZ == c0vhl.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0vhl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vhl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0vhl.LJ) && Intrinsics.areEqual(this.LJFF, c0vhl.LJFF) && Intrinsics.areEqual(this.LJI, c0vhl.LJI);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode2 = (iHashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        BaseLoginMethod baseLoginMethod = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (baseLoginMethod == null ? 0 : baseLoginMethod.hashCode())) * 31;
        InterfaceC799370VHg interfaceC799370VHg = this.LJ;
        int iHashCode4 = (((iHashCode3 + (interfaceC799370VHg == null ? 0 : interfaceC799370VHg.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        Runnable runnable = this.LJI;
        return iHashCode4 + (runnable != null ? runnable.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ErrorInfo(context=");
        sb.append(this.LIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZIZ);
        sb.append(", json=");
        sb.append(this.LIZJ);
        sb.append(", loginMethod=");
        sb.append(this.LIZLLL);
        sb.append(", loginFinishCallback=");
        sb.append(this.LJ);
        sb.append(", loginBundle=");
        sb.append(this.LJFF);
        sb.append(", onActionCompleted=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0VHL(Context context, int i, JSONObject jSONObject, TPLoginMethod tPLoginMethod, InterfaceC799370VHg interfaceC799370VHg, Bundle loginBundle, C0VHX c0vhx) {
        Intrinsics.checkNotNullParameter(loginBundle, "loginBundle");
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = jSONObject;
        this.LIZLLL = tPLoginMethod;
        this.LJ = interfaceC799370VHg;
        this.LJFF = loginBundle;
        this.LJI = c0vhx;
    }
}
