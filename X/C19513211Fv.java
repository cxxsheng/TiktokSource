package X;

import android.content.Context;
import com.byted.mgl.merge.service.api.location.Locator;
import com.byted.mgl.merge.service.api.location.LocatorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19513211Fv implements LocatorService {
    @Override // com.byted.mgl.merge.service.api.location.LocatorService
    public final Locator getLocationImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1A0M(context);
    }
}
