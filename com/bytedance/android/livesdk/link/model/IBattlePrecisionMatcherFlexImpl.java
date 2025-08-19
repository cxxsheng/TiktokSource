package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0A78;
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
public class IBattlePrecisionMatcherFlexImpl extends FlexModelBase<IBattlePrecisionMatcher> implements IBattlePrecisionMatcher, C07WH {
    public final String descText;
    public final IRoom room;
    public NullableCachedModelProperty<IRoom> roomDelegate;
    public final int status;
    public final List<IBattleRivalTag> tagList;
    public final String userId;

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher
    public IRoom getRoom() {
        return this.roomDelegate.getValue();
    }

    public IBattlePrecisionMatcherFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattlePrecisionMatcher.class));
        IBattlePrecisionMatcher.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A78.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher
    public String getDescText() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatcher.Companion.getClass();
        return (String) dataNode.get(C0A78.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatcher.Companion.getClass();
        return ((Integer) dataNode.get(C0A78.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher
    public List<IBattleRivalTag> getTagList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatcher.Companion.getClass();
        return (List) dataNode.get(C0A78.LIZLLL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher
    public String getUserId() {
        FlexDataNode dataNode = getDataNode();
        IBattlePrecisionMatcher.Companion.getClass();
        Long l = (Long) dataNode.get(C0A78.LJFF, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattlePrecisionMatcherFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattlePrecisionMatcher.Companion.getClass();
        this.roomDelegate = new NullableCachedModelProperty<>(getDataNode(), C0A78.LIZIZ, null);
        getDataNode().initWith(reader, C0A78.LJI);
    }
}
