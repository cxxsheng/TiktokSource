package X;

import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727670SZm {
    public final String LIZ;
    public final InfiniSubtitleApi.UndoRedoType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C727670SZm) {
            return CheckNpe.checkEqual(((C727670SZm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniSubtitleApi$UndoRedoEventData:%s,%s", LIZ());
    }

    public C727670SZm(String subtitleClipId, InfiniSubtitleApi.UndoRedoType type) {
        Intrinsics.checkNotNullParameter(subtitleClipId, "subtitleClipId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = subtitleClipId;
        this.LIZIZ = type;
    }
}
