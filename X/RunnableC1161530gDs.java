package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.FormUrlEncodedTypedOutput;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0gDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1161530gDs implements Runnable {
    public CallbackRunnable _d_p;
    public final C1158000g8B a;
    public final String b;
    public final String c;
    public final InterfaceC1161610gE0 d;

    /* JADX WARN: Removed duplicated region for block: B:53:0x015c A[Catch: all -> 0x02be, CronetIOException -> 0x02c0, NetworkNotAvailabeException -> 0x02c2, HttpResponseException -> 0x02c4, TRY_ENTER, TryCatch #13 {CronetIOException -> 0x02c0, HttpResponseException -> 0x02c4, NetworkNotAvailabeException -> 0x02c2, all -> 0x02be, blocks: (B:54:0x0184, B:56:0x018a, B:57:0x018e, B:59:0x019d, B:61:0x01ac, B:66:0x01e5, B:68:0x01ed, B:71:0x0201, B:73:0x0219, B:75:0x021f, B:76:0x0237, B:77:0x0259, B:79:0x025f, B:80:0x0280, B:70:0x01f3, B:82:0x02a8, B:62:0x01b1, B:64:0x01c7, B:84:0x02b6, B:85:0x02bd, B:53:0x015c), top: B:136:0x0184 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1161530gDs.run():void");
    }

    public static String LIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            if (StringsKt__StringsJVMKt.equals("content-type", header.getName(), true)) {
                return header.getValue();
            }
        }
        return "";
    }

    public static FormUrlEncodedTypedOutput LIZIZ(JSONObject jSONObject) {
        FormUrlEncodedTypedOutput formUrlEncodedTypedOutput = new FormUrlEncodedTypedOutput();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        Object objOpt = jSONObject.opt(next);
                        if (objOpt == null) {
                            new StringBuilder();
                            C1160410gC4.LIZ("luckycat_request", O.C("key ", next, " value is null"));
                        } else {
                            if ((objOpt instanceof Double) && Double.compare(((Number) objOpt).doubleValue(), (int) ((Number) objOpt).doubleValue()) == 0) {
                                objOpt = Integer.valueOf((int) ((Number) objOpt).doubleValue());
                            }
                            formUrlEncodedTypedOutput.addField(next, objOpt.toString());
                        }
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.lu.con.js.xb.SafeHttpRequest", "getFormEncodedTypedOutput", "java/lang/Throwable", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("luckycat_request", th.getMessage());
        }
        return formUrlEncodedTypedOutput;
    }

    public RunnableC1161530gDs(C1158000g8B c1158000g8B, String str, String str2, C1158430g8s c1158430g8s) {
        this.a = c1158000g8B;
        this.b = str;
        this.c = str2;
        this.d = c1158430g8s;
    }
}
