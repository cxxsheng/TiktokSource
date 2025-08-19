package X;

import com.bytedance.android.xrsdk.api.host.alog.IXQAlogApi;
import com.bytedance.android.xrtc.host.alog.XrAlogImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814570xDA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJFF(tag, content, true);
        }
    }

    public static void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJII(tag, msg);
        }
    }

    public static void LIZJ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        IXQAlogApi iXQAlogApiLIZ = XrAlogImpl.LIZ();
        if (iXQAlogApiLIZ != null) {
            iXQAlogApiLIZ.LJ(tag, content, true);
        }
    }
}
