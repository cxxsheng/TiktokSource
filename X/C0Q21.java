package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q21, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0Q21 {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final C0Q2G LIZJ;
    public final CompositeDisposable LIZLLL;

    public void LIZIZ() {
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public void LIZJ() {
        this.LIZLLL.clear();
    }

    public final IRoom LIZ() {
        IRoom iRoomLJIILL;
        C0Q2G c0q2g = this.LIZJ;
        if (c0q2g == null || (iRoomLJIILL = c0q2g.LJIILL()) == null) {
            return DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        return iRoomLJIILL;
    }

    public final void LJFF(C0C3W c0c3w, JsonObject jsonObject) {
        C312020C4v.LIZ(c0c3w, jsonObject);
    }

    public final void LJI(C0C3W c0c3w, String str) {
        C312020C4v.LIZIZ(c0c3w, str);
    }

    public C0Q21(Context context, DataCenter feedDataCenter, C0Q2G feedInfoProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedDataCenter, "feedDataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        this.LIZ = context;
        this.LIZIZ = feedDataCenter;
        this.LIZJ = feedInfoProvider;
        this.LIZLLL = new CompositeDisposable();
    }
}
