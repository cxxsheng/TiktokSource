package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVU;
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
public class IUserListAreaFlexImpl extends FlexModelBase<IUserListArea> implements IUserListArea, C07WH {
    public final String emptyTxt;
    public final String name;
    public final List<IUser> users;

    public IUserListAreaFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IUserListArea.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserListArea
    public String getEmptyTxt() {
        FlexDataNode dataNode = getDataNode();
        IUserListArea.Companion.getClass();
        return (String) dataNode.get(C0AVU.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserListArea
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        IUserListArea.Companion.getClass();
        return (String) dataNode.get(C0AVU.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IUserListArea
    public List<IUser> getUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IUserListArea.Companion.getClass();
        return (List) dataNode.get(C0AVU.LIZLLL, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IUserListAreaFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IUserListArea.Companion.getClass();
        dataNode.initWith(reader, C0AVU.LJ);
    }
}
