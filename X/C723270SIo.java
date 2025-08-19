package X;

import Y.AObjectS155S0100000_17;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.BottomBarLocalPosition;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SIo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723270SIo extends AbsBottomBarItemConfig {
    public final ObjectContainer n;
    public final LifecycleOwner o;
    public final Lazy p;
    public final AObjectS155S0100000_17 q;

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIIIIZZ() {
        return "倒放";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIJ() {
        return R.drawable.__res_0x7f0825cd;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final String LJIILIIL() {
        return "倒放";
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final boolean LJIILL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final BottomBarLocalPosition LJIIJJI() {
        return BottomBarLocalPosition.REVERSE;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.n;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void LJI() {
        C722920SHf.LIZIZ(LJFF().f40(), "selected_track_slot_event").observe(this.o, this.q);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final int LJIIIZ() {
        return LJIILLIIL(LJFF().f40().getSelectedTrack(), LJFF().f40().getSelectedTrackSlot());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.bottombar.AbsBottomBarItemConfig
    public final void onClick(View view) throws Exception {
        LIZJ().fB0().LIZIZ((C724500SNh) this.p.getValue());
    }

    public final int LJIILLIIL(NLETrack nLETrack, NLETrackSlot nLETrackSlot) {
        NLETrackType nLETrackTypeLJIILJJIL;
        if (nLETrack == null) {
            if (nLETrackSlot == null) {
                return 2;
            }
            nLETrackTypeLJIILJJIL = null;
        } else {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrack);
        }
        if (nLETrackTypeLJIILJJIL != NLETrackType.VIDEO || nLETrackSlot == null || !C721520SBv.LJIILL(nLETrackSlot)) {
            return 2;
        }
        return 3;
    }

    public C723270SIo(LifecycleOwner lifecycleOwner, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.n = diContainer;
        this.o = lifecycleOwner;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(237));
        this.q = new AObjectS155S0100000_17(this, 25);
    }
}
