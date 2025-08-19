package X;

import android.content.Context;
import android.content.DialogInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0BSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC292650BSi extends InterfaceC268520AXn {
    void B01(Context context, DataCenter dataCenter, IRoom iRoom, List list, String str, LifecycleOwner lifecycleOwner);

    void Lg1(Function1<? super Integer, Unit> function1);

    void Oi1(Context context, DataCenter dataCenter, int i, String str, int i2, IRoom iRoom, LifecycleOwner lifecycleOwner);

    void P01(int i);

    void WS0(Function1<? super C294900BaP, Unit> function1);

    void close();

    void dA0(Function1<? super Integer, Unit> function1);

    void di1(int i);

    void eR0(C294900BaP c294900BaP);

    void h41(Context context, DataCenter dataCenter, IRoom iRoom, boolean z, LifecycleOwner lifecycleOwner);

    void iG0(Context context, DataCenter dataCenter, IRoom iRoom, String str, LifecycleOwner lifecycleOwner);

    boolean isShowing();

    void ly(Function1<? super C294900BaP, Unit> function1);

    void mz(Function1<? super Integer, Unit> function1);

    void nC(int i);

    void ns(Context context, IRoom iRoom, IText iText, String str, int i);

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    /* bridge */ /* synthetic */ void onCreate();

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    /* bridge */ /* synthetic */ void onDestroy();

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    /* bridge */ /* synthetic */ void onPause();

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    /* bridge */ /* synthetic */ void onResume();

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    /* bridge */ /* synthetic */ void onStart();

    @Override // X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    /* bridge */ /* synthetic */ void onStop();

    void removePermitCallback();

    void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener);

    void sl(Context context, DataCenter dataCenter, String str, int i, LifecycleOwner lifecycleOwner);

    void wg1(Function1<? super Integer, Unit> function1);
}
