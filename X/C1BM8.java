package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntryLongPressPanelSettingExp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BM8, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BM8 {
    public static final String LIZ;

    static {
        String str;
        if (C2RecommendEntryLongPressPanelSettingExp.LIZ()) {
            str = "已隐藏，可长按视频管理";
        } else {
            str = "已隐藏，可在通用设置管理";
        }
        LIZ = str;
    }

    public static void LIZ(FragmentActivity activity, Function0 onPositiveClick) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onPositiveClick, "onPositiveClick");
        if (C2RecommendEntryLongPressPanelSettingExp.LIZ()) {
            str = "隐藏后可长按视频添加";
        } else {
            str = "隐藏后可在通用设置添加";
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title("隐藏首页双列快捷入口？");
        duxAlertDialogBuilder.message(str);
        duxAlertDialogBuilder.negativeButton("取消", AFLambdaS417S0000000_4.get$arr$(55));
        duxAlertDialogBuilder.positiveButton("隐藏", new ALambdaS941S0100000_4(onPositiveClick, (Function0<Unit>) 45));
        duxAlertDialogBuilder.show();
    }
}
