package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractStickerCheckUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash.FlashMobInteractStickerViewNew;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338490kpI extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        InteractStickerCheckUtils interactStickerCheckUtils = InteractStickerCheckUtils.INSTANCE;
        InteractStickerStruct interactStickerStruct = this.LIZ;
        interactStickerCheckUtils.getClass();
        C1338500kpJ c1338500kpJLIZ = InteractStickerCheckUtils.LIZ(interactStickerStruct);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("flash_mob_id_error", c1338500kpJLIZ.LIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("flash_mob_text_error", c1338500kpJLIZ.LIZIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("flash_mob_text_info_error", c1338500kpJLIZ.LIZJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("flash_mob_text_num_error", c1338500kpJLIZ.LIZLLL ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("flash_mob_feed_check_struct", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "mobFlashMobFeedCheckStruct", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
        InteractStickerStruct interactStickerStruct2 = this.LIZ;
        if (interactStickerStruct2 != null && (flashMobInfoStruct = interactStickerStruct2.flashMobInfo) != null) {
            str = flashMobInfoStruct.text;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ((C21629519e6.LJJJIL(this.LIZIZ) && !ABManager.getInstance().getBooleanValue(true, "image_mode_support_flash_mob_feed", 31744, true)) || ComplianceServiceProvider.teenModeService().isTeenModeON() || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() || ComplianceServiceProvider.businessService().isGuestMode()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[FlashInteractStickerComponent#createView]");
        InterfaceC1665500tKj interfaceC1665500tKj = this.LIZJ;
        if (interfaceC1665500tKj != null) {
            Intrinsics.checkNotNull(interfaceC1665500tKj);
            return interfaceC1665500tKj;
        }
        FlashMobInteractStickerViewNew flashMobInteractStickerViewNew = new FlashMobInteractStickerViewNew(context, null);
        this.LIZJ = flashMobInteractStickerViewNew;
        return flashMobInteractStickerViewNew;
    }
}
