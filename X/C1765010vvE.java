package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0vvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765010vvE extends C2317391Fgc {
    public static volatile C1765010vvE LJIIJJI;
    public static final Map<Long, C1765020vvF> LJIIL = new ConcurrentHashMap();

    public C1765010vvE() {
        super(new InterfaceC2317591Fgw() { // from class: X.0vvG
            public boolean LIZ;

            @Override // X.InterfaceC2317591Fgw
            public final void LIZ(long j, long j2, boolean z, float f, int i, String str, String str2) {
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZIZ(int i, long j, String str, boolean z) {
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZLLL(long j, String str, String str2) {
            }

            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00bf -> B:33:0x0111). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00d4 -> B:33:0x0111). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00e9 -> B:33:0x0111). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00fe -> B:33:0x0111). Please report as a decompilation issue!!! */
            @Override // X.InterfaceC2317591Fgw
            public final String getEffectSDKVersion() throws NoSuchMethodException, SecurityException {
                try {
                    String sdkVersion = EffectSDKUtils.getSdkVersion();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("effect sdk version ");
                    sb.append(sdkVersion);
                    KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb));
                    return sdkVersion;
                } catch (UnsatisfiedLinkError unused) {
                    if (!this.LIZ) {
                        this.LIZ = true;
                        try {
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("java.lang.Runtime");
                            ClassLoader classLoader = DownloadableModelSupport.class.getClassLoader();
                            if (classLoader != null) {
                                if (Build.VERSION.SDK_INT >= 28) {
                                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class);
                                    declaredMethod.setAccessible(true);
                                    String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"libeffect.so", classLoader});
                                    if (str != null) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("nativeLoad return ");
                                        sb2.append(str);
                                        KryptonLLog.i("VECameraEffectDownloader", StringBuilderCache.release(sb2));
                                    }
                                } else {
                                    Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("nativeLoad", String.class, ClassLoader.class, String.class);
                                    declaredMethod2.setAccessible(true);
                                    Method declaredMethod3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.BaseDexClassLoader").getDeclaredMethod("getLdLibraryPath", new Class[0]);
                                    declaredMethod3.setAccessible(true);
                                    String str2 = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"libeffect.so", classLoader, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, classLoader, new Object[0])});
                                    if (str2 != null) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("nativeLoad return ");
                                        sb3.append(str2);
                                        KryptonLLog.i("VECameraEffectDownloader", StringBuilderCache.release(sb3));
                                    }
                                }
                            }
                        } catch (ClassNotFoundException e) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("ClassNotFoundException ");
                            sb4.append(e);
                            KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb4));
                        } catch (IllegalAccessException e2) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("IllegalAccessException ");
                            sb5.append(e2);
                            KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb5));
                        } catch (NoSuchMethodException e3) {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("NoSuchMethodException ");
                            sb6.append(e3);
                            KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb6));
                        } catch (InvocationTargetException e4) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("InvocationTargetException ");
                            sb7.append(e4);
                            KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb7));
                        }
                        try {
                            return EffectSDKUtils.getSdkVersion();
                        } catch (UnsatisfiedLinkError e5) {
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("get effect sdk version error ");
                            sb8.append(e5.toString());
                            KryptonLLog.e("VECameraEffectDownloader", StringBuilderCache.release(sb8));
                            return null;
                        }
                    }
                    return null;
                }
            }

            @Override // X.InterfaceC2317591Fgw
            public final void LIZJ(int i, int i2, long j, String str) {
                C1765020vvF c1765020vvF = (C1765020vvF) ((ConcurrentHashMap) C1765010vvE.LJIIL).get(new Long(j));
                if (c1765020vvF != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download sticker callback ");
                    sb.append(c1765020vvF.LIZ);
                    sb.append(" with task id ");
                    sb.append(c1765020vvF.LIZIZ);
                    sb.append(" success: ");
                    sb.append(i);
                    sb.append(" errCode: ");
                    sb.append(i2);
                    KryptonLLog.i("VECameraEffectDownloader", StringBuilderCache.release(sb));
                    InterfaceC1764980vvB interfaceC1764980vvB = c1765020vvF.LIZJ.get();
                    if (interfaceC1764980vvB != null) {
                        interfaceC1764980vvB.LIZIZ(i2, c1765020vvF.LIZIZ.longValue(), c1765020vvF.LIZ, str);
                    }
                }
            }
        });
    }
}
