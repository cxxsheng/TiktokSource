package X;

import android.content.Context;
import android.os.Bundle;
import kotlin.Deprecated;

/* renamed from: X.0AsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC280620AsT {
    @Deprecated(message = "只有 Lite 在用 未来将废弃，请使用 injectAccount() 完成")
    void LIZLLL();

    void LJ();

    @Deprecated(message = "只有 游戏 在用 未来将废弃，请使用 injectAccount() 完成")
    void LJFF();

    boolean LJI(Context context, String str);

    int appId();

    String appName();

    Context applicationContext();

    void enableSlideUpDown();

    void getALog();

    C0HOH getHostNetwork();

    void hostUserIdentifier();

    void isLocalTestChannel();

    void isUseSurfaceView();

    void showProgressDelay();

    void startLive(Context context, long j, Bundle bundle);

    void totalProgressLengthInMillis();
}
