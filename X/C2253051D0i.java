package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253051D0i {
    public final View LIZ;
    public final Context LIZIZ;
    public final Function0<List<Aweme>> LIZJ;
    public final Function0<String> LIZLLL;
    public final Fragment LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C2253051D0i(View view, Context context, Function0<? extends List<? extends Aweme>> loadedFeedsGetter, Function0<String> mPreviousPage, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(loadedFeedsGetter, "loadedFeedsGetter");
        Intrinsics.checkNotNullParameter(mPreviousPage, "mPreviousPage");
        this.LIZ = view;
        this.LIZIZ = context;
        this.LIZJ = loadedFeedsGetter;
        this.LIZLLL = mPreviousPage;
        this.LJ = fragment;
    }
}
