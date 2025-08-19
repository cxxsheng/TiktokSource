package Y;

import X.C1866710yZG;
import X.C970270bFO;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS0S1001100_23 implements Callable {
    public final int $t;
    public int i1;
    public long j2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS0S1001100_23 aCallableS0S1001100_23) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - C970270bFO.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = aCallableS0S1001100_23.s0;
        long j2 = aCallableS0S1001100_23.j2;
        int i = aCallableS0S1001100_23.i1;
        linkedHashMap.put("from", str2);
        linkedHashMap.put("time", String.valueOf(j2));
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("main_thread", str);
        linkedHashMap.put("count", String.valueOf(i));
        linkedHashMap.put("time_gap", String.valueOf(j));
        C1866710yZG.LJFF("msg_tab_calculate_unread_count", linkedHashMap);
        C970270bFO.LIZ = jCurrentTimeMillis;
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD_COUNT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("calculate unread from=");
        sb.append(aCallableS0S1001100_23.s0);
        sb.append(", main_thread=");
        sb.append(Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        sb.append(", gap=");
        sb.append(j);
        sb.append("ms, cost=");
        sb.append(aCallableS0S1001100_23.j2);
        sb.append("ms, count=");
        sb.append(aCallableS0S1001100_23.i1);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS0S1001100_23 aCallableS0S1001100_23) {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - C970270bFO.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str2 = aCallableS0S1001100_23.s0;
        long j2 = aCallableS0S1001100_23.j2;
        int i = aCallableS0S1001100_23.i1;
        linkedHashMap.put("from", str2);
        linkedHashMap.put("time", String.valueOf(j2));
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("main_thread", str);
        linkedHashMap.put("count", String.valueOf(i));
        linkedHashMap.put("time_gap", String.valueOf(j));
        C1866710yZG.LJFF("msg_tab_get_unread_count", linkedHashMap);
        C970270bFO.LIZIZ = jCurrentTimeMillis;
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD_COUNT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get total unread from=");
        sb.append(aCallableS0S1001100_23.s0);
        sb.append(", main_thread=");
        sb.append(Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        sb.append(", gap=");
        sb.append(j);
        sb.append("ms, cost=");
        sb.append(aCallableS0S1001100_23.j2);
        sb.append("ms, count=");
        sb.append(aCallableS0S1001100_23.i1);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return Unit.INSTANCE;
    }

    public ACallableS0S1001100_23(String str, long j, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.j2 = j;
        this.i1 = i;
    }
}
