package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452200nmh {
    public final Context LIZ;
    public final InterfaceC1452000nmN LIZIZ;
    public final Room LIZJ;
    public C1457430nv8 LIZLLL;
    public Disposable LJ;

    public C1452200nmh(FragmentActivity context, InterfaceC1452000nmN fragment, C1451610nlk dialogDispatcher, Room room) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dialogDispatcher, "dialogDispatcher");
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = context;
        this.LIZIZ = fragment;
        this.LIZJ = room;
        this.LJ = RxBus.LIZJ().LIZIZ(C1447790nfa.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 85), 53));
    }
}
