package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2584709xq;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkActivePushMatcherFlexImpl extends FlexModelBase<IPkActivePushMatcher> implements IPkActivePushMatcher, C07WH {
    public final IRoom room;
    public NullableCachedModelProperty<IRoom> roomDelegate;
    public final List<IBattleRivalTag> tagList;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePushMatcher
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    public IPkActivePushMatcherFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkActivePushMatcher.class));
        IPkActivePushMatcher.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584709xq.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePushMatcher
    public List<IBattleRivalTag> getTagList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IPkActivePushMatcher.Companion.getClass();
        return (List) dataNode.get(C2584709xq.LIZJ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkActivePushMatcher
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IPkActivePushMatcher.Companion.getClass();
        Long l = (Long) dataNode.get(C2584709xq.LIZLLL, 0L);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkActivePushMatcherFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPkActivePushMatcher.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584709xq.LIZIZ, null);
        getDataNode().initWith(reader, C2584709xq.LJ);
    }
}
