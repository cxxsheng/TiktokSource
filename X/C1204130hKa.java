package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;

/* renamed from: X.0hKa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204130hKa {
    public AiStreamTypingStateValue LIZ = AiStreamTypingStateValue.RESUME;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.name();
    }

    public final boolean equals(Object obj) {
        C1204130hKa c1204130hKa;
        AiStreamTypingStateValue aiStreamTypingStateValue = null;
        if ((obj instanceof C1204130hKa) && (c1204130hKa = (C1204130hKa) obj) != null) {
            aiStreamTypingStateValue = c1204130hKa.LIZ;
        }
        if (aiStreamTypingStateValue == this.LIZ) {
            return true;
        }
        return false;
    }
}
