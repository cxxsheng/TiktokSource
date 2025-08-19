package X;

import X.C718802kZ;
import X.C720902ku;
import X.C721002kv;
import com.bytedance.express.ExprRunner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.models.ExprResponse;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02kY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718702kY {
    public static void LIZ(final ExprResponse exprResponse, final int i, final int i2, final int i3, final String str, final String str2, final C718802kZ c718802kZ) {
        Function1<C720902ku, Unit> function1 = new Function1<C720902ku, Unit>() { // from class: com.bytedance.express.ExprRunner$Companion$trackExecuteEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C720902ku c720902ku) throws JSONException {
                C720902ku c720902ku2 = c720902ku;
                c720902ku2.LIZ = "event_expr_execute";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", exprResponse.getCode());
                jSONObject.put("cache", i);
                jSONObject.put("is_il_cache", i2);
                jSONObject.put("is_quick_executor", i3);
                jSONObject.put("rule_hardcode", exprResponse.LIZ);
                jSONObject.put("result", exprResponse.getResult());
                String str3 = str2;
                if (str3 != null && str3.length() != 0) {
                    jSONObject.put("ab_tag", str2);
                }
                c720902ku2.LIZIZ = jSONObject;
                JSONObject jSONObject2 = new JSONObject();
                String str4 = str;
                if (str4 != null) {
                    jSONObject2.put("cel", StringsKt__StringsKt.trim((CharSequence) str4).toString());
                    c720902ku2.LIZJ = jSONObject2;
                    JSONObject jSONObject3 = new JSONObject();
                    long j = 1000;
                    jSONObject3.put("cost", c718802kZ.LIZJ / j);
                    C718802kZ c718802kZ2 = c718802kZ;
                    jSONObject3.put("net_cost", (c718802kZ2.LIZJ - c718802kZ2.LIZLLL) / j);
                    jSONObject3.put("thread_cost", c718802kZ.LJ);
                    c720902ku2.LIZLLL = jSONObject3;
                    return Unit.INSTANCE;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
        };
        ExprRunner.LJFF.getClass();
        InterfaceC720802kt interfaceC720802kt = ExprRunner.LJ;
        if (interfaceC720802kt != null) {
            interfaceC720802kt.LIZJ(function1);
        }
        C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.ExprRunner$Companion$trackExecuteEvent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                C721002kv c721002kv2 = c721002kv;
                c721002kv2.LIZIZ = "Execute";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("expr hash:");
                sb.append(str.hashCode());
                sb.append(" response:");
                sb.append(exprResponse);
                sb.append(" cost:");
                long j = 1000;
                sb.append(c718802kZ.LIZJ / j);
                sb.append("  identity_cost:");
                sb.append(c718802kZ.LIZLLL / j);
                sb.append(" isFromCache:");
                sb.append(i);
                c721002kv2.LIZ = StringBuilderCache.release(sb);
                return Unit.INSTANCE;
            }
        });
    }
}
