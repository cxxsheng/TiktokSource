package X;

import Y.AActionS571S0100000_3;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1641206Nz extends C1627510sLS implements C052M {
    public static final /* synthetic */ int e = 0;
    public final CompositeDisposable b;
    public C06O3<C06O6> c;
    public final C052G d;

    @Override // X.C052M
    public final C052G monitor() {
        return this.d;
    }

    @Override // X.C052M
    public final C06O3<C06O6> nm() {
        return this.c;
    }

    public C1641206Nz(RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS571S0100000_3(this, 2)), compositeDisposable);
        this.d = C052G.LIZ;
    }
}
