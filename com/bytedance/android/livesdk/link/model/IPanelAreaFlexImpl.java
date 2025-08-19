package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPanelAreaFlexImpl extends FlexModelBase<IPanelArea> implements IPanelArea, C07WH {
    public final IContentArea content;
    public NullableCachedModelProperty<IContentArea> contentDelegate;
    public final IPKRecordListArea recordList;
    public NullableCachedModelProperty<IPKRecordListArea> recordListDelegate;
    public final IRivalsArea rivals;
    public NullableCachedModelProperty<IRivalsArea> rivalsDelegate;
    public final ITitleArea title;
    public NullableCachedModelProperty<ITitleArea> titleDelegate;
    public final Integer uiType;
    public final IUserListArea userList;
    public NullableCachedModelProperty<IUserListArea> userListDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public IContentArea getContent() {
        return this.contentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public IPKRecordListArea getRecordList() {
        return this.recordListDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public IRivalsArea getRivals() {
        return this.rivalsDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public ITitleArea getTitle() {
        return this.titleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public IUserListArea getUserList() {
        return this.userListDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelArea
    public Integer getUiType() {
        FlexDataNode dataNode = getDataNode();
        IPanelArea.Companion.getClass();
        return (Integer) dataNode.get(C0AVY.LIZIZ, null);
    }

    public IPanelAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelArea.class));
        IPanelArea.Companion.getClass();
        this.titleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LIZJ, null);
        this.rivalsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LIZLLL, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJ, null);
        this.userListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJFF, null);
        this.recordListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJI, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPanelArea.Companion.getClass();
        this.titleDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LIZJ, null);
        this.rivalsDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LIZLLL, null);
        this.contentDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJ, null);
        this.userListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJFF, null);
        this.recordListDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVY.LJI, null);
        getDataNode().initWith(reader, C0AVY.LJII);
    }
}
