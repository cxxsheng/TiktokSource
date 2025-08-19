package com.bytedance.android.annie.service.dialog;

import X.InterfaceC646602Xl;
import com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog;
import java.util.Map;

/* loaded from: classes26.dex */
public interface IAnnieDialogService extends InterfaceC646602Xl {
    Integer LJJLIIIIJ(Map<String, ? extends Object> map);

    ILiveAnnieXDialog getIAnnieXLiveDialog();

    void onDismissDialogEvent();

    void onShowDialogEvent(float f);
}
