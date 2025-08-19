package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "invalid_toast")
/* renamed from: X.0l53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348260l53 extends AbstractC1389580m9h {

    @SerializedName("text")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1348260l53) && Intrinsics.areEqual(this.LIZ, ((C1348260l53) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvalidToast(text=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1348260l53(String str) {
        this.LIZ = str;
    }
}
