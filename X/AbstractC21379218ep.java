package X;

import com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21379218ep implements ICommercializeCrashDataRecorder<C21379118eo> {
    public final String LIZ;
    public final C21379118eo LIZIZ;

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder
    public final C21379118eo LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder
    public final String getPageType() {
        return this.LIZ;
    }

    public AbstractC21379218ep(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new C21379118eo(pageType);
    }
}
