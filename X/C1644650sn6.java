package X;

import com.bytedance.android.livesdk.gift.platform.business.jsbridge.methods.AIWishGiftRoomScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644650sn6 implements C07VH {
    public final DataCenter a;
    public final CompositeDisposable b;
    public int c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
    }

    public final Number LIZ() {
        int iIntValue = 0;
        Integer num = (Integer) this.a.get("data_link_state", (String) 0);
        if (num != null) {
            iIntValue = num.intValue();
        }
        return Integer.valueOf(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJIIIZ(iIntValue));
    }

    public static Number LIZIZ() {
        IRoom iRoomK6;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            int i = C04PM.LIZ[iRoomK6.getStreamType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return AIWishGiftRoomScene.Unknown.getValue();
                            }
                            return AIWishGiftRoomScene.Media.getValue();
                        }
                        return AIWishGiftRoomScene.ScreenShot.getValue();
                    }
                    return AIWishGiftRoomScene.External.getValue();
                }
                return AIWishGiftRoomScene.Audio.getValue();
            }
            return AIWishGiftRoomScene.Video.getValue();
        }
        return AIWishGiftRoomScene.Unknown.getValue();
    }

    public C1644650sn6(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = new CompositeDisposable();
    }
}
