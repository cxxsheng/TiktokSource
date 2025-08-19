package com.bytedance.android.live.liveinteract.multiscene;

import X.C07WH;
import X.C0AA9;
import com.bytedance.android.live.base.model.user.IBaseUser;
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
public class ITeamContributorTopListFlexImpl extends FlexModelBase<ITeamContributorTopList> implements ITeamContributorTopList, C07WH {
    public List<? extends IBaseUser> userList;

    public ITeamContributorTopListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ITeamContributorTopList.class));
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamContributorTopList
    public List<IBaseUser> getUserList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ITeamContributorTopList.Companion.getClass();
        return (List) dataNode.get(C0AA9.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.liveinteract.multiscene.ITeamContributorTopList
    public void setUserList(List<? extends IBaseUser> list) {
        FlexDataNode dataNode = getDataNode();
        ITeamContributorTopList.Companion.getClass();
        dataNode.set(C0AA9.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ITeamContributorTopListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ITeamContributorTopList.Companion.getClass();
        dataNode.initWith(reader, C0AA9.LIZJ);
    }
}
