package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C262350A9u;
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
public class CityEffectDataFlexImpl extends FlexModelBase<CityEffectData> implements CityEffectData, C07WH {
    public String city;
    public IImageModel cityEffect;
    public NullableCachedModelProperty<IImageModel> cityEffectDelegate;
    public List<Long> showEffectUserIdList;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public IImageModel getCityEffect() {
        return this.cityEffectDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public void setCityEffect(IImageModel iImageModel) {
        this.cityEffectDelegate.setValue(iImageModel);
    }

    public CityEffectDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CityEffectData.class));
        CityEffectData.Companion.getClass();
        this.cityEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C262350A9u.LIZIZ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public String getCity() {
        FlexDataNode dataNode = getDataNode();
        CityEffectData.Companion.getClass();
        return (String) dataNode.get(C262350A9u.LIZJ, null);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public List<Long> getShowEffectUserIdList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        CityEffectData.Companion.getClass();
        return (List) dataNode.get(C262350A9u.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public void setCity(String str) {
        FlexDataNode dataNode = getDataNode();
        CityEffectData.Companion.getClass();
        dataNode.set(C262350A9u.LIZJ, str);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.CityEffectData
    public void setShowEffectUserIdList(List<Long> list) {
        FlexDataNode dataNode = getDataNode();
        CityEffectData.Companion.getClass();
        dataNode.set(C262350A9u.LIZLLL, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CityEffectDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        CityEffectData.Companion.getClass();
        this.cityEffectDelegate = new NullableCachedModelProperty<>(getDataNode(), C262350A9u.LIZIZ, null);
        getDataNode().initWith(reader, C262350A9u.LJ);
    }
}
