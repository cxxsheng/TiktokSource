package X;

import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "首页框架历史事件", replaceWith = @ReplaceWith(expression = "IPageVisibilityChanged", imports = {}))
/* renamed from: X.0i3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1231840i3H {
    void LJIIIIZZ(Integer num);

    void LJIIJ(Integer num);

    void handlePageResume(boolean z);

    void handlePageStop(boolean z);
}
