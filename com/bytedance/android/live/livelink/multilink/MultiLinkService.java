package com.bytedance.android.live.livelink.multilink;

import X.C0CLA;
import X.C0CLC;
import X.C0CLV;
import X.C0CM0;
import X.C0CM1;
import X.C0CM2;
import X.InterfaceC313400CAd;
import X.InterfaceC316030CKg;
import X.InterfaceC316250CLc;
import X.InterfaceC316480CLz;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkService extends C0CM0 implements InterfaceC313400CAd {
    public final Context LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final AtomicBoolean LJIIIIZZ;

    @Override // X.InterfaceC313400CAd
    public final ILinkMediaManager LIZ() {
        return (ILinkMediaManager) this.LJI.getValue();
    }

    public final C0CM1 LJI() {
        return (C0CM1) this.LJII.getValue();
    }

    @Override // X.InterfaceC313400CAd
    public final InterfaceC316030CKg LJIIJ() {
        return (InterfaceC316030CKg) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC313400CAd
    public final InterfaceC316250CLc LJIJJLI() {
        return (InterfaceC316250CLc) this.LJFF.getValue();
    }

    @Override // X.C0CA1
    public final void LIZIZ() {
        LIZJ((InterfaceC316480CLz) this.LIZLLL.getValue());
        LIZJ((InterfaceC316480CLz) this.LJFF.getValue());
        LIZJ((InterfaceC316480CLz) this.LJ.getValue());
        LIZJ(LJI());
        LIZJ((InterfaceC316480CLz) this.LJI.getValue());
    }

    public final void LJFF() {
        if (!this.LJIIIIZZ.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke init() first ");
            sb.append(Log.getStackTraceString(new Throwable()));
            LinkMonitor.LIZ("MultiLinkService", "MultiLinkService is not Init", StringBuilderCache.release(sb), null, null, false, 120);
        }
    }

    @Override // X.InterfaceC313400CAd
    public final void LJII(C0CLA c0cla) {
        LJI().LJII(c0cla);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIIL(C0CLC c0clc) {
        LJI().LJIIL(c0clc);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIILJJIL(C0CLV c0clv) {
        LJI().LJIILJJIL(c0clv);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIJ(C0CLA c0cla) {
        LJI().LJIJ(c0cla);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIJI(int i) {
        LJFF();
        LJI().LJIJI(i);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJJLIIIIJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LJI().LJJLIIIIJ(source);
    }

    @Override // X.C0CA1
    public final void LJ(C0CLC c0clc) {
        Iterator<InterfaceC316480CLz> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC316480CLz next = it.next();
            Intrinsics.checkNotNull(next);
            next.LJ(c0clc);
        }
        this.LIZ.clear();
        this.LJIIIIZZ.set(false);
    }

    @Override // X.InterfaceC313400CAd
    public final void LIZLLL(String str, boolean z) {
        LJFF();
        LJI().LIZLLL(str, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIILIIL(int i, int i2) {
        LJFF();
        LJI().LJIILIIL(i, i2);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIILL(C0CLV c0clv, boolean z) {
        LJFF();
        LJI().LJIILL(c0clv, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIILLIIL(C0CLC c0clc, boolean z) {
        LJFF();
        LJI().LJIILLIIL(c0clc, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIJJ(C0CLA c0cla, boolean z) {
        LJFF();
        LJI().LJIJJ(c0cla, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJJZ(String liveCoreExtInfo, String source) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        LJI().LJJZ(liveCoreExtInfo, source);
    }

    public MultiLinkService(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(166));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(168));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(167));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 136));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 137));
        this.LJIIIIZZ = new AtomicBoolean(false);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIIZILJ(String liveCoreExtInfo, String rtcExtInfo, String source) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        LJI().LJIIZILJ(liveCoreExtInfo, rtcExtInfo, source);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJJ(long j, String anchorId, C0CM2 c0cm2) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LJIIIIZZ.set(true);
        MultiLinkConfig multiLinkConfig = new MultiLinkConfig(this.LIZJ, j, anchorId);
        if (c0cm2 != null) {
            multiLinkConfig.LJIILJJIL = c0cm2;
        }
        LJI().LJJII(multiLinkConfig);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJJLL(String liveCoreExtInfo, String rtcExtInfo, boolean z) {
        Intrinsics.checkNotNullParameter(liveCoreExtInfo, "liveCoreExtInfo");
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        LJI().LJJLL(liveCoreExtInfo, rtcExtInfo, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIIIZ(String source, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(source, "source");
        LJI().LJIIIZ(source, z4, z2, z3, z);
    }

    @Override // X.InterfaceC313400CAd
    public final void LJIL(int i, String replySecToUserId, int i2, int i3, boolean z, String replyToUserIdString) {
        Intrinsics.checkNotNullParameter(replySecToUserId, "replySecToUserId");
        Intrinsics.checkNotNullParameter(replyToUserIdString, "replyToUserIdString");
        LJFF();
        LJI().LJJIIJZLJL(i, replySecToUserId, i2, z, replyToUserIdString);
    }
}
