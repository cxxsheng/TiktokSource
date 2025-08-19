package X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitConfigService;
import com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import java.lang.reflect.Constructor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570350qrG implements OneCardLynxInitService {
    public final Object a = new Object();

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService
    public final boolean isLynxInit() {
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
        return lynxEnvInst.isNativeLibraryLoaded();
    }

    @Override // com.bytedance.bdp.app.onecard.init.lynx.OneCardLynxInitService
    public final void initLynx(Context context) {
        if (isLynxInit()) {
            return;
        }
        synchronized (this.a) {
            if (isLynxInit()) {
                return;
            }
            OneCardLynxInitConfigService oneCardLynxInitConfigService = (OneCardLynxInitConfigService) BdpManager.getInst().getService(OneCardLynxInitConfigService.class);
            Application application = oneCardLynxInitConfigService.getApplication();
            if (application != null) {
                BdpLogger.i("OneCardLynxInitService", "begin init lynx");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("com.bytedance.ies.bullet.ui.common");
                sb.append(".BulletCardView");
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init lynx: clsName=");
                sb2.append(strRelease);
                BdpLogger.i("OneCardLynxInitService", StringBuilderCache.release(sb2));
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease);
                    Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "Class.forName(clsName)");
                    Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(Context.class, AttributeSet.class, Integer.TYPE);
                    Intrinsics.checkExpressionValueIsNotNull(constructor, "cls.getConstructor(Conte…ss.java, Int::class.java)");
                    Object objNewInstance = constructor.newInstance(context, null, 0);
                    Uri uri = Uri.parse("aweme://lynxview?channel=a&bundle=b");
                    Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.bullet.core.IBulletLifeCycle");
                    Intrinsics.checkExpressionValueIsNotNull(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "Class.forName(bulletClsName)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("loadUri", Uri.class, Bundle.class, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2), objNewInstance, new Object[]{uri, null, null});
                    BdpLogger.i("OneCardLynxInitService", "finish init lynx");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.ini.ly.OneCardLynxInitServiceImpl", "initLynx", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("initialize LynxEnv failed, class name = ");
                    sb3.append(strRelease);
                    sb3.append(", error info = ");
                    sb3.append(th.getMessage());
                    BdpLogger.e("OneCardLynxInitService", StringBuilderCache.release(sb3));
                    LIZ(context, oneCardLynxInitConfigService, application);
                }
            }
        }
    }

    public static void LIZ(Context context, OneCardLynxInitConfigService oneCardLynxInitConfigService, Application application) {
        BdpLogger.i("OneCardLynxInitService", "initialize LynxEnv use original params");
        LynxEnv lynxEnv = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnv, "lynxEnv");
        lynxEnv.setEnableDevtoolDebug(oneCardLynxInitConfigService.isEnableDebug());
        lynxEnv.setCheckPropsSetter(false);
        lynxEnv.setResProvider(oneCardLynxInitConfigService.getResProvider(context));
        lynxEnv.setBackgroundImageLoader(oneCardLynxInitConfigService.getBackgroundImageLoader());
        lynxEnv.init(application, oneCardLynxInitConfigService.nativeLibraryLoader(), oneCardLynxInitConfigService.templateProvider(), oneCardLynxInitConfigService.behaviorBundle(), oneCardLynxInitConfigService.getDynamicHandler());
    }
}
