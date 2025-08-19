package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20322414Xb implements InterfaceC1913620zmv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    @Override // X.InterfaceC1913620zmv
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("poiId", this.LIZ);
            jSONObject.put("spuId", this.LIZIZ);
            jSONObject.put("bizCode", this.LIZJ);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.key7.goo35", "tmpar", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("poiId:");
        sb.append(this.LIZ);
        sb.append(" spuId:");
        sb.append(this.LIZIZ);
        sb.append(" bizCode:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20322414Xb) {
            C20322414Xb c20322414Xb = (C20322414Xb) obj;
            if (TextUtils.equals(this.LIZ, c20322414Xb.LIZ) && TextUtils.equals(this.LIZIZ, c20322414Xb.LIZIZ) && TextUtils.equals(this.LIZJ, c20322414Xb.LIZJ)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    public C20322414Xb(String poiId, String spuId, String str) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        this.LIZ = poiId;
        this.LIZIZ = spuId;
        this.LIZJ = str;
    }
}
