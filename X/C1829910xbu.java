package X;

import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.view.render.controller.recyclerview.LaunchListFixHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829910xbu<T> {
    public final LaunchListFixHelper LIZ;
    public List<? extends T> LIZIZ;
    public List<? extends T> LIZJ;
    public final ListUpdateCallback LIZLLL;
    public final AsyncDifferConfig<T> LJ;

    public C1829910xbu(YaTaInstance yaTaInstance, RecyclerView.Adapter adapter, C1829880xbr c1829880xbr) {
        AdapterListUpdateCallback adapterListUpdateCallback = new AdapterListUpdateCallback(adapter);
        AsyncDifferConfig<T> asyncDifferConfigBuild = new AsyncDifferConfig.Builder(c1829880xbr).build();
        Intrinsics.checkExpressionValueIsNotNull(asyncDifferConfigBuild, "AsyncDifferConfig.Builder<T>(diffCallback).build()");
        this.LIZLLL = adapterListUpdateCallback;
        this.LJ = asyncDifferConfigBuild;
        this.LIZ = new LaunchListFixHelper(yaTaInstance);
        this.LIZJ = CollectionsKt__CollectionsKt.emptyList();
    }
}
