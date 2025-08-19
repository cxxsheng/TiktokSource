package X;

import com.bytedance.ies.fluent2.builder.LogConfig;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1ADz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180161ADz {
    public static final <Item> String LIZ(LogConfig<Item> logConfig, Item item) {
        Function1<Item, String> function1;
        String strInvoke;
        if (item == null) {
            return "null";
        }
        if (logConfig == null || (function1 = logConfig.LIZ) == null || (strInvoke = function1.invoke(item)) == null) {
            return item.toString();
        }
        return strInvoke;
    }
}
