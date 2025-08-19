package X;

import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.jedi.ext.adapter.JediListUpdateCallback;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328400CnL<T> {
    public final ListUpdateCallback LIZ;
    public final C324940Chl<T> LIZIZ;
    public int LIZJ;
    public List<? extends T> LIZLLL;

    public C328400CnL(JediListUpdateCallback mUpdateCallback, C324940Chl mConfig) {
        Intrinsics.checkNotNullParameter(mUpdateCallback, "mUpdateCallback");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        this.LIZ = mUpdateCallback;
        this.LIZIZ = mConfig;
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    }
}
