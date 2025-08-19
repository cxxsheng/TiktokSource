package X;

import android.content.Context;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("im_message_top_push_guide_opt_setting")
/* renamed from: X.15Jb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20540815Jb {

    @Group(isDefault = true, value = "线上")
    public static final C20540915Jc LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        C20540915Jc c20540915Jc = new C20540915Jc("当前无法接收朋友的消息通知 去设置 ", "去设置");
        LIZ = c20540915Jc;
        try {
            C20540915Jc c20540915Jc2 = (C20540915Jc) SettingsManager.getInstance().getValueSafely("im_message_top_push_guide_opt_setting", C20540915Jc.class, c20540915Jc);
            if (c20540915Jc2 != null) {
                c20540915Jc = c20540915Jc2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTopPushGuideOptV3Setting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c20540915Jc = LIZ;
        }
        String strLIZ = c20540915Jc.LIZ();
        if (strLIZ == null) {
            strLIZ = "当前无法接收朋友的消息通知 去设置 ";
        }
        LIZIZ = strLIZ;
        String strLIZIZ = c20540915Jc.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "去设置";
        }
        LIZJ = strLIZIZ;
    }

    public static Spannable LIZ(final Context context, final Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = LIZIZ;
        String str2 = LIZJ;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        int length = str2.length() + iIndexOf$default;
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0530
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(widget);
                }
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060280));
                ds.setUnderlineText(false);
            }
        }, iIndexOf$default, length, 17);
        return spannableString;
    }
}
