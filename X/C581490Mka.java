package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicMessageTrackSettings;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicNoticeCardSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581490Mka {
    public static void LIZIZ(Message msg, Context context) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        if (IMDynamicMessageTrackSettings.LIZ()) {
            try {
                C1854630yFm.LJ(Boolean.TRUE, "full", msg);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sys3.ine", "mdymecl", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LIZLLL(IMModuleTag.MOB, "mob dynamic message full click error", th);
            }
        }
    }

    public static void LIZ(SystemContent systemContent, RemoteImageView rightIcon, int i) {
        String style;
        Intrinsics.checkNotNullParameter(rightIcon, "rightIcon");
        if (((Boolean) IMDynamicNoticeCardSettings.LIZ.getValue()).booleanValue()) {
            String str = SystemContent.StyleType.FULL_ACTION;
            if (systemContent != null) {
                style = systemContent.getStyle();
            } else {
                style = null;
            }
            if (TextUtils.equals(str, style)) {
                Drawable drawable = ContextCompat.getDrawable(rightIcon.getContext(), R.drawable.__res_0x7f082a00);
                if (drawable != null) {
                    DrawableCompat.wrap(drawable);
                    Drawable drawableMutate = drawable.mutate();
                    Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                    DrawableCompat.setTint(drawableMutate, i);
                    rightIcon.setImageDrawable(drawableMutate);
                    IMExtKt.LJJ(rightIcon);
                    return;
                }
                IMExtKt.LJI(rightIcon);
                return;
            }
        }
        IMExtKt.LJI(rightIcon);
    }
}
