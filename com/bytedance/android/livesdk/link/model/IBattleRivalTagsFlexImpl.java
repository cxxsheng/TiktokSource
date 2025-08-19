package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267740AUn;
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
public class IBattleRivalTagsFlexImpl extends FlexModelBase<IBattleRivalTags> implements IBattleRivalTags, C07WH {
    public final List<IBattleRivalTag> tags;

    public IBattleRivalTagsFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleRivalTags.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleRivalTags
    public List<IBattleRivalTag> getTags() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTags.Companion.getClass();
        return (List) dataNode.get(C267740AUn.LIZIZ, arrayList);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleRivalTagsFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IBattleRivalTags.Companion.getClass();
        dataNode.initWith(reader, C267740AUn.LIZJ);
    }
}
