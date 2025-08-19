package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268280AWp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IFeedBackInfoOptionFlexImpl extends FlexModelBase<IFeedBackInfoOption> implements IFeedBackInfoOption, C07WH {
    public final boolean isSelect;
    public final String key;
    public final int tendency;
    public final String text;

    public IFeedBackInfoOptionFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IFeedBackInfoOption.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfoOption
    public String getKey() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfoOption.Companion.getClass();
        return (String) dataNode.get(C268280AWp.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfoOption
    public int getTendency() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfoOption.Companion.getClass();
        return ((Integer) dataNode.get(C268280AWp.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfoOption
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfoOption.Companion.getClass();
        return (String) dataNode.get(C268280AWp.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IFeedBackInfoOption
    public boolean isSelect() {
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfoOption.Companion.getClass();
        return ((Boolean) dataNode.get(C268280AWp.LJ, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFeedBackInfoOptionFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IFeedBackInfoOption.Companion.getClass();
        dataNode.initWith(reader, C268280AWp.LJFF);
    }
}
