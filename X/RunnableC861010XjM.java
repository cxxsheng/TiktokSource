package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoLayoutUIPresenter;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC861010XjM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ SearchVideoLayoutUIPresenter b;
    public final /* synthetic */ SearchCardParams c;

    public RunnableC861010XjM(ViewGroup viewGroup, SearchVideoLayoutUIPresenter searchVideoLayoutUIPresenter, SearchCardParams searchCardParams) {
        this.a = viewGroup;
        this.b = searchVideoLayoutUIPresenter;
        this.c = searchCardParams;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iIntValue = (C2303808td.LIZ(context).getFirst().intValue() - (((int) C850710XIs.LIZIZ(16)) * 2)) - this.a.getWidth();
        SearchVideoLayoutUIPresenter searchVideoLayoutUIPresenter = this.b;
        SearchCardParams model = this.c;
        ViewGroup viewGroup = this.a;
        searchVideoLayoutUIPresenter.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        if (viewGroup != null) {
            SearchTouchDelegate searchTouchDelegate = (SearchTouchDelegate) ((Map) model.H.getValue()).get(viewGroup);
            if (searchTouchDelegate == null) {
                searchTouchDelegate = new SearchTouchDelegate();
            }
            ((Map) model.H.getValue()).put(viewGroup, searchTouchDelegate);
            SearchTouchDelegate.LIZIZ(searchTouchDelegate, this.a, 0, 0, iIntValue, 0, null, null, false, false, 480);
        }
    }
}
