package X;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;

/* renamed from: X.0c5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1002730c5k implements InterfaceC994440bsN {
    public NearbyFeedStyle LIZ;

    @Override // X.InterfaceC994440bsN
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC994440bsN
    public final NearbyFeedStyle LJFF() {
        return this.LIZ;
    }

    public C1002730c5k() {
        Parcelable.Creator<NearbyFeedStyle> creator = NearbyFeedStyle.CREATOR;
    }

    @Override // X.InterfaceC994440bsN
    public final void LIZLLL(NearbyFeedStyle nearbyFeedStyle) {
        this.LIZ = nearbyFeedStyle;
    }
}
