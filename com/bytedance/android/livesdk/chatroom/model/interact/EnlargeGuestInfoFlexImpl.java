package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C2453809cj;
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
public class EnlargeGuestInfoFlexImpl extends FlexModelBase<EnlargeGuestInfo> implements EnlargeGuestInfo, C07WH {
    public List<String> _enlargedOpenIdList;
    public List<Long> _enlargedUserIdList;
    public int enlargeGuestType;
    public long maxMemberExceptEnlarge;
    public long sourceUILayoutMaxMembers;

    public EnlargeGuestInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(EnlargeGuestInfo.class));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public int getEnlargeGuestType() {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        return ((Integer) dataNode.get(C2453809cj.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public long getMaxMemberExceptEnlarge() {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        return ((Long) dataNode.get(C2453809cj.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public long getSourceUILayoutMaxMembers() {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        return ((Long) dataNode.get(C2453809cj.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public List<String> get_enlargedOpenIdList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        return (List) dataNode.get(C2453809cj.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public List<Long> get_enlargedUserIdList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        return (List) dataNode.get(C2453809cj.LJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public void set_enlargedOpenIdList(List<String> list) {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.set(C2453809cj.LJFF, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public void set_enlargedUserIdList(List<Long> list) {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.set(C2453809cj.LJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnlargeGuestInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.initWith(reader, C2453809cj.LJI);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public void setEnlargeGuestType(int i) {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.set(C2453809cj.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public void setMaxMemberExceptEnlarge(long j) {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.set(C2453809cj.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo
    public void setSourceUILayoutMaxMembers(long j) {
        FlexDataNode dataNode = getDataNode();
        EnlargeGuestInfo.Companion.getClass();
        dataNode.set(C2453809cj.LIZJ, Long.valueOf(j));
    }
}
