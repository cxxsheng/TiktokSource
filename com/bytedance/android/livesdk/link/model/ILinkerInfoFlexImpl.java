package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267720AUl;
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
public class ILinkerInfoFlexImpl extends FlexModelBase<ILinkerInfo> implements ILinkerInfo, C07WH {
    public final List<ILinkedUserInfo> linkedUserInfos;

    public ILinkerInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerInfo
    public List<ILinkedUserInfo> getLinkedUserInfos() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerInfo.Companion.getClass();
        return (List) dataNode.get(C267720AUl.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerInfo.Companion.getClass();
        dataNode.initWith(reader, C267720AUl.LIZJ);
    }
}
