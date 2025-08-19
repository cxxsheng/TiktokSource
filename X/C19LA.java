package X;

import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.manager.FeedBottomBtnManagerPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.19LA, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19LA implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ FeedBottomBtnManagerPresenter a;
    public final /* synthetic */ String b;
    public final /* synthetic */ Function1<BtnShowResult, Unit> c;

    /* JADX WARN: Multi-variable type inference failed */
    public C19LA(FeedBottomBtnManagerPresenter feedBottomBtnManagerPresenter, String str, Function1<? super BtnShowResult, Unit> function1) {
        this.a = feedBottomBtnManagerPresenter;
        this.b = str;
        this.c = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.X(this.b, this.c);
    }
}
