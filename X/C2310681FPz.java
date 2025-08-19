package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.specact.experiment.SetNoneStateSettings;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310681FPz extends C1FQS {
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedNormal-> ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1FQS
    public final void LIZ() {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedNormal-> onFinish: ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        if (((Boolean) SetNoneStateSettings.LIZ.getValue()).booleanValue()) {
            campaignLogger.d("MultiState", "TimeLimitedNormal-> onFinish: 设置状态为None");
            MutableLiveData<C1FQS> mutableLiveData = C2310641FPv.LIZ;
            final ResourceMaterial resourceMaterial = this.LIZ;
            final String str = this.LIZIZ;
            final C1FQQ c1fqq = this.LIZJ;
            C2310641FPv.LIZLLL(new C1FQS(resourceMaterial, str, c1fqq) { // from class: X.1FQ6
                @Override // X.C1FQS
                public final void LIZ() {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NonTimeLimitedNormal-> onFinish: ");
                    sb2.append(this.LIZ);
                    campaignLogger2.d("MultiState", StringBuilderCache.release(sb2));
                }

                @Override // X.C1FQS
                public final void LIZIZ() {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("NonTimeLimitedNormal-> onStart: ");
                    sb2.append(this.LIZ);
                    campaignLogger2.d("MultiState", StringBuilderCache.release(sb2));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(resourceMaterial, str, c1fqq);
                    Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
                    Intrinsics.checkNotNullParameter(str, "activityId");
                    Intrinsics.checkNotNullParameter(c1fqq, "listener");
                }
            });
        }
    }

    @Override // X.C1FQS
    public final void LIZIZ() {
        DefaultContent defaultContent;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeLimitedNormal-> onStart: ");
        sb.append(this.LIZ);
        campaignLogger.d("MultiState", StringBuilderCache.release(sb));
        CapsuleContent capsuleContent = this.LIZ.getCapsuleContent();
        if (capsuleContent != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            this.LIZJ.LJJIIZ(defaultContent.getText(), null, defaultContent.getTextColor());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TimeLimitedNormal-> onStart, 胶囊区文案: ");
            sb2.append(defaultContent.getText());
            sb2.append(", 文字颜色: ");
            sb2.append(defaultContent.getTextColor());
            campaignLogger.d("MultiState", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2310681FPz(ResourceMaterial resourceMaterial, String activityId, C1FQQ listener) {
        super(resourceMaterial, activityId, listener);
        Intrinsics.checkNotNullParameter(resourceMaterial, "resourceMaterial");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }
}
