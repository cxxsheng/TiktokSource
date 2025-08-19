package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.0Mir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580420Mir {
    public final MutableStateFlow<List<Message>> LIZ;
    public final List<BaseContent> LIZIZ;
    public final InterfaceC580460Miv LIZJ;
    public final IMContact LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C580420Mir) {
            return CheckNpe.checkEqual(((C580420Mir) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MergeMsgSender:%s,%s,%s,%s", LIZ());
    }

    public C580420Mir(MutableStateFlow fakeMsgDeferred, List content, C1743650vMm taskBuilder, IMContact contact) {
        Intrinsics.checkNotNullParameter(fakeMsgDeferred, "fakeMsgDeferred");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(taskBuilder, "taskBuilder");
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.LIZ = fakeMsgDeferred;
        this.LIZIZ = content;
        this.LIZJ = taskBuilder;
        this.LIZLLL = contact;
    }
}
