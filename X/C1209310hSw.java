package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextTypingPresenter;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* renamed from: X.0hSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209310hSw implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final /* synthetic */ AiTextMarkdownControlPresenter<Object> a;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public C1209310hSw(AiTextMarkdownControlPresenter<Object> aiTextMarkdownControlPresenter) {
        this.a = aiTextMarkdownControlPresenter;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        AiTextTypingPresenter aiTextTypingPresenter = this.a.i;
        if (aiTextTypingPresenter != null) {
            C1209330hSy.LIZIZ().LLL(aiTextTypingPresenter.LIZ());
        }
        AiTextTypingPresenter aiTextTypingPresenter2 = this.a.i;
        if (aiTextTypingPresenter2 != null) {
            aiTextTypingPresenter2.LIZLLL = "";
            Job job = aiTextTypingPresenter2.LJFF;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            aiTextTypingPresenter2.LJFF = null;
        }
        CachedStreamContent cachedStreamContentA0 = this.a.a0();
        if (cachedStreamContentA0 != null) {
            cachedStreamContentA0.LJIIJJI = null;
        }
        String strV = this.a.V();
        if (strV != null) {
            CoroutineScope coroutineScope = C468420IIj.LIZIZ;
            C468420IIj.LIZLLL.remove(strV);
            C468420IIj.LIZJ.remove(strV);
        }
    }
}
