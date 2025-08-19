package X;

import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.services.slardar.config.IConfigListener;
import com.bytedance.services.slardar.config.IConfigManager;
import com.monitor.cloudmessage.entity.CloudMessageException;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.json.JSONObject;

/* renamed from: X.0HRk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445290HRk extends AbstractC445230HRe {
    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "new_diskdir";
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(final C445400HRv c445400HRv) {
        ((IConfigManager) ServiceManager.getService(IConfigManager.class)).registerConfigListener(new IConfigListener() { // from class: X.0HRq
            @Override // com.bytedance.services.slardar.config.IConfigListener
            public final void onReady() {
            }

            @Override // com.bytedance.services.slardar.config.IConfigListener
            public final void onRefresh(JSONObject jSONObject, boolean z) {
                try {
                    try {
                        try {
                            C445290HRk c445290HRk = this.b;
                            C445400HRv c445400HRv2 = c445400HRv;
                            c445290HRk.getClass();
                            C445290HRk.LJIIJ(jSONObject, c445400HRv2);
                        } catch (Exception e) {
                            StringWriter stringWriter = new StringWriter();
                            e.printStackTrace(new PrintWriter(stringWriter));
                            String str = String.format("系统错误：%s", stringWriter.toString());
                            C445290HRk c445290HRk2 = this.b;
                            C445400HRv c445400HRv3 = c445400HRv;
                            c445290HRk2.getClass();
                            AbstractC445230HRe.LJIIIIZZ(str, c445400HRv3);
                        }
                    } catch (CloudMessageException e2) {
                        C445290HRk c445290HRk3 = this.b;
                        String message = e2.getMessage();
                        C445400HRv c445400HRv4 = c445400HRv;
                        c445290HRk3.getClass();
                        AbstractC445230HRe.LJIIIIZZ(message, c445400HRv4);
                    }
                } finally {
                    ((IConfigManager) ServiceManager.getService(IConfigManager.class)).unregisterConfigListener(this);
                }
            }
        });
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x014e A[Catch: IOException -> 0x0152, TRY_LEAVE, TryCatch #5 {IOException -> 0x0152, blocks: (B:60:0x0149, B:62:0x014e), top: B:79:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.OutputStreamWriter] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.io.FileWriter, java.io.OutputStreamWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(org.json.JSONObject r8, X.C445400HRv r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445290HRk.LJIIJ(org.json.JSONObject, X.0HRv):void");
    }
}
