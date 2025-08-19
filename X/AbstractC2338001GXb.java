package X;

import android.webkit.WebView;
import java.lang.ref.SoftReference;
import org.json.JSONObject;

/* renamed from: X.1GXb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2338001GXb extends AbstractC2338401GYp implements InterfaceC2338321GYh {
    public final C2338051GXg LIZ;
    public C1549030qIs LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public JSONObject LJFF;
    public JSONObject LJI;

    @Override // X.InterfaceC2338321GYh
    public void LIZIZ(JSONObject jSONObject) {
    }

    @Override // X.C1GY6
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public abstract AbstractC2338291GYe getNativeInfo();

    @Override // X.C1GY6
    public final String getBiz() {
        return this.LIZJ;
    }

    @Override // X.C1GY6
    public final C1549030qIs getContainerBase() {
        return this.LIZIZ;
    }

    @Override // X.C1GY6
    public final String getContainerType() {
        return this.LJ;
    }

    @Override // X.C1GY6
    public final String getEventType() {
        return this.LIZLLL;
    }

    @Override // X.C1GY6
    public final JSONObject getJsBase() {
        return this.LJFF;
    }

    @Override // X.C1GY6
    public final JSONObject getJsInfo() {
        return this.LJI;
    }

    @Override // X.C1GY6
    public final InterfaceC2338381GYn getNativeBase() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2338321GYh
    public boolean LIZ() {
        if (getNativeInfo() != null) {
            return getNativeInfo().LIZIZ;
        }
        return true;
    }

    @Override // X.InterfaceC2338321GYh
    public void reset() {
        if (getNativeInfo() != null) {
            getNativeInfo().LIZIZ();
        }
    }

    public final void LIZLLL(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.LJFF = new JSONObject();
            this.LJI = new JSONObject();
            C1GVX.LIZ(this.LJFF, jSONObject.optJSONObject("jsBase"));
            C1GVX.LIZ(this.LJI, jSONObject.optJSONObject("jsInfo"));
        }
    }

    public AbstractC2338001GXb(C2338051GXg c2338051GXg, String str, String str2) {
        String str3;
        this.LIZ = c2338051GXg;
        C1GXE c1gxe = C1GXE.LJIIIIZZ;
        SoftReference<WebView> softReference = c2338051GXg.LJIIIZ;
        C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL((softReference == null ? new SoftReference<>(null) : softReference).get());
        if (c1gxnLJIILIIL != null) {
            str3 = c1gxnLJIILIIL.LJIJJLI;
        } else {
            str3 = "";
        }
        this.LIZJ = str3;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
