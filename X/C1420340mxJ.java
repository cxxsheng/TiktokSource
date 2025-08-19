package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.StickerScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420340mxJ implements C07VH, InterfaceC1420350mxK {
    public final /* synthetic */ InterfaceC1420350mxK a;
    public final StickerScope b;
    public final String c;

    @Override // X.InterfaceC1420350mxK
    public final int cf(long j) {
        return this.a.cf(j);
    }

    @Override // X.InterfaceC1420350mxK
    public final boolean e0(long j) {
        return this.a.e0(j);
    }

    @Override // X.InterfaceC1420350mxK
    public final boolean hd(long j) {
        return this.a.hd(j);
    }

    @Override // X.InterfaceC1420350mxK
    public final void ib() {
        this.a.ib();
    }

    @Override // X.InterfaceC1420350mxK
    public final C1480460oWH t6() {
        return this.a.t6();
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.d(this.c, "on sticker service start");
    }

    @Override // X.C07VH
    public final void onStop() {
        ALogger.d(this.c, "on sticker service stop");
    }

    public C1420340mxJ(StickerScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope.getManager();
        this.b = scope;
        this.c = "StickerService";
    }
}
