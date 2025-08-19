package X;

import android.os.StatFs;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07NJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NJ {
    public static final /* synthetic */ int LIZ = 0;

    public static long LIZ(StatFs statFs) {
        if (HeliosOptimize.shouldSkip(104012, statFs)) {
            return statFs.getAvailableBlocksLong();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104012, statFs, objArr)) {
            return statFs.getAvailableBlocksLong();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()J");
        extraInfo.setHashTokenValue(-616992768);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        heliosApiHook.postInvoke(104012, "android/os/StatFs", "getAvailableBlocksLong", statFs, objArr, Long.valueOf(availableBlocksLong), extraInfo, true);
        return availableBlocksLong;
    }

    public static void LIZJ(DataCenter dataCenter, QuickShotParam param) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(param, "param");
        dataCenter.lambda$put$1("data_live_quick_shot_path", param);
        AnonymousClass0701.LJIIL().logQuickShotFinish(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_time", String.valueOf(param.getClickTime())), TuplesKt.to("download_duration", String.valueOf(System.currentTimeMillis() - param.getClickTime())), TuplesKt.to("is_success", ProfileManager.VERSION)));
    }

    public static void LIZIZ(int i, long j, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        AnonymousClass0701.LJIIL().logQuickShotFinish(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("click_time", String.valueOf(j)), TuplesKt.to("is_success", "0"), TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("error_msg", failReason)));
    }
}
