package X;

import O.O;
import android.content.Context;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06l3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1741006l3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            ToastUtil.centerToast("据抖音要求，剪贴板为敏感权限，不允许复制。请使用发送lark替代");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.DebugUtils", "cop", "java/lang/Exception", ProfileManager.VERSION);
            ToastUtil.centerToast(O.C("复制失败 ", e.getMessage()));
        }
    }
}
