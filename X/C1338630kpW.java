package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractStickerCheckUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.setting.HashTagStickerNewStyle;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.hashtag.HashTagInteractStickerViewNew;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338630kpW extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC946720adP
    public final boolean LIZJ() {
        String hashtagId;
        int i;
        int i2;
        int i3;
        HashtagStruct hashtagInfo;
        HashtagStruct hashtagInfo2;
        String str;
        HashtagStruct hashtagInfo3;
        HashtagStruct hashtagInfo4;
        InteractStickerCheckUtils interactStickerCheckUtils = InteractStickerCheckUtils.INSTANCE;
        InteractStickerStruct interactStickerStruct = this.LIZ;
        interactStickerCheckUtils.getClass();
        String hashtagName = null;
        if (interactStickerStruct != null && (hashtagInfo4 = interactStickerStruct.getHashtagInfo()) != null) {
            hashtagId = hashtagInfo4.getHashtagId();
        } else {
            hashtagId = null;
        }
        if (hashtagId == null) {
            i = 1;
        } else {
            i = 0;
        }
        if (interactStickerStruct != null && (hashtagInfo3 = interactStickerStruct.getHashtagInfo()) != null && hashtagInfo3.getHashtagName() != null) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        if (interactStickerStruct != null && (hashtagInfo2 = interactStickerStruct.getHashtagInfo()) != null && (str = hashtagInfo2.ugcSchema) != null && str.length() != 0) {
            i3 = 0;
        } else {
            i3 = 1;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("hash_tag_id_error", i);
        eventMapBuilderNewBuilder.appendParam("hash_tag_name_error", i2);
        eventMapBuilderNewBuilder.appendParam("hash_tag_ugc_schema_error", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hashtag_sticker_check_struct", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "com.ss.android.ugc.aweme.base.InteractStickerCheckUtils", "mobHashtagStickerStructCheck", "(Lcom/ss/android/ugc/aweme/sticker/data/InteractStickerStruct;)V", "0");
        InteractStickerStruct interactStickerStruct2 = this.LIZ;
        if (interactStickerStruct2 != null && (hashtagInfo = interactStickerStruct2.getHashtagInfo()) != null) {
            hashtagName = hashtagInfo.getHashtagName();
        }
        if (!TextUtils.isEmpty(hashtagName) && HashTagStickerNewStyle.getEnable() && !ComplianceServiceProvider.teenModeService().isTeenModeON() && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ToolsLogUtil.e(C418520GMl.LIZIZ, "[HashtagInteractStickerComponent#createView]");
        InterfaceC1665500tKj interfaceC1665500tKj = this.LIZJ;
        if (interfaceC1665500tKj != null) {
            Intrinsics.checkNotNull(interfaceC1665500tKj);
            return interfaceC1665500tKj;
        }
        HashTagInteractStickerViewNew hashTagInteractStickerViewNew = new HashTagInteractStickerViewNew(context, null);
        this.LIZJ = hashTagInteractStickerViewNew;
        return hashTagInteractStickerViewNew;
    }
}
