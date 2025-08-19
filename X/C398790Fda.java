package X;

import android.net.Uri;
import com.ss.android.ugc.aweme.im.group.impl.open.schema.GroupMemberTagPageSchemaParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398790Fda extends AbstractC398800Fdb {
    public final GroupMemberTagPageSchemaParams LIZ = new GroupMemberTagPageSchemaParams();

    public final void LIZ(Uri.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendQueryParameter("conversation_id", this.LIZ.conversationId);
    }
}
