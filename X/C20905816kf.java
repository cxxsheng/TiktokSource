package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20905816kf implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final InterfaceC1487320ohL b;
    public final Function3<Integer, Boolean, Long, Unit> c;
    public final C20895516j0 d;
    public final Function0<Boolean> e;
    public final Function0<Boolean> f;
    public final String g;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.g;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0678  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x08f8  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x0973  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x0a73  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void detach() {
        /*
            Method dump skipped, instructions count: 2687
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20905816kf.detach():void");
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20905816kf(InterfaceC20900716jq context, InterfaceC1487320ohL revRoomService, Function3<? super Integer, ? super Boolean, ? super Long, Unit> logChorusOver, C20895516j0 bizDataContext, Function0<Boolean> isFinisher, Function0<Boolean> isRoomCloser) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(logChorusOver, "logChorusOver");
        Intrinsics.checkNotNullParameter(bizDataContext, "bizDataContext");
        Intrinsics.checkNotNullParameter(isFinisher, "isFinisher");
        Intrinsics.checkNotNullParameter(isRoomCloser, "isRoomCloser");
        this.a = context;
        this.b = revRoomService;
        this.c = logChorusOver;
        this.d = bizDataContext;
        this.e = isFinisher;
        this.f = isRoomCloser;
        this.g = "DoubleEventTrackComponent";
    }
}
