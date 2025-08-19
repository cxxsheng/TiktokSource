package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1543505uI {
    @JvmStatic
    public static final void LIZ(DataCenter dataCenter, String source) {
        C1631206Kd c1631206KdLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(false, true, source));
        } else {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("try, adjust wh, but dispatcher is null");
        }
    }

    @JvmStatic
    public static final void LIZIZ(DataCenter dataCenter, String source) {
        C1631206Kd c1631206KdLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, true, source));
        } else {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("try, adjust wh, but dispatcher is null");
        }
    }

    @JvmStatic
    public static final void LIZJ(DataCenter dataCenter, String source) {
        C1631206Kd c1631206KdLIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (dataCenter != null && (c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(dataCenter.hashCode()))) != null) {
            c1631206KdLIZ.LIZIZ(new C1587250rIW(true, false, source));
        } else {
            TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
            TextMessageTracer.LJJIFFI("try, adjust wh, but dispatcher is null");
        }
    }
}
