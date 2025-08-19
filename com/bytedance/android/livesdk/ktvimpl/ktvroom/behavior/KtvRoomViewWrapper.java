package com.bytedance.android.livesdk.ktvimpl.ktvroom.behavior;

import X.C0PYK;
import X.InterfaceC649360PSh;
import X.InterfaceC650470PWo;
import androidx.lifecycle.LifecycleOwner;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomViewWrapper {
    public final LifecycleOwner LIZ;
    public final InterfaceC649360PSh LIZIZ;
    public final InterfaceC650470PWo LIZJ;

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.ktvroom.behavior.KtvRoomViewWrapper$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0PYK, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, InterfaceC650470PWo.class, "onLyricsParseResult", "onLyricsParseResult(Lcom/bytedance/android/live/ktv/common/music/lyric/model/LyricsChangeEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0PYK c0pyk) {
            invoke2(c0pyk);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0PYK p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((InterfaceC650470PWo) this.receiver).fa(p0);
        }
    }

    /* renamed from: com.bytedance.android.livesdk.ktvimpl.ktvroom.behavior.KtvRoomViewWrapper$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, InterfaceC650470PWo.class, "onListenerProgress", "onListenerProgress(J)V", 0);
        }

        public final void invoke(long j) {
            ((InterfaceC650470PWo) this.receiver).s8(j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }
    }

    public KtvRoomViewWrapper(LifecycleOwner lifecycleOwner, InterfaceC649360PSh interfaceC649360PSh, InterfaceC650470PWo listenerHandler) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listenerHandler, "listenerHandler");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = interfaceC649360PSh;
        this.LIZJ = listenerHandler;
        if (interfaceC649360PSh != null) {
            interfaceC649360PSh.Ip0(lifecycleOwner, new AnonymousClass1(listenerHandler));
            interfaceC649360PSh.tl(lifecycleOwner, new AnonymousClass2(listenerHandler));
        }
    }
}
