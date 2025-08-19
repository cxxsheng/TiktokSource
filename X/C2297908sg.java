package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2297908sg {
    public static final InterfaceC2230608hp LIZ(VideoItemParams videoItemParams) {
        ActivityResultCaller activityResultCaller;
        InterfaceC202564147r interfaceC202564147r;
        if (videoItemParams != null) {
            activityResultCaller = videoItemParams.fragment;
        } else {
            activityResultCaller = null;
        }
        if (!(activityResultCaller instanceof InterfaceC202564147r) || (interfaceC202564147r = (InterfaceC202564147r) activityResultCaller) == null) {
            return null;
        }
        return interfaceC202564147r.RJ();
    }

    public static final boolean LIZJ(InterfaceC1659530tB6 interfaceC1659530tB6) {
        Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "<this>");
        Context contextP = interfaceC1659530tB6.getContextP();
        Intrinsics.checkNotNull(contextP, "null cannot be cast to non-null type android.app.Activity");
        int rotation = ((Activity) contextP).getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 1 || rotation == 3) {
            return true;
        }
        return false;
    }

    public static final LongVideoFeedItemFragmentVM LIZIZ(InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        C1025120cfr c1025120cfr;
        IFeedViewHolder viewHolderByAwemeId;
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(interfaceC1659530tB6, "<this>");
        if (str != null && (viewHolderByAwemeId = interfaceC1659530tB6.getViewHolderByAwemeId(str)) != null && (videoItemParams = viewHolderByAwemeId.getVideoItemParams()) != null) {
            c1025120cfr = videoItemParams.feedItemFragment;
        } else {
            c1025120cfr = null;
        }
        return C2145808Mb.LIZ(c1025120cfr);
    }

    public static final void LIZLLL(View view, Function1<? super ViewGroup.LayoutParams, Unit> layoutParams) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams.invoke(layoutParams2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
        }
    }
}
