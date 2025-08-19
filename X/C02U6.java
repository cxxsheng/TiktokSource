package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.audioplayback.AudioPlayBackCaptureStrategy;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.watson.assist.utils.SystemProperties;
import com.ss.android.common.util.ToolUtils;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.02U6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02U6 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static InterfaceC637980OtV LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("brand = ");
        String BRAND = Build.BRAND;
        Intrinsics.checkNotNullExpressionValue(BRAND, "BRAND");
        String lowerCase = BRAND.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        sb.append("   OS = ");
        sb.append(ToolUtils.getEmuiInfo());
        sb.append(' ');
        ALogger.i("CheckerFactory", StringBuilderCache.release(sb));
        String lowerCase2 = BRAND.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        switch (lowerCase2.hashCode()) {
            case -1320380160:
                if (lowerCase2.equals("oneplus")) {
                    return new InterfaceC637980OtV() { // from class: X.02U4
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("oneplus");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String str = SystemProperties.get("ro.oplus.audio.third_party_playback_capture", "0");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" isONEPLUS  ro.oplus.audio.third_party_playback_capture = ");
                            sb2.append(str);
                            ALogger.i("support_checker", StringBuilderCache.release(sb2));
                            return Intrinsics.areEqual(str, ProfileManager.VERSION);
                        }
                    };
                }
                break;
            case -1206476313:
                if (lowerCase2.equals("huawei")) {
                    return new InterfaceC637980OtV() { // from class: X.02U8
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("huawei");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            return C02UB.LIZ();
                        }
                    };
                }
                break;
            case -759499589:
                if (lowerCase2.equals("xiaomi")) {
                    return new InterfaceC637980OtV() { // from class: X.02U7
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("xiaomi");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String strLIZIZ = C455130HmG.LIZIZ("ro.miui.allow_app_playbackcapture");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" isXiaoMi  ro.miui.allow_app_playbackcapture = ");
                            sb2.append(strLIZIZ);
                            ALogger.i("support_checker", StringBuilderCache.release(sb2));
                            return Intrinsics.areEqual(strLIZIZ, "true");
                        }
                    };
                }
                break;
            case 3418016:
                if (lowerCase2.equals("oppo")) {
                    return new InterfaceC637980OtV() { // from class: X.02U5
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("oppo");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String str = SystemProperties.get("ro.oplus.audio.third_party_playback_capture", "0");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" isOPPO  ro.oplus.audio.third_party_playback_capture = ");
                            sb2.append(str);
                            ALogger.i("support_checker", StringBuilderCache.release(sb2));
                            return Intrinsics.areEqual(str, ProfileManager.VERSION);
                        }
                    };
                }
                break;
            case 3620012:
                if (lowerCase2.equals("vivo")) {
                    return new InterfaceC637980OtV() { // from class: X.02PA
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("vivo");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            boolean zAreEqual = false;
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.media.AudioFeatures");
                                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getAudioFeature", String.class, Object.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(Context.class, String.class, Object.class).newInstance(context, null, null), new Object[]{"get_livecapture_support", null});
                                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
                                String str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(" checkVIVOSupport result = ");
                                sb2.append(str);
                                ALogger.i("support_checker", StringBuilderCache.release(sb2));
                                zAreEqual = Intrinsics.areEqual(str, "true");
                                return zAreEqual;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.aud44.viv7", "chvivosup", "java/lang/Exception", ProfileManager.VERSION);
                                return zAreEqual;
                            }
                        }
                    };
                }
                break;
            case 99462250:
                if (lowerCase2.equals("honor")) {
                    return new InterfaceC637980OtV() { // from class: X.02U9
                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZIZ() {
                            return AudioPlayBackCaptureStrategy.LIZ("honor");
                        }

                        @Override // X.InterfaceC637980OtV
                        public final boolean LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            String emuiInfo = ToolUtils.getEmuiInfo();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(" isMagic  osString = ");
                            sb2.append(emuiInfo);
                            ALogger.i("support_checker", StringBuilderCache.release(sb2));
                            if ((emuiInfo == null || (!StringsKt__StringsJVMKt.startsWith$default(emuiInfo, "MagicOS", false, 2, null) && (emuiInfo == null || !StringsKt__StringsJVMKt.startsWith$default(emuiInfo, "MagicUI", false, 2, null)))) && !C02UB.LIZ()) {
                                String str = SystemProperties.get("msc.config.magic.version", "0");
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(" isMagicOsNew msc.config.magic.version = ");
                                sb3.append(str);
                                ALogger.i("support_checker", StringBuilderCache.release(sb3));
                                if (Intrinsics.compare((int) str.charAt(0), 55) < 0) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    };
                }
                break;
        }
        return new InterfaceC637980OtV() { // from class: X.02PB
            @Override // X.InterfaceC637980OtV
            public final boolean LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return true;
            }

            @Override // X.InterfaceC637980OtV
            public final boolean LIZIZ() {
                Lazy<List<String>> lazy = AudioPlayBackCaptureStrategy.LIZ;
                String BRAND2 = Build.BRAND;
                Intrinsics.checkNotNullExpressionValue(BRAND2, "BRAND");
                String lowerCase3 = BRAND2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                return AudioPlayBackCaptureStrategy.LIZ(lowerCase3);
            }
        };
    }
}
