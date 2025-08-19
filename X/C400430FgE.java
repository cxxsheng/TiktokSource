package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400430FgE {
    public final String LIZ;
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400430FgE)) {
            return false;
        }
        C400430FgE c400430FgE = (C400430FgE) obj;
        return Intrinsics.areEqual(this.LIZ, c400430FgE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400430FgE.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextViewGuideModel(hint=");
        sb.append(this.LIZ);
        sb.append(", hintIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C400430FgE() {
        this(null, null);
    }

    public C400430FgE(String str, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
    }
}
