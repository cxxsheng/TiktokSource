package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import cn.everphohto.template_base.textedit.view.PlayerTextEditExtraView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378250lrQ {
    public PlayerTextEditExtraView LIZ;
    public InputMethodManager LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public C1113820eyv LJ;
    public C1378270lrS LJFF;

    public final void LIZIZ() {
        PlayerTextEditExtraView playerTextEditExtraView = this.LIZ;
        if (playerTextEditExtraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
            playerTextEditExtraView = null;
        }
        playerTextEditExtraView.LIZJ(false);
    }

    public final void LIZ(boolean z) {
        int i;
        PlayerTextEditExtraView playerTextEditExtraView = this.LIZ;
        View view = null;
        if (playerTextEditExtraView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerTextEditExtraView");
            playerTextEditExtraView = null;
        }
        View view2 = playerTextEditExtraView.d;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playStatusView");
        } else {
            view = view2;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
