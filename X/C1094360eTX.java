package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eTX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1094360eTX {
    public static ShareLinkParams LIZ(int i) {
        Object obj;
        ShareLinkParams shareLinkParams;
        Field declaredField;
        String str = LinkSharePlatformAction.h.getValue().get(String.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Intrinsics.checkNotNull(str);
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("INSTANCE")) != null) {
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
            } else {
                obj = null;
            }
            if (obj instanceof ShareLinkParams) {
                shareLinkParams = (ShareLinkParams) obj;
            } else {
                shareLinkParams = null;
            }
            CrashlyticsWrapper.log(4, "LinkSharePlatformAction", "获取到params：" + shareLinkParams);
            return shareLinkParams;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha.act1.lin56", "glinp", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "LinkSharePlatformAction", "获取异常,报错信息如下：" + th.getMessage());
            return null;
        }
    }

    public static void LIZIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("trigger_scene", str2);
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("reflow_rec_notice_bar", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction", "com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction$Companion", "mob", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
