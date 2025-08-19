package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1830880xdT {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Map<String, String> LIZLLL;
    public final GroupValidateInfoResponse LJ;
    public final Function1<Boolean, Unit> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1830880xdT)) {
            return false;
        }
        C1830880xdT c1830880xdT = (C1830880xdT) obj;
        return Intrinsics.areEqual(this.LIZ, c1830880xdT.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1830880xdT.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1830880xdT.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1830880xdT.LIZLLL) && Intrinsics.areEqual(this.LJ, c1830880xdT.LJ) && Intrinsics.areEqual(this.LJFF, c1830880xdT.LJFF);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((((((((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        Function1<Boolean, Unit> function1 = this.LJFF;
        return iHashCode + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMsgPublishCheckDialogParams(context=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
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
    public C1830880xdT(Context context, String conversationId, String enterFrom, Map<String, String> mobExt, GroupValidateInfoResponse response, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mobExt, "mobExt");
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = context;
        this.LIZIZ = conversationId;
        this.LIZJ = enterFrom;
        this.LIZLLL = mobExt;
        this.LJ = response;
        this.LJFF = function1;
    }
}
