package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVT;
import com.bytedance.android.livesdk.link.model.IBasicInfo;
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
public class IBasicInfoFlexImpl extends FlexModelBase<IBasicInfo> implements IBasicInfo, C07WH {
    public final IBasicInfo.CountDown countdown;
    public NullableCachedModelProperty<IBasicInfo.CountDown> countdownDelegate;
    public final String description;
    public final String registerButtonText;
    public final String ruleUrl;
    public final String title;

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo
    public IBasicInfo.CountDown getCountdown() {
        return this.countdownDelegate.getValue();
    }

    public IBasicInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBasicInfo.class));
        IBasicInfo.Companion.getClass();
        this.countdownDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVT.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo
    public String getDescription() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.Companion.getClass();
        return (String) dataNode.get(C0AVT.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo
    public String getRegisterButtonText() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.Companion.getClass();
        return (String) dataNode.get(C0AVT.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo
    public String getRuleUrl() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.Companion.getClass();
        return (String) dataNode.get(C0AVT.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBasicInfo
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IBasicInfo.Companion.getClass();
        return (String) dataNode.get(C0AVT.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBasicInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBasicInfo.Companion.getClass();
        this.countdownDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AVT.LJFF, null);
        getDataNode().initWith(reader, C0AVT.LJI);
    }
}
