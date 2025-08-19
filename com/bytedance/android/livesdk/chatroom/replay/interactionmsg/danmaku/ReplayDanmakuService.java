package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku;

import X.AnonymousClass0701;
import X.C07VH;
import X.InterfaceC1726106ie;
import X.InterfaceC1726506ii;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayDanmakuService implements InterfaceC1726106ie, C07VH {
    public final ArrayList<InterfaceC1726506ii> a = new ArrayList<>();
    public Disposable b;

    @Override // X.C07VH
    public final void onStart() {
        if (this.b == null) {
            this.b = AnonymousClass0701.LJFF().LJJIFFI(new AnonymousClass1(this));
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable;
        Disposable disposable2 = this.b;
        if (disposable2 != null && disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC1726106ie
    public final void LIZ(InterfaceC1726506ii listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // X.InterfaceC1726106ie
    public final void LIZIZ(InterfaceC1726506ii listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.remove(listener);
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function4<Boolean, Integer, String, Boolean, Unit> {
        public AnonymousClass1(Object obj) {
            super(4, obj, ReplayDanmakuService.class, "setToolbarLandscapeBlockEvent", "setToolbarLandscapeBlockEvent(ZILjava/lang/String;Z)V", 0);
        }

        public final void invoke(boolean z, int i, String p2, boolean z2) {
            Intrinsics.checkNotNullParameter(p2, "p2");
            ((ReplayDanmakuService) this.receiver).LIZJ(i, p2, z, z2);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Integer num, String str, Boolean bool2) {
            invoke(bool.booleanValue(), num.intValue(), str, bool2.booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Override // X.InterfaceC1726106ie
    public final void LIZJ(int i, String source, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(source, "source");
        Iterator<InterfaceC1726506ii> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().l6(i, source, z);
        }
    }
}
