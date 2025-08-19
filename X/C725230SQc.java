package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725230SQc {

    @SerializedName("tab_name")
    public final String LIZ;

    @SerializedName("tab_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C725230SQc)) {
            return false;
        }
        C725230SQc c725230SQc = (C725230SQc) obj;
        return Intrinsics.areEqual(this.LIZ, c725230SQc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c725230SQc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADVEditorSoundEffectTabConfig(tabName=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C725230SQc() {
        this("", "");
    }

    public C725230SQc(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
