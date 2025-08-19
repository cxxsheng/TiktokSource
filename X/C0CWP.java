package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWP implements C0CWR {
    public final String LIZ;
    public final InterfaceC321340Cbx LIZIZ;

    @Override // X.C0CWR
    public final ECUrlModel LIZ() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWP)) {
            return false;
        }
        C0CWP c0cwp = (C0CWP) obj;
        return Intrinsics.areEqual(this.LIZ, c0cwp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cwp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        InterfaceC321340Cbx interfaceC321340Cbx = this.LIZIZ;
        return iHashCode + (interfaceC321340Cbx != null ? interfaceC321340Cbx.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FindSameVO(contentDescription=");
        sb.append(this.LIZ);
        sb.append(", headViewAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0CWR
    public final String getDescription() {
        return this.LIZ;
    }

    public C0CWP() {
        this(null, null);
    }

    @Override // X.C0CWR
    public final List<ECUrlModel> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C0CWP(String str, InterfaceC321340Cbx interfaceC321340Cbx) {
        this.LIZ = str;
        this.LIZIZ = interfaceC321340Cbx;
    }
}
