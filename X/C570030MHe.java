package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570030MHe {
    public final IMContact LIZ;
    public final Function0<Unit> LIZIZ;
    public final boolean LIZJ;
    public volatile Conversation LIZLLL;

    public C570030MHe() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C570030MHe)) {
            return false;
        }
        C570030MHe c570030MHe = (C570030MHe) obj;
        return Intrinsics.areEqual(this.LIZ, c570030MHe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c570030MHe.LIZIZ) && this.LIZJ == c570030MHe.LIZJ && Intrinsics.areEqual(this.LIZLLL, c570030MHe.LIZLLL);
    }

    public final int hashCode() {
        IMContact iMContact = this.LIZ;
        int iHashCode = (iMContact == null ? 0 : iMContact.hashCode()) * 31;
        Function0<Unit> function0 = this.LIZIZ;
        return ((((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL != null ? this.LIZLLL.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STContextSelectInfo(contact=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(", hasEnterNextStep=");
        sb.append(this.LIZJ);
        sb.append(", conversation=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C570030MHe(IMContact iMContact, Function0 function0) {
        this.LIZ = iMContact;
        this.LIZIZ = function0;
        this.LIZJ = false;
        this.LIZLLL = null;
    }
}
