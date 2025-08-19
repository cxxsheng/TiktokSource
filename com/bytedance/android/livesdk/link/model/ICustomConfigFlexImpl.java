package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C267930AVg;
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
public class ICustomConfigFlexImpl extends FlexModelBase<ICustomConfig> implements ICustomConfig, C07WH {
    public long duration;
    public String name;
    public List<? extends IScoreElement> scoreElements;

    public ICustomConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ICustomConfig.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public long getDuration() {
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        return ((Long) dataNode.get(C267930AVg.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public String getName() {
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        return (String) dataNode.get(C267930AVg.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public List<IScoreElement> getScoreElements() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        return (List) dataNode.get(C267930AVg.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public void setScoreElements(List<? extends IScoreElement> list) {
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        dataNode.set(C267930AVg.LIZIZ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ICustomConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        dataNode.initWith(reader, C267930AVg.LJ);
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public void setDuration(long j) {
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        dataNode.set(C267930AVg.LIZLLL, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.link.model.ICustomConfig
    public void setName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ICustomConfig.Companion.getClass();
        dataNode.set(C267930AVg.LIZJ, value);
    }
}
