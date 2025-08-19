package com.bytedance.android.livesdk.link.model.main;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IMainBanUserExtensionImpl extends ModelExtensionBase<IBanUser, IMainBanUser> implements IMainBanUser, C07WH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMainBanUserExtensionImpl(IBanUser flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final String getReason() {
        return getFlexInstance().getReason();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final String getSchemaUrl() {
        return getFlexInstance().getSchemaUrl();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final String getUrl() {
        return getFlexInstance().getUrl();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final String getUserId() {
        return getFlexInstance().getUserId();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final void setReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getFlexInstance().setReason(str);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBanUser
    public final void setUserId(String str) {
        getFlexInstance().setUserId(str);
    }

    public IMainBanUserExtensionImpl() {
        this((IBanUser) ((FlexModel) C21248617yr.LIZLLL(IBanUser.class)));
    }
}
