package com.bytedance.android.livesdk.gift.fastgift;

import X.C1484260ocP;
import X.C1638940sdt;
import X.C1644050sm8;
import X.InterfaceC1638720sdX;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IToolbarControllerMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class FastGiftViewModel$initMessageObserver$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public FastGiftViewModel$initMessageObserver$1$1(Object obj) {
        super(1, obj, FastGiftViewModel.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(p0, "p0");
        FastGiftViewModel fastGiftViewModel = (FastGiftViewModel) this.receiver;
        fastGiftViewModel.getClass();
        if ((p0 instanceof IToolbarControllerMessage) && !TextUtils.isEmpty(((IToolbarControllerMessage) p0).getExtraData())) {
            try {
                C1644050sm8 c1644050sm8 = (C1644050sm8) GsonHelper.get().fromJson(((IToolbarControllerMessage) p0).getExtraData(), C1644050sm8.class);
                objCreateFailure = null;
                if (c1644050sm8 != null && (!TextUtils.isEmpty(c1644050sm8.LIZ))) {
                    Integer value = fastGiftViewModel.h.getValue();
                    if (value != null && value.intValue() > 0) {
                        fastGiftViewModel.f6456t = c1644050sm8;
                        return;
                    } else {
                        fastGiftViewModel.jl1(c1644050sm8);
                        objCreateFailure = Unit.INSTANCE;
                    }
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.fas2.fas6", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessage fromJson onFailure msgId=");
                sb.append(C1638940sdt.LIZ(p0));
                sb.append(" err=");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C1484260ocP.LIZIZ("FastGiftViewModel", StringBuilderCache.release(sb), false);
            }
        }
    }
}
