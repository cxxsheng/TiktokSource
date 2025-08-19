package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685160tqR extends QViewModel {
    public final QArchLiveData<Unit> a = new QArchLiveData<>();
    public final QArchLiveData<Boolean> b = new QArchLiveData<>();
    public final QArchLiveData<MotionEvent> c = new QArchLiveData<>();

    public final void al1() {
        if (!MLChannelGestureOpt.LIZ()) {
            this.a.setValue(Unit.INSTANCE);
        }
    }

    public final void Yk1(boolean z) {
        if (!MLChannelGestureOpt.LIZ()) {
            this.b.setValue(Boolean.valueOf(z));
        }
    }

    public final void Zk1(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!MLChannelGestureOpt.LIZ()) {
            this.c.setValue(event);
        }
    }
}
