package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupItem;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.context.STAIModelResult;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.service.service.IExternalSTService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHG implements IExternalSTService {
    public static final C0MHG LIZ = new C0MHG();

    public final void LIZ(FragmentActivity activity, IExternalSTService.AIGroupPhotoStartParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAIGroupPhoto, params = ");
        sb.append(params);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        if (ShootTogetherHelper.LJIIIIZZ(true)) {
            return;
        }
        C0MHB c0mhb = new C0MHB(activity);
        c0mhb.LIZIZ = params.getEnterFrom();
        c0mhb.LIZJ = params.getEnterMethod();
        c0mhb.LJ = params.getConversationId();
        IExternalSTService.AIPhotoEffectModel effectModel = params.getEffectModel();
        if (effectModel != null) {
            AIGroupItem aIGroupItem = new AIGroupItem();
            aIGroupItem.setType(effectModel.getType());
            aIGroupItem.setStyleId(effectModel.getEffectId());
            aIGroupItem.setMemberCount(effectModel.getSlotNum());
            aIGroupItem.setImageUrl(effectModel.getCoverUrl());
            aIGroupItem.setExtra(effectModel.getExtra());
            c0mhb.LJFF = aIGroupItem;
        }
        String aiModelId = params.getAiModelId();
        if (aiModelId != null) {
            c0mhb.LJII = new STAIModelResult(aiModelId, null);
        }
        c0mhb.LJI = params.getShootResult();
        new C0MHM(c0mhb, new C0MHI("0", Boolean.FALSE)).LIZLLL();
    }
}
