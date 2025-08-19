package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830910xdW {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final GroupValidateInfoResponse LJ;
    public final Function1<Boolean, Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1830910xdW) {
            return CheckNpe.checkEqual(((C1830910xdW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CheckShowGuidePanelParams:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1830910xdW(String conversationId, String enterFrom, String enterMethod, Map<String, String> mobExt, GroupValidateInfoResponse response, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = conversationId;
        this.LIZIZ = enterFrom;
        this.LIZJ = enterMethod;
        this.LIZLLL = mobExt;
        this.LJ = response;
        this.LJFF = callback;
    }
}
