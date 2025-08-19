package X;

import Y.AObjectS155S0100000_17;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.core.api.CommitLevel;
import com.ss.ugc.android.editor.core.handler.real.BaseNLEHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722950SHi extends BaseNLEHandler implements InterfaceC723050SHs {
    public NLETrackSlot g;
    public NLETrackSlot h;
    public final long i;

    @Override // X.InterfaceC723050SHs
    public final NLETrackSlot LIZLLL() {
        return this.h;
    }

    @Override // X.InterfaceC723050SHs
    public final NLETrackSlot LJJIZ() {
        return this.g;
    }

    public final long LJJLIIIJJI() {
        long duration;
        NLETrackSlot nLETrackSlot = this.g;
        if (nLETrackSlot != null && this.h != null) {
            Intrinsics.checkNotNull(nLETrackSlot);
            long duration2 = nLETrackSlot.getDuration();
            NLETrackSlot nLETrackSlot2 = this.h;
            Intrinsics.checkNotNull(nLETrackSlot2);
            if (duration2 > nLETrackSlot2.getDuration()) {
                NLETrackSlot nLETrackSlot3 = this.h;
                Intrinsics.checkNotNull(nLETrackSlot3);
                duration = nLETrackSlot3.getDuration() / 2;
            } else {
                NLETrackSlot nLETrackSlot4 = this.g;
                Intrinsics.checkNotNull(nLETrackSlot4);
                duration = nLETrackSlot4.getDuration() / 2;
            }
            long j = this.i;
            if (duration > j) {
                return j;
            }
            return duration;
        }
        return 0L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C722950SHi(C0SHZ editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        MutableLiveData mutableLiveDataLIZIZ = C722920SHf.LIZIZ(editorContext, "transition_track_slot_click_event");
        LifecycleOwner lifecycleOwner = editorContext.getLifecycleOwner();
        mutableLiveDataLIZIZ.observe(lifecycleOwner == null ? editorContext.getActivity() : lifecycleOwner, new AObjectS155S0100000_17(this, 217));
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.toMicros(1000L);
        timeUnit.toMicros(100L);
        this.i = timeUnit.toMicros(5000L);
    }

    @Override // X.InterfaceC723050SHs
    public final void LJI(long j) {
        long j2;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        this.a.getMainTrack();
        NLETrackSlot nLETrackSlot = this.g;
        if (nLETrackSlot != null) {
            long jLIZLLL = nLETrackSlot.LIZLLL();
            NLETrackSlot nLETrackSlot2 = this.g;
            if (nLETrackSlot2 != null && (nLESegmentTransitionLJJJLL = nLETrackSlot2.LJJJLL()) != null && nLESegmentTransitionLJJJLL.LIZJ()) {
                j2 = j;
            } else {
                j2 = j / 2;
            }
            long j3 = jLIZLLL - j2;
            this.f.LJI(j3, j3 + j, true);
        }
    }

    @Override // X.InterfaceC723050SHs
    public final void LJJJJLL(long j, CommitLevel commitLevel) {
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        NLETrackSlot nLETrackSlot = this.g;
        if (nLETrackSlot != null && (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) != null) {
            nLESegmentTransitionLJJJLL.LJI(j);
            this.a.getMainTrack().LJLJJI();
            if (nLESegmentTransitionLJJJLL.LIZJ()) {
                C0SB1.LJ(LJJIIJZLJL());
            }
            LJJL(commitLevel, null);
        }
    }

    @Override // X.InterfaceC723050SHs
    public final void LJJJJJL(C722960SHj param, CommitLevel commitLevel) {
        NLETrackSlot nLETrackSlot;
        NLESegmentTransition nLESegmentTransition;
        Intrinsics.checkNotNullParameter(param, "param");
        NLETrackSlot nLETrackSlot2 = this.g;
        if (nLETrackSlot2 != null) {
            if (TextUtils.isEmpty(param.LIZJ)) {
                nLESegmentTransition = null;
            } else {
                nLESegmentTransition = new NLESegmentTransition();
                nLESegmentTransition.LJI(param.LIZLLL);
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILJJIL(param.LIZJ);
                nLESegmentTransition.LJ(nLEResourceNode);
                nLESegmentTransition.LJFF(param.LJ);
                if (param.LJ) {
                    C0SB1.LJ(LJJIIJZLJL());
                }
                nLESegmentTransition.setExtra("transition_position", String.valueOf(param.LIZIZ));
                nLESegmentTransition.setExtra("transition_tab", param.LIZ);
                nLESegmentTransition.setExtra("transition_max_duration", String.valueOf(LJJLIIIJJI()));
                String str = param.LJI;
                if (str != null) {
                    nLESegmentTransition.setExtra("transition_name", str);
                }
            }
            nLETrackSlot2.LJJZZIII(nLESegmentTransition);
        }
        String str2 = param.LJFF;
        if (str2 != null && (nLETrackSlot = this.g) != null) {
            nLETrackSlot.setExtra("slot_extra_transition_effect_id", str2);
        }
        this.a.getMainTrack().LJLJJI();
        LJJL(commitLevel, null);
    }

    @Override // X.InterfaceC723050SHs
    public final void LJIILJJIL(C722960SHj param, CommitLevel commitLevel) {
        Intrinsics.checkNotNullParameter(param, "param");
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = this.a.getMainTrack().LJJLIIJ();
        if (arrayListLJJLIIJ.size() <= 1) {
            return;
        }
        Intrinsics.checkNotNull(arrayListLJJLIIJ);
        Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
        int i = 0;
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            NLETrackSlot nLETrackSlot = next;
            if (i != arrayListLJJLIIJ.size() - 1) {
                if (param.LIZJ.length() == 0) {
                    nLETrackSlot.LJJZZIII(null);
                } else {
                    NLESegmentTransition nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL();
                    if (nLESegmentTransitionLJJJLL == null) {
                        nLESegmentTransitionLJJJLL = new NLESegmentTransition();
                    }
                    nLESegmentTransitionLJJJLL.LJI(param.LIZLLL);
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIILJJIL(param.LIZJ);
                    nLESegmentTransitionLJJJLL.LJ(nLEResourceNode);
                    nLESegmentTransitionLJJJLL.LJFF(param.LJ);
                    if (param.LJ) {
                        C0SB1.LJ(LJJIIJZLJL());
                    }
                    nLESegmentTransitionLJJJLL.setExtra("transition_tab", param.LIZ);
                    nLESegmentTransitionLJJJLL.setExtra("transition_position", String.valueOf(param.LIZIZ));
                    nLESegmentTransitionLJJJLL.setExtra("transition_max_duration", String.valueOf(LJJLIIIJJI()));
                    String str = param.LJI;
                    if (str != null && str.length() != 0) {
                        nLESegmentTransitionLJJJLL.setExtra("transition_name", param.LJI);
                    }
                    nLETrackSlot.LJJZZIII(nLESegmentTransitionLJJJLL);
                }
            }
            i = i2;
        }
        this.a.getMainTrack().LJLJJI();
        LJJL(commitLevel, null);
    }
}
