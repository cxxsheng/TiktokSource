package X;

import com.bytedance.locallife.poi.fragment.PoiDetailBizContainerFragment;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909210zfo<T extends PoiDetailBizContainerFragment> {
    public final String LIZ;
    public final Function2<PoiBundle, String, T> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1909210zfo(String className, Function2<? super PoiBundle, ? super String, ? extends T> getIns) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(getIns, "getIns");
        this.LIZ = className;
        this.LIZIZ = getIns;
    }
}
