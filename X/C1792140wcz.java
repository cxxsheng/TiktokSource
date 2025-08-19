package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonAudioModule;
import com.lynx.canvas.KryptonEffectConfigService;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLiveModule;
import com.lynx.canvas.KryptonService;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.KryptonVideoPlayerService;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* renamed from: X.0wcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792140wcz {
    public static volatile C1792140wcz LJIIL;
    public C1792150wd0 LIZ;
    public boolean LIZIZ;
    public Class<KryptonEffectConfigService> LIZJ;
    public boolean LIZLLL;
    public AbstractC1765730vwO LJ;
    public boolean LJFF;
    public Class<KryptonAudioModule> LJI;
    public boolean LJII;
    public Class<KryptonLiveModule> LJIIIIZZ;
    public boolean LJIIIZ;
    public AbstractC1765740vwP LJIIJ;
    public boolean LJIIJJI;

    public static C1792140wcz LIZIZ() {
        if (LJIIL == null) {
            synchronized (C1792140wcz.class) {
                if (LJIIL == null) {
                    LJIIL = new C1792140wcz();
                }
            }
        }
        return LJIIL;
    }

    public final boolean LIZJ(String str) {
        try {
            Class<KryptonEffectConfigService> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (KryptonEffectConfigService.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                this.LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("found effect config service class: ");
                sb.append(str);
                KryptonLLog.i("KryptonReflectLoader", StringBuilderCache.release(sb));
                return true;
            }
            KryptonLLog.e("KryptonReflectLoader", "reflect find service for LynxCanvasEffectHandler instance type error");
            return false;
        } catch (ClassCastException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("service class can not cast to KryptonEffectConfigService: ");
            sb2.append(str);
            sb2.append(e.getMessage());
            KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb2));
            return false;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("find service class not found: ");
            sb3.append(str);
            KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb3));
            return false;
        }
    }

    public final <T extends KryptonService> T LIZ(Class<T> cls) throws NoSuchMethodException, SecurityException {
        boolean z = true;
        if (KryptonVideoPlayerService.class.isAssignableFrom(cls)) {
            if (this.LIZ == null && !this.LIZIZ) {
                if (!LIZLLL("com.bytedance.ies.bullet.lynx.element.LynxCanvasTTPlayer")) {
                    LIZLLL("com.bytedance.lynx.hybrid.hybrid_canvas.LynxCanvasTTPlayer");
                }
                if (this.LIZ != null) {
                    z = false;
                }
                this.LIZIZ = z;
            }
            return this.LIZ;
        }
        if (KryptonEffectConfigService.class.isAssignableFrom(cls)) {
            if (this.LIZJ == null && !this.LIZLLL) {
                if (!LIZJ("com.bytedance.ies.bullet.lynx.element.LynxCanvasEffectHandler")) {
                    LIZJ("com.bytedance.lynx.hybrid.hybrid_canvas.LynxCanvasEffectHandler");
                }
                if (this.LIZJ != null) {
                    z = false;
                }
                this.LIZLLL = z;
            }
            Class<KryptonEffectConfigService> cls2 = this.LIZJ;
            if (cls2 != null) {
                try {
                    return cls2.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create HybridCanvasEffectConfigServiceClass instance error ");
                    sb.append(e.getMessage());
                    KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb));
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0wd0] */
    public final boolean LIZLLL(String str) throws NoSuchMethodException, SecurityException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            final Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(Context.class, Map.class);
            if (KryptonVideoPlayer.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName) && constructor != null) {
                this.LIZ = new KryptonVideoPlayerService() { // from class: X.0wd0
                    @Override // com.lynx.canvas.KryptonVideoPlayerService
                    public final KryptonVideoPlayer createVideoPlayer(Map<String, String> map) {
                        try {
                            return (KryptonVideoPlayer) constructor.newInstance(Krypton.inst().LIZJ, map);
                        } catch (ExceptionInInitializerError | IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("create KryptonVideoPlayer instance error");
                            sb.append(e.getMessage());
                            KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb));
                            return null;
                        }
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("found video player service class: ");
                sb.append(str);
                KryptonLLog.i("KryptonReflectLoader", StringBuilderCache.release(sb));
                return true;
            }
            KryptonLLog.e("KryptonReflectLoader", "reflect find service for LynxCanvasTTPlayer instance type error");
            return false;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("find service class not found: ");
            sb2.append(str);
            KryptonLLog.w("KryptonReflectLoader", StringBuilderCache.release(sb2));
            return false;
        } catch (NoSuchMethodException e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not find construct method for ");
            sb3.append(str);
            sb3.append(e.getMessage());
            KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb3));
            return false;
        } catch (SecurityException e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("security exception for ");
            sb4.append(str);
            sb4.append(e2.getMessage());
            KryptonLLog.e("KryptonReflectLoader", StringBuilderCache.release(sb4));
            return false;
        }
    }
}
