package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingUserList;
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
public class WaitingUserListFlexImpl extends FlexModelBase<WaitingUserList> implements WaitingUserList, C07WH {
    public final List<IWaitingListUser> users;

    public WaitingUserListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(WaitingUserList.class));
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.WaitingUserList
    public List<IWaitingListUser> getUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        WaitingUserList.Companion.getClass();
        return (List) dataNode.get(WaitingUserList.Companion.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WaitingUserListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        WaitingUserList.Companion.getClass();
        dataNode.initWith(reader, WaitingUserList.Companion.LIZJ);
    }
}
