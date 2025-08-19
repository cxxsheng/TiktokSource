package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Miw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580470Miw {
    public final String LIZ;
    public final ShareMergeContent LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C580470Miw) {
            return CheckNpe.checkEqual(((C580470Miw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewMergeRes:%s,%s,%s", LIZ());
    }

    public C580470Miw(String verifyContent, ShareMergeContent content, String sendId) {
        Intrinsics.checkNotNullParameter(verifyContent, "verifyContent");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sendId, "sendId");
        this.LIZ = verifyContent;
        this.LIZIZ = content;
        this.LIZJ = sendId;
    }
}
