package X;

import Y.AConsumerS102S0100000_15;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;

/* renamed from: X.0PMR, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMR extends C068O {
    public InterfaceC639450Ovs b;
    public final String c;
    public boolean d;
    public Disposable e;
    public InterfaceC316340CLl f;
    public int g;

    @Override // X.C068O, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.isViewValid = false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.isViewValid = true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        ALogger.d(this.c, "widget on create");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.b = null;
        InterfaceC316340CLl interfaceC316340CLl = this.f;
        if (interfaceC316340CLl != null) {
            interfaceC316340CLl.release();
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        ALogger.d(this.c, "onDestroy");
    }

    public final void Ig() {
        Room value;
        InterfaceC1162204Zt<Room> room;
        if (this.d) {
            ALogger.w(this.c, "hasInit, skip");
        } else {
            IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.LJIIJ(IPushStreamService.class);
            RoomContext roomContext = this.a;
            if (roomContext != null && (room = roomContext.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            this.f = iPushStreamService.createStreamSignHelper(value);
            this.g = 0;
            Disposable disposable = this.e;
            if (disposable != null) {
                disposable.dispose();
            }
            ObservableCompat observableCompat = ObservableCompat.LIZ;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            observableCompat.getClass();
            this.e = ObservableCompat.LIZ(500L, 30000L, timeUnit).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 57), 41));
            ALogger.d(this.c, "initSignLoop complete");
            this.d = true;
        }
        InterfaceC316340CLl interfaceC316340CLl = this.f;
        if (interfaceC316340CLl != null) {
            interfaceC316340CLl.LIZ(this.b);
        }
    }

    public C0PMR(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.b = interfaceC639450Ovs;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsSeiSignWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.c = StringBuilderCache.release(sb);
    }
}
