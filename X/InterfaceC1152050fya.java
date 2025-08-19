package X;

import android.os.Bundle;
import com.bytedance.ug.sdk.luckycat.impl.lynx.CloseType;
import com.bytedance.ug.sdk.luckycat.impl.model.PageLoadReason;

/* renamed from: X.0fya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1152050fya {
    void close(CloseType closeType);

    boolean enableAutoRetry();

    String getContainerID();

    String getCurrentUrl();

    Bundle getExtra();

    InterfaceC1155450g44 getLuckyCatView();

    String getSchema();

    C1157710g7i getViewPageHook();

    boolean isDebug();

    boolean isPageVisible();

    boolean isTab();

    boolean isThisFragmentSelected();

    void loadUrl(PageLoadReason pageLoadReason);

    void onPageReady(boolean z);
}
