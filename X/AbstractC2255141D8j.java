package X;

import com.ss.android.ugc.aweme.privacy.service.PermissionUsageScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2255141D8j {
    public abstract PermissionUsageScene LIZ();

    public final String LIZIZ(C777270UUg permissionSource) {
        Intrinsics.checkNotNullParameter(permissionSource, "permissionSource");
        return PrivacyPermissionService.LIZIZ.LJIILJJIL().getTextForScene(LIZ(), permissionSource, this);
    }
}
