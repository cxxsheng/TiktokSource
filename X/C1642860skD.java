package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.recharge.trace.ExchangeTraceEvent;
import com.bytedance.android.live.recharge.trace.RechargeTraceStep;
import com.bytedance.android.live.revenue.platform.trace.api.ProductId;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONObject;

/* renamed from: X.0skD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642860skD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(RechargeTraceStep step, JSONObject params) {
        IRoom iRoomK6;
        String idString;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1636430sZq interfaceC1636430sZq = (InterfaceC1636430sZq) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1636450sZs.class);
        String idStr = null;
        if (interfaceC1636430sZq != null) {
            iRoomK6 = interfaceC1636430sZq.k6();
        } else {
            iRoomK6 = null;
        }
        if (!(iRoomK6 instanceof IRoom)) {
            iRoomK6 = null;
        }
        C1642910skI c1642910skI = new C1642910skI(ExchangeTraceEvent.CLIENT_RECHARGE.getEventType(), "recharge");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        C1642840skB c1642840skB = new C1642840skB(c1642910skI, jSONObject2, jSONObject3, jSONObject);
        C1642910skI c1642910skI2 = c1642840skB.LIZ;
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = Random.Default.nextInt(1000);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(currentUserId);
        sb.append(jCurrentTimeMillis);
        sb.append(iNextInt);
        c1642910skI2.LJFF(StringBuilderCache.release(sb));
        c1642910skI2.LIZJ(ProductId.RECHARGE);
        c1642910skI2.LJI(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
        c1642910skI2.LJ(step.getValue());
        if (iRoomK6 != null && (owner = iRoomK6.getOwner()) != null) {
            idString = owner.getIdString();
        } else {
            idString = null;
        }
        c1642910skI2.LIZ(String.valueOf(idString));
        if (iRoomK6 != null) {
            idStr = iRoomK6.getIdStr();
        }
        c1642910skI2.LIZLLL(String.valueOf(idStr));
        C946760adT.LIZ(new C1642880skF(c1642840skB.LIZLLL).LIZ, params);
        ((InterfaceC1642850skC) C1486800ogV.LIZ(InterfaceC1642850skC.class)).T0(c1642910skI.LIZ, jSONObject2, jSONObject3, jSONObject);
    }
}
