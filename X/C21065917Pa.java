package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.security.SecureRandom;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.17Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21065917Pa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventType, String str, Function1 putExtra) {
        String str2;
        IRoom room;
        String idString;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(putExtra, "putExtra");
        JSONObject jSONObject = new JSONObject();
        if (C17Q7.LIZ()) {
            str2 = "开启";
        } else {
            str2 = "未开启";
        }
        jSONObject.put("is_auto_exchange", str2);
        putExtra.invoke(jSONObject);
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.EXCHANGE;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String idStr = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        String name = eventModule.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(eventType, name);
        String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new SecureRandom().nextInt(1000);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserId);
        sb.append(jCurrentTimeMillis);
        sb.append(iNextInt);
        c929660aBtLIZ.LIZJ = StringBuilderCache.release(sb);
        c929660aBtLIZ.LJ = "webcast_client_wallet";
        c929660aBtLIZ.LJIIIIZZ = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
        c929660aBtLIZ.LJIIIZ = 0;
        c929660aBtLIZ.LJIIJ = "";
        c929660aBtLIZ.LJFF = str;
        if (room != null && (owner = room.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        c929660aBtLIZ.LJII = String.valueOf(idString);
        if (room != null) {
            idStr = room.getIdStr();
        }
        c929660aBtLIZ.LJI = idStr;
        c929660aBtLIZ.LIZLLL = "";
        C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), jSONObject);
    }
}
