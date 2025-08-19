package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import java.util.List;

/* renamed from: X.079h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC18578079h {
    void addTempAreaStateIcon(ExtendedToolbarButton.NetworkIcon networkIcon);

    void onUnload();

    void refreshTempAreaState(List<? extends ExtendedToolbarButton.NetworkIcon> list);

    void reloadTempStateArea();

    void removeTempAreaStateIcon(String str);

    void setTempAreaStateMaxCount(long j);

    void updateTempAreaStateIcon(long j, String str, String str2, String str3);
}
