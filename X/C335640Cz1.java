package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335640Cz1 extends PdpSchemaParam {
    public final String LIZJ;
    public Integer LIZLLL;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335640Cz1(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = "user_info";
    }
}
