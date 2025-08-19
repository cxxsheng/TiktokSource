package X;

import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.strategy.a;
import com.bytedance.ies.argus.util.ArgusGsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0peY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524030peY<REWRITE_PAYLOAD extends a> {
    public ArgusVerifyAction LIZ;
    public final REWRITE_PAYLOAD LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public int LJ;
    public final Map<String, Map<String, Object>> LJFF;
    public final Map<String, String> LJI;
    public final List<String> LJII;
    public final List<InterfaceC1524270pew> LJIIIIZZ;
    public boolean LJIIIZ;

    public final boolean LIZIZ() {
        if (this.LIZ == ArgusVerifyAction.BLOCK) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ == ArgusVerifyAction.PASS) {
            return true;
        }
        return false;
    }

    public final String toString() {
        REWRITE_PAYLOAD rewrite_payload = this.LIZIZ;
        if (rewrite_payload != null) {
            JSONObject jSONObjectLIZLLL = rewrite_payload.LIZLLL(this.LIZ);
            if (jSONObjectLIZLLL != null) {
                rewrite_payload = jSONObjectLIZLLL;
            }
        } else {
            rewrite_payload = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("action=");
        sb.append(this.LIZ.getStrValue());
        sb.append(",payload=");
        sb.append(rewrite_payload);
        sb.append(",reason=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final JSONObject LJIIIIZZ(ArgusVerifyAction action) {
        boolean z;
        String strJoinToString$default;
        JSONObject jSONObjectLIZ;
        List list;
        Intrinsics.checkNotNullParameter(action, "action");
        Map map = MapsKt__MapsKt.toMap(this.LJI);
        JSONObject jSONObject = new JSONObject();
        C03BY.LIZIZ("action", action.getStrValue(), jSONObject);
        C03BY.LIZIZ("reason_code", Integer.valueOf(this.LJ), jSONObject);
        C03BY.LIZIZ(MiPushCommandMessage.KEY_REASON, this.LIZLLL, jSONObject);
        ArrayList arrayList = (ArrayList) this.LJII;
        if (arrayList.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        String string = null;
        if (z && (list = CollectionsKt___CollectionsKt.toList(arrayList)) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, ">", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        C03BY.LIZIZ("reason_trace", strJoinToString$default, jSONObject);
        Map map2 = MapsKt__MapsKt.toMap(this.LJFF);
        if (!map2.isEmpty()) {
            jSONObjectLIZ = ArgusGsonUtils.LIZ(map2);
        } else {
            jSONObjectLIZ = null;
        }
        C03BY.LIZIZ("info", jSONObjectLIZ, jSONObject);
        REWRITE_PAYLOAD rewrite_payload = this.LIZIZ;
        if (rewrite_payload != null) {
            string = rewrite_payload.toString();
        }
        C03BY.LIZIZ("rewrite_payload", string, jSONObject);
        for (Map.Entry entry : map.entrySet()) {
            C03BY.LIZIZ((String) entry.getKey(), entry.getValue(), jSONObject);
        }
        return jSONObject;
    }

    public final void LIZ(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJI.put(key, value);
    }

    public C1524030peY(AbstractC1523690pe0 abstractC1523690pe0, int i) {
        abstractC1523690pe0 = (i & 1) != 0 ? null : abstractC1523690pe0;
        C1524190peo verifyMode = (i & 2) != 0 ? new C1524190peo(2) : null;
        Intrinsics.checkNotNullParameter(verifyMode, "verifyMode");
        this.LIZ = ArgusVerifyAction.PASS;
        this.LIZIZ = abstractC1523690pe0;
        ArgusCommonVerifyReason argusCommonVerifyReason = ArgusCommonVerifyReason.UN_SET;
        this.LIZLLL = argusCommonVerifyReason.getStrValue();
        this.LJ = argusCommonVerifyReason.getCode();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
    }

    public static void LJFF(C1524030peY c1524030peY, InterfaceC1524270pew reason, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        c1524030peY.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        c1524030peY.LJII(ArgusVerifyAction.PASS, reason, str, null);
    }

    public static void LJ(C1524030peY c1524030peY, InterfaceC1524270pew reason, String str, int i) {
        String strValue;
        if ((i & 2) != 0) {
            str = null;
        }
        c1524030peY.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(reason.getStrValue());
            sb.append(": ");
            sb.append(str);
            strValue = StringBuilderCache.release(sb);
        } else {
            strValue = reason.getStrValue();
        }
        ((ArrayList) c1524030peY.LJII).add(strValue);
        ((ArrayList) c1524030peY.LJIIIIZZ).add(reason);
    }

    public final void LJII(ArgusVerifyAction argusVerifyAction, InterfaceC1524270pew interfaceC1524270pew, String str, Boolean bool) {
        String strValue;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interfaceC1524270pew.getStrValue());
            sb.append(": ");
            sb.append(str);
            strValue = StringBuilderCache.release(sb);
        } else {
            strValue = interfaceC1524270pew.getStrValue();
        }
        ((ArrayList) this.LJII).add(strValue);
        if (bool != null) {
            this.LIZJ = bool.booleanValue();
        }
        this.LIZ = argusVerifyAction;
        this.LIZLLL = strValue;
        this.LJ = interfaceC1524270pew.getCode();
        this.LJIIIZ = true;
    }

    public static void LJI(C1524030peY c1524030peY, InterfaceC1524270pew reason, String str, Function1 rewrite, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        c1524030peY.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(rewrite, "rewrite");
        c1524030peY.LJII(ArgusVerifyAction.REWRITE, reason, str, null);
        REWRITE_PAYLOAD rewrite_payload = c1524030peY.LIZIZ;
        if (rewrite_payload != null) {
            rewrite.invoke(rewrite_payload);
        }
    }

    public static void LIZLLL(C1524030peY c1524030peY, InterfaceC1524270pew reason, String str, Function1 function1, int i) {
        REWRITE_PAYLOAD rewrite_payload;
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        c1524030peY.getClass();
        Intrinsics.checkNotNullParameter(reason, "reason");
        c1524030peY.LJII(ArgusVerifyAction.BLOCK, reason, str, Boolean.TRUE);
        if (function1 != null && (rewrite_payload = c1524030peY.LIZIZ) != null) {
            function1.invoke(rewrite_payload);
        }
    }
}
