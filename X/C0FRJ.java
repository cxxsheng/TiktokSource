package X;

import Y.ACListenerS21S0200000_8;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideCardView;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM$afterGuideCardClose$1;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0FRJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRJ {
    public final MateListGuideCardView LIZ;
    public final C0FRO LIZIZ;
    public boolean LIZJ;
    public MateListGuideVM LIZLLL;

    public final void LIZ(MateListGuideVM mateListGuideVM) {
        MateListGuideCardView mateListGuideCardView;
        this.LIZLLL = mateListGuideVM;
        if (mateListGuideVM == null || this.LIZJ || (mateListGuideCardView = this.LIZ) == null) {
            return;
        }
        this.LIZJ = true;
        mateListGuideCardView.LIZ(mateListGuideVM.Zk1());
        boolean zYk1 = mateListGuideVM.Yk1();
        this.LIZIZ.LIZ(zYk1);
        if (zYk1) {
            mateListGuideVM.bl1("card rememberShowCount");
            mateListGuideVM.i.onNext(Unit.INSTANCE);
        }
        mateListGuideCardView.setOnGotItClick(new ACListenerS21S0200000_8(this, mateListGuideVM, 36));
        mateListGuideCardView.setOnCloseClick(new ACListenerS21S0200000_8(this, mateListGuideVM, 37));
        mateListGuideCardView.setOnAddMateClick(new ACListenerS21S0200000_8(this, mateListGuideVM, 38));
    }

    public final void LIZIZ(MateListGuideVM mateListGuideVM) {
        this.LIZIZ.LIZ(false);
        int guideShowWay = this.LIZIZ.getGuideShowWay();
        mateListGuideVM.b = true;
        mateListGuideVM.a = false;
        C0FRK c0frk = mateListGuideVM.g;
        c0frk.getClass();
        int i = C0FRK.LIZ().getInt(c0frk.LIZJ, 0) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0frk.LIZ);
        sb.append(", guide card remember close, ");
        sb.append(i);
        MateListUtils.LJFF(StringBuilderCache.release(sb));
        C0FRK.LIZ().storeInt(c0frk.LIZJ, i);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new MateListGuideVM$afterGuideCardClose$1(mateListGuideVM, guideShowWay, null), 3, null);
    }

    public C0FRJ(MateListGuideCardView mateListGuideCardView, C0FRO listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = mateListGuideCardView;
        this.LIZIZ = listener;
    }
}
