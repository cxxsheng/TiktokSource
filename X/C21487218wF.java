package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.data.onestop.ComponentType;
import kotlin.jvm.internal.Intrinsics;

@ComponentType(type = "1408")
/* renamed from: X.18wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21487218wF implements InterfaceC891803Tt {

    @SerializedName("label")
    public final String a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C21487218wF) && Intrinsics.areEqual(this.a, ((C21487218wF) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomCardComponentModel(label=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.a;
    }

    public C21487218wF() {
        this("广告");
    }

    public C21487218wF(String str) {
        this.a = str;
    }
}
