package X;

import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C432710GrC extends AbstractC432700GrB {
    public C432710GrC(final ICheckChannelListener iCheckChannelListener) {
        new ICheckChannelListener(iCheckChannelListener) { // from class: X.0GrB
            public final ICheckChannelListener LIZ;

            {
                Intrinsics.checkNotNullParameter(iCheckChannelListener, "checkListener");
                this.LIZ = iCheckChannelListener;
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelFailed(ExceptionResult exceptionResult) {
                this.LIZ.checkChannelFailed(exceptionResult);
                AVServiceImpl.LIZ().effectService().setPoiLastSP();
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
            public final void checkChannelSuccess(boolean z) {
                this.LIZ.checkChannelSuccess(z);
                AVServiceImpl.LIZ().effectService().setPoiLastSP();
            }
        };
    }
}
