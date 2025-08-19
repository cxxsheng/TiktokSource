package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0yY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865930yY0 {
    public final Fragment LIZ;
    public final Function0<Unit> LIZIZ;
    public final C1865970yY4 LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    public final boolean LIZ() {
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canVisible isHide:");
        sb.append(this.LIZ.isHidden());
        sb.append(" isChatRoomOpen:");
        sb.append(this.LIZLLL);
        sb.append(" isActivityStart:");
        sb.append(this.LJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!this.LJFF && !this.LIZLLL && this.LJ) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        IMLog2.LJIIJ(iMModuleTag, "moveToResume ", null);
        if (LIZ()) {
            IMLog2.LJIIJ(iMModuleTag, "moveToResume start dispatchResume", null);
            this.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            IMLog2.LJIIJ(iMModuleTag, "moveToResume end dispatchResume", null);
        }
    }

    public final void LIZJ() {
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        IMLog2.LJIIJ(iMModuleTag, "moveToStop ", null);
        if (LIZ()) {
            this.LIZIZ.invoke();
            IMLog2.LJIIJ(iMModuleTag, "moveToStop start dispatchStop", null);
            this.LIZJ.a.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            IMLog2.LJIIJ(iMModuleTag, "moveToStop end dispatchStop", null);
        }
    }

    @Subscribe
    public final void onEventNotify(C1738330vEC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Intrinsics.areEqual(event.LIZ, "chat_room_stop")) {
            IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "onEventNotify CHAT_ROOM_STOP", null);
            this.LIZLLL = false;
            LIZIZ();
        } else if (Intrinsics.areEqual(event.LIZ, "chat_room_start")) {
            IMLog2.LJIIJ(IMModuleTag.MSG_TAB_LIFECYCLE, "onEventNotify CHAT_ROOM_START ", null);
            LIZJ();
            this.LIZLLL = true;
        }
        IMModuleTag iMModuleTag = IMModuleTag.MSG_TAB_LIFECYCLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventNotify ");
        sb.append(event.LIZ);
        sb.append("  time ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    public C1865930yY0(C1865950yY2 fragment, Function0 beforeStop) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(beforeStop, "beforeStop");
        this.LIZ = fragment;
        this.LIZIZ = beforeStop;
        this.LIZJ = new C1865970yY4();
        fragment.getLifecycle().addObserver(new C1865980yY5(this));
    }
}
