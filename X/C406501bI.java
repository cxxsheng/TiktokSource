package X;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.01bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C406501bI implements InterfaceC498001q3 {
    public String LIZ;
    public String LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ String LIZLLL;

    @Override // X.InterfaceC498001q3
    public final String getErrorMsg() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC498001q3
    public final String getStatus() {
        return this.LIZ;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final JSONObject toJSON() {
        return new JSONObject(convert());
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        String str;
        Pair[] pairArr = new Pair[2];
        if (this.LIZJ) {
            str = "success";
        } else {
            str = "error";
        }
        pairArr[0] = TuplesKt.to("status", str);
        pairArr[1] = TuplesKt.to("errorMsg", this.LIZLLL);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // X.InterfaceC498001q3
    public final void setErrorMsg(String str) {
        this.LIZIZ = str;
    }

    @Override // X.InterfaceC498001q3
    public final void setStatus(String str) {
        this.LIZ = str;
    }

    public C406501bI(boolean z, String str) {
        String str2;
        this.LIZJ = z;
        this.LIZLLL = str;
        if (z) {
            str2 = "success";
        } else {
            str2 = "error";
        }
        this.LIZ = str2;
        this.LIZIZ = str;
    }
}
