package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.DownloadABTest;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.cache.KNCKCacheManager;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314841FcV extends C2314901Fcb<C2316131Fea> {
    public final C2301681EwN LIZLLL;
    public final C2315791Fe2 LJ;
    public final EffectConfig LJFF;
    public final C2317631Fh0<String> LJI;
    public final C2317631Fh0<Long> LJII;
    public final C2317631Fh0<Long> LJIIIIZZ;
    public final C2317631Fh0<Long> LJIIIZ;
    public final Effect LJIIJ;
    public C2315531Fdc LJIIJJI;
    public C2314451Fbs LJIIL;
    public C2315531Fdc LJIILIIL;
    public C2314451Fbs LJIILJJIL;

    @Override // X.C2314901Fcb
    public final void LIZ() {
        DownloadABTest downloadABTest;
        Effect effect;
        C2315791Fe2 c2315791Fe2;
        InterfaceC2315931FeG interfaceC2315931FeG;
        this.LIZIZ = true;
        String str = this.LJI.LIZ;
        if (str != null && (downloadABTest = this.LIZLLL.LIZLLL) != null && (effect = this.LJIIJ) != null && ArraysKt___ArraysKt.contains(downloadABTest.LIZLLL, effect.getPanel()) && downloadABTest.LIZ && (c2315791Fe2 = this.LJ) != null) {
            INetworkClient iNetworkClient = c2315791Fe2.LIZ;
            if ((iNetworkClient instanceof InterfaceC2315931FeG) && (interfaceC2315931FeG = (InterfaceC2315931FeG) iNetworkClient) != null) {
                interfaceC2315931FeG.cancel(str);
            }
        }
    }

    @Override // X.C2314901Fcb
    public final void LJIIIZ() {
        DownloadABTest downloadABTest;
        Effect effect;
        C2315791Fe2 c2315791Fe2;
        InterfaceC2315931FeG interfaceC2315931FeG;
        this.LIZJ = true;
        String str = this.LJI.LIZ;
        if (str != null && (downloadABTest = this.LIZLLL.LIZLLL) != null && (effect = this.LJIIJ) != null && ArraysKt___ArraysKt.contains(downloadABTest.LIZLLL, effect.getPanel()) && downloadABTest.LIZ && (c2315791Fe2 = this.LJ) != null) {
            INetworkClient iNetworkClient = c2315791Fe2.LIZ;
            if ((iNetworkClient instanceof InterfaceC2315931FeG) && (interfaceC2315931FeG = (InterfaceC2315931FeG) iNetworkClient) != null) {
                interfaceC2315931FeG.pause(str);
            }
        }
    }

    public final boolean LJIIJ() {
        Object obj;
        KNCKCacheManager kNCKCacheManagerLIZ;
        C2314401Fbn c2314401FbnLIZLLL;
        EffectConfig effectConfig = this.LJFF;
        if (effectConfig.LJJL && effectConfig.LJJLI && (obj = effectConfig.LJJIJIIJI) != null && (kNCKCacheManagerLIZ = C2314371Fbk.LIZ(obj)) != null && (c2314401FbnLIZLLL = kNCKCacheManagerLIZ.LIZLLL(new C2314401Fbn(this.LJIIJ))) != null && c2314401FbnLIZLLL.LJIIJ == 1) {
            String unzipPath = this.LJIIJ.getUnzipPath();
            this.LJIIJ.setUnzipPath(c2314401FbnLIZLLL.LJFF);
            EffectConfig effectConfig2 = this.LJFF;
            EffectDownloadManager effectDownloadManager = effectConfig2.LJJIZ;
            Effect effect = this.LJIIJ;
            Boolean bool = Boolean.TRUE;
            effectDownloadManager.getClass();
            if (EffectDownloadManager.LIZJ(effect, false, effectConfig2, bool)) {
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZLLL("JKL", "[下载前校验][EP特效资源包命中CK缓存]");
                return true;
            }
            this.LJIIJ.setUnzipPath(unzipPath);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x029a A[LOOP:2: B:70:0x0294->B:72:0x029a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0352  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314841FcV.LJIIJJI():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x038f A[Catch: Exception -> 0x03b3, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x03b3, blocks: (B:63:0x0255, B:65:0x025b, B:69:0x02a6, B:73:0x02d4, B:75:0x02ee, B:77:0x02f2, B:78:0x02fc, B:80:0x0300, B:83:0x0306, B:85:0x030a, B:86:0x030f, B:88:0x0315, B:90:0x031e, B:92:0x0322, B:94:0x032e, B:96:0x0332, B:97:0x0335, B:100:0x033b, B:103:0x0365, B:106:0x036b, B:108:0x0371, B:110:0x0375, B:112:0x038f, B:102:0x0341, B:72:0x02ce, B:68:0x0283), top: B:211:0x0255 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x030f A[Catch: Exception -> 0x03b3, TryCatch #1 {Exception -> 0x03b3, blocks: (B:63:0x0255, B:65:0x025b, B:69:0x02a6, B:73:0x02d4, B:75:0x02ee, B:77:0x02f2, B:78:0x02fc, B:80:0x0300, B:83:0x0306, B:85:0x030a, B:86:0x030f, B:88:0x0315, B:90:0x031e, B:92:0x0322, B:94:0x032e, B:96:0x0332, B:97:0x0335, B:100:0x033b, B:103:0x0365, B:106:0x036b, B:108:0x0371, B:110:0x0375, B:112:0x038f, B:102:0x0341, B:72:0x02ce, B:68:0x0283), top: B:211:0x0255 }] */
    /* JADX WARN: Type inference failed for: r0v78, types: [V, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v5, types: [V, java.lang.String] */
    @Override // X.C2314901Fcb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314841FcV.LIZIZ():void");
    }

    public final void LJIIL(C2314901Fcb<C2316131Fea> syncTask, C2316131Fea response) {
        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
        Intrinsics.checkNotNullParameter(response, "response");
        LJII(syncTask, response);
        LJIIJJI();
    }

    @Override // X.C2314901Fcb
    public final void LIZLLL(C2314901Fcb<C2316131Fea> syncTask, ExceptionResult e) {
        Intrinsics.checkNotNullParameter(syncTask, "syncTask");
        Intrinsics.checkNotNullParameter(e, "e");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[流程][结束][失败][特效][");
        sb.append(this.LJIIJ.getName());
        sb.append("][");
        sb.append(this.LJIIJ.getEffect_id());
        sb.append("][错误码: ");
        sb.append(e.LIZ);
        sb.append("][错误信息: ");
        sb.append((Object) e.LIZIZ);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("JKL", strRelease, null);
        super.LIZLLL(syncTask, e);
        Effect effect = this.LJIIJ;
        int i = e.LIZ;
        if (i != 10001 && i != 10019) {
            if (effect != null && i == 10003 && effect.getEffect_type() == 1) {
                return;
            }
            EffectConfig effectConfig = this.LJFF;
            InterfaceC965670b7y interfaceC965670b7y = effectConfig.LJJ.LIZ;
            if (interfaceC965670b7y == null) {
                return;
            }
            Effect effect2 = this.LJIIJ;
            Pair[] pairArr = new Pair[5];
            pairArr[0] = TuplesKt.to("error_code", Integer.valueOf(e.LIZ));
            String str = this.LJI.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            pairArr[1] = TuplesKt.to("download_url", str);
            pairArr[2] = TuplesKt.to("is_preload", Boolean.valueOf(this.LIZLLL.LJFF.LJFF));
            pairArr[3] = TuplesKt.to(Scene.SCENE_SERVICE, this.LIZLLL.LJFF.LJ);
            pairArr[4] = TuplesKt.to("wait_duration", Long.valueOf(this.LJIIJ.getTaskStartWaitDuration()));
            Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
            String str3 = e.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            C2314631FcA.LIZLLL(interfaceC965670b7y, false, effectConfig, effect2, mapMapOf, str2);
        }
    }

    public C2314841FcV(C2301681EwN arguments, C2315791Fe2 c2315791Fe2, EffectConfig effectConfig) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        this.LIZLLL = arguments;
        this.LJ = c2315791Fe2;
        this.LJFF = effectConfig;
        this.LJI = new C2317631Fh0<>(null);
        this.LJII = new C2317631Fh0<>(0L);
        this.LJIIIIZZ = new C2317631Fh0<>(0L);
        this.LJIIIZ = new C2317631Fh0<>(0L);
        this.LJIIJ = arguments.LIZ;
    }
}
