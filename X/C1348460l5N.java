package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionSceneID;
import kotlin.jvm.internal.Intrinsics;

@PermissionSceneID(id = "post_work_privacy_tag")
/* renamed from: X.0l5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348460l5N extends AbstractC1389580m9h {

    @SerializedName("icon")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1348460l5N) && Intrinsics.areEqual(this.LIZ, ((C1348460l5N) obj).LIZ);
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
        sb.append("PostWorkPrivacyTag(icon=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1348460l5N(String str) {
        this.LIZ = str;
    }
}
