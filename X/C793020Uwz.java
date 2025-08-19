package X;

import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0Uwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C793020Uwz {
    public Function3<? super String, ? super Long, ? super Boolean, Unit> LIZ;
    public Function2<? super String, ? super String, Unit> LIZIZ;

    public C793020Uwz() {
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onBindAvatarEvent(C786510UmU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function2<? super String, ? super String, Unit> function2 = this.LIZIZ;
        if (function2 != null) {
            function2.invoke(String.valueOf(event.LIZIZ), String.valueOf(event.LIZ));
        }
    }

    @Subscribe
    public final void onLiveStatusEvent(RoomStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function3<? super String, ? super Long, ? super Boolean, Unit> function3 = this.LIZ;
        if (function3 != null) {
            function3.invoke(String.valueOf(event.b), Long.valueOf(event.a), Boolean.valueOf(event.d));
        }
    }
}
