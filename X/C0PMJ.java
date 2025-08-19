package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.room.IRoomUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.config.LIVE_PAD_SPLIT_SCREEN_ENTER;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PMJ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMJ implements IRoomUtils {
    public static final C0PMJ LIZ = new C0PMJ();
    public static final Set<Long> LIZIZ = new HashSet();

    @Override // com.bytedance.android.live.room.IRoomUtils
    public final boolean isInLive() {
        return !LIZIZ.isEmpty();
    }

    @Override // com.bytedance.android.live.room.IRoomUtils
    public final boolean isUpperHarmony4() {
        String string;
        int iIndexOf$default;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            if (!StringsKt__StringsJVMKt.equals("Harmony", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0]).toString(), true)) {
                return false;
            }
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, new Object[]{"hw_sc.build.platform.version"});
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null || (string = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.toString()) == null || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, '.', 0, false, 6, (Object) null)) < 0 || iIndexOf$default >= string.length()) {
                return false;
            }
            String strSubstring = string.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            if (Integer.parseInt(strSubstring) < 4) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bl.roo39", "isupphar3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.android.live.room.IRoomUtils
    public final boolean disableEnter(String type) {
        IMiddlewareHostBusiness iMiddlewareHostBusiness;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!Intrinsics.areEqual(type, "click") || !LIVE_PAD_SPLIT_SCREEN_ENTER.INSTANCE.getValue().booleanValue() || !isInLive() || (iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class)) == null || !iMiddlewareHostBusiness.isPadSplit()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.IRoomUtils
    public final void onExitRoom(long j, Object obj) {
        if (obj instanceof EndReason.PAD_SPLIT_REPEAT) {
            if (((HashSet) LIZIZ).contains(Long.valueOf(j))) {
                return;
            }
        }
        ((HashSet) LIZIZ).remove(Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.room.IRoomUtils
    public final void onEnterRoom(long j, String enterFromMerge, String enterMethod, String type) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(type, "type");
        ((HashSet) LIZIZ).add(Long.valueOf(j));
    }
}
