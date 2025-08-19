package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.guide.flow.FeedGuideFillProfileFlowManager;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1327430kXS extends AbstractC1327440kXT {
    public abstract Aweme LIZLLL();

    public abstract String LJ();

    @Override // X.InterfaceC1327330kXI
    public final AbsGuideFillFlowManager LIZIZ() {
        return new FeedGuideFillProfileFlowManager(this);
    }

    @Override // X.InterfaceC1327330kXI
    public boolean canShowBySync(C112J context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (RelationService.INSTANCE.getRelationUtils().LJII(LIZLLL(), LJ())) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            Activity topActivity = ActivityStack.getTopActivity();
            Boolean boolValueOf = null;
            if (topActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) topActivity;
            } else {
                fragmentActivity = null;
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(fragmentActivity, LJ());
            if (pinchViewModel != null) {
                boolValueOf = Boolean.valueOf(pinchViewModel.Eg1());
            }
            boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AbsFeedGuideFillProfileFlowScene.isPinchStableView: 当前是否处于专注模式=");
            sb.append(zLIZLLL);
            C1323900kRl.LIZ(StringBuilderCache.release(sb));
            if (!zLIZLLL) {
                return true;
            }
            return false;
        }
        return false;
    }
}
