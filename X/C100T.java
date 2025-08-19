package X;

import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IFlowControlService;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.100T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C100T implements IFlowControlService {
    public final CreationData a;

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final String getActionTag() {
        return "IMRedPacketDiyEditorInitFlowControl";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final FlowPage getFlowPage() {
        return FlowPage.EDITOR;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final boolean isAsync() {
        return IFlowControlService.DefaultImpls.isAsync(this);
    }

    public C100T(CreationData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    public final Function0<Unit> processFlowAsync(Serializable serializable, IFlowControlService.AsyncResultCallback asyncResultCallback) {
        return IFlowControlService.DefaultImpls.processFlowAsync(this, serializable, asyncResultCallback);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    @Override // com.ss.android.ugc.aweme.services.composer.IFlowControlService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean processFlow(java.io.Serializable r7, com.ss.android.ugc.aweme.services.composer.IFlowResultCallback r8) {
        /*
            r6 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLLJ(r0)
            r5 = 1
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L19
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorMusic(r0)
        L19:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorAutoCaption(r0)
        L24:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            java.lang.String r4 = "chat_redpacket_cover_edit_retry"
            java.lang.String r3 = "params_for_activity"
            java.lang.String r2 = "2025mango"
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughData r0 = r0.getPassThroughData()     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L72
            java.util.Map r1 = r0.getComposerMob()     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L72
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L66
            r0 = r0 ^ 1
            if (r0 == 0) goto L72
            boolean r0 = r1.containsKey(r4)     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L72
            r0 = 1
            if (r0 == 0) goto L72
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> L66
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L66
            if (r1 == 0) goto L72
            boolean r0 = r1.containsKey(r3)     // Catch: java.lang.Throwable -> L66
            if (r0 != r5) goto L72
            java.lang.Object r0 = r1.get(r3)     // Catch: java.lang.Throwable -> L66
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> L66
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)     // Catch: java.lang.Throwable -> L66
            if (r0 == 0) goto L72
            goto L7d
        L66:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.t.inf.co.wi.IMRedPacketDiyEditorInitFlowControl"
            java.lang.String r2 = "hitMango"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L72:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorEffect(r0)
        L7d:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorCustomSticker(r0)
        L88:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorStickerSetDuration(r0)
        L93:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.a
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig r0 = r0.getFeatureConfig()
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigUtilsKt.forceCloseEditorDynamicSticker(r0)
        L9e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C100T.processFlow(java.io.Serializable, com.ss.android.ugc.aweme.services.composer.IFlowResultCallback):boolean");
    }
}
