package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.11aT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19568611aT {
    public static final String LIZ = C19568611aT.class.getSimpleName();

    public static void LIZ(C11XA c11xa) {
        JSONObject jSONObject = new JSONObject();
        String str = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始轮询检测,轮询时间间隔为");
        sb.append(20000);
        sb.append(",轮询次数为");
        int i = 15;
        sb.append(15);
        C11W1.LJ(str, "realListenInstallFinishEvent", StringBuilderCache.release(sb));
        long j = 20000;
        SystemClock.sleep(j);
        while (!C11ZL.LJJII(c11xa)) {
            i--;
            if (i != 0) {
                SystemClock.sleep(j);
                if (i > 0) {
                }
            }
            C11W1.LJ(str, "realListenInstallFinishEvent", "轮询时间结束，依然没有检测到安装事件");
            return;
        }
        C11X9.LJIILIIL().LJIILL(c11xa.LIZ.LJFF, 2);
        C11ZL.LJJIIJ(jSONObject, "install_finish_loop_count", Integer.valueOf(i));
        C11ZL.LJJIIJ(jSONObject, "install_finish_check_loop_sum_time", Long.valueOf(System.currentTimeMillis() - 0));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("检测到安装成功，当前剩余的轮询次数为");
        sb2.append(i);
        C11W1.LJ(str, "realListenInstallFinishEvent", StringBuilderCache.release(sb2));
    }
}
