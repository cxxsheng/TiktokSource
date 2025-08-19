package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399790FfC {

    @SerializedName("template_id")
    public final long LIZ;

    @SerializedName("template_type")
    public final int LIZIZ;

    @SerializedName("ulike_info")
    public final C1325190kTq LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C399790FfC)) {
            return false;
        }
        C399790FfC c399790FfC = (C399790FfC) obj;
        return this.LIZ == c399790FfC.LIZ && this.LIZIZ == c399790FfC.LIZIZ && Intrinsics.areEqual(this.LIZJ, c399790FfC.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        C1325190kTq c1325190kTq = this.LIZJ;
        return i + (c1325190kTq == null ? 0 : c1325190kTq.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UlikeMergedTemplateStruct(templateId=");
        sb.append(this.LIZ);
        sb.append(", templateType=");
        sb.append(this.LIZIZ);
        sb.append(", cutsameInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1325190kTq LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C399790FfC() {
        this(-1L, -1, null);
    }

    public C399790FfC(long j, int i, C1325190kTq c1325190kTq) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = c1325190kTq;
    }
}
