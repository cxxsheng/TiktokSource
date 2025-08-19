package X;

import bolts.Task;
import com.ss.android.ugc.aweme.im.incentive_chat.api.dynamic.ImDynamicIndicatorPreloadSwitch;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C557901zi {
    public static final /* synthetic */ C557901zi LIZ = new C557901zi();

    public static String LIZ(Map map) {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                sb.append("\"");
                sb.append((String) entry.getKey());
                sb.append("\":");
                sb.append((String) entry.getValue());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.setCharAt(sb.length() - 1, '}');
        } else {
            sb.append("}");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZIZ(final String str, final boolean z) {
        if (str == null || !((Boolean) ImDynamicIndicatorPreloadSwitch.LIZ.getValue()).booleanValue()) {
            return;
        }
        Task.callInBackground(new Callable() { // from class: X.0yHS
            /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    r4 = this;
                    boolean r0 = r1
                    r3 = 1
                    r2 = 0
                    if (r0 == 0) goto L3f
                    X.0yGU r0 = X.C1855070yGU.LIZIZ
                    X.0yG0 r1 = r0.LIZJ()
                    java.lang.String r0 = r2
                    boolean r0 = r1.LJIILL(r0, r3)
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r1.booleanValue()
                    if (r0 == 0) goto L3c
                    r1.booleanValue()
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.dynamic.DynamicIndicatorAB.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0b3N r0 = (X.C962820b3N) r0
                    X.0b3O r0 = r0.LIZ()
                    if (r0 == 0) goto L3c
                    java.lang.String r1 = r0.LIZIZ()
                L31:
                    if (r1 == 0) goto L3c
                    com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
                    X.0vTA r0 = r0.getHunter()
                    r0.LIZJ(r1, r2, r2)
                L3c:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L3f:
                    java.lang.String r1 = r2
                    X.0yGU r0 = X.C1855070yGU.LIZIZ
                    X.0yGJ r0 = r0.LJI()
                    com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation r0 = r0.LJJIJIL(r1)
                    if (r0 == 0) goto L73
                    boolean r0 = X.C1855640yHP.LIZLLL(r0)
                    if (r0 != r3) goto L73
                L53:
                    java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
                    boolean r0 = r1.booleanValue()
                    if (r0 == 0) goto L3c
                    r1.booleanValue()
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.dynamic.DynamicIndicatorAB.LIZIZ
                    java.lang.Object r0 = r0.getValue()
                    X.0b3N r0 = (X.C962820b3N) r0
                    X.0b3O r0 = r0.LIZ()
                    if (r0 == 0) goto L3c
                    java.lang.String r1 = r0.LIZJ()
                    goto L31
                L73:
                    r3 = 0
                    goto L53
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC1855670yHS.call():java.lang.Object");
            }
        });
    }
}
