package X;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C472360IXn extends BdpAppPreloadEntity {
    public final MiniAppMetaInfo LIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C472360IXn(SchemaInfo schemaInfo, MiniAppMetaInfo metaInfo) {
        super(schemaInfo, 0);
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        this.LIZ = metaInfo;
    }
}
