package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2528509om;
import com.bytedance.android.livesdk.link.model.IMvpListInfo;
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
public class IMvpListInfoFlexImpl extends FlexModelBase<IMvpListInfo> implements IMvpListInfo, C07WH {
    public final String anchorId;
    public List<? extends IMvpListInfo.IMvpExtra> rankList;

    public IMvpListInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IMvpListInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo
    public String getAnchorId() {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.Companion.getClass();
        Long l = (Long) dataNode.get(C2528509om.LIZJ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo
    public List<IMvpListInfo.IMvpExtra> getRankList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.Companion.getClass();
        return (List) dataNode.get(C2528509om.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IMvpListInfo
    public void setRankList(List<? extends IMvpListInfo.IMvpExtra> list) {
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.Companion.getClass();
        dataNode.set(C2528509om.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMvpListInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IMvpListInfo.Companion.getClass();
        dataNode.initWith(reader, C2528509om.LIZLLL);
    }
}
