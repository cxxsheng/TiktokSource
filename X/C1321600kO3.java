package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.Props;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kO3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321600kO3 extends AbstractC1321560kNz {

    @SerializedName("props")
    public List<Props> LIZIZ;

    @Override // X.AbstractC1321560kNz
    public final List<InterfaceC1344270kyc> LIZ() {
        if (this.LIZIZ == null) {
            return null;
        }
        return new ArrayList(this.LIZIZ);
    }
}
