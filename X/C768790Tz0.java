package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceFeatureTags;
import com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceApplyComponent$requestAipInternal$1;
import com.ss.android.ugc.aweme.tools.infini.aienhance.apply.AiEnhanceDataComponent;
import com.ss.android.ugc.aweme.tools.infini.aienhance.model.AIEnhanceApplyResourceModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tz0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768790Tz0 implements InterfaceC768840Tz5<AigcEnhanceAlgorithmModel> {
    public final /* synthetic */ InterfaceC768840Tz5<AIEnhanceApplyResourceModel> LIZ;
    public final /* synthetic */ AiEnhanceDataComponent LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ C768150Txy LJ;

    @Override // X.InterfaceC768840Tz5
    public final void LIZ(AigcEnhanceFeatureTags tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZIZ(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
    }

    @Override // X.InterfaceC768840Tz5
    public final void onProgress(int i) {
        InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.onProgress((int) (i * 0.3f));
        }
    }

    @Override // X.InterfaceC768840Tz5
    public final void onSuccess(Object obj, String key) {
        AigcEnhanceAlgorithmModel result = (AigcEnhanceAlgorithmModel) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(result, "result");
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAIEnhance] onSuccess: ");
        sb.append(key);
        sb.append(", ");
        sb.append(result);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
        InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.LIZ(result.getFeatureTags());
        }
        AiEnhanceDataComponent aiEnhanceDataComponent = this.LIZIZ;
        aiEnhanceDataComponent.s0().LIZIZ(new C1376410loS(this.LIZJ, this.LIZLLL, result, this.LJ.LIZJ), new C768830Tz4(this.LIZ));
    }

    @Override // X.InterfaceC768840Tz5
    public final void LIZJ(String key, String errorMsg, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestAIEnhance] onFailed: ");
        sb.append(key);
        sb.append(", ");
        sb.append(errorMsg);
        C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
        InterfaceC768840Tz5<AIEnhanceApplyResourceModel> interfaceC768840Tz5 = this.LIZ;
        if (interfaceC768840Tz5 != null) {
            interfaceC768840Tz5.LIZJ(key, errorMsg, str);
        }
    }

    public C768790Tz0(AiEnhanceApplyComponent$requestAipInternal$1 aiEnhanceApplyComponent$requestAipInternal$1, AiEnhanceDataComponent aiEnhanceDataComponent, String str, String str2, C768150Txy c768150Txy) {
        this.LIZ = aiEnhanceApplyComponent$requestAipInternal$1;
        this.LIZIZ = aiEnhanceDataComponent;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = c768150Txy;
    }
}
