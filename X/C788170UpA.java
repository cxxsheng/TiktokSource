package X;

import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.comment.service.embed.CommentEmbedDataFetcher;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788170UpA {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0UpB, androidx.lifecycle.LifecycleObserver] */
    public static final void LIZ(final CommentEmbedDataFetcher commentEmbedDataFetcher, final Fragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(commentEmbedDataFetcher, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ?? r2 = new ByteXGenericLifecycleObserver() { // from class: X.0UpB
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                QmiHandler.removeMessages2((Handler) commentEmbedDataFetcher.LJ.getValue(), 1052688);
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        };
        lifecycleOwner.getLifecycle().addObserver(r2);
        commentEmbedDataFetcher.LIZJ(new ALambdaS492S0200000_19(lifecycleOwner, (C788180UpB) r2, 75));
        ((ArrayList) commentEmbedDataFetcher.LJI).add(new ALambdaS492S0200000_19(lifecycleOwner, (C788180UpB) r2, 76));
    }
}
