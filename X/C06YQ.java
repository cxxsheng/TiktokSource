package X;

import O.O;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06YQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YQ {
    public final PlayerViewControl.KEY LIZ;
    public final InterfaceC1668106Yi LIZIZ;
    public final View LIZJ;
    public final PlayerViewControl.Type LIZLLL;
    public final PlayerViewControl.Style LJ;
    public final float LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public final NextLiveData<Integer> LJIILJJIL;

    public final void LIZ() {
        try {
            Integer value = this.LJIILJJIL.getValue();
            if (value != null && value.intValue() == 1) {
                return;
            }
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.LIZJ, iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            this.LJIIJ = i2;
            this.LJIIJJI = i;
            this.LJIIL = i + this.LIZJ.getWidth();
            this.LJIIIZ = i2 + this.LIZJ.getHeight();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vsp.mo.vsp5", "refvpos", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("VSPlayerViewControlItem", O.C("refreshViewPosition:error for", this.LIZ.name()), e);
        }
    }

    public C06YQ(float f, View container, InterfaceC1668106Yi interfaceC1668106Yi, PlayerViewControl.KEY key, PlayerViewControl.Style style, PlayerViewControl.Type type, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = key;
        this.LIZIZ = interfaceC1668106Yi;
        this.LIZJ = container;
        this.LIZLLL = type;
        this.LJ = style;
        this.LJFF = f;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        this.LJIILJJIL = nextLiveData;
        LIZ();
    }
}
