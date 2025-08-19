package X;

import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.performance.PreloadSceneConfigId;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRC, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRC {
    public final PreloadSceneConfigId LIZ;
    public final List<Integer> LIZIZ;
    public final Function0<ViewGroup> LIZJ;
    public final int LIZLLL;
    public final Function0<LifecycleOwner> LJ;

    public C0SRC(PreloadSceneConfigId id, List preloadLayoutIds, Function0 sceneParent, Function0 lifecycleOwner) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(preloadLayoutIds, "preloadLayoutIds");
        Intrinsics.checkNotNullParameter(sceneParent, "sceneParent");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = id;
        this.LIZIZ = preloadLayoutIds;
        this.LIZJ = sceneParent;
        this.LIZLLL = 1;
        this.LJ = lifecycleOwner;
    }
}
