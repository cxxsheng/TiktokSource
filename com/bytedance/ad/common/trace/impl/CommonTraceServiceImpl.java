package com.bytedance.ad.common.trace.impl;

import X.C788530Upk;
import X.C938270aPm;
import X.C938290aPo;
import X.C938310aPq;
import X.InterfaceC938210aPg;
import X.InterfaceC938220aPh;
import X.InterfaceC938230aPi;
import X.InterfaceC938250aPk;
import X.InterfaceC939210aRI;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CommonTraceServiceImpl implements InterfaceC938230aPi {
    public InterfaceC939210aRI depend = C788530Upk.LIZ;
    public final Lazy commonTraceMobCenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 0));
    public final Lazy componentTraceMobCenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 1));
    public final Lazy feedUnshowMobCenter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 2));

    private final C938310aPq getCommonTraceMobCenter() {
        return (C938310aPq) this.commonTraceMobCenter$delegate.getValue();
    }

    private final C938290aPo getComponentTraceMobCenter() {
        return (C938290aPo) this.componentTraceMobCenter$delegate.getValue();
    }

    private final C938270aPm getFeedUnshowMobCenter() {
        return (C938270aPm) this.feedUnshowMobCenter$delegate.getValue();
    }

    @Override // X.InterfaceC938230aPi
    public InterfaceC938210aPg getCommonComponentTraceMobCenter() {
        if (!Intrinsics.areEqual(this.depend, C788530Upk.LIZ)) {
            return getComponentTraceMobCenter();
        }
        return null;
    }

    @Override // X.InterfaceC938230aPi
    public InterfaceC938220aPh getCommonFeedUnshowMobCenter() {
        if (!Intrinsics.areEqual(this.depend, C788530Upk.LIZ)) {
            return getFeedUnshowMobCenter();
        }
        return null;
    }

    @Override // X.InterfaceC938230aPi
    /* renamed from: getCommonTraceMobCenter, reason: collision with other method in class */
    public InterfaceC938250aPk mo257getCommonTraceMobCenter() {
        if (!Intrinsics.areEqual(this.depend, C788530Upk.LIZ)) {
            return getCommonTraceMobCenter();
        }
        return null;
    }

    @Override // X.InterfaceC938230aPi
    public void init(InterfaceC939210aRI depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        this.depend = depend;
    }
}
