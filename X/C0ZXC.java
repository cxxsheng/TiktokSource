package X;

import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXC, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZXC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(IBaseStreamUrl iBaseStreamUrl) {
        Intrinsics.checkNotNullParameter(iBaseStreamUrl, "<this>");
        if (C0ZXI.LIZ.getValue().booleanValue()) {
            return iBaseStreamUrl.getCompoundStreamDefaultQualitySdkKey();
        }
        return iBaseStreamUrl.getMultiStreamDefaultQualitySdkKey();
    }
}
