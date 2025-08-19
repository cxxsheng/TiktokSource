package X;

import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = C0Q6W.LJJIL().LJFF;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = C0Q6W.LJJIL().LJI;
        if (str3 != null) {
            str2 = str3;
        }
        LIZ(context, str, str2, null);
    }

    public static void LIZ(Context context, String str, String str2, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openPanel.schema:");
        sb.append(str);
        sb.append(",url:");
        sb.append(str2);
        sb.append(",params:");
        sb.append(map);
        ALogger.i("GuestLinkLynxHelper", StringBuilderCache.release(sb));
        if (str.length() != 0 && str2.length() != 0) {
            C07Y1 c07y1 = new C07Y1(str);
            c07y1.LIZIZ("url", str2);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            if (map != null) {
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    c07y1LIZLLL.LIZIZ((String) entry.getKey(), (String) entry.getValue());
                }
            }
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                room.getValue();
            }
            for (Map.Entry entry2 : new LinkedHashMap().entrySet()) {
                c07y1LIZLLL.LIZIZ((String) entry2.getKey(), (String) entry2.getValue());
            }
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(context, c07y1.LIZJ());
        }
    }
}
