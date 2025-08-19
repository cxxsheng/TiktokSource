package X;

import com.bytedance.caijing.sdk.infra.base.api.env.ICJDeviceHelper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.11Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19513511Fy implements ICJDeviceHelper {
    @Override // com.bytedance.caijing.sdk.infra.base.api.env.ICJDeviceHelper
    public final boolean isPad() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }
}
