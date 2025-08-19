package X;

import android.app.Application;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.business.viewinfo.model.CustomLogDetailInfo;
import com.bytedance.android.replay.business.viewinfo.model.CustomStateDetailInfo;
import com.bytedance.android.replay.collector.ReplayTraceCollector$getMethodMapAsString$1$1;
import com.bytedance.android.replay.util.StackUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNK, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNK extends C0XNU {
    public static int LJ;
    public static final C662820PsT<String> LJI;
    public static final C0XNK LJII = new C0XNK();
    public static final String LIZJ = "ViewActionInfo";
    public static final Map<String, Integer> LIZLLL = new LinkedHashMap();
    public static final Object LJFF = new Object();

    @Override // X.C0XNU
    public final boolean LIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final void LJ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJII() {
        return false;
    }

    @Override // X.C0XNU
    public final void LJIIIZ(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.C0XNU
    public final boolean LJIIJJI(C0XNV param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return true;
    }

    @Override // X.C0XNU
    public final String LJFF() {
        return LIZJ;
    }

    @Override // X.C0XNU
    public final List<CustomLogDetailInfo> LJI() {
        C662820PsT<String> c662820PsT = LJI;
        List<String> listLIZJ = c662820PsT.LIZJ();
        c662820PsT.LIZIZ();
        if (((ArrayList) listLIZJ).isEmpty()) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new CustomLogDetailInfo("ViewAction", listLIZJ));
    }

    static {
        Application application = ReplayContext.LIZ;
        LJI = new C662820PsT<>(ReplayContext.LJFF.LJIIIIZZ);
    }

    @Override // X.C0XNU
    public final List<CustomStateDetailInfo> LJIIIIZZ() {
        Map<String, Integer> map;
        String strJoinToString$default;
        boolean z;
        synchronized (LJFF) {
            map = LIZLLL;
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) map).entrySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, (ReplayTraceCollector$getMethodMapAsString$1$1) new Function1<Map.Entry<String, Integer>, CharSequence>() { // from class: com.bytedance.android.replay.collector.ReplayTraceCollector$getMethodMapAsString$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Integer> entry) {
                    Map.Entry<String, Integer> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(it.getKey());
                    sb.append(':');
                    sb.append(it.getValue().intValue());
                    return StringBuilderCache.release(sb);
                }
            }, 30, null);
        }
        ((LinkedHashMap) map).clear();
        if (strJoinToString$default.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new CustomStateDetailInfo("MethodMap", strJoinToString$default));
    }

    @Override // X.C0XNU
    public final boolean LJIIL(C0XNY param) {
        Intrinsics.checkNotNullParameter(param, "param");
        return this.LIZIZ;
    }

    public final void LJIILIIL(String methodName, boolean z, String... args) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        if ((!LIZIZ() || !ReplayContext.LJFF.LJII) && !z) {
            return;
        }
        synchronized (LJFF) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) LIZLLL;
            Object objValueOf = linkedHashMap.get(methodName);
            if (objValueOf == null) {
                int i = LJ;
                LJ = i + 1;
                if (i == Integer.MAX_VALUE) {
                    LJ = 0;
                }
                objValueOf = Integer.valueOf(i);
                linkedHashMap.put(methodName, objValueOf);
            }
            iIntValue = ((Number) objValueOf).intValue();
        }
        LJI.LIZ(StackUtil.LIZ(iIntValue, (String[]) Arrays.copyOf(args, args.length)));
    }
}
