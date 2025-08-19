package X;

import com.ss.android.ugc.aweme.music.model.MusicDetailAwemeModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kmX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336780kmX implements InterfaceC1336850kme {
    public final MusicDetailAwemeModel LIZ;

    @Override // X.InterfaceC1336850kme
    public final MusicDetailAwemeModel LIZ() {
        return C1336830kmc.LIZ(this);
    }

    public final int hashCode() {
        if (!C1336870kmg.LIZ.LIZLLL()) {
            return super.hashCode();
        }
        return this.LIZ.hashCode();
    }

    public C1336780kmX(MusicDetailAwemeModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (!C1336870kmg.LIZ.LIZLLL()) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1336780kmX.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.music.presenter.MusicDetailFeedCard.FeedCard");
        return Intrinsics.areEqual(this.LIZ.LIZ().getAid(), ((C1336780kmX) obj).LIZ.LIZ().getAid());
    }
}
