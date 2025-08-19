package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;

/* renamed from: X.0LDv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543680LDv extends C0LE0 {

    @SerializedName("poi_id")
    public final String LJIIIZ;
    public PoiStruct LJIIJ;

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    @Override // X.C0LE0
    public final boolean LIZ() {
        return !TextUtils.isEmpty(this.LJIIIZ);
    }

    public final boolean LIZIZ() {
        String str;
        PoiStruct poiStruct = this.LJIIJ;
        if (poiStruct == null || (str = poiStruct.poiName) == null || str.length() <= 0) {
            return false;
        }
        return true;
    }
}
