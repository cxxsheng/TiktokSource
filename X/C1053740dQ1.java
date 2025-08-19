package X;

import Y.ACallableS119S0200000_24;
import Y.ACallableS411S0100000_24;
import androidx.core.util.Consumer;
import bolts.Task;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053740dQ1 implements InterfaceC1054140dQf {
    public boolean LIZ;
    public boolean LIZIZ = true;

    @Override // X.InterfaceC1054140dQf
    public final void LIZ(final CommentListFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC1043530d9Y interfaceC1043530d9YZV = fragment.zV();
        if (interfaceC1043530d9YZV != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV, C1054100dQb.class, fragment, new Consumer() { // from class: X.0dPx
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "CommentListFragment visible to user");
                    C1053740dQ1 c1053740dQ1 = this.LIZ;
                    if (!c1053740dQ1.LIZ) {
                        Task.call(new ACallableS119S0200000_24(c1053740dQ1, fragment, 3), ThreadPoolHelper.getBackgroundExecutor());
                        this.LIZ.LIZ = true;
                    }
                }
            });
        }
        InterfaceC1043530d9Y interfaceC1043530d9YZV2 = fragment.zV();
        if (interfaceC1043530d9YZV2 != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV2, C1054010dQS.class, fragment, new Consumer() { // from class: X.0dQ2
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "CommonListFragment hide to user");
                    C1053740dQ1 c1053740dQ1 = this.LIZ;
                    if (c1053740dQ1.LIZ) {
                        c1053740dQ1.LIZ = false;
                        Task.call(new ACallableS411S0100000_24(c1053740dQ1, 10), ThreadPoolHelper.getBackgroundExecutor());
                    }
                }
            });
        }
        InterfaceC1043530d9Y interfaceC1043530d9YZV3 = fragment.zV();
        if (interfaceC1043530d9YZV3 != null) {
            CustomEventDispatcherKt.LIZIZ(interfaceC1043530d9YZV3, C1054000dQR.class, fragment, new Consumer() { // from class: X.0dQI
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    this.LIZ.LIZIZ = true;
                }
            });
        }
    }
}
