package X;

import android.net.Uri;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0peX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524020peX {
    public static final C1524010peW LIZ(BulletContext bulletContext, ArgusContainerCreateType createType) {
        Intrinsics.checkNotNullParameter(createType, "createType");
        Uri originUrl = null;
        if (bulletContext == null) {
            return new C1524010peW(null, createType, null, null);
        }
        ISchemaData schemaData = bulletContext.getSchemaData();
        if (schemaData != null) {
            originUrl = schemaData.getOriginUrl();
        }
        return new C1524010peW(originUrl, createType, bulletContext.getBid(), bulletContext.getSchemeContext().getBundle());
    }
}
