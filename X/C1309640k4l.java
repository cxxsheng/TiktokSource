package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309640k4l {
    public Aweme LIZ;
    public Fragment LIZIZ;
    public MobParams LIZJ;
    public InterfaceC1309030k3m LIZLLL;

    public C1309640k4l() {
        this(0);
    }

    public /* synthetic */ C1309640k4l(int i) {
        this(null, null, MobParamsKt.getEMPTY_MOB_PARAMS(), null);
    }

    public C1309640k4l(Aweme aweme, Fragment fragment, MobParams mobParams, InterfaceC1309030k3m interfaceC1309030k3m) {
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = aweme;
        this.LIZIZ = fragment;
        this.LIZJ = mobParams;
        this.LIZLLL = interfaceC1309030k3m;
    }
}
