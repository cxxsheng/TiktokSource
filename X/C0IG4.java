package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.eclipse.mat.hprof.IHprofParserHandler;

/* renamed from: X.0IG4, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG4 {
    public final C467800IFz LIZ;
    public final C0IG9 LIZIZ;

    public C0IG4(String str, Context context) throws NoSuchMethodException, SecurityException {
        C0IFT.LJFF("openSDK_LOG.QQAuth", "new QQAuth() --start");
        C0IG9 c0ig9 = new C0IG9(str);
        this.LIZIZ = c0ig9;
        this.LIZ = new C467800IFz(c0ig9);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Aqc");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        try {
            C0IG3.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.tencent.stat.StatConfig");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.tencent.stat.StatService");
            C0IG3.LIZIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            C0IG3.LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("reportQQ", Context.class, String.class);
            C0IG3.LIZLLL = C0IG3.LIZIZ.getMethod("trackCustomEvent", Context.class, String.class, String[].class);
            Class<?> cls = C0IG3.LIZIZ;
            Class<?> cls2 = Integer.TYPE;
            cls.getMethod("commitEvents", Context.class, cls2);
            Class<?> cls3 = C0IG3.LIZ;
            Class<?> cls4 = Boolean.TYPE;
            C0IG3.LJ = cls3.getMethod("setEnableStatService", cls4);
            C0IG3.LIZIZ(context, c0ig9);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0IG3.LIZ.getMethod("setAutoExceptionCaught", cls4), C0IG3.LIZ, new Object[]{Boolean.FALSE});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0IG3.LIZ.getMethod("setEnableSmartReporting", cls4), C0IG3.LIZ, new Object[]{Boolean.TRUE});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0IG3.LIZ.getMethod("setSendPeriodMinutes", cls2), C0IG3.LIZ, new Object[]{1440});
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.tencent.stat.StatReportStrategy");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0IG3.LIZ.getMethod("setStatSendStrategy", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2), C0IG3.LIZ, new Object[]{clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getField("PERIOD").get(null)});
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C0IG3.LIZIZ.getMethod("startStatService", Context.class, String.class, String.class), C0IG3.LIZIZ, new Object[]{context, strRelease, GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.tencent.stat.common.StatConstants").getField(IHprofParserHandler.VERSION).get(null)});
            C0IG3.LJFF = true;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("start4QQConnect exception: ");
            sb2.append(e.toString());
            C0IFT.LIZJ("OpenConfig", StringBuilderCache.release(sb2));
        }
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "BuglySdkInfos", 0).edit();
        editorEdit.putString("bcb3903995", "3.5.15.lite");
        editorEdit.apply();
        C0IFT.LJFF("openSDK_LOG.QQAuth", "new QQAuth() --end");
    }
}
