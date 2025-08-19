package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.addownload.compliance.OriginUrlCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.11Tz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19550011Tz {
    public static final String LJFF = C19550011Tz.class.getSimpleName();
    public static volatile C19550011Tz LJI = null;
    public final TransmitHandler LIZ;
    public final List<InterfaceC19549911Ty> LIZIZ = new CopyOnWriteArrayList();
    public final Map<String, InterfaceC19549911Ty> LIZJ = new ConcurrentHashMap();
    public final CopyOnWriteArrayList<Object> LIZLLL = new CopyOnWriteArrayList<>();
    public long LJ;

    public static C19550011Tz LJIIIIZZ() {
        if (LJI == null) {
            synchronized (C19550011Tz.class) {
                if (LJI == null) {
                    LJI = new C19550011Tz();
                }
            }
        }
        return LJI;
    }

    public C19550011Tz() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DownloadDispatcher_<init>_mainHandler");
        this.LIZ = transmitHandler;
    }

    public static C11PW LJI(C11XA c11xa) {
        DownloadInfo downloadInfo = Downloader.getInstance(C11XO.LIZ()).getDownloadInfo(c11xa.LJFF);
        C11PW c11pw = new C11PW();
        c11pw.LIZIZ(downloadInfo);
        c11pw.LIZ(c11xa);
        return c11pw;
    }

    public static List<InterfaceC19539611Pz> LJII(C11XA c11xa) {
        C19560511Ya c19560511YaLJFF = LJIIIIZZ().LJFF(c11xa.LIZ.LJIIJ);
        if (c19560511YaLJFF != null) {
            return C11YZ.LIZJ(InterfaceC19539611Pz.class, new ConcurrentHashMap(c19560511YaLJFF.LJ));
        }
        return null;
    }

    public static String LJIIJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String newUrl = OriginUrlCache.getInstance().getNewUrl(str);
        if (!TextUtils.isEmpty(newUrl)) {
            return newUrl;
        }
        return str;
    }

    public static String LJIIIZ(C11UM c11um) {
        if (c11um != null && !TextUtils.isEmpty(c11um.getDownloadUrl())) {
            String newUrl = OriginUrlCache.getInstance().getNewUrl(c11um.getDownloadUrl());
            if (!TextUtils.isEmpty(newUrl)) {
                ((C11UI) c11um).LJIIJ = newUrl;
            }
            return c11um.getDownloadUrl();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19560511Ya LJFF(java.lang.String r4) {
        /*
            r3 = this;
            java.util.Map<java.lang.String, X.11Ty> r0 = r3.LIZJ
            if (r0 == 0) goto L71
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            int r0 = r0.size()
            if (r0 == 0) goto L71
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L71
            X.11UL r0 = X.C11MF.LIZ
            X.11UM r2 = r0.LJ(r4)
            if (r2 == 0) goto L3b
            boolean r0 = r2 instanceof X.C11UI
            if (r0 == 0) goto L3b
            X.11UI r2 = (X.C11UI) r2
            java.lang.String r0 = r2.LJJJJL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3b
            java.util.Map<java.lang.String, X.11Ty> r1 = r3.LIZJ
            java.lang.String r0 = r2.LJJJJL
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
        L34:
            boolean r1 = r0 instanceof X.C19560511Ya
            if (r1 == 0) goto L71
            X.11Ya r0 = (X.C19560511Ya) r0
            return r0
        L3b:
            X.11U1 r2 = X.C19530411Ml.LIZ
            java.lang.String r0 = r2.LJFF(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L56
            java.util.Map<java.lang.String, X.11Ty> r1 = r3.LIZJ
            java.lang.String r0 = r2.LJFF(r4)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
            goto L34
        L56:
            java.util.Map<java.lang.String, X.11Ty> r1 = r3.LIZJ
            java.lang.String r0 = LJIIJ(r4)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
            if (r0 != 0) goto L34
            java.util.Map<java.lang.String, X.11Ty> r0 = r3.LIZJ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r4)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
            goto L34
        L71:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19550011Tz.LJFF(java.lang.String):X.11Ya");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r7, boolean r8, org.json.JSONObject r9) {
        /*
            r6 = this;
            java.lang.String r4 = X.C19550011Tz.LJFF
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "执行cancel方法，传入的downloadUrl为:"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = "是否要展示取消的确认弹窗:"
            r1.append(r0)
            r0 = r8 ^ 1
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "cancel"
            X.C11W1.LJ(r4, r3, r0)
            java.lang.String r5 = LJIIJ(r7)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 == 0) goto L2c
            return
        L2c:
            X.11UL r0 = X.C11MF.LIZ
            X.11UM r2 = r0.LJ(r5)
            if (r2 == 0) goto L54
            boolean r0 = r2 instanceof X.C11UI
            if (r0 == 0) goto L54
            X.11UI r2 = (X.C11UI) r2
            java.lang.String r0 = r2.LJJJJL
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L54
            java.util.Map<java.lang.String, X.11Ty> r1 = r6.LIZJ
            java.lang.String r0 = r2.LJJJJL
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
        L4e:
            if (r0 == 0) goto L7a
            r0.cancelDownload(r8, r9)
            return
        L54:
            X.11U1 r2 = X.C19530411Ml.LIZ
            java.lang.String r0 = r2.LJFF(r5)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6f
            java.util.Map<java.lang.String, X.11Ty> r1 = r6.LIZJ
            java.lang.String r0 = r2.LJFF(r5)
            java.util.concurrent.ConcurrentHashMap r1 = (java.util.concurrent.ConcurrentHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
            goto L4e
        L6f:
            java.util.Map<java.lang.String, X.11Ty> r0 = r6.LIZJ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r0 = r0.get(r5)
            X.11Ty r0 = (X.InterfaceC19549911Ty) r0
            goto L4e
        L7a:
            java.lang.String r0 = "传入的参数无法获取到DownloadHandler,无法取消下载任务,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72"
            X.C11W1.LJ(r4, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19550011Tz.LIZJ(java.lang.String, boolean, org.json.JSONObject):void");
    }

    public final void LIZLLL(Context context, int i, InterfaceC19536711Ow interfaceC19536711Ow, C11UM c11um) {
        if (c11um == null) {
            return;
        }
        C19560511Ya c19560511Ya = new C19560511Ya();
        c19560511Ya.setContext(context);
        c19560511Ya.LIZIZ(i, interfaceC19536711Ow);
        c19560511Ya.LIZ(c11um, 0);
        c19560511Ya.LJIIJJI();
        ((ConcurrentHashMap) this.LIZJ).put(c11um.getDownloadUrl(), c19560511Ya);
    }

    public final void LIZ(String str, long j, C11Z4 c11z4, C11Z1 c11z1) {
        InterfaceC19549911Ty interfaceC19549911Ty;
        boolean z = c11z1 instanceof C11XE;
        String str2 = LJFF;
        if (z && ((C11XE) c11z1).LJIILIIL) {
            C19530411Ml.LIZ.getClass();
            if (!str.contains("https") && !str.contains("http")) {
                C11W1.LIZ.LIZJ("执行action方法且使用了taskkey");
                InterfaceC19549911Ty interfaceC19549911Ty2 = (InterfaceC19549911Ty) ((ConcurrentHashMap) this.LIZJ).get(str);
                if (interfaceC19549911Ty2 != null) {
                    C11UM c11umLIZJ = C11MF.LIZ.LIZJ(interfaceC19549911Ty2.getDownloadAdId());
                    if (TextUtils.equals(str, interfaceC19549911Ty2.getDownloadTaskKey())) {
                        C11ZL.LJIIJ(c11z1, c11z4, c11umLIZJ);
                        JSONObject jSONObject = C11XO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("使用taskkey,传入的数据为:");
                        sb.append(C11ZL.LJIIJ(c11z1, c11z4, c11umLIZJ));
                        C11W1.LJ(str2, "action", StringBuilderCache.release(sb));
                        if (c11umLIZJ instanceof C11UI) {
                            ((C11UI) c11umLIZJ).LJJJJL = str;
                        }
                        C19560511Ya modelId = interfaceC19549911Ty2.setModelId(j);
                        modelId.LJIILL(c11z4);
                        modelId.LJIILJJIL(c11z1);
                        modelId.LJII(2);
                        return;
                    }
                    return;
                }
                C11W1.LJ(str2, "action", "你在使用了taskkey能力后,没有获取到对应的DownloadHandler,无法下载,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72");
                return;
            }
        }
        C11W1.LIZ.LIZJ("执行action方法且没有使用taskkey能力");
        String strLJIIJ = LJIIJ(str);
        if (TextUtils.isEmpty(strLJIIJ)) {
            return;
        }
        C11U1 c11u1 = C19530411Ml.LIZ;
        if (!TextUtils.isEmpty(c11u1.LJFF(strLJIIJ))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前的下载链接可以检索到相应的taskkey为");
            sb2.append(c11u1.LJFF(strLJIIJ));
            C11W1.LJ(str2, "action", StringBuilderCache.release(sb2));
            interfaceC19549911Ty = (InterfaceC19549911Ty) ((ConcurrentHashMap) this.LIZJ).get(c11u1.LJFF(strLJIIJ));
        } else if (!TextUtils.isEmpty(c11u1.LIZLLL(strLJIIJ))) {
            C11W1.LJ(str2, "action", "用当前的下载链接,可以生成相应的预约下载场景的taskkey");
            interfaceC19549911Ty = (InterfaceC19549911Ty) ((ConcurrentHashMap) this.LIZJ).get(c11u1.LIZLLL(strLJIIJ));
        } else {
            interfaceC19549911Ty = (InterfaceC19549911Ty) ((ConcurrentHashMap) this.LIZJ).get(strLJIIJ);
        }
        if (interfaceC19549911Ty != null) {
            C11UM c11umLIZJ2 = C11MF.LIZ.LIZJ(interfaceC19549911Ty.getDownloadAdId());
            C11ZL.LJIIJ(c11z1, c11z4, c11umLIZJ2);
            JSONObject jSONObject2 = C11XO.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("传入的数据为:");
            sb3.append(C11ZL.LJIIJ(c11z1, c11z4, c11umLIZJ2));
            C11W1.LJ(str2, "action", StringBuilderCache.release(sb3));
            C19560511Ya modelId2 = interfaceC19549911Ty.setModelId(j);
            modelId2.LJIILL(c11z4);
            modelId2.LJIILJJIL(c11z1);
            modelId2.LJII(2);
            return;
        }
        C11W1.LJ(str2, "action", "你在普通的场景下,没有获取到对应的DownloadHandler,无法下载,可以查看文档:https://bytedance.larkoffice.com/docx/GJQYduiZcodulmxeWyacncYbndw,如果还有疑问找@wangzihan.72");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0171 A[PHI: r14
      0x0171: PHI (r14v1 java.lang.String) = 
      (r14v0 java.lang.String)
      (r14v0 java.lang.String)
      (r14v0 java.lang.String)
      (r14v7 java.lang.String)
      (r14v8 java.lang.String)
      (r14v8 java.lang.String)
     binds: [B:10:0x005d, B:12:0x0065, B:14:0x0069, B:41:0x0170, B:18:0x0092, B:20:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r16, int r17, X.InterfaceC19536711Ow r18, X.C11UM r19) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19550011Tz.LIZIZ(android.content.Context, int, X.11Ow, X.11UM):void");
    }

    public final void LJ(Context context, int i, InterfaceC19536711Ow interfaceC19536711Ow, C11UM c11um, String str) {
        if (c11um == null) {
            return;
        }
        C19560511Ya c19560511Ya = new C19560511Ya();
        c19560511Ya.setContext(context);
        c19560511Ya.LIZIZ(i, interfaceC19536711Ow);
        c19560511Ya.LIZ(c11um, 0);
        c19560511Ya.LJIILLIIL(str);
        c19560511Ya.LJIIJJI();
        ((ConcurrentHashMap) this.LIZJ).put(str, c19560511Ya);
        C19530411Ml.LIZ.LIZ(str, c11um.getDownloadUrl());
    }

    public final synchronized void LJIIJJI(Context context, int i, InterfaceC19536711Ow interfaceC19536711Ow, C11UM c11um, String str) {
        if (((CopyOnWriteArrayList) this.LIZIZ).size() <= 0) {
            LJ(context, i, interfaceC19536711Ow, c11um, str);
        } else {
            InterfaceC19549911Ty interfaceC19549911Ty = (InterfaceC19549911Ty) ((CopyOnWriteArrayList) this.LIZIZ).remove(0);
            C19560511Ya context2 = interfaceC19549911Ty.setContext(context);
            context2.LIZIZ(i, interfaceC19536711Ow);
            context2.LIZ(c11um, 0);
            context2.LJIILLIIL(str);
            context2.LJIIJJI();
            ((ConcurrentHashMap) this.LIZJ).put(str, interfaceC19549911Ty);
            C19530411Ml.LIZ.LIZ(str, c11um.getDownloadUrl());
        }
    }
}
