package com.bytedance.android.live.base.model;

import X.C07WH;
import X.C0AJ6;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IFlexImageModelFlexImpl extends FlexModelBase<IFlexImageModel> implements IFlexImageModel, C07WH {
    public final List<Long> flexSetting;
    public final List<Long> textSetting;
    public final long topBorderHeight;
    public final String uri;
    public final List<String> urlList;

    public IFlexImageModelFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFlexImageModel.class));
    }

    @Override // com.bytedance.android.live.base.model.IFlexImageModel
    public List<Long> getFlexSetting() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        List<Long> list = (List) dataNode.get(C0AJ6.LIZLLL, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.base.model.IFlexImageModel
    public List<Long> getTextSetting() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        List<Long> list = (List) dataNode.get(C0AJ6.LJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.base.model.IFlexImageModel
    public long getTopBorderHeight() {
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        return ((Long) dataNode.get(C0AJ6.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.base.model.IFlexImageModel
    public String getUri() {
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        return (String) dataNode.get(C0AJ6.LIZJ, null);
    }

    @Override // com.bytedance.android.live.base.model.IFlexImageModel
    public List<String> getUrlList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        return (List) dataNode.get(C0AJ6.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFlexImageModelFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFlexImageModel.Companion.getClass();
        dataNode.initWith(reader, C0AJ6.LJI);
    }
}
