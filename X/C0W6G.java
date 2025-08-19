package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W6G, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W6G {
    public static final C0W6G LIZ = new C0W6G();

    public static void LIZ(String enterFrom, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("label", "im_push_hide_detail");
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.ImChatPushHelper", "com.ss.android.ugc.aweme.setting.ui.ImChatPushHelper", "mobImPushDetailEvent", "(Ljava/lang/String;Z)V", "0");
    }

    public static void LIZIZ(boolean z, View imPushShowDetailView) {
        Intrinsics.checkNotNullParameter(imPushShowDetailView, "imPushShowDetailView");
        Context context = imPushShowDetailView.getContext();
        imPushShowDetailView.setEnabled(z);
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(imPushShowDetailView, R.id.zli);
        if (dmtSettingSwitch == null) {
            return;
        }
        dmtSettingSwitch.setEnabled(z);
        if (!z) {
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0873fa));
            dmtSettingSwitch.setTrackTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f062489)));
        } else {
            dmtSettingSwitch.setThumbDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f087c17));
            dmtSettingSwitch.setTrackTintList(ContextCompat.getColorStateList(context, R.color.__res_0x7f060716));
        }
    }
}
