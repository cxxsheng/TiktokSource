package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC312010C4u {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final CompositeDisposable LIZJ;

    public void LIZJ() {
    }

    public final boolean LIZIZ() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.LIZIZ, false);
    }

    public void LIZLLL() {
        this.LIZJ.clear();
    }

    public final IRoom LIZ() {
        IRoom iRoomSafeRoom;
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter == null || (iRoomSafeRoom = DataCenterMiddlewareExKt.safeRoom(dataCenter)) == null) {
            return DataCenterMiddlewareExKt.getEMPTY_IROOM();
        }
        return iRoomSafeRoom;
    }

    public final void LJ(C0C3W c0c3w, JsonObject jsonObject) {
        C312020C4v.LIZ(c0c3w, jsonObject);
    }

    public final void LJFF(C0C3W c0c3w, String str) {
        C312020C4v.LIZIZ(c0c3w, str);
    }

    public AbstractC312010C4u(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = new CompositeDisposable();
    }
}
