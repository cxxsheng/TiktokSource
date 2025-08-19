package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268320AWt;
import com.bytedance.android.live.base.model.user.IBaseUser;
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
public class ILinkRecordFlexImpl extends FlexModelBase<ILinkRecord> implements ILinkRecord, C07WH {
    public final Long count;
    public final Long endTime;
    public final Long startTime;
    public final IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecord
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    public ILinkRecordFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkRecord.class));
        ILinkRecord.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C268320AWt.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecord
    public Long getCount() {
        FlexDataNode dataNode = getDataNode();
        ILinkRecord.Companion.getClass();
        return (Long) dataNode.get(C268320AWt.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecord
    public Long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkRecord.Companion.getClass();
        return (Long) dataNode.get(C268320AWt.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkRecord
    public Long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        ILinkRecord.Companion.getClass();
        return (Long) dataNode.get(C268320AWt.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkRecordFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkRecord.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), C268320AWt.LIZIZ, null);
        getDataNode().initWith(reader, C268320AWt.LJFF);
    }
}
