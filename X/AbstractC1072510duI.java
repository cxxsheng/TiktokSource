package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pinch.experiment.JXPinchLayoutExitOpt;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1072510duI {
    public final View a;
    public C1658270t94 b;
    public VideoPinchUtil c;
    public final ViewGroup d;
    public final Context e;
    public C1658410t9I f;
    public InterfaceC1658360t9D g;
    public Aweme h;
    public String i;
    public boolean j;

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public boolean LJIILIIL() {
        return true;
    }

    public void LJIILJJIL() {
    }

    public void LJIILL() {
    }

    public void LJIILLIIL() {
    }

    public AbstractC1072510duI(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.container);
        this.e = rootView.getContext();
    }

    public void LJIIJ(C1658270t94 c1658270t94, VideoPinchUtil videoPinchUtil) {
        boolean z;
        this.b = c1658270t94;
        this.c = videoPinchUtil;
        this.h = c1658270t94.LJII;
        this.i = c1658270t94.LJ;
        if (!LJIILIIL()) {
            return;
        }
        if (((Number) JXPinchLayoutExitOpt.LIZ.getValue()).intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        C1658410t9I c1658410t9I = null;
        if (z) {
            if (this.f == null) {
                IPinchViewModel pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(c1658270t94.LIZ, c1658270t94.LJ);
                if (pinchViewModel instanceof C1658410t9I) {
                    c1658410t9I = (C1658410t9I) pinchViewModel;
                }
                this.f = c1658410t9I;
            }
        } else {
            IPinchViewModel pinchViewModel2 = FeedPinchService.INSTANCE.getPinchViewModel(c1658270t94.LIZ, c1658270t94.LJ);
            if (pinchViewModel2 instanceof C1658410t9I) {
                c1658410t9I = (C1658410t9I) pinchViewModel2;
            }
            this.f = c1658410t9I;
        }
        this.g = FeedPinchService.INSTANCE.getPinchItemViewModel(c1658270t94.LIZIZ);
        LJIILJJIL();
        if (!this.j) {
            LJIIL();
            this.j = true;
        }
        LJIIJJI();
    }
}
