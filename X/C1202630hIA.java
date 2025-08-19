package X;

import android.content.Context;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.search.ai.data.DeepThinkNetworkMode;
import com.ss.android.ugc.aweme.search.ai.data.DeepThinkSelectedMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202630hIA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i) {
        if (i == DeepThinkSelectedMode.FORCE_CLOSE.getValue()) {
            C1201850hGu.a.getClass();
            C1201850hGu.dl1(false, false);
        } else if (i == DeepThinkSelectedMode.FORCE_OPEN.getValue()) {
            C1201850hGu.a.getClass();
            C1201850hGu.dl1(true, false);
        } else {
            C1201850hGu.a.getClass();
            C1201850hGu.dl1(C1201850hGu.Zk1(), false);
        }
    }

    public static void LIZ(int i) {
        if (i == DeepThinkNetworkMode.FORCE_SMART_CONNECT.getValue()) {
            C1201850hGu.a.getClass();
            C1201850hGu.cl1(0, false);
        } else if (i == DeepThinkNetworkMode.FORCE_ALWAYS_CONNECT.getValue()) {
            C1201850hGu.a.getClass();
            C1201850hGu.cl1(1, false);
        } else if (i == DeepThinkNetworkMode.FORCE_NOT_CONNECT.getValue()) {
            C1201850hGu.a.getClass();
            C1201850hGu.cl1(2, false);
        } else {
            C1201850hGu.a.getClass();
            C1201850hGu.cl1(Integer.valueOf(C1201850hGu.Yk1()), false);
        }
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1201850hGu.a.getClass();
        boolean zBl1 = C1201850hGu.bl1();
        boolean zZk1 = C1201850hGu.Zk1();
        int iAl1 = C1201850hGu.al1();
        int iYk1 = C1201850hGu.Yk1();
        if (zBl1 != zZk1) {
            if (zBl1) {
                DuxToast.showText(context, "这个问题比较复杂，已开启深度思考");
                return;
            } else {
                DuxToast.showText(context, "已关闭深度思考");
                return;
            }
        }
        if (iAl1 != iYk1) {
            if (iAl1 != 0) {
                if (iAl1 != 1) {
                    if (iAl1 == 2) {
                        DuxToast.showText(context, "已关闭联网搜索");
                        return;
                    }
                    return;
                }
                DuxToast.showText(context, "这个问题比较复杂，已开启联网搜索");
                return;
            }
            DuxToast.showText(context, "已开启智能联网搜索");
        }
    }
}
