package com.bytedance.android.live.revlink.link.biz.component;

import X.C20885616hP;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiOtherComponent$attach$1 extends FunctionReferenceImpl implements Function1<C20885616hP, Unit> {
    public MultiOtherComponent$attach$1(Object obj) {
        super(1, obj, MultiOtherComponent.class, "onAnchorLeave", "onAnchorLeave(Lcom/bytedance/android/live/revlink/impl/multianchor/vm/AnchorLeaveEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20885616hP c20885616hP) {
        invoke2(c20885616hP);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C20885616hP p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiOtherComponent multiOtherComponent = (MultiOtherComponent) this.receiver;
        multiOtherComponent.getClass();
        IBaseUser user = p0.LIZ.getUser();
        if (user != null) {
            if (multiOtherComponent.i.h.i.Ov0().LIZIZ()) {
                ILinkerLeaveContent iLinkerLeaveContent = p0.LIZIZ;
                if (iLinkerLeaveContent != null && iLinkerLeaveContent.getLeaveSource() == 1) {
                    return;
                }
                multiOtherComponent.i.h.bl1(user);
                return;
            }
            multiOtherComponent.i.h.bl1(user);
        }
    }
}
