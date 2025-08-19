package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M6H, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M6H {
    public final C0M6G LIZ;

    public C0M6H(Context context, MediaChooseViewModel2 viewModel, ImFastScrollRecyclerView recyclerView) {
        C0M6G c0m6r;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (ImAlbumRefactorExp.LIZ()) {
            c0m6r = new C0M6S();
        } else {
            c0m6r = new C0M6R();
        }
        this.LIZ = c0m6r;
        c0m6r.LIZLLL(context, viewModel, recyclerView);
    }
}
