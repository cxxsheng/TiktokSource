package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335610Cyy extends PdpSchemaParam {
    public final String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335610Cyy(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "biz_context";
    }
}
