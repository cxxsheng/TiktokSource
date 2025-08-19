package X;

import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0sHr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1625280sHr extends InterfaceC1623980sFl {
    C1623920sFf GW0();

    InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> Ni(MsgWindowPosition msgWindowPosition);

    InterfaceC1623900sFd monitor();

    InterfaceC1625290sHs<AbstractC1625090sHY> p81(MsgWindowPosition msgWindowPosition);

    CompositeDisposable pr0();

    InterfaceC1625470sIA scheduler();

    Disposable wK0(MsgWindowPosition msgWindowPosition, Function1<? super InterfaceC1625290sHs<AbstractC1625090sHY>, Unit> function1);
}
