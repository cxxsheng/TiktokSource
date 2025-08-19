package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AU9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ICutShortCountFlexImpl extends FlexModelBase<ICutShortCount> implements ICutShortCount, C07WH {
    public final int count;
    public final int totalCount;

    public ICutShortCountFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICutShortCount.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ICutShortCount
    public int getCount() {
        FlexDataNode dataNode = getDataNode();
        ICutShortCount.Companion.getClass();
        return ((Integer) dataNode.get(C0AU9.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ICutShortCount
    public int getTotalCount() {
        FlexDataNode dataNode = getDataNode();
        ICutShortCount.Companion.getClass();
        return ((Integer) dataNode.get(C0AU9.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICutShortCountFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ICutShortCount.Companion.getClass();
        dataNode.initWith(reader, C0AU9.LIZLLL);
    }
}
