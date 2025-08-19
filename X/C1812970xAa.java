package X;

import X.C1812970xAa;
import X.C1820310xMQ;
import X.C1822360xPj;
import X.C1822620xQ9;
import android.content.Context;
import com.bytedance.android.xr.business.effect.panel.XRGameListPanel$effectInfoCallback$1;
import com.bytedance.android.xr.fusion.resource.XrEffectResourceManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812970xAa {
    public final Context LIZ;
    public final String LIZIZ;
    public final XrRoomInfo LIZJ;
    public final int LIZLLL;
    public Function0<Unit> LJ;
    public Function1<? super C1813080xAl, Unit> LJFF;
    public C904190ZSk LJI;
    public final C1812810xAK LJII;
    public final C1812990xAc LJIIIIZZ;
    public final XRGameListPanel$effectInfoCallback$1 LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0xAK] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0xAc] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.bytedance.android.xr.business.effect.panel.XRGameListPanel$effectInfoCallback$1] */
    public C1812970xAa(Context appActivity, XrRoomInfo xrRoomInfo, int i, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(appActivity, "appActivity");
        this.LIZ = appActivity;
        this.LIZIZ = "xsgame";
        this.LIZJ = xrRoomInfo;
        this.LIZLLL = i;
        this.LJ = function0;
        this.LJFF = function1;
        this.LJII = new InterfaceC1812530x9s() { // from class: X.0xAK
            @Override // X.InterfaceC1812530x9s
            public final void LIZ(C1813080xAl effectGameItem) {
                Intrinsics.checkNotNullParameter(effectGameItem, "effectGameItem");
                Function1<? super C1813080xAl, Unit> function12 = this.LIZ.LJFF;
                if (function12 != null) {
                    function12.invoke(effectGameItem);
                }
            }
        };
        this.LJIIIIZZ = new INetworkStateChangeCallback() { // from class: X.0xAc
            @Override // com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback
            public final void LIZ(INetworkStateChangeCallback.NetworkType type) {
                Intrinsics.checkNotNullParameter(type, "type");
                if (type == INetworkStateChangeCallback.NetworkType.MOBILE || type == INetworkStateChangeCallback.NetworkType.WIFI) {
                    C1823180xR3 c1823180xR3 = XrEffectResourceManager.LJ;
                    XrEffectResourceManager xrEffectResourceManagerLIZ = c1823180xR3.LIZ();
                    XRGameListPanel$effectInfoCallback$1 effectInfoCallback = this.a.LJIIIZ;
                    xrEffectResourceManagerLIZ.getClass();
                    Intrinsics.checkNotNullParameter(effectInfoCallback, "effectInfoCallback");
                    if (!xrEffectResourceManagerLIZ.LIZJ.contains(effectInfoCallback)) {
                        xrEffectResourceManagerLIZ.LIZJ.add(effectInfoCallback);
                    }
                    c1823180xR3.LIZ().LIZ(this.a.LIZIZ);
                    XQContextImpl.LJIIIIZZ().LJI(this);
                }
            }
        };
        this.LJIIIZ = new InterfaceC1813020xAf() { // from class: com.bytedance.android.xr.business.effect.panel.XRGameListPanel$effectInfoCallback$1
            @Override // X.InterfaceC1813020xAf
            public final void onFailed(String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                C1822620xQ9.LJ(new ALambdaS867S0100000_36(this.LIZ, 41));
            }

            @Override // X.InterfaceC1813020xAf
            public final void onSucceed(List<? extends Effect> effects) {
                Intrinsics.checkNotNullParameter(effects, "effects");
                synchronized (C1820310xMQ.LIZ) {
                    C1822360xPj.LJ(C1820310xMQ.LIZIZ, effects);
                }
                Function0<Unit> function02 = this.LIZ.LJ;
                if (function02 != null) {
                    function02.invoke();
                }
                C1822620xQ9.LJ(new ALambdaS561S0200000_36(this.LIZ, (C1812970xAa) effects, (List<? extends Effect>) 10));
            }
        };
    }
}
