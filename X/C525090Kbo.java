package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedFileItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C525090Kbo extends AbstractC525080Kbn {
    public final EncryptedFileItem LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FileMessageSender$Uploader$Status$Success:%s", this.LIZ);
    }

    public C525090Kbo(EncryptedFileItem fileItem) {
        Intrinsics.checkNotNullParameter(fileItem, "fileItem");
        this.LIZ = fileItem;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C525090Kbo)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C525090Kbo) obj).LIZ}, new Object[]{this.LIZ});
    }
}
