package X;

import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.tencent.connect.auth.a;
import org.json.JSONObject;

/* renamed from: X.0IGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C467830IGc extends C0IGU {
    public final String LIZ;
    public final String LIZIZ;
    public InterfaceC467770IFw LIZJ;
    public final /* synthetic */ a LIZLLL;

    @Override // X.InterfaceC467770IFw
    public final void onCancel() {
        InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
        if (interfaceC467770IFw != null) {
            interfaceC467770IFw.onCancel();
            this.LIZJ = null;
        }
    }

    @Override // X.InterfaceC467770IFw
    public final void onComplete(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        C0IGB c0igbLIZ = C0IGB.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("_H5");
        String strRelease = StringBuilderCache.release(sb);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int iOptInt = jSONObject.optInt("ret", -6);
        String str = this.LIZIZ;
        c0igbLIZ.getClass();
        C0IGB.LIZJ(jElapsedRealtime, 0L, 0L, strRelease, str, iOptInt);
        InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
        if (interfaceC467770IFw != null) {
            interfaceC467770IFw.onComplete(jSONObject);
            this.LIZJ = null;
        }
    }

    @Override // X.InterfaceC467770IFw
    public final void LIZIZ(C467840IGd c467840IGd) {
        String strRelease;
        if (c467840IGd.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c467840IGd.LIZIZ);
            sb.append(this.LIZIZ);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = this.LIZIZ;
        }
        C0IGB c0igbLIZ = C0IGB.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append("_H5");
        String strRelease2 = StringBuilderCache.release(sb2);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i = c467840IGd.LIZ;
        c0igbLIZ.getClass();
        C0IGB.LIZJ(jElapsedRealtime, 0L, 0L, strRelease2, strRelease, i);
        this.LIZLLL.a(strRelease);
        InterfaceC467770IFw interfaceC467770IFw = this.LIZJ;
        if (interfaceC467770IFw != null) {
            interfaceC467770IFw.LIZIZ(c467840IGd);
            this.LIZJ = null;
        }
    }

    public C467830IGc(a aVar, String str, String str2, InterfaceC467770IFw interfaceC467770IFw) {
        this.LIZLLL = aVar;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = interfaceC467770IFw;
    }
}
