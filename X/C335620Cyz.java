package X;

import android.net.Uri;
import com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335620Cyz extends PdpSchemaParam {
    public final Boolean LIZJ;
    public Boolean LIZLLL;
    public final String LJ;

    @Override // com.bytedance.android.shopping.anchorv4.schemav2.PdpSchemaParam
    public final String LIZLLL() {
        return this.LJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C335620Cyz(Uri schema) {
        super(schema);
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.LIZJ = Boolean.TRUE;
        this.LIZLLL = Boolean.FALSE;
        this.LJ = "platform_params";
    }
}
