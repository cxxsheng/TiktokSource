package X;

import com.bytedance.ies.ugc.aweme.script.core.method.ScriptMethodType;

/* renamed from: X.0ycW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868730ycW {
    public final ScriptMethodType LIZ;

    public final int hashCode() {
        ScriptMethodType scriptMethodType = this.LIZ;
        if (scriptMethodType != null) {
            return scriptMethodType.hashCode();
        }
        return 0;
    }

    public C1868730ycW(ScriptMethodType scriptMethodType) {
        this.LIZ = scriptMethodType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1868730ycW) && this.LIZ == ((C1868730ycW) obj).LIZ) {
            return true;
        }
        return false;
    }
}
