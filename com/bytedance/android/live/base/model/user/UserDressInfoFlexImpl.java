package com.bytedance.android.live.base.model.user;

import X.C07WH;
import X.C0AJG;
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
public class UserDressInfoFlexImpl extends FlexModelBase<UserDressInfo> implements UserDressInfo, C07WH {
    public List<String> owning;
    public List<String> wearing;

    public UserDressInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(UserDressInfo.class));
    }

    @Override // com.bytedance.android.live.base.model.user.UserDressInfo
    public List<String> getOwning() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        UserDressInfo.Companion.getClass();
        return (List) dataNode.get(C0AJG.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.live.base.model.user.UserDressInfo
    public List<String> getWearing() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        UserDressInfo.Companion.getClass();
        return (List) dataNode.get(C0AJG.LIZJ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserDressInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        UserDressInfo.Companion.getClass();
        dataNode.initWith(reader, C0AJG.LIZLLL);
    }

    @Override // com.bytedance.android.live.base.model.user.UserDressInfo
    public void setOwning(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        UserDressInfo.Companion.getClass();
        dataNode.set(C0AJG.LIZIZ, value);
    }

    @Override // com.bytedance.android.live.base.model.user.UserDressInfo
    public void setWearing(List<String> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        UserDressInfo.Companion.getClass();
        dataNode.set(C0AJG.LIZJ, value);
    }
}
