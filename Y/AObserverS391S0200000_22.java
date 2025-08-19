package Y;

import X.C0ZP4;
import X.C908180ZdF;
import X.C943820aYj;
import X.InterfaceC943840aYl;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.xelement.live.LynxLiveLight;
import com.bytedance.scene.Scene;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class AObserverS391S0200000_22 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS391S0200000_22 aObserverS391S0200000_22, Object obj) {
        if (((C908180ZdF) aObserverS391S0200000_22.l1).a.compareAndSet(true, false)) {
            ((Observer) aObserverS391S0200000_22.l0).onChanged(obj);
        }
    }

    public static final void onChanged$0(AObserverS391S0200000_22 aObserverS391S0200000_22, Object obj) {
        boolean z;
        InterfaceC943840aYl playerView = (InterfaceC943840aYl) aObserverS391S0200000_22.l0;
        C943820aYj this$0 = (C943820aYj) aObserverS391S0200000_22.l1;
        C0ZP4 c0zp4 = (C0ZP4) obj;
        Intrinsics.checkNotNullParameter(playerView, "$playerView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ILivePlayerClient iLivePlayerClientLIZLLL = playerView.LIZLLL();
        if (iLivePlayerClientLIZLLL != null && iLivePlayerClientLIZLLL.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(c0zp4, C0ZP4.LIZIZ)) {
            LynxLiveLight lynxLiveLight = this$0.LIZIZ;
            if (lynxLiveLight != null) {
                lynxLiveLight.sendCustomEvents("scenechanged", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, "LiveRoom"), TuplesKt.to("isPlaying", Boolean.valueOf(z))));
                return;
            }
            return;
        }
        LynxLiveLight lynxLiveLight2 = this$0.LIZIZ;
        if (lynxLiveLight2 == null) {
            return;
        }
        lynxLiveLight2.sendCustomEvents("scenechanged", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, c0zp4.LIZ()), TuplesKt.to("isPlaying", Boolean.valueOf(z))));
    }

    public AObserverS391S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
