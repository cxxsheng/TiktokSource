package X;

import com.bytedance.squirtle.security.kit.fs.SecureFile;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iI8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241050iI8 {
    public final C1235350i8w LIZ;
    public final C1241060iI9 LIZIZ;

    public C1241050iI8(C1235350i8w c1235350i8w, C1241060iI9 c1241060iI9) {
        this.LIZ = c1235350i8w;
        this.LIZIZ = c1241060iI9;
    }

    public final boolean LIZ(final String str, final Function0<Unit> function0) {
        boolean z;
        String str2 = this.LIZIZ.LIZJ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1235250i8m.LIZ("SFWLogTrace", "checkAndUploadLog No Found File", null);
            return false;
        }
        final SecureFile secureFile = new SecureFile(str2);
        if (secureFile.exists()) {
            SFWLogTrace.LJI.post(new Runnable() { // from class: X.0iIA
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:51:0x00e4 A[Catch: all -> 0x0113, TRY_ENTER, TryCatch #7 {all -> 0x0113, blocks: (B:47:0x00bb, B:48:0x00dc, B:51:0x00e4, B:53:0x00ea, B:56:0x00f4), top: B:87:0x00bb }] */
                /* JADX WARN: Removed duplicated region for block: B:53:0x00ea A[Catch: all -> 0x0113, TryCatch #7 {all -> 0x0113, blocks: (B:47:0x00bb, B:48:0x00dc, B:51:0x00e4, B:53:0x00ea, B:56:0x00f4), top: B:87:0x00bb }] */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 312
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1241070iIA.run():void");
                }
            });
            return true;
        }
        C1235250i8m.LIZ("SFWLogTrace", "checkAndUploadLog: File Not Found", null);
        return false;
    }

    public static void LIZIZ(C1241060iI9 c1241060iI9, JSONArray jSONArray, String str, long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("proto", c1241060iI9.LIZ);
        jSONObject.put("sfw_id", c1241060iI9.LIZIZ);
        jSONObject.put("pos", c1241060iI9.LJ);
        jSONObject.put("seq", c1241060iI9.LJFF);
        jSONObject.put("trigger", str);
        jSONObject.put("payload", jSONArray);
        if (Intrinsics.areEqual(str, "end")) {
            jSONObject.put("file_size", j);
            jSONObject.put("pkg_version", c1241060iI9.LIZLLL);
        }
        C1236240iAN.LIZLLL(1, "sec_flow", jSONObject);
    }
}
