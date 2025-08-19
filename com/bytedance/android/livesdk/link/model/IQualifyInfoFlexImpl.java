package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX4;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IQualifyInfoFlexImpl extends FlexModelBase<IQualifyInfo> implements IQualifyInfo, C07WH {
    public final long count;
    public final IText desc;
    public CachedModelProperty<IText> descDelegate;
    public final boolean showProgress;
    public final long targetCount;
    public final String title;

    @Override // com.bytedance.android.livesdk.link.model.IQualifyInfo
    public IText getDesc() {
        return this.descDelegate.getValue();
    }

    public IQualifyInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IQualifyInfo.class));
        IQualifyInfo.Companion.getClass();
        this.descDelegate = new CachedModelProperty<>(getDataNode(), C0AX4.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IQualifyInfo
    public long getCount() {
        FlexDataNode dataNode = getDataNode();
        IQualifyInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AX4.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IQualifyInfo
    public boolean getShowProgress() {
        FlexDataNode dataNode = getDataNode();
        IQualifyInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AX4.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IQualifyInfo
    public long getTargetCount() {
        FlexDataNode dataNode = getDataNode();
        IQualifyInfo.Companion.getClass();
        return ((Long) dataNode.get(C0AX4.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IQualifyInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IQualifyInfo.Companion.getClass();
        return (String) dataNode.get(C0AX4.LJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IQualifyInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IQualifyInfo.Companion.getClass();
        this.descDelegate = new CachedModelProperty<>(getDataNode(), C0AX4.LIZLLL, null);
        getDataNode().initWith(reader, C0AX4.LJI);
    }
}
