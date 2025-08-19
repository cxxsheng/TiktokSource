package com.bytedance.android.livesdk.gift.platform.business.config;

import X.C07WH;
import X.C21217817tt;
import X.InterfaceC21218017tv;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class BuffAndDiyCardConfigSerialImpl extends SerializableObjectBase<InterfaceC21218017tv> implements InterfaceC21218017tv, C07WH {
    public final List<Integer> enableDefaultSelectLockedCardTabs;
    public final List<Integer> enableManualSelectLockedCardTabs;
    public final boolean enableShowIconForLastSendCard;

    @Override // X.InterfaceC21218017tv
    public List<Integer> getEnableDefaultSelectLockedCardTabs() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new Integer[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218017tv.LLJLLL.getClass();
        return (List) dataNode.get(C21217817tt.LIZJ, listKmpListOf);
    }

    @Override // X.InterfaceC21218017tv
    public List<Integer> getEnableManualSelectLockedCardTabs() {
        List listKmpListOf = List_jvmAndroidSharedKt.kmpListOf(new Integer[0]);
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218017tv.LLJLLL.getClass();
        return (List) dataNode.get(C21217817tt.LIZIZ, listKmpListOf);
    }

    @Override // X.InterfaceC21218017tv
    public boolean getEnableShowIconForLastSendCard() {
        Boolean bool = Boolean.FALSE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218017tv.LLJLLL.getClass();
        return ((Boolean) dataNode.get(C21217817tt.LIZLLL, bool)).booleanValue();
    }
}
