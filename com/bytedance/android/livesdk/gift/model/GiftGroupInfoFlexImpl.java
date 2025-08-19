package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKJ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GiftGroupInfoFlexImpl extends FlexModelBase<GiftGroupInfo> implements GiftGroupInfo, C07WH {
    public int groupCount;
    public String groupText;

    public GiftGroupInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftGroupInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftGroupInfo
    public int getGroupCount() {
        FlexDataNode dataNode = getDataNode();
        GiftGroupInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AKJ.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftGroupInfo
    public String getGroupText() {
        FlexDataNode dataNode = getDataNode();
        GiftGroupInfo.Companion.getClass();
        return (String) dataNode.get(C0AKJ.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftGroupInfo
    public void setGroupText(String str) {
        FlexDataNode dataNode = getDataNode();
        GiftGroupInfo.Companion.getClass();
        dataNode.set(C0AKJ.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftGroupInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        GiftGroupInfo.Companion.getClass();
        dataNode.initWith(reader, C0AKJ.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftGroupInfo
    public void setGroupCount(int i) {
        FlexDataNode dataNode = getDataNode();
        GiftGroupInfo.Companion.getClass();
        dataNode.set(C0AKJ.LIZIZ, Integer.valueOf(i));
    }
}
