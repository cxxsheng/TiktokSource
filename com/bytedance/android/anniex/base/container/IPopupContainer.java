package com.bytedance.android.anniex.base.container;

import X.AbstractC1539970q4G;
import X.InterfaceC1498490ozM;
import X.InterfaceC1498500ozN;
import X.InterfaceC1535680pxL;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;

/* loaded from: classes26.dex */
public interface IPopupContainer extends IContainer, InterfaceC1535680pxL, InterfaceC1498490ozM, InterfaceC1498500ozN {
    Dialog LIZIZ(Bundle bundle);

    void LIZLLL(boolean z);

    void LJFF(boolean z);

    void LJII(boolean z);

    void LJIIIZ(boolean z);

    Integer LJIIJJI();

    void LJIIL(AbstractC1539970q4G abstractC1539970q4G);

    void LJIILIIL(DialogFragment dialogFragment);

    void onDismiss(DialogInterface dialogInterface);

    void onShow(DialogInterface dialogInterface);

    void setPullDownClose(boolean z);

    void setPullDownHeight(int i);
}
