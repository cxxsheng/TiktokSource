package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FQ2, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FQ2 extends C1FQS {
    public final boolean LIZLLL;

    @Override // X.C1FQS
    public final void LIZ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedNormal-> onFinish: ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedNormal-> ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1FQS
    public final void LIZIZ() {
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NonTimeLimitedNormal-> onStart: ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        if (this.LIZLLL && (capsuleContent = this.LIZ.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            this.LIZJ.LJJIIZ(defaultContent.getText(), null, defaultContent.getTextColor());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FQ2(ResourceMaterial resourceMaterial, String activityId, C1FQQ listener, boolean z) {
        super(resourceMaterial, activityId, listener);
        Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = z;
    }
}
