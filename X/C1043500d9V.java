package X;

import android.view.View;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.list.event.CustomEventDispatcherKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0d9V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043500d9V extends C1038850d20 {
    public final C1047690dGG g;

    public C1043500d9V(C1047690dGG cmtListContext) {
        InterfaceC1041800d6l interfaceC1041800d6l;
        C1043430d9O c1043430d9OZd;
        Intrinsics.checkNotNullParameter(cmtListContext, "cmtListContext");
        this.g = cmtListContext;
        Fragment fragment = cmtListContext.e;
        if (fragment != null && (interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, fragment)) != null && (c1043430d9OZd = interfaceC1041800d6l.zd()) != null) {
            CustomEventDispatcherKt.LIZIZ(c1043430d9OZd, C1054100dQb.class, fragment, new Consumer() { // from class: X.0d9W
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    View view;
                    C1043500d9V c1043500d9V = this.LIZ;
                    final C1043750d9u c1043750d9u = c1043500d9V.g.i;
                    if (c1043750d9u != null && c1043750d9u.T != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CommentListVM: before reset isOriginFeedPlaying=");
                        sb.append(c1043750d9u.T);
                        C1053000dOp.LJI(StringBuilderCache.release(sb));
                        Fragment fragment2 = c1043500d9V.g.e;
                        if (fragment2 != null && (view = fragment2.getView()) != null) {
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0d9X
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1053000dOp.LJI("CommentListVM: reset isOriginFeedPlaying");
                                    c1043750d9u.T = null;
                                }
                            }, 500L);
                        }
                    }
                }
            });
        }
    }
}
