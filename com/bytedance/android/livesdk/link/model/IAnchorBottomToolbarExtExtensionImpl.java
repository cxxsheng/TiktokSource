package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C2584309xm;
import com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar;
import com.bytedance.android.livesdkapi.depend.model.live.IAudienceLinkmicEntranceInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorBottomToolbarExtExtensionImpl extends ModelExtensionBase<IAnchorBottomToolbar, IAnchorBottomToolbarExt> implements IAnchorBottomToolbarExt, C07WH {
    public final IAnchorLinkmicEntranceInfo anchorLinkmicentrance;
    public NullableCachedModelProperty<IAnchorLinkmicEntranceInfo> anchorLinkmicentranceDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorBottomToolbarExt
    public IAnchorLinkmicEntranceInfo getAnchorLinkmicentrance() {
        return this.anchorLinkmicentranceDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IAnchorBottomToolbar
    public final IAudienceLinkmicEntranceInfo getAudienceLinkmicEntrance() {
        return getFlexInstance().getAudienceLinkmicEntrance();
    }

    public IAnchorBottomToolbarExtExtensionImpl() {
        this((IAnchorBottomToolbar) ((FlexModel) C21248617yr.LIZLLL(IAnchorBottomToolbar.class)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IAnchorBottomToolbarExtExtensionImpl(IAnchorBottomToolbar flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        IAnchorBottomToolbarExt.Companion.getClass();
        this.anchorLinkmicentranceDelegate = new NullableCachedModelProperty<>(this.rootInternal.getDataNode(), C2584309xm.LIZIZ, null);
    }
}
