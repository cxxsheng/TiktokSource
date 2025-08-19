package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268120AVz;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPanelBtnFlexImpl extends FlexModelBase<IPanelBtn> implements IPanelBtn, C07WH {
    public final String buttonText;

    public IPanelBtnFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelBtn.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelBtn
    public String getButtonText() {
        FlexDataNode dataNode = getDataNode();
        IPanelBtn.Companion.getClass();
        return (String) dataNode.get(C268120AVz.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelBtnFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPanelBtn.Companion.getClass();
        dataNode.initWith(reader, C268120AVz.LIZJ);
    }
}
