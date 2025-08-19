package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0emd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106200emd extends AbstractC806900VeH<Boolean> implements C0UKJ, DialogShowingManager.OnGuideShowingListener {
    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
    public final void onGuideHide() {
        LIZ(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
    public final void onGuideShow() {
        LIZ(Boolean.TRUE);
    }

    public C1106200emd(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
    }
}
