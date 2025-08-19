package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.opt.cache.FeedLynxHandlerThreadVM;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ufp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782380Ufp {
    @JvmStatic
    public static FeedLynxHandlerThreadVM LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (FeedLynxHandlerThreadVM) ViewModelProviders.of(fragmentActivity).get(FeedLynxHandlerThreadVM.class);
    }
}
