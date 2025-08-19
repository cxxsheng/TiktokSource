package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AE1;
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
public class ILinkerChangeMultiPkTabOrTeamInfoContentFlexImpl extends FlexModelBase<ILinkerChangeMultiPkTabOrTeamInfoContent> implements ILinkerChangeMultiPkTabOrTeamInfoContent, C07WH {
    public final IMultiPKModeInfo multiPKModeInfo;
    public NullableCachedModelProperty<IMultiPKModeInfo> multiPKModeInfoDelegate;
    public final String toast;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerChangeMultiPkTabOrTeamInfoContent
    public IMultiPKModeInfo getMultiPKModeInfo() {
        return this.multiPKModeInfoDelegate.getValue();
    }

    public ILinkerChangeMultiPkTabOrTeamInfoContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerChangeMultiPkTabOrTeamInfoContent.class));
        ILinkerChangeMultiPkTabOrTeamInfoContent.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AE1.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerChangeMultiPkTabOrTeamInfoContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkerChangeMultiPkTabOrTeamInfoContent.Companion.getClass();
        return (String) dataNode.get(C0AE1.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerChangeMultiPkTabOrTeamInfoContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerChangeMultiPkTabOrTeamInfoContent.Companion.getClass();
        this.multiPKModeInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AE1.LIZIZ, null);
        getDataNode().initWith(reader, C0AE1.LIZLLL);
    }
}
