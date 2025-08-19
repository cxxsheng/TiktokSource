package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267650AUe;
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
public class ILinkerWaitingListChangeContentFlexImpl extends FlexModelBase<ILinkerWaitingListChangeContent> implements ILinkerWaitingListChangeContent, C07WH {
    public final List<IAnchorLinkUser> linkUsers;
    public final long version;

    public ILinkerWaitingListChangeContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerWaitingListChangeContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerWaitingListChangeContent
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkerWaitingListChangeContent.Companion.getClass();
        return (List) dataNode.get(C267650AUe.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerWaitingListChangeContent
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        ILinkerWaitingListChangeContent.Companion.getClass();
        return ((Long) dataNode.get(C267650AUe.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerWaitingListChangeContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerWaitingListChangeContent.Companion.getClass();
        dataNode.initWith(reader, C267650AUe.LIZLLL);
    }
}
