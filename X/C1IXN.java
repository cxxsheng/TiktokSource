package X;

import android.app.Dialog;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastMatchRoomLandScapeAnimCallback;
import com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXN, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IXN implements IMatchRoomLandScapeAnimCallback {
    public ILiveCastMatchRoomLandScapeAnimCallback LIZ;

    @Override // com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback
    public final void dismissDialog() {
        this.LIZ.dismissDialog();
    }

    public C1IXN(ILiveCastMatchRoomLandScapeAnimCallback callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = callBack;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.IMatchRoomLandScapeAnimCallback
    public final void showDialog(Integer num, Dialog dialog) {
        this.LIZ.showDialog(num, dialog);
    }
}
