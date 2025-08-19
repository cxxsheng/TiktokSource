package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1524090pee implements InterfaceC1525220pgT {
    public JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return null;
    }

    public JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return null;
    }

    public Object LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public boolean LJFF(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return false;
    }

    @Override // X.InterfaceC1525220pgT
    public Object getValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return LJ(key);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.BaseStrategyParams", "gva", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getClass().getSimpleName());
            sb.append(" getValue error: ");
            sb.append(key);
            C1524950pg2.LIZIZ("TTMStrategy", StringBuilderCache.release(sb), e, 4);
            return null;
        }
    }

    @Override // X.InterfaceC1525220pgT
    public final boolean LJLJLLL(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            boolean zLJFF = LJFF(value, key);
            if (!zLJFF) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(getClass().getSimpleName());
                sb.append(" setValue error: ");
                sb.append(key);
                sb.append(", ");
                sb.append(value);
                C1524950pg2.LIZIZ("TTMStrategy", StringBuilderCache.release(sb), null, 12);
                return zLJFF;
            }
            return zLJFF;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.str.BaseStrategyParams", "seva", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getClass().getSimpleName());
            sb2.append(" setValue error: ");
            sb2.append(key);
            sb2.append(", ");
            sb2.append(value);
            C1524950pg2.LIZIZ("TTMStrategy", StringBuilderCache.release(sb2), e, 4);
            return false;
        }
    }
}
