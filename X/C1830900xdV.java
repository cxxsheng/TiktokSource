package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830900xdV {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final GroupValidateInfoResponse LJ;
    public final Function1<Boolean, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1830900xdV)) {
            return false;
        }
        C1830900xdV c1830900xdV = (C1830900xdV) obj;
        return Intrinsics.areEqual(this.LIZ, c1830900xdV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1830900xdV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1830900xdV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1830900xdV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1830900xdV.LJ) && Intrinsics.areEqual(this.LJFF, c1830900xdV.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        GroupValidateInfoResponse groupValidateInfoResponse = this.LJ;
        return ((iHashCode + (groupValidateInfoResponse == null ? 0 : groupValidateInfoResponse.hashCode())) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessResponseParams(conversationId=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZJ);
        sb.append(", mobExt=");
        sb.append(this.LIZLLL);
        sb.append(", response=");
        sb.append(this.LJ);
        sb.append(", callback=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1830900xdV(String conversationId, String enterFrom, String enterMethod, Map<String, String> mobExt, GroupValidateInfoResponse groupValidateInfoResponse, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = conversationId;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = mobExt;
        this.LJ = groupValidateInfoResponse;
        this.LJFF = callback;
    }
}
