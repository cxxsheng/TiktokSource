package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307970BvU {
    public final /* synthetic */ AbstractC307990BvW LIZ;

    public C307970BvU(AbstractC307990BvW abstractC307990BvW) {
        this.LIZ = abstractC307990BvW;
    }

    public final <T> T LIZ(String key) {
        AbstractC307990BvW abstractC307990BvW;
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.LIZ.LIZ.get(key);
        if (t2 == null && (abstractC307990BvW = this.LIZ.LJFF) != null) {
            C307970BvU c307970BvU = abstractC307990BvW.LIZIZ;
            if (c307970BvU != null) {
                return (T) c307970BvU.LIZ(key);
            }
            return null;
        }
        return t2;
    }

    public final DataCenter LIZIZ(String key, Observer<KVData> observer) {
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.LIZ.LIZ;
        dataCenter.observe(key, observer);
        return dataCenter;
    }
}
