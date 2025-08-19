package com.amap.api.col.s;

import com.GlobalProxyLancet;
import com.amap.api.col.s.cw;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class di {
    public static int a(dh dhVar) {
        cw cwVar = null;
        try {
            try {
                if (dhVar.f.c()) {
                    dhVar.f.a(true);
                    cw cwVarA = cw.a(new File(dhVar.a), dhVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrA = a(cwVarA, dhVar, arrayList);
                        if (bArrA != null && bArrA.length != 0) {
                            ck ckVar = new ck(bArrA, dhVar.c);
                            cz.a();
                            JSONObject jSONObject = new JSONObject(new String(cz.a(ckVar).a));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                ea eaVar = dhVar.f;
                                if (eaVar != null) {
                                    eaVar.a(bArrA.length);
                                }
                                if (dhVar.f.b() < Integer.MAX_VALUE) {
                                    a(cwVarA, arrayList);
                                } else {
                                    try {
                                        cwVarA.c();
                                    } catch (Throwable th) {
                                        cl.c(th, "ofm", "dlo");
                                    }
                                }
                                return bArrA.length;
                            }
                            if (cwVarA != null) {
                                cwVarA.close();
                                return -1;
                            }
                        } else {
                            if (cwVarA != null) {
                                try {
                                    cwVarA.close();
                                    return -1;
                                } catch (Throwable th2) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                                }
                            }
                            return -1;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cwVar = cwVarA;
                        try {
                            cl.c(th, "leg", "uts");
                            if (cwVar != null) {
                                cwVar.close();
                                return -1;
                            }
                            return -1;
                        } catch (Throwable th4) {
                            if (cwVar != null) {
                                try {
                                    cwVar.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                                    throw th4;
                                }
                            }
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th6) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
            }
        } catch (Throwable th7) {
            th = th7;
        }
        return -1;
    }

    public static void a(cw cwVar, List<String> list) {
        if (cwVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    cwVar.c(it.next());
                }
                cwVar.close();
            } catch (Throwable th) {
                cl.c(th, "ofm", "dlo");
            }
        }
    }

    public static boolean a(String str, String str2) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(".0");
            return new File(str, StringBuilderCache.release(sb)).exists();
        } catch (Throwable th) {
            cl.c(th, "leg", "fet");
            return false;
        }
    }

    public static void a(String str, byte[] bArr, dh dhVar) {
        OutputStream outputStreamA = null;
        try {
            if (a(dhVar.a, str)) {
                return;
            }
            File file = new File(dhVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            cw cwVarA = cw.a(file, dhVar.b);
            try {
                cwVarA.a(dhVar.d);
                byte[] bArrB = dhVar.e.b(bArr);
                cw.a aVarB = cwVarA.b(str);
                outputStreamA = aVarB.a();
                outputStreamA.write(bArrB);
                aVarB.b();
                cwVarA.b();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                }
                try {
                    cwVarA.close();
                } catch (Throwable th2) {
                }
            } catch (Throwable th3) {
                if (outputStreamA != null) {
                    try {
                        outputStreamA.close();
                    } catch (Throwable th22) {
                    }
                }
                if (cwVarA != null) {
                    try {
                        cwVarA.close();
                        throw th3;
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th22);
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public static byte[] a(cw cwVar, dh dhVar, List<String> list) {
        try {
            File fileA = cwVar.a();
            if (fileA != null && fileA.exists()) {
                int length = 0;
                for (String str : fileA.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = dn.a(cwVar, str2);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > dhVar.f.b()) {
                            break;
                        }
                        dhVar.g.b(bArrA);
                    }
                }
                if (length <= 0) {
                    return null;
                }
                return dhVar.g.a();
            }
        } catch (Throwable th) {
            cl.c(th, "leg", "gCo");
        }
        return new byte[0];
    }
}
