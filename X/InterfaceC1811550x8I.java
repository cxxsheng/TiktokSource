package X;

import android.view.View;
import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0x8I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1811550x8I {
    void LIZ(int i);

    C1811890x8q LIZIZ();

    boolean LIZJ();

    void LIZLLL();

    void LJ();

    void LJFF();

    void LJI();

    void LJII(boolean z);

    void LJIIIIZZ(Function0<Unit> function0);

    void LJIIIZ();

    void LJIIJ();

    void LJIIJJI(boolean z);

    void LJIIL();

    void LJIILIIL();

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL();

    void LJIIZILJ();

    View getMicrophoneViewExternal();

    void onActivityInfoChanged(IXrtcHostFeedShareComponent.XrTogetherFeedActivityInfo xrTogetherFeedActivityInfo, IXrtcHostFeedShareComponent.XrTogetherFeedActivityCallback xrTogetherFeedActivityCallback);

    void onEnterCleanModeEvent(boolean z);

    void onFeedShareDebugInfoShow(String str);

    void onInitRoomABAbility(FeedShareRoomABInfo feedShareRoomABInfo);
}
