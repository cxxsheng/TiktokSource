package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.widget.ScrollState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SP5, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SP5 {
    public final Function1<TrackPanel, Unit> LIZ;
    public final Function1<View, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function1<Integer, Unit> LJ;
    public final Function0<C0SSF> LJFF;
    public final Function2<String, Map<String, String>, Unit> LJI;
    public final Function2<String, Boolean, Unit> LJII;
    public final Function5<String, Boolean, Integer, Integer, Integer, Unit> LJIIIIZZ;
    public final Function2<String, Boolean, Unit> LJIIIZ;
    public final Function3<ScrollState, Integer, Integer, Unit> LJIIJ;
    public final Function1<NLETrackSlot, Unit> LJIIJJI;
    public final Function1<Integer, ViewGroup> LJIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0SP5(Function1<? super TrackPanel, Unit> onUIInitFinish, Function1<? super View, Unit> onClickNullAudioTrack, Function0<Unit> onAudioSlotDragBegin, Function0<Unit> onAudioSlotDragEnd, Function1<? super Integer, Unit> onFingerScrollStopAccessibility, Function0<? extends C0SSF> onLegacyLogicCall, Function2<? super String, ? super Map<String, String>, Unit> sendMob, Function2<? super String, ? super Boolean, Unit> onTrackClipStart, Function5<? super String, ? super Boolean, ? super Integer, ? super Integer, ? super Integer, Unit> onTrackClipping, Function2<? super String, ? super Boolean, Unit> onTrackClipEnd, Function3<? super ScrollState, ? super Integer, ? super Integer, Unit> scrollStateListener, Function1<? super NLETrackSlot, Unit> onAudioCollectionTrackClick, Function1<? super Integer, ? extends ViewGroup> onGetCacheView) {
        Intrinsics.checkNotNullParameter(onUIInitFinish, "onUIInitFinish");
        Intrinsics.checkNotNullParameter(onClickNullAudioTrack, "onClickNullAudioTrack");
        Intrinsics.checkNotNullParameter(onAudioSlotDragBegin, "onAudioSlotDragBegin");
        Intrinsics.checkNotNullParameter(onAudioSlotDragEnd, "onAudioSlotDragEnd");
        Intrinsics.checkNotNullParameter(onFingerScrollStopAccessibility, "onFingerScrollStopAccessibility");
        Intrinsics.checkNotNullParameter(onLegacyLogicCall, "onLegacyLogicCall");
        Intrinsics.checkNotNullParameter(sendMob, "sendMob");
        Intrinsics.checkNotNullParameter(onTrackClipStart, "onTrackClipStart");
        Intrinsics.checkNotNullParameter(onTrackClipping, "onTrackClipping");
        Intrinsics.checkNotNullParameter(onTrackClipEnd, "onTrackClipEnd");
        Intrinsics.checkNotNullParameter(scrollStateListener, "scrollStateListener");
        Intrinsics.checkNotNullParameter(onAudioCollectionTrackClick, "onAudioCollectionTrackClick");
        Intrinsics.checkNotNullParameter(onGetCacheView, "onGetCacheView");
        this.LIZ = onUIInitFinish;
        this.LIZIZ = onClickNullAudioTrack;
        this.LIZJ = onAudioSlotDragBegin;
        this.LIZLLL = onAudioSlotDragEnd;
        this.LJ = onFingerScrollStopAccessibility;
        this.LJFF = onLegacyLogicCall;
        this.LJI = sendMob;
        this.LJII = onTrackClipStart;
        this.LJIIIIZZ = onTrackClipping;
        this.LJIIIZ = onTrackClipEnd;
        this.LJIIJ = scrollStateListener;
        this.LJIIJJI = onAudioCollectionTrackClick;
        this.LJIIL = onGetCacheView;
    }
}
