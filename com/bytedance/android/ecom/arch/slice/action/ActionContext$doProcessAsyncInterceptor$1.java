package com.bytedance.android.ecom.arch.slice.action;

import X.C0CPQ;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes53.dex */
public final class ActionContext$doProcessAsyncInterceptor$1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ IAction $action;
    public final /* synthetic */ Iterator $asyncInterceptorIterator;
    public final /* synthetic */ ActionUIContext $params;
    public final /* synthetic */ ActionContext this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionContext$doProcessAsyncInterceptor$1(ActionContext actionContext, Iterator it, IAction iAction, ActionUIContext actionUIContext) {
        super(1);
        this.this$0 = actionContext;
        this.$asyncInterceptorIterator = it;
        this.$action = iAction;
        this.$params = actionUIContext;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            ActionContext actionContext = this.this$0;
            Iterator it = this.$asyncInterceptorIterator;
            IAction iAction = this.$action;
            ActionUIContext actionUIContext = this.$params;
            actionContext.getClass();
            if (it.hasNext()) {
                C0CPQ c0cpq = (C0CPQ) it.next();
                new ActionContext$doProcessAsyncInterceptor$1(actionContext, it, iAction, actionUIContext);
                c0cpq.LIZ();
            } else {
                actionContext.LIZ(iAction, actionUIContext, null);
            }
        }
        return Unit.INSTANCE;
    }
}
