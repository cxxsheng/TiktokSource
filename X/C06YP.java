package X;

import O.O;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.visibilitycontrol.LiveVisibilityControl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06YP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YP {
    public final LiveVisibilityControl.KEY LIZ;
    public final C06YO LIZIZ;
    public final View LIZJ;
    public final LiveVisibilityControl.Type LIZLLL;
    public final LiveVisibilityControl.Style LJ;
    public final float LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public final NextLiveData<Integer> LJIILIIL;

    public final void LIZ() {
        try {
            Integer value = this.LJIILIIL.getValue();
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.r.api.vis24.liv555", "refvpos", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("VSPlayerViewControlItem", O.C("refreshViewPosition:error for", this.LIZ.name()), e);
        }
    }

    public C06YP(LiveVisibilityControl.KEY key, LiveVisibilityControl.Type type, LiveVisibilityControl.Style style, View container, float f, boolean z, boolean z2, C06YO c06yo, boolean z3) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = key;
        this.LIZIZ = c06yo;
        this.LIZJ = container;
        this.LIZLLL = type;
        this.LJ = style;
        this.LJFF = f;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        this.LJIILIIL = nextLiveData;
        LIZ();
    }
}
