package X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.monitor.cloudmessage.CloudMessageManager;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0HRR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRR extends AbstractC445230HRe implements C0HRP {
    public File LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "permission";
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

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00ea: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:34:0x00ef (LINE:17236202), block:B:32:0x00ea */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x00ef: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:65:? (LINE:17236207), block:B:34:0x00ef */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.StringBuilder, java.lang.Throwable] */
    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
        BufferedWriter bufferedWriter;
        FileWriter fileWriter;
        BufferedWriter bufferedWriter2;
        if (AbstractC445230HRe.LJ(new JSONObject(c445400HRv.LIZ), c445400HRv)) {
            return true;
        }
        CloudMessageManager.getInstance().getClass();
        Context context = CloudMessageManager.LJI;
        try {
            C441870HEg.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 4096).requestedPermissions;
            ?? r1 = StringBuilderCache.get();
            r1.append(C0HRZ.LJ(context).getAbsolutePath());
            String str = File.separator;
            r1.append(str);
            r1.append("permissionInfo");
            String strRelease = StringBuilderCache.release(r1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(str);
            sb.append("permission.txt");
            String strRelease2 = StringBuilderCache.release(sb);
            try {
            } catch (Throwable th) {
                th = th;
                if (bufferedWriter != null) {
                    bufferedWriter.close();
                }
                if (fileWriter == null) {
                    throw th;
                }
            }
            try {
                try {
                    File file = new File(strRelease);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(str);
                    sb2.append("permission.txt");
                    fileWriter = new FileWriter(StringBuilderCache.release(sb2));
                    try {
                        bufferedWriter2 = new BufferedWriter(fileWriter);
                        try {
                            for (Map.Entry entry : ((HashMap) C441870HEg.LIZ(context)).entrySet()) {
                                bufferedWriter2.write(String.format("permission: %s, result: %b\n", entry.getKey(), entry.getValue()));
                            }
                            try {
                                bufferedWriter2.close();
                                fileWriter.close();
                            } catch (IOException e) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            this.LIZIZ = new File(strRelease2);
                            C0HRM.LIZIZ(new C0HRO("txt", c445400HRv.LIZJ, this, null));
                            return true;
                        } catch (IOException e2) {
                            e = e2;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            if (bufferedWriter2 != null) {
                                try {
                                    bufferedWriter2.close();
                                } catch (IOException e3) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                    C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, null);
                                    c0hrn.LIZLLL = 3;
                                    c0hrn.LJ = "网络信息文件生成失败";
                                    C0HRM.LIZJ(c0hrn);
                                    return true;
                                }
                            }
                            if (fileWriter != null) {
                                fileWriter.close();
                            }
                            C0HRN c0hrn2 = new C0HRN(c445400HRv.LIZJ, null);
                            c0hrn2.LIZLLL = 3;
                            c0hrn2.LJ = "网络信息文件生成失败";
                            C0HRM.LIZJ(c0hrn2);
                            return true;
                        }
                    } catch (IOException e4) {
                        e = e4;
                        bufferedWriter2 = null;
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
                bufferedWriter2 = null;
                fileWriter = null;
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (PackageManager.NameNotFoundException e7) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
        }
    }
}
