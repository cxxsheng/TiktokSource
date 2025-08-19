package com.bytedance.android.live.revlink.link.biz.component;

import X.C17C9;
import X.C20898216jR;
import X.C20921816nF;
import X.C21031817Bx;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class BackgroundComponent$refreshBg$refreshBgFn$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public BackgroundComponent$refreshBg$refreshBgFn$2(Object obj) {
        super(0, obj, BackgroundComponent.class, "refreshPlayerBg", "refreshPlayerBg()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        BackgroundComponent backgroundComponent = (BackgroundComponent) this.receiver;
        C20921816nF c20921816nFLIZJ = backgroundComponent.LIZJ();
        if (C20898216jR.LIZ(backgroundComponent.a)) {
            backgroundComponent.a.y().eh1().setValue(new C21031817Bx(c20921816nFLIZJ.LIZ, c20921816nFLIZJ.LIZIZ, c20921816nFLIZJ.LIZJ, c20921816nFLIZJ.LIZLLL));
            return;
        }
        NextLiveData<C17C9> nextLiveDataSQ = backgroundComponent.a.y().sQ();
        String str = c20921816nFLIZJ.LIZ;
        String str2 = c20921816nFLIZJ.LIZIZ;
        if (!c20921816nFLIZJ.LIZJ && !c20921816nFLIZJ.LIZLLL) {
            z = false;
        } else {
            z = true;
        }
        nextLiveDataSQ.setValue(new C17C9(str, str2, z));
    }
}
