package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Miq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580410Miq {
    public final C579520MhP<ShareMergeContent> LIZ;
    public final List<C580420Mir> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C580410Miq) {
            return CheckNpe.checkEqual(((C580410Miq) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewMergeFakeMsgData:%s,%s", LIZ());
    }

    public C580410Miq(C579520MhP<ShareMergeContent> originInput, List<C580420Mir> mergeMsgSenders) {
        Intrinsics.checkNotNullParameter(originInput, "originInput");
        Intrinsics.checkNotNullParameter(mergeMsgSenders, "mergeMsgSenders");
        this.LIZ = originInput;
        this.LIZIZ = mergeMsgSenders;
    }
}
