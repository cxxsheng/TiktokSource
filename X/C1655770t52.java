package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0t52, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655770t52 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(QContext qContext, String eventType) {
        IPinchViewModel pinchViewModel;
        Context context;
        FragmentActivity fragmentActivityTryAsFragmentActivity;
        FragmentActivity fragmentActivityTryAsFragmentActivity2;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (qContext != null) {
            Context context2 = qContext.context();
            if (context2 != null && (fragmentActivityTryAsFragmentActivity2 = ObjectExtKt.tryAsFragmentActivity(context2)) != null) {
                pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(fragmentActivityTryAsFragmentActivity2, eventType);
            } else {
                pinchViewModel = null;
            }
            if ((pinchViewModel != null && pinchViewModel.Eg1()) || (qContext != null && (context = qContext.context()) != null && (fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context)) != null && StringsKt__StringsKt.contains$default((CharSequence) fragmentActivityTryAsFragmentActivity.getClass().getSimpleName(), (CharSequence) "PinchDetailActivity", false, 2, (Object) null) && pinchViewModel != null)) {
                pinchViewModel.iH0(new C854520XXj(Boolean.TRUE, "preview_end"));
            }
        }
    }
}
