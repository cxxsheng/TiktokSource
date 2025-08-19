package X;

import com.ss.android.ugc.aweme.share.command.Schema;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562210Lua {
    public static final void LIZ(Schema schema) {
        Intrinsics.checkNotNullParameter(schema, "<this>");
        if (schema.getSchemaType() != 4) {
            return;
        }
        C1440650nU4 c1440650nU4 = new C1440650nU4(schema.getSchema());
        c1440650nU4.LIZLLL("previous_page_position", "scan_token");
        c1440650nU4.LIZLLL("previous_page", "scan");
        c1440650nU4.LIZIZ("follow_from_type_pre", 6);
        schema.setSchema(c1440650nU4.LJ());
    }
}
