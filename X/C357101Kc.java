package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C357101Kc {

    @SerializedName("download_setting")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C357101Kc) && Intrinsics.areEqual(this.LIZ, ((C357101Kc) obj).LIZ);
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
        sb.append("BeautymeDownloadSettingConfig(setting=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C357101Kc() {
        this("{\"modify_force\":0,\"segment_config\":{\"segment_mode\":1,\"thread_count\":6,\"url_balance\":2,\"ratio_segment\":1}}");
    }

    public C357101Kc(String str) {
        this.LIZ = str;
    }
}
