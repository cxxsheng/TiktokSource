package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953440aoF {
    public final String LIZ;
    public final View LIZIZ;
    public final C19QG LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C953440aoF)) {
            return false;
        }
        C953440aoF c953440aoF = (C953440aoF) obj;
        return Intrinsics.areEqual(this.LIZ, c953440aoF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c953440aoF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c953440aoF.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        C19QG c19qg = this.LIZJ;
        return iHashCode2 + (c19qg != null ? c19qg.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvoidComponent(tagId=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(", originQAvoidModule=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C953440aoF(String tagId, View view, C19QG c19qg) {
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        this.LIZ = tagId;
        this.LIZIZ = view;
        this.LIZJ = c19qg;
    }
}
