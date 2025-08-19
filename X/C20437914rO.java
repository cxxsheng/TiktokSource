package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.14rO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20437914rO implements InterfaceC20430314qA {
    public static final C20437914rO LIZ = new C20437914rO();

    public final void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(tag, "imsdk2")) {
            IMLog.LIZIZ(tag, msg);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(": ");
        sb.append(msg);
        IMLog.LIZIZ("iesimcore", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(tag, "imsdk2")) {
            IMLog.e(tag, msg);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(": ");
        sb.append(msg);
        IMLog.e("iesimcore", StringBuilderCache.release(sb));
    }

    public final void LIZJ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (Intrinsics.areEqual(tag, "imsdk2")) {
            IMLog.i(tag, msg);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(": ");
        sb.append(msg);
        IMLog.i("iesimcore", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('\"');
        sb.append(event);
        sb.append("\":");
        sb.append(jSONObject);
        IMLog.LIZIZ("IMCoreEvent", StringBuilderCache.release(sb));
        C1866710yZG.LJI(event, jSONObject);
    }
}
