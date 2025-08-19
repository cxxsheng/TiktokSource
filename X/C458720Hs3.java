package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Hs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458720Hs3 implements InterfaceC458770Hs8 {
    public final /* synthetic */ int LIZ = 6;
    public final /* synthetic */ C458740Hs5 LIZIZ;

    @Override // X.InterfaceC458770Hs8
    public final void onBackground() {
        C458740Hs5 c458740Hs5 = this.LIZIZ;
        if (c458740Hs5.LIZ >= this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("完全编译dex大于 ");
            sb.append(this.LIZ);
            sb.append("次，果断注销且后台回调");
            MiraLogger.LIZ(null, StringBuilderCache.release(sb));
            C458750Hs6 c458750Hs6LIZ = C458750Hs6.LIZ();
            C458720Hs3 c458720Hs3 = this.LIZIZ.LIZJ;
            c458750Hs6LIZ.getClass();
            ((ArrayList) C458750Hs6.c).remove(c458720Hs3);
            return;
        }
        if (c458740Hs5.LIZIZ.get()) {
            return;
        }
        this.LIZIZ.LIZIZ.set(true);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BackgroundDexOatService$1_onBackground");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0Hs2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C458750Hs6.LIZ().a == 0) {
                    final C458740Hs5 c458740Hs52 = this.a.LIZIZ;
                    c458740Hs52.LIZ++;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("开始进行第 ");
                    sb2.append(c458740Hs52.LIZ);
                    sb2.append("次完全编译dex");
                    MiraLogger.LIZ(null, StringBuilderCache.release(sb2));
                    C457380Hpt.LIZ.execute(new Runnable() { // from class: X.0Hs1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws IOException {
                            for (Map.Entry<String, ?> entry : KevaSpAopHook.getSharedPreferences(Mira.LIZ.getApplicationContext(), "plugin_oat_info", 0).getAll().entrySet()) {
                                if (C458750Hs6.LIZ().a == 0) {
                                    C458740Hs5 c458740Hs53 = c458740Hs52;
                                    String key = entry.getKey();
                                    int iIntValue = ((Integer) entry.getValue()).intValue();
                                    c458740Hs53.getClass();
                                    if (!C458640Hrv.LJIILJJIL(iIntValue, key)) {
                                        C458740Hs5.LIZ(key);
                                    } else {
                                        String strLJIIL = C458640Hrv.LJIIL(iIntValue, key);
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("开始完全编译dex：");
                                        sb3.append(strLJIIL);
                                        MiraLogger.LIZ(null, StringBuilderCache.release(sb3));
                                        C458800HsB c458800HsB = C457700HqP.LIZ().LIZLLL;
                                        boolean z = c458800HsB.LJ;
                                        boolean z2 = c458800HsB.LJFF;
                                        boolean zLIZ = c458800HsB.LIZ(key);
                                        if (z && zLIZ && z2) {
                                            try {
                                                C458660Hrx.LIZIZ(iIntValue, key);
                                                C458740Hs5.LIZ(key);
                                            } catch (IOException | Exception unused) {
                                            }
                                        } else {
                                            String strLIZLLL = C458640Hrv.LIZLLL(iIntValue, key);
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append(strLIZLLL);
                                            String str = File.separator;
                                            sb4.append(str);
                                            sb4.append("compFully");
                                            sb4.append(C458650Hrw.LIZJ(strLJIIL));
                                            String strRelease = StringBuilderCache.release(sb4);
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append(strLIZLLL);
                                            sb5.append(str);
                                            sb5.append(C458650Hrw.LIZLLL(strLJIIL));
                                            String strRelease2 = StringBuilderCache.release(sb5);
                                            DexFile.loadDex(strLJIIL, strRelease, 0);
                                            File file = new File(strRelease);
                                            try {
                                                C444690HPc.LIZ(new C21730519uO(file));
                                                File file2 = new File(strRelease2);
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append(file2.getAbsolutePath());
                                                sb6.append(".temp");
                                                File fileLIZJ = C21714919rs.LIZJ(file2, StringBuilderCache.release(sb6));
                                                if (fileLIZJ != null && C21714919rs.LIZJ(file, strRelease2) != null) {
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZJ);
                                                }
                                            } catch (IOException unused2) {
                                            }
                                            C458740Hs5.LIZ(key);
                                        }
                                    }
                                } else {
                                    c458740Hs52.LIZIZ.set(false);
                                    MiraLogger.LIZ(null, "完全编译dex被终止");
                                    return;
                                }
                            }
                            MiraLogger.LIZ(null, "完全编译dex结束");
                            c458740Hs52.LIZIZ.set(false);
                        }
                    });
                    return;
                }
                this.a.LIZIZ.LIZIZ.set(false);
            }
        }, TimeUnit.SECONDS.toMillis(1L));
    }

    public C458720Hs3(C458740Hs5 c458740Hs5) {
        this.LIZIZ = c458740Hs5;
    }
}
