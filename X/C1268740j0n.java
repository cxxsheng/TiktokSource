package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0j0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268740j0n implements InterfaceC1286250jT2 {
    public static final C1268740j0n LIZJ = new C1268740j0n();
    public final C1268780j0r LIZ = new C1268780j0r();
    public boolean LIZIZ;

    public final synchronized void LJFF() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        C1268780j0r c1268780j0r = this.LIZ;
        c1268780j0r.getClass();
        C1268790j0s c1268790j0s = new C1268790j0s();
        c1268780j0r.LIZ = c1268790j0s;
        c1268780j0r.LIZIZ = c1268790j0s;
        c1268780j0r.LJI = new JSONArray();
        C1285860jSP.LIZIZ();
        C1285900jST c1285900jST = C1285860jSP.LJII;
        if (c1285900jST != null) {
            c1285900jST.addMessageObserver(this);
        }
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZIZ(String str) {
        this.LIZ.LIZ(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:131:0x0077, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.io.File r21) throws org.json.JSONException, java.lang.NoSuchFieldException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1268740j0n.LIZJ(java.io.File):void");
    }

    @Override // X.InterfaceC1286250jT2
    public final void LIZ(String str, Message message) {
        this.LIZ.LIZ(message);
    }

    public static void LJ(File file, JSONObject jSONObject) {
        try {
            String strLJFF = C1265480ivX.LJFF(file);
            if (strLJFF != null) {
                C1265410ivQ.LIZLLL(jSONObject, new JSONObject(strLJFF));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cr.loo5.LooperMessageRecorder", "lofi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(File file, JSONObject jSONObject) {
        LJ(new File(file, "current.json"), jSONObject);
        LJ(new File(file, "history.json"), jSONObject);
        LJ(new File(file, "pending.json"), jSONObject);
        LJ(new File(file, "block_stack.json"), jSONObject);
    }
}
