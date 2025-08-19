package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cz2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335650Cz2 extends PdpSchemaParam {
    public final Uri LIZJ;
    public final String LIZLLL;
    public C335570Cyu LJ;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZLLL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335650Cz2(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = schema;
        this.LIZLLL = "performance_params";
    }
}
