package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268330AWu;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleActivityUserFlexImpl extends FlexModelBase<IBattleActivityUser> implements IBattleActivityUser, C07WH {
    public final String activityName;
    public final List<IImageModel> backgroundList;
    public final IImageModel buttonImage;
    public NullableCachedModelProperty<IImageModel> buttonImageDelegate;
    public final IText displayTabText;
    public NullableCachedModelProperty<IText> displayTabTextDelegate;
    public final boolean isValid;
    public final List<IBattleRivalTag> labelList;
    public final String reasonMessage;
    public final String subTabText;
    public final long userId;
    public final String userIdStr;

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public IImageModel getButtonImage() {
        return this.buttonImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public IText getDisplayTabText() {
        return this.displayTabTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public String getActivityName() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (String) dataNode.get(C268330AWu.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public List<IImageModel> getBackgroundList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (List) dataNode.get(C268330AWu.LJIIJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public List<IBattleRivalTag> getLabelList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (List) dataNode.get(C268330AWu.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public String getReasonMessage() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (String) dataNode.get(C268330AWu.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public String getSubTabText() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (String) dataNode.get(C268330AWu.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public long getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return ((Long) dataNode.get(C268330AWu.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public String getUserIdStr() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return (String) dataNode.get(C268330AWu.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityUser
    public boolean isValid() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityUser.Companion.getClass();
        return ((Boolean) dataNode.get(C268330AWu.LJII, Boolean.FALSE)).booleanValue();
    }

    public IBattleActivityUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleActivityUser.class));
        IBattleActivityUser.Companion.getClass();
        this.displayTabTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C268330AWu.LIZJ, null);
        this.buttonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268330AWu.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleActivityUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleActivityUser.Companion.getClass();
        this.displayTabTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C268330AWu.LIZJ, null);
        this.buttonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C268330AWu.LJIIIZ, null);
        getDataNode().initWith(reader, C268330AWu.LJIIJJI);
    }
}
