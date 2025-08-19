package com.aweme.im.platform.host.business.relation.wrapper;

import X.C1732720v59;
import X.C1745370vPY;
import X.C19423810sD;
import X.C1D91;
import X.C1D93;
import X.C2255211D8q;
import X.C774740UKn;
import X.InterfaceC1732600v4x;
import X.InterfaceC2255241D8t;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pineapple.RPType;
import io.reactivex.disposables.Disposable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class RelationRPServiceProxyKt$wrap$1 implements InterfaceC1732600v4x {
    public final InterfaceC2255241D8t LIZ;
    public final /* synthetic */ InterfaceC2255241D8t LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public RelationRPServiceProxyKt$wrap$1(InterfaceC2255241D8t interfaceC2255241D8t) {
        this.LIZIZ = interfaceC2255241D8t;
        this.LIZ = interfaceC2255241D8t;
    }

    @Override // X.InterfaceC1732600v4x
    public final boolean LJIIIZ(Aweme aweme) {
        return this.LIZIZ.LJIIIZ(aweme);
    }

    @Override // X.InterfaceC1732600v4x
    public final C1732720v59 LJJII(Aweme aweme) {
        C1D93 c1d93LJ = this.LIZIZ.LJ(new C19423810sD(aweme));
        if (c1d93LJ != null) {
            return new C1732720v59(c1d93LJ.LIZ, c1d93LJ.LIZIZ);
        }
        return null;
    }

    @Override // X.InterfaceC1732600v4x
    public final RPTypeStub LJIIL(Aweme aweme) {
        RPType rPTypeLJIIL = this.LIZIZ.LJIIL(aweme);
        Intrinsics.checkNotNullParameter(rPTypeLJIIL, "<this>");
        int i = C774740UKn.LIZ[rPTypeLJIIL.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return RPTypeStub.NIL;
                }
                throw new NoWhenBranchMatchedException();
            }
            return RPTypeStub.RPM;
        }
        return RPTypeStub.RP;
    }

    public final Disposable LJIILIIL(LifecycleOwner lifecycleOwner, Function1<? super C1732720v59, Unit> asyncAction) {
        Intrinsics.checkNotNullParameter(asyncAction, "asyncAction");
        InterfaceC2255241D8t interfaceC2255241D8t = this.LIZIZ;
        C1D91 c1d91 = new C1D91();
        c1d91.LIZ = lifecycleOwner;
        Disposable disposableSubscribe = interfaceC2255241D8t.LJIIJ(c1d91).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(asyncAction, (Function1<? super C1745370vPY, Unit>) 4), 1));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC1732600v4x
    public final Disposable LJIILL(Aweme aweme, Function1<? super C1732720v59, Unit> asyncAction) {
        Intrinsics.checkNotNullParameter(asyncAction, "asyncAction");
        Disposable disposableSubscribe = this.LIZIZ.LIZJ(new C19423810sD(aweme)).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS932S0100000_48(asyncAction, (Function1<? super C1745370vPY, Unit>) 5), 1), new AConsumerS128S0100000_41((Function1) AFLambdaS365S0000000_12.get$arr$(2), 1));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC1732600v4x
    public final Disposable LJJIIJ(Context context, LifecycleOwner lifecycleOwner, Aweme aweme, Boolean bool, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC2255241D8t interfaceC2255241D8t = this.LIZIZ;
        C2255211D8q c2255211D8q = new C2255211D8q(context, aweme);
        c2255211D8q.LIZJ = "chat_anchor";
        c2255211D8q.LIZLLL = lifecycleOwner;
        c2255211D8q.LIZ("shoot_enter_from", "im_sf_friends_video_redpacket");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        c2255211D8q.LIZ("chat_type", str2);
        c2255211D8q.LIZ("conversation_id", str);
        return interfaceC2255241D8t.LJII(c2255211D8q);
    }
}
