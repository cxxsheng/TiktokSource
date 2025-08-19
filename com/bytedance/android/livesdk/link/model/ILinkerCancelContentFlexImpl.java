package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUW;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerCancelContentFlexImpl extends FlexModelBase<ILinkerCancelContent> implements ILinkerCancelContent, C07WH {
    public final int inviteSource;
    public final String toast;

    public ILinkerCancelContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerCancelContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerCancelContent
    public int getInviteSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkerCancelContent.Companion.getClass();
        return ((Integer) dataNode.get(C0AUW.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerCancelContent
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkerCancelContent.Companion.getClass();
        return (String) dataNode.get(C0AUW.LIZJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerCancelContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerCancelContent.Companion.getClass();
        dataNode.initWith(reader, C0AUW.LIZLLL);
    }
}
