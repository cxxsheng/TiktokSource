package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267610AUa;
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
public class ILinkerLinkedListChangeContentFlexImpl extends FlexModelBase<ILinkerLinkedListChangeContent> implements ILinkerLinkedListChangeContent, C07WH {
    public final List<IAnchorLinkUser> linkUsers;
    public final long version;

    public ILinkerLinkedListChangeContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerLinkedListChangeContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLinkedListChangeContent
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerLinkedListChangeContent.Companion.getClass();
        return (List) dataNode.get(C267610AUa.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerLinkedListChangeContent
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerLinkedListChangeContent.Companion.getClass();
        return ((Long) dataNode.get(C267610AUa.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerLinkedListChangeContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerLinkedListChangeContent.Companion.getClass();
        dataNode.initWith(reader, C267610AUa.LIZLLL);
    }
}
