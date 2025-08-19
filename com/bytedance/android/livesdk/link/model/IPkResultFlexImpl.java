package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUM;
import com.bytedance.android.live.api.IImageModel;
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
public class IPkResultFlexImpl extends FlexModelBase<IPkResult> implements IPkResult, C07WH {
    public final List<IPKResultPointsDescription> descriptions;
    public IImageModel energyImg;
    public NullableCachedModelProperty<IImageModel> energyImgDelegate;
    public IImageModel resultImg;
    public NullableCachedModelProperty<IImageModel> resultImgDelegate;
    public String resultStr;

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public IImageModel getEnergyImg() {
        return this.energyImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public IImageModel getResultImg() {
        return this.resultImgDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public void setEnergyImg(IImageModel iImageModel) {
        this.energyImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public void setResultImg(IImageModel iImageModel) {
        this.resultImgDelegate.setValue(iImageModel);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public List<IPKResultPointsDescription> getDescriptions() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPkResult.Companion.getClass();
        return (List) dataNode.get(C0AUM.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public String getResultStr() {
        FlexDataNode dataNode = getDataNode();
        IPkResult.Companion.getClass();
        return (String) dataNode.get(C0AUM.LIZLLL, null);
    }

    public IPkResultFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkResult.class));
        IPkResult.Companion.getClass();
        this.resultImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUM.LIZIZ, null);
        this.energyImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUM.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkResult
    public void setResultStr(String str) {
        FlexDataNode dataNode = getDataNode();
        IPkResult.Companion.getClass();
        dataNode.set(C0AUM.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkResultFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkResult.Companion.getClass();
        this.resultImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUM.LIZIZ, null);
        this.energyImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AUM.LIZJ, null);
        getDataNode().initWith(reader, C0AUM.LJFF);
    }
}
