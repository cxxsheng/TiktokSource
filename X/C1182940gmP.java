package X;

import android.view.View;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182940gmP extends ViewModel implements InterfaceC1182970gmS {
    public static final /* synthetic */ int b = 0;
    public InterfaceC1182970gmS a;

    @Override // X.InterfaceC1182970gmS
    public final boolean isKiwiFruitMode() {
        InterfaceC1182970gmS interfaceC1182970gmS = this.a;
        if (interfaceC1182970gmS == null || !interfaceC1182970gmS.isKiwiFruitMode()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1182970gmS
    public final View getBottomSheetView(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        InterfaceC1182970gmS interfaceC1182970gmS = this.a;
        if (interfaceC1182970gmS != null) {
            return interfaceC1182970gmS.getBottomSheetView(root);
        }
        return null;
    }

    @Override // X.InterfaceC1182970gmS
    public final int getCustomFilterPanelOffset(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1182970gmS interfaceC1182970gmS = this.a;
        if (interfaceC1182970gmS != null) {
            return interfaceC1182970gmS.getCustomFilterPanelOffset(view);
        }
        return 0;
    }

    @Override // X.InterfaceC1182970gmS
    public final boolean isCustomPanY(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        InterfaceC1182970gmS interfaceC1182970gmS = this.a;
        if (interfaceC1182970gmS != null && interfaceC1182970gmS.isCustomPanY(view) && isKiwiFruitMode()) {
            return true;
        }
        return false;
    }
}
