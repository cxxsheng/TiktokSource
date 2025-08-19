package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0emc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106190emc extends AbstractC806900VeH<Boolean> implements C0UKI, DialogShowingManager.OnGuideShowingListener {
    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
    public final void onGuideHide() {
        CampaignLogger.INSTANCE.d("LongPressLiveData", "onGuideHide");
        LIZ(Boolean.FALSE);
    }

    @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
    public final void onGuideShow() {
        CampaignLogger.INSTANCE.d("LongPressLiveData", "onGuideShow");
        LIZ(Boolean.TRUE);
    }

    public C1106190emc(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragmentActivity: ");
        sb.append(fragmentActivity.getClass().getCanonicalName());
        campaignLogger.d("LongPressLiveData", StringBuilderCache.release(sb));
        DialogShowingManager.Companion.getInstance(fragmentActivity).addOnLongPressLayerShowingListener(this);
    }
}
