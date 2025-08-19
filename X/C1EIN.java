package X;

import com.bytedance.ies.xbridge.model.params.XBaseParamModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EIN, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EIN extends XBaseParamModel {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public C1EIN(String openUrl, String downloadUrl, String appName, boolean z, String packageName, String appIcon) {
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appIcon, "appIcon");
        this.LIZ = openUrl;
        this.LIZIZ = downloadUrl;
        this.LIZJ = appName;
        this.LIZLLL = packageName;
        this.LJ = z;
    }
}
