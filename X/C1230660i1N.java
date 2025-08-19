package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.ClickDescLayerMaskPopViewFragment;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.play.QPlayVM;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i1N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230660i1N {
    @JvmStatic
    public static ClickDescLayerMaskPopViewFragment LIZ(FragmentManager manager, VideoItemParams videoItemParams, QPlayVM qPlayVM, FeedPlayerContext feedPlayerContext, Function1 function1) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        String canonicalName = ClickDescLayerMaskPopViewFragment.class.getCanonicalName();
        ClickDescLayerMaskPopViewFragment clickDescLayerMaskPopViewFragment = new ClickDescLayerMaskPopViewFragment();
        clickDescLayerMaskPopViewFragment.videoItemParams = videoItemParams;
        clickDescLayerMaskPopViewFragment.feedPlayerContext = feedPlayerContext;
        clickDescLayerMaskPopViewFragment.qPlayVM = qPlayVM;
        Bundle bundle = new Bundle();
        if (function1 != null) {
            function1.invoke(bundle);
        }
        clickDescLayerMaskPopViewFragment.setArguments(bundle);
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
            fragmentTransactionBeginTransaction.add(clickDescLayerMaskPopViewFragment, canonicalName);
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            return clickDescLayerMaskPopViewFragment;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.con6.des6.cli26", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return clickDescLayerMaskPopViewFragment;
        }
    }
}
