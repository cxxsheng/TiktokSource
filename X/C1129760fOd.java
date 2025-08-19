package X;

import com.ss.android.ugc.pendant.IPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.presenter.BasePendantPresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1129760fOd {
    public String a = "";

    public final BasePendantPresenter LJJI() {
        IPendant iPendantLIZ = PendantFactoryImpl.LJII().LIZ(this.a);
        if (iPendantLIZ instanceof BasePendantPresenter) {
            return (BasePendantPresenter) iPendantLIZ;
        }
        return null;
    }

    public final void setKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = key;
    }
}
