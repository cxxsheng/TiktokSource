package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerSwitchChannelCancelContentFlexImpl extends FlexModelBase<ILinkerSwitchChannelCancelContent> implements ILinkerSwitchChannelCancelContent, C07WH {
    public ILinkerCancelContent cancelContent;
    public CachedModelProperty<ILinkerCancelContent> cancelContentDelegate;

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelCancelContent
    public ILinkerCancelContent getCancelContent() {
        return this.cancelContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelCancelContent
    public void setCancelContent(ILinkerCancelContent value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.cancelContentDelegate.setValue(value);
    }

    public ILinkerSwitchChannelCancelContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerSwitchChannelCancelContent.class));
        ILinkerSwitchChannelCancelContent.Companion.getClass();
        this.cancelContentDelegate = new CachedModelProperty<>(getDataNode(), C0AUX.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerSwitchChannelCancelContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkerSwitchChannelCancelContent.Companion.getClass();
        this.cancelContentDelegate = new CachedModelProperty<>(getDataNode(), C0AUX.LIZIZ, null);
        getDataNode().initWith(reader, C0AUX.LIZJ);
    }
}
