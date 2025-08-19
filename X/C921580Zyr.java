package X;

import Y.AConsumerS109S0100000_22;
import Y.AOSubscribeS770S0100000_22;
import com.bytedance.android.livesdkapi.model.BackendItem;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0Zyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921580Zyr {
    public ObservableEmitter<BackendItem> LIZIZ;
    public Disposable LIZJ;
    public final Observable<BackendItem> LIZ = Observable.create(new AOSubscribeS770S0100000_22(this, 3)).publish().autoConnect(0, new AConsumerS109S0100000_22(this, 116));
    public boolean LIZLLL = false;
}
