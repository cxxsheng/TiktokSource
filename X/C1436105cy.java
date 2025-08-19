package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1436105cy {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("setting_default_off")
    public final int LIZIZ;

    @SerializedName("image")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1436105cy)) {
            return false;
        }
        C1436105cy c1436105cy = (C1436105cy) obj;
        return this.LIZ == c1436105cy.LIZ && this.LIZIZ == c1436105cy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1436105cy.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailSwitchConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", settingDefaultOff=");
        sb.append(this.LIZIZ);
        sb.append(", image=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1436105cy() {
        this(0, 0, null);
    }

    public C1436105cy(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
