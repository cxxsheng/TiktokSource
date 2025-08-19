package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;

/* renamed from: X.0l6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349000l6F implements IFetchEffectListByIdsListener {
    public final /* synthetic */ List LIZ;
    public final /* synthetic */ IExternalService LIZIZ;
    public final /* synthetic */ PublishVideoJumpActivity LIZJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
    public final void onFail(ExceptionResult exceptionResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEffect model onFailed mvId:");
        sb.append(this.LIZJ.f13114O);
        sb.append(", errMsg:");
        sb.append(exceptionResult.getMsg());
        CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
        PublishVideoJumpActivity publishVideoJumpActivity = this.LIZJ;
        publishVideoJumpActivity.g = null;
        if (publishVideoJumpActivity.l4()) {
            this.LIZJ.h4();
        } else {
            this.LIZJ.r4(this.LIZ);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectListResponse effectListResponse) {
        EffectListResponse effectListResponse2 = effectListResponse;
        if (effectListResponse2 != null && effectListResponse2.getData() != null && !effectListResponse2.getData().isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchEffect model onSuccess mvId:");
            sb.append(this.LIZJ.f13114O);
            CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb));
            this.LIZIZ.getEffectFetchService().downloadMvEffect(this.LIZJ, effectListResponse2.getData().get(0), new IEffectDownloadProgressListener() { // from class: X.0l6G
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download effect file onSuccess mvId:");
                    sb2.append(this.LIZ.LIZJ.f13114O);
                    CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                    PublishVideoJumpActivity publishVideoJumpActivity = this.LIZ.LIZJ;
                    publishVideoJumpActivity.g = effect;
                    if (publishVideoJumpActivity.l4()) {
                        PublishVideoJumpActivity publishVideoJumpActivity2 = this.LIZ.LIZJ;
                        publishVideoJumpActivity2.X3(100, publishVideoJumpActivity2.d);
                    }
                    C1349000l6F c1349000l6F = this.LIZ;
                    c1349000l6F.LIZJ.r4(c1349000l6F.LIZ);
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect, ExceptionResult exceptionResult) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("download effect file onFailed mvId:");
                    sb2.append(this.LIZ.LIZJ.f13114O);
                    sb2.append(", errMsg:");
                    sb2.append(exceptionResult.getMsg());
                    CrashlyticsWrapper.log("PublishVideoJumpActivity", StringBuilderCache.release(sb2));
                    PublishVideoJumpActivity publishVideoJumpActivity = this.LIZ.LIZJ;
                    publishVideoJumpActivity.g = null;
                    if (publishVideoJumpActivity.l4()) {
                        this.LIZ.LIZJ.h4();
                    } else {
                        C1349000l6F c1349000l6F = this.LIZ;
                        c1349000l6F.LIZJ.r4(c1349000l6F.LIZ);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect, int i, long j) {
                    if (this.LIZ.LIZJ.l4()) {
                        PublishVideoJumpActivity publishVideoJumpActivity = this.LIZ.LIZJ;
                        publishVideoJumpActivity.X3(i, publishVideoJumpActivity.d);
                    }
                }
            });
            return;
        }
        onFail(new ExceptionResult(2002));
    }

    public C1349000l6F(PublishVideoJumpActivity publishVideoJumpActivity, List list, IExternalService iExternalService) {
        this.LIZJ = publishVideoJumpActivity;
        this.LIZ = list;
        this.LIZIZ = iExternalService;
    }
}
