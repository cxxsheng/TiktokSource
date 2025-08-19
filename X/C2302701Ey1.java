package X;

import com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ey1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302701Ey1 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C2302691Ey0 c2302691Ey0, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        if (str2 != null) {
            str = str2;
        }
        sb2.append(str);
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        for (BcmCheckErrorType bcmCheckErrorType : BcmCheckErrorType.values()) {
            List<C2302601Exr> list = c2302691Ey0.LIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof C2302611Exs) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (((C2302611Exs) next2).LIZIZ == bcmCheckErrorType) {
                    arrayList2.add(next2);
                }
            }
            if (!arrayList2.isEmpty()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("【参数");
                sb3.append(bcmCheckErrorType.getErrorTip());
                sb3.append("】\n");
                sb.append(StringBuilderCache.release(sb3));
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C2302611Exs c2302611Exs = (C2302611Exs) it3.next();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(" - ");
                    sb4.append(c2302611Exs.LIZ);
                    sb4.append(": ");
                    sb.append(StringBuilderCache.release(sb4));
                    if (c2302611Exs.LIZJ.containsKey("expect_value")) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[预期：");
                        sb5.append(c2302611Exs.LIZJ.get("expect_value"));
                        sb5.append(']');
                        sb.append(StringBuilderCache.release(sb5));
                    }
                    if (c2302611Exs.LIZJ.containsKey("actual_value")) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("[实际：");
                        sb6.append(c2302611Exs.LIZJ.get("actual_value"));
                        sb6.append(']');
                        sb.append(StringBuilderCache.release(sb6));
                    }
                    sb.append("\n");
                }
            }
        }
        C2302591Exq c2302591ExqLIZIZ = c2302691Ey0.LIZIZ();
        if (c2302591ExqLIZIZ != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("规则校验不通过,规则表达式: ");
            sb7.append(c2302591ExqLIZIZ.LIZ);
            sb.append(StringBuilderCache.release(sb7));
        }
        Intrinsics.checkExpressionValueIsNotNull(sb.toString(), "StringBuilder().apply(builderAction).toString()");
    }
}
