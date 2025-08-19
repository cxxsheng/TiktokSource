package X;

import android.content.Context;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qQY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553790qQY {
    public final C1574870qyY LIZ;
    public final Map<String, Object> LIZIZ;
    public final Context LIZJ;

    public C1553790qQY(Context context, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = map;
        this.LIZJ = context;
        this.LIZ = new C1574870qyY();
    }

    public final C1519420pX7 LIZ(Integer num, String componentId, String state, String str) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(state, "state");
        C1519420pX7 c1519420pX7 = new C1519420pX7("loki_component_load", this.LIZJ);
        c1519420pX7.LIZIZ(this.LIZIZ);
        c1519420pX7.LIZ(String.valueOf(num), "component_type");
        c1519420pX7.LIZ(state, "state");
        c1519420pX7.LIZIZ = true;
        if (str != null && (true ^ StringsKt__StringsKt.isBlank(str))) {
            c1519420pX7.LIZ(str, "url");
        }
        c1519420pX7.LIZ(componentId, "component_id");
        return c1519420pX7;
    }

    public final void LIZIZ(int i, int i2, String msg, String componentId) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        C1519420pX7 c1519420pX7 = new C1519420pX7("loki_component_error", this.LIZJ);
        c1519420pX7.LIZIZ(this.LIZIZ);
        c1519420pX7.LIZ(Integer.valueOf(i), PushMessageHelper.ERROR_TYPE);
        c1519420pX7.LIZ(msg, "error_msg");
        c1519420pX7.LIZ(componentId, "component_id");
        c1519420pX7.LIZ(Integer.valueOf(i2), "component_type");
        c1519420pX7.LIZIZ = true;
        c1519420pX7.LIZJ();
    }

    public final C1519420pX7 LIZJ(Integer num, String componentId, String state, String str) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(state, "state");
        C1519420pX7 c1519420pX7 = new C1519420pX7("loki_debug_panel_status", this.LIZJ);
        c1519420pX7.LIZIZ(this.LIZIZ);
        c1519420pX7.LIZ(String.valueOf(num), "component_type");
        c1519420pX7.LIZ(state, "state");
        if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
            c1519420pX7.LIZ(str, "url");
        }
        c1519420pX7.LIZ(componentId, "component_id");
        return c1519420pX7;
    }
}
