package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.AudienceMoreDialogManagerService;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.079f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18576079f implements C078M {
    public final /* synthetic */ AudienceMoreDialogManagerService LIZ;

    @Override // X.C078M
    public final void onFailed(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.C078M
    public final void LIZ() {
        this.LIZ.LJI("control");
    }

    @Override // X.C078M
    public final void LIZIZ() {
        this.LIZ.LJFF();
    }

    @Override // X.C078M
    public final boolean isShowing() {
        CommonStandardBottomDialog commonStandardBottomDialog = this.LIZ.LJ;
        if (commonStandardBottomDialog == null || !commonStandardBottomDialog.isShowing()) {
            return false;
        }
        return true;
    }

    public C18576079f(AudienceMoreDialogManagerService audienceMoreDialogManagerService) {
        this.LIZ = audienceMoreDialogManagerService;
    }
}
