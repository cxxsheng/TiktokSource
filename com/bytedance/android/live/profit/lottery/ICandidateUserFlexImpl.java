package com.bytedance.android.live.profit.lottery;

import X.C07WH;
import X.C21081317Uy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ICandidateUserFlexImpl extends FlexModelBase<ICandidateUser> implements ICandidateUser, C07WH {
    public final long _userId;
    public final String _userOpenId;
    public final String avatarUrl;
    public final String secUserId;
    public final String userName;

    public ICandidateUserFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICandidateUser.class));
    }

    @Override // com.bytedance.android.live.profit.lottery.ICandidateUser
    public String getAvatarUrl() {
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        return (String) dataNode.get(C21081317Uy.LIZJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ICandidateUser
    public String getSecUserId() {
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        return (String) dataNode.get(C21081317Uy.LJ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ICandidateUser
    public String getUserName() {
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        return (String) dataNode.get(C21081317Uy.LIZIZ, "");
    }

    @Override // com.bytedance.android.live.profit.lottery.ICandidateUser
    public long get_userId() {
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        return ((Long) dataNode.get(C21081317Uy.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.lottery.ICandidateUser
    public String get_userOpenId() {
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        return (String) dataNode.get(C21081317Uy.LJFF, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICandidateUserFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ICandidateUser.Companion.getClass();
        dataNode.initWith(reader, C21081317Uy.LJI);
    }
}
