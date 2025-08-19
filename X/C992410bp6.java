package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondGlobalReportParams;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992410bp6 {
    public final LifecycleOwner LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public Fragment LJ;

    @SerializedName("diamond")
    public List<? extends NearbyDiamondCell> LJFF;
    public List<? extends NearbyDiamondLynxCard> LJI;
    public String LJII;
    public NearbyDiamondGlobalReportParams LJIIIIZZ;

    public final void LIZ(List<? extends NearbyDiamondCell> list) {
        this.LJFF = list;
    }

    public C992410bp6(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
    }
}
