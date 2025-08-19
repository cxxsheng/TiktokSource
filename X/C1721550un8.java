package X;

import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.exview.ExTextView;
import com.ss.android.ugc.exview.ImImageView;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0un8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721550un8 {
    public final ImImageView LIZ;
    public final DuxTextView LIZIZ;
    public final ExTextView LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721550un8) {
            return CheckNpe.checkEqual(((C1721550un8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatVerifiedUI$Binding:%s,%s,%s", LIZ());
    }

    public C1721550un8(ImImageView roleTagIcon, DuxTextView roleTagName, ExTextView officialTag) {
        Intrinsics.checkNotNullParameter(roleTagIcon, "roleTagIcon");
        Intrinsics.checkNotNullParameter(roleTagName, "roleTagName");
        Intrinsics.checkNotNullParameter(officialTag, "officialTag");
        this.LIZ = roleTagIcon;
        this.LIZIZ = roleTagName;
        this.LIZJ = officialTag;
    }
}
