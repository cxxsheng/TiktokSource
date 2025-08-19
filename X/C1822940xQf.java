package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822940xQf implements InterfaceC1822790xQQ, ByteXGenericLifecycleObserver {
    public final InterfaceC1822700xQH a;
    public final List<? extends InterfaceC1823070xQs> b;
    public final C1822350xPi c;
    public final C1822990xQk d;
    public final C1823170xR2 e;
    public int f;
    public boolean g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC1822790xQQ
    public final boolean LIZIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1822790xQQ
    public final C1822990xQk LIZLLL() {
        return this.d;
    }

    @Override // X.InterfaceC1822790xQQ
    public final C1822350xPi LJ() {
        return this.c;
    }

    @Override // X.InterfaceC1822790xQQ
    public final C1823170xR2 getOperation() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        release();
    }

    @Override // X.InterfaceC1822790xQQ
    public final void proceed() {
        if (this.g) {
            return;
        }
        int i = this.f;
        if (i > 0) {
            this.b.get(i - 1).LJ();
        }
        int size = this.b.size();
        int i2 = this.f;
        if (size > i2) {
            InterfaceC1823070xQs interfaceC1823070xQs = this.b.get(i2);
            this.f++;
            interfaceC1823070xQs.LJFF(this);
            return;
        }
        release();
    }

    @Override // X.InterfaceC1822790xQQ
    public final void release() {
        if (!this.g) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("operator[");
            sb.append(hashCode());
            sb.append("] release");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerOperator", StringBuilderCache.release(sb), 1);
            this.g = true;
            this.a.LIZLLL(this);
            if (this.f <= this.b.size() && !this.b.get(this.f - 1).LIZ()) {
                this.b.get(this.f - 1).LIZIZ(this);
            }
        }
    }

    @Override // X.InterfaceC1822790xQQ
    public final void LIZ(Reply replyNotify) {
        Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
        if (!this.g) {
            Iterator<? extends InterfaceC1823070xQs> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(this, replyNotify);
            }
        }
    }

    @Override // X.InterfaceC1822790xQQ
    public final void LIZJ(C1823060xQr c1823060xQr) {
        if (!this.g) {
            Iterator<? extends InterfaceC1823070xQs> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZLLL(this, c1823060xQr);
            }
        }
    }

    public C1822940xQf(InterfaceC1822700xQH dispatcher, List processors, C1822350xPi required, C1822990xQk optional, C1822970xQi operation) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(processors, "processors");
        Intrinsics.checkNotNullParameter(required, "required");
        Intrinsics.checkNotNullParameter(optional, "optional");
        Intrinsics.checkNotNullParameter(operation, "operation");
        this.a = dispatcher;
        this.b = processors;
        this.c = required;
        this.d = optional;
        this.e = operation;
        this.f = 0;
        WeakReference<LifecycleOwner> weakReference = optional.LJIIIIZZ;
        if (weakReference != null && (lifecycleOwner = weakReference.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
