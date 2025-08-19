package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AV3;
import com.bytedance.android.livesdk.link.model.IRegisteredUserGroup;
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
public class IRegisteredUserGroupFlexImpl extends FlexModelBase<IRegisteredUserGroup> implements IRegisteredUserGroup, C07WH {
    public final String emptyText;
    public final String name;
    public final List<IRegisteredUserGroup.IRegisteredUser> users;

    public IRegisteredUserGroupFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRegisteredUserGroup.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IRegisteredUserGroup
    public String getEmptyText() {
        FlexDataNode dataNode = getDataNode();
        IRegisteredUserGroup.Companion.getClass();
        return (String) dataNode.get(C0AV3.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRegisteredUserGroup
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IRegisteredUserGroup.Companion.getClass();
        return (String) dataNode.get(C0AV3.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRegisteredUserGroup
    public List<IRegisteredUserGroup.IRegisteredUser> getUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRegisteredUserGroup.Companion.getClass();
        return (List) dataNode.get(C0AV3.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRegisteredUserGroupFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRegisteredUserGroup.Companion.getClass();
        dataNode.initWith(reader, C0AV3.LJ);
    }
}
