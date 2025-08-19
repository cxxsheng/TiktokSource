package X;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* renamed from: X.099G, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C099G {
    public String LIZ = "";
    public final List<MyMediaModel> LIZIZ = new ArrayList();
    public final List<MyMediaModel> LIZJ = new ArrayList();
    public final List<MyMediaModel> LIZLLL = new ArrayList();
    public List<MyMediaModel> LJ = new ArrayList();

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final int LIZ() {
        return ((ArrayList) this.LIZJ).size() + ((ArrayList) this.LIZLLL).size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C099G.class == obj.getClass()) {
            return Objects.equals(this.LIZ, ((C099G) obj).LIZ);
        }
        return false;
    }
}
