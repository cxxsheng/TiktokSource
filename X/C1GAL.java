package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import org.json.JSONException;

/* renamed from: X.1GAL, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GAL implements C1A0U {
    public final /* synthetic */ C1GAH LIZ;
    public final /* synthetic */ int LIZIZ;

    @Override // X.C1A0U
    public final void LIZIZ() throws JSONException {
        C1G59.LIZLLL(C418520GMl.LIZIZ, "BaseEffectHandler", "getLocationAsynchronously::onLocationError");
        this.LIZ.LIZLLL(null, true, true, this.LIZIZ);
    }

    @Override // X.C1A0U
    public final void LIZ(AVLocationBundle aVLocationBundle) throws JSONException {
        Double dValueOf;
        this.LIZ.f = aVLocationBundle;
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLocationAsynchronously::onLocationSuccess, lat=");
        AVLocationBundle aVLocationBundle2 = this.LIZ.f;
        Double dValueOf2 = null;
        if (aVLocationBundle2 != null) {
            dValueOf = Double.valueOf(aVLocationBundle2.getLatitude());
        } else {
            dValueOf = null;
        }
        sb.append(dValueOf);
        sb.append(", lng=");
        AVLocationBundle aVLocationBundle3 = this.LIZ.f;
        if (aVLocationBundle3 != null) {
            dValueOf2 = Double.valueOf(aVLocationBundle3.getLongitude());
        }
        sb.append(dValueOf2);
        C1G59.LIZLLL(c418520GMl, "BaseEffectHandler", StringBuilderCache.release(sb));
        C1GAH c1gah = this.LIZ;
        c1gah.LIZLLL(c1gah.f, true, true, this.LIZIZ);
    }

    public C1GAL(C1GAH c1gah, int i) {
        this.LIZ = c1gah;
        this.LIZIZ = i;
    }
}
