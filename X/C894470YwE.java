package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.dynamic.core.DocumentStatusManager;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C894470YwE extends DocumentStatusManager {
    public final AObjectS159S0100000_21 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C894470YwE(DynamicDocument document) {
        final SearchResultActivity searchResultActivity;
        super(document);
        Intrinsics.checkNotNullParameter(document, "document");
        AObjectS159S0100000_21 aObjectS159S0100000_21 = new AObjectS159S0100000_21(this, 341);
        this.c = aObjectS159S0100000_21;
        Context context = document.a;
        if ((context instanceof SearchResultActivity) && (searchResultActivity = (SearchResultActivity) context) != null) {
            SearchIntermediateViewModel.Companion.getClass();
            final SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(searchResultActivity);
            if (SearchTools.LJIIZILJ()) {
                searchIntermediateViewModelLIZIZ.yl1().observe(searchResultActivity, aObjectS159S0100000_21);
            } else {
                Lazy lazy = SearchTools.LIZ;
                SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0YwF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        searchIntermediateViewModelLIZIZ.yl1().observe(searchResultActivity, this.c);
                    }
                });
            }
        }
    }
}
