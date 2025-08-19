package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.other;

import X.AbstractC1446010nci;
import X.AbstractC783390UhS;
import X.C1446730nds;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewAsrInitTask extends AbstractC1446010nci {
    public final PreviewWidgetContext LIZIZ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return new C1446730nds("PreviewAsrInitTask");
    }

    @Override // X.AbstractC1446010nci
    public final Disposable LIZ() {
        return DataContextExtensionKt.LIZ(this.LIZIZ.fl1(), AFLambdaS355S0000000_3.get$arr$(11));
    }

    public PreviewAsrInitTask(PreviewWidgetContext dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZIZ = dataContext;
    }
}
