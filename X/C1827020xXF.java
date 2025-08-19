package X;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0xXF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827020xXF {
    public static C1824690xTU LIZ(int i) {
        return new C1824690xTU(-2, "abnormal response http status", "网络或者服务器异常", i, null, null, 32);
    }

    @JvmStatic
    public static C1824690xTU LIZIZ(Throwable th) {
        return new C1824690xTU(-6, "network unavailable", "当前网络不可用，请检查你的网络设置", 0, th, null, 32);
    }

    @JvmStatic
    public static C1824690xTU LIZLLL(Throwable th) {
        return new C1824690xTU(-3, "unknown reason", "未知错误", 0, th, null, 32);
    }

    @JvmStatic
    public static C1824690xTU LIZJ(Throwable th) {
        return new C1824690xTU(-4, "parse response error", "数据解析失败", CameraPositionSearchWaitTime.DEFAULT, th, null, 32);
    }
}
