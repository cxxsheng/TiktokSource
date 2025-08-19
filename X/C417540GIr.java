package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc.model.AiProfileModelResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitRootComponent;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0GIr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417540GIr implements C0GFA {
    public final /* synthetic */ AIProfilePortraitRootComponent LIZ;
    public final /* synthetic */ CoroutineScope LIZIZ;

    @Override // X.C0GFA
    public final void onGetLoraMultiPortraitListFailed(AiPortraitModelListResponse aiPortraitModelListResponse) {
    }

    @Override // X.C0GFA
    public final void onGetUserSwitchPortraitModel(AiProfileModelResponse aiProfileModelResponse, AiPortraitModelListResponse aiPortraitModelListResponse) {
    }

    @Override // X.C0GFA
    public final void onGetLoraMultiPortraitListSuccess(AiPortraitModelListResponse data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ.g.setValue(data);
    }

    @Override // X.C0GFA
    public final void onGetDefaultPortraitModel(AiProfileModelResponse aiProfileModelResponse) {
        Integer numValueOf;
        String modeIdImpl;
        AiPortraitModelStruct model;
        if (aiProfileModelResponse != null && (model = aiProfileModelResponse.getModel()) != null) {
            numValueOf = Integer.valueOf(model.getTaskStatusImpl());
        } else {
            numValueOf = null;
        }
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFinished;
        int value = aiPortraitTaskStatusEnum.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            this.LIZ.e.setValue(TuplesKt.to(aiPortraitTaskStatusEnum, aiProfileModelResponse));
            Keva keva = C0GJP.LIZ;
            AiPortraitModelStruct model2 = aiProfileModelResponse.getModel();
            if (model2 != null) {
                modeIdImpl = model2.getModeIdImpl();
            } else {
                modeIdImpl = null;
            }
            C0GJP.LJI(modeIdImpl);
            CoroutineScopeKt.cancel$default(this.LIZIZ, null, 1, null);
            return;
        }
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum2 = AiPortraitTaskStatusEnum.AiPortraitRunning;
        int value2 = aiPortraitTaskStatusEnum2.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            this.LIZ.e.setValue(TuplesKt.to(aiPortraitTaskStatusEnum2, aiProfileModelResponse));
        } else {
            this.LIZ.e.setValue(TuplesKt.to(AiPortraitTaskStatusEnum.AiPortraitFailed, aiProfileModelResponse));
        }
    }

    public C417540GIr(AIProfilePortraitRootComponent aIProfilePortraitRootComponent, CoroutineScope coroutineScope) {
        this.LIZ = aIProfilePortraitRootComponent;
        this.LIZIZ = coroutineScope;
    }
}
