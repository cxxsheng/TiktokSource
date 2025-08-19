package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207461160a {
    public final WeakReference<FragmentActivity> LIZ;
    public final PoiBundle LIZIZ;
    public final PoiDetail LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public WeakReference<View> LJFF;
    public WeakReference<View> LJI;
    public boolean LJII;

    public final FragmentActivity LIZ() {
        return this.LIZ.get();
    }

    public C207461160a(WeakReference<FragmentActivity> activityWr, PoiBundle poiBundle, PoiDetail poiDetail, String str) {
        Intrinsics.checkNotNullParameter(activityWr, "activityWr");
        this.LIZ = activityWr;
        this.LIZIZ = poiBundle;
        this.LIZJ = poiDetail;
        this.LIZLLL = str;
    }
}
