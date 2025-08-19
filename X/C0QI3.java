package X;

import android.os.Handler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QI3, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0QI3 extends TransmitHandlerThread implements Handler.Callback {
    public CallbackRunnable _d_p;
    public final LiveCore b;
    public final C672120QHv c;
    public final Room d;

    @Override // android.os.HandlerThread
    public boolean quitSafely() {
        return super.quitSafely();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QI3(LiveCore mLiveCore, C672120QHv mConfig, Room room) {
        super("AudioEffectDrewThread");
        Intrinsics.checkNotNullParameter(mLiveCore, "mLiveCore");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        Intrinsics.checkNotNullParameter(room, "room");
        this.b = mLiveCore;
        this.c = mConfig;
        this.d = room;
    }
}
