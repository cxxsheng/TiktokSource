package X;

import android.view.View;
import com.bytedance.bdp.app.onecard.card.CallHostMethodHandler;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.onecard.ImOneCardCallHostMethod;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730700v1t {
    public static final Map<String, View> LIZ = new LinkedHashMap();
    public static final Map<String, CallHostMethodHandler> LIZIZ = new LinkedHashMap();

    public static View LIZIZ(Message message, String schema) {
        String uuid;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, View> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema);
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        View view = (View) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (view == null) {
            return null;
        }
        return view;
    }

    public static void LIZJ(View view, String schema, Message message) {
        String uuid;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(view, "view");
        Map<String, View> map = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema);
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        map.put(StringBuilderCache.release(sb), view);
    }

    public static CallHostMethodHandler LIZ(Message msg, SessionInfo sessionInfo, String schema) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Map<String, CallHostMethodHandler> map = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(schema);
        sb.append(msg.getUuid());
        CallHostMethodHandler callHostMethodHandler = (CallHostMethodHandler) ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        if (callHostMethodHandler == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create a new CallHostMethodHandler for uuid:");
            sb2.append(msg.getUuid());
            IMLog.e("OneCardHelper", StringBuilderCache.release(sb2));
            ImOneCardCallHostMethod imOneCardCallHostMethod = new ImOneCardCallHostMethod(msg, sessionInfo);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(schema);
            sb3.append(msg.getUuid());
            map.put(StringBuilderCache.release(sb3), imOneCardCallHostMethod);
            return imOneCardCallHostMethod;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("already has CallHostMethodHandler for uuid:");
        sb4.append(msg.getUuid());
        IMLog.e("OneCardHelper", StringBuilderCache.release(sb4));
        return callHostMethodHandler;
    }
}
