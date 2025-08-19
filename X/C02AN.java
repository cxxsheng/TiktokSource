package X;

import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AN {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Class originClass, String key) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(originClass, "originClass");
        Object valueByKey = ConfigCenter.getInstance().getValueByKey(key, true);
        if (valueByKey == null) {
            return null;
        }
        if (originClass.isInstance(valueByKey)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LifeSettings 读取数据 1 cur: ");
            sb.append(valueByKey.getClass());
            sb.append(" ori: ");
            sb.append(originClass);
            sb.append(" result: ");
            sb.append(Intrinsics.areEqual(valueByKey.getClass(), originClass));
            sb.append(" \nkey: ");
            sb.append(key);
            sb.append(" \ntargetClass: ");
            sb.append(originClass.getName());
            sb.append(" \nvalue: ");
            sb.append(valueByKey);
            sb.append(" \n\n");
            ALog.w("LifeSettings", StringBuilderCache.release(sb));
            return valueByKey;
        }
        if ((valueByKey instanceof String) && (str = (String) valueByKey) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("LifeSettings 读取数据 2 cur: ");
            sb2.append(valueByKey.getClass());
            sb2.append(" ori: ");
            sb2.append(originClass);
            sb2.append(" result: ");
            sb2.append(Intrinsics.areEqual(valueByKey.getClass(), originClass));
            sb2.append(" \nkey: ");
            sb2.append(key);
            sb2.append(" \ntargetClass: ");
            sb2.append(originClass.getName());
            sb2.append(" \nvalue: ");
            sb2.append(str);
            sb2.append(" \n\n");
            ALog.w("LifeSettings", StringBuilderCache.release(sb2));
            return GsonProtectorUtils.fromJson(C02A8.LIZIZ(), (String) valueByKey, originClass);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("LifeSettings 读取数据 3 cur: ");
        sb3.append(valueByKey.getClass());
        sb3.append(" ori: ");
        sb3.append(originClass);
        sb3.append(" result: ");
        sb3.append(Intrinsics.areEqual(valueByKey.getClass(), originClass));
        sb3.append(" \nkey: ");
        sb3.append(key);
        sb3.append(" \ntargetClass: ");
        sb3.append(originClass.getName());
        sb3.append(" \nvalue: ");
        sb3.append(valueByKey);
        sb3.append(" \n\n");
        ALog.w("LifeSettings", StringBuilderCache.release(sb3));
        return valueByKey;
    }
}
