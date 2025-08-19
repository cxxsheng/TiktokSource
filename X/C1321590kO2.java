package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.PhotoTemplate;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1321590kO2 extends AbstractC1321560kNz {

    @SerializedName("props")
    public List<PhotoTemplate> LIZIZ;

    @Override // X.AbstractC1321560kNz
    public final List<InterfaceC1344270kyc> LIZ() {
        if (this.LIZIZ == null) {
            return null;
        }
        return new ArrayList(this.LIZIZ);
    }
}
