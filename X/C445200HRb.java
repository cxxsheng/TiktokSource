package X;

import android.os.Debug;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tailor.Tailor;
import com.monitor.cloudmessage.CloudMessageManager;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445200HRb extends AbstractC445230HRe implements C0HRP {
    public File LIZIZ;
    public long LIZJ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "heap_oom";
    }

    @Override // X.C0HRP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList(1);
        File file = this.LIZIZ;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
        String absolutePath = C0HLC.LIZ().getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/");
        sb.append("dump.xzip");
        CloudMessageManager.LJIIZILJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath);
        String str = "/.dump.hprof";
        sb2.append("/.dump.hprof");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append("/.mini.hprof");
        String strRelease2 = StringBuilderCache.release(sb3);
        if (new File(strRelease).exists() && Tailor.isHprofValid(strRelease)) {
            Tailor.tailorHprof(strRelease, strRelease2);
        }
        File file = new File(strRelease2);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease));
        }
        ArrayList arrayList = new ArrayList(3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absolutePath);
        if (file.exists()) {
            str = "/.mini.hprof";
        }
        sb4.append(str);
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(absolutePath);
        sb5.append("/.maps");
        arrayList.add(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(absolutePath);
        sb6.append("/.fds");
        arrayList.add(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(absolutePath);
        sb7.append("/.threads");
        arrayList.add(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(absolutePath);
        sb8.append("/");
        sb8.append("dump.xzip");
        C0HQ1.LIZLLL(StringBuilderCache.release(sb8), arrayList);
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        if (System.currentTimeMillis() - this.LIZJ < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return false;
        }
        this.LIZJ = System.currentTimeMillis();
        boolean zOptBoolean = jSONObject.optBoolean("isTryToCatch", false);
        String str2 = CloudMessageManager.LJIIZILJ;
        String str3 = "本地未设置dumpFileName";
        if (TextUtils.isEmpty(str2)) {
            AbstractC445230HRe.LJIIIIZZ("本地未设置dumpFileName", c445400HRv);
            return true;
        }
        if (zOptBoolean) {
            try {
                Debug.dumpHprofData(str2);
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        File file2 = new File(str2);
        if (!TextUtils.isEmpty(str2)) {
            str3 = null;
        }
        if (!file2.exists()) {
            str3 = "dumpFile不存在";
        }
        if (!TextUtils.isEmpty(str3)) {
            AbstractC445230HRe.LJIIIIZZ(str3, c445400HRv);
            return true;
        }
        this.LIZIZ = file2;
        C0HRO c0hro = new C0HRO("log_heap_oom", c445400HRv.LIZJ, this, null);
        c0hro.LJIIJ = true;
        C0HRM.LIZIZ(c0hro);
        return true;
    }
}
