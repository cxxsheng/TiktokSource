package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import com.amap.api.mapcore2d.em;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class fb {
    public static void a(em emVar) {
        if (emVar != null) {
            try {
                emVar.e();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
            }
        }
    }

    public static void a(fa faVar) {
        em emVarA = null;
        try {
            try {
                if (faVar.f.c()) {
                    faVar.f.a(true);
                    emVarA = em.a(new File(faVar.a), 1, 1, faVar.b);
                    try {
                        ArrayList arrayList = new ArrayList();
                        byte[] bArrA = a(emVarA, faVar, arrayList);
                        if (bArrA != null && bArrA.length != 0) {
                            JSONObject jSONObject = new JSONObject(new String(er.a().b(new dn(bArrA, faVar.c))));
                            if (jSONObject.has("code") && jSONObject.getInt("code") == 1) {
                                fu fuVar = faVar.f;
                                if (fuVar != null) {
                                    fuVar.a(bArrA.length);
                                }
                                if (faVar.f.b() < Integer.MAX_VALUE) {
                                    a(emVarA, arrayList);
                                    return;
                                } else {
                                    a(emVarA);
                                    return;
                                }
                            }
                            if (emVarA != null) {
                                emVarA.close();
                                return;
                            }
                            return;
                        }
                        if (emVarA != null) {
                            try {
                                emVarA.close();
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            Cdo.c(th, "leg", "uts");
                            if (emVarA != null) {
                                emVarA.close();
                            }
                        } catch (Throwable th3) {
                            if (emVarA != null) {
                                try {
                                    emVarA.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                                    throw th3;
                                }
                            }
                            throw th3;
                        }
                    }
                }
            } catch (Throwable th5) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static void a(em emVar, List<String> list) {
        if (emVar != null) {
            try {
                Iterator<String> it = list.iterator();
                while (it.hasNext()) {
                    emVar.c(it.next());
                }
                emVar.close();
            } catch (Throwable th) {
                Cdo.c(th, "ofm", "dlo");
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
            Cdo.c(th, "leg", "fet");
            return false;
        }
    }

    public static void a(String str, byte[] bArr, fa faVar) {
        OutputStream outputStreamA = null;
        try {
            if (a(faVar.a, str)) {
                return;
            }
            File file = new File(faVar.a);
            if (!file.exists()) {
                file.mkdirs();
            }
            em emVarA = em.a(file, 1, 1, faVar.b);
            try {
                emVarA.a(faVar.d);
                byte[] bArrB = faVar.e.b(bArr);
                em.a aVarB = emVarA.b(str);
                outputStreamA = aVarB.a(0);
                outputStreamA.write(bArrB);
                aVarB.a();
                emVarA.d();
                try {
                    outputStreamA.close();
                } catch (Throwable th) {
                }
                try {
                    emVarA.close();
                } catch (Throwable th2) {
                }
            } catch (Throwable th3) {
                if (outputStreamA != null) {
                    try {
                        outputStreamA.close();
                    } catch (Throwable th22) {
                    }
                }
                if (emVarA != null) {
                    try {
                        emVarA.close();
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

    public static byte[] a(em emVar, fa faVar, List<String> list) {
        try {
            File fileC = emVar.c();
            if (fileC != null && fileC.exists()) {
                int length = 0;
                for (String str : fileC.list()) {
                    if (str.contains(".0")) {
                        String str2 = str.split("\\.")[0];
                        byte[] bArrA = fh.a(emVar, str2, false);
                        length += bArrA.length;
                        list.add(str2);
                        if (length > faVar.f.b()) {
                            break;
                        }
                        faVar.g.b(bArrA);
                    }
                }
                return faVar.g.a();
            }
        } catch (Throwable th) {
            Cdo.c(th, "leg", "gCo");
        }
        return new byte[0];
    }
}
