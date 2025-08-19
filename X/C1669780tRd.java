package X;

import android.view.View;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogAnchorConfig;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tRd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669780tRd extends FeedKtAsyncPresenter {
    public static long q;
    public static LongPressDialogAnchorConfig r;
    public static final RunnableC1669790tRe s = RunnableC1669790tRe.a;

    public static LongPressDialogAnchorConfig LJJJJLI(View view) {
        DuxWindowAdaptManager.INSTANCE.getClass();
        if (DuxWindowAdaptManager.LJIIIZ().LIZ < BreakPointClass.LJ.LIZ) {
            return new LongPressDialogAnchorConfig(null, new Pair(36, 51));
        }
        return new LongPressDialogAnchorConfig(new WeakReference(view), new Pair(36, 51));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().LJJ(new ALambdaS553S0200000_28(this, view, 45));
    }
}
