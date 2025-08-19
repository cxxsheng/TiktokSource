package X;

import com.ss.android.ugc.aweme.album.model.AvAlbumTab;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C672940QKz {
    public final List<AvAlbumTab> LIZ = new ArrayList();

    public final void LIZ(AvAlbumTab data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.LIZ).add(0, data);
    }

    public final int LIZJ(AvAlbumTab data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return ((ArrayList) this.LIZ).indexOf(data);
    }

    public final AvAlbumTab LIZIZ(int i) {
        if (i < ((ArrayList) this.LIZ).size()) {
            return (AvAlbumTab) ((ArrayList) this.LIZ).get(i);
        }
        return null;
    }

    public final boolean LIZLLL(AvAlbumTab data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (((ArrayList) this.LIZ).indexOf(data) != -1) {
            return true;
        }
        return false;
    }
}
