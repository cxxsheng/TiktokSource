package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HRX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRX extends AbstractC445230HRe implements C0HRP {
    public File LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "stat";
    }

    @Override // X.C0HRP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        File file = this.LIZIZ;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.StringBuilder, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.BufferedWriter, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.FileWriter, java.io.OutputStreamWriter, java.io.Writer] */
    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
        BufferedWriter bufferedWriter;
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        ?? fileWriter = "system_info";
        String strOptString = jSONObject.optString("type", "system_info");
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        JSONObject jSONObject2 = new JSONObject();
        if ("all".equals(strOptString)) {
            jSONObject2.put("all", C0HRY.LIZ());
        } else if (!"stack_info".equals(strOptString) && "system_info".equals(strOptString)) {
            jSONObject2.put("system_info", C0HRY.LIZ());
        }
        CloudMessageManager.getInstance().getClass();
        ?? absolutePath = C0HRZ.LJ(CloudMessageManager.LJI).getAbsolutePath();
        ?? r1 = StringBuilderCache.get();
        r1.append(absolutePath);
        r1.append(File.separator);
        r1.append("stats.txt");
        String strRelease = StringBuilderCache.release(r1);
        try {
        } catch (Throwable th) {
            th = th;
            if (absolutePath != 0) {
                absolutePath.close();
            }
            if ("system_info" == 0) {
                throw th;
            }
        }
        try {
            try {
                File file = new File((String) absolutePath);
                if (!file.exists()) {
                    file.mkdirs();
                }
                fileWriter = new FileWriter(strRelease);
                try {
                    bufferedWriter = new BufferedWriter(fileWriter);
                    try {
                        bufferedWriter.write(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                        try {
                            bufferedWriter.close();
                            fileWriter.close();
                        } catch (IOException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        this.LIZIZ = new File(strRelease);
                        C0HRM.LIZIZ(new C0HRO("json", c445400HRv.LIZJ, this, null));
                        return true;
                    } catch (IOException e2) {
                        e = e2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        if (bufferedWriter != null) {
                            try {
                                bufferedWriter.close();
                            } catch (IOException e3) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                AbstractC445230HRe.LJIIIIZZ("系统信息文件生成失败", c445400HRv);
                                return true;
                            }
                        }
                        if (fileWriter != 0) {
                            fileWriter.close();
                        }
                        AbstractC445230HRe.LJIIIIZZ("系统信息文件生成失败", c445400HRv);
                        return true;
                    }
                } catch (IOException e4) {
                    e = e4;
                    bufferedWriter = null;
                } catch (Throwable th2) {
                    th = th2;
                    fileWriter.close();
                    throw th;
                }
            } catch (IOException e5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw r1;
            }
        } catch (IOException e6) {
            e = e6;
            fileWriter = 0;
            bufferedWriter = null;
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
