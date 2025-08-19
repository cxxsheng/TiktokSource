package com.bytedance.android.ec.core.data;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActionObserver<T> implements Observer<Action<? extends T>> {
    public final Function1<T, Unit> onActionUnhandledContent;

    /* JADX WARN: Multi-variable type inference failed */
    public ActionObserver(Function1<? super T, Unit> onActionUnhandledContent) {
        Intrinsics.checkNotNullParameter(onActionUnhandledContent, "onActionUnhandledContent");
        this.onActionUnhandledContent = onActionUnhandledContent;
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(Action<? extends T> action) {
        T contentIfNotHandled;
        if (action != null && (contentIfNotHandled = action.getContentIfNotHandled()) != null) {
            this.onActionUnhandledContent.invoke(contentIfNotHandled);
        }
    }
}
