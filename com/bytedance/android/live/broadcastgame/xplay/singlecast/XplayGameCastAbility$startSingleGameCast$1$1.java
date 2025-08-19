package com.bytedance.android.live.broadcastgame.xplay.singlecast;

import X.C1467220oAv;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class XplayGameCastAbility$startSingleGameCast$1$1 extends FunctionReferenceImpl implements Function1<IXplayGameCastService.IGameCastSession.Event, Unit> {
    public XplayGameCastAbility$startSingleGameCast$1$1(Object obj) {
        super(1, obj, XplayGameCastAbility.class, "onCastingStateChanged", "onCastingStateChanged(Lcom/bytedance/android/live/broadcastgame/xplay/singlecast/IXplayGameCastService$IGameCastSession$Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IXplayGameCastService.IGameCastSession.Event event) {
        invoke2(event);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IXplayGameCastService.IGameCastSession.Event p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        XplayGameCastAbility xplayGameCastAbility = (XplayGameCastAbility) this.receiver;
        xplayGameCastAbility.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("casting state changed: ");
        sb.append(p0);
        XplayLog.LIZJ("XplayGameCastAbility", StringBuilderCache.release(sb));
        int i = C1467220oAv.LIZ[p0.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IGameCastAbility.stopSingleGameCast requested, currentSession=");
            sb2.append(xplayGameCastAbility.i);
            XplayLog.LIZJ("XplayGameCastAbility", StringBuilderCache.release(sb2));
            IXplayGameCastService.IGameCastSession iGameCastSession = xplayGameCastAbility.i;
            if (iGameCastSession != null) {
                xplayGameCastAbility.i = null;
                XplayGameCastAbility.LIZIZ(null, false);
                iGameCastSession.stop();
            }
        }
    }
}
