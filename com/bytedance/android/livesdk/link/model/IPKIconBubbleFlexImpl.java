package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21247917yk;
import X.C2500809kJ;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPKIconBubbleFlexImpl extends FlexModelBase<IPKIconBubble> implements IPKIconBubble, C07WH {
    public final String activityType;
    public final int bubbleType;
    public final IImageModel displayIcon;
    public CachedModelProperty<IImageModel> displayIconDelegate;
    public final IText displayTest;
    public CachedModelProperty<IText> displayTestDelegate;
    public final String schema;
    public final long showCount;
    public final long showTime;

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public IImageModel getDisplayIcon() {
        return this.displayIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public IText getDisplayTest() {
        return this.displayTestDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public String getActivityType() {
        FlexDataNode dataNode = getDataNode();
        IPKIconBubble.Companion.getClass();
        return (String) dataNode.get(C2500809kJ.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public int getBubbleType() {
        FlexDataNode dataNode = getDataNode();
        IPKIconBubble.Companion.getClass();
        return ((Integer) dataNode.get(C2500809kJ.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        IPKIconBubble.Companion.getClass();
        return (String) dataNode.get(C2500809kJ.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public long getShowCount() {
        FlexDataNode dataNode = getDataNode();
        IPKIconBubble.Companion.getClass();
        return ((Long) dataNode.get(C2500809kJ.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPKIconBubble
    public long getShowTime() {
        FlexDataNode dataNode = getDataNode();
        IPKIconBubble.Companion.getClass();
        return ((Long) dataNode.get(C2500809kJ.LJFF, 0L)).longValue();
    }

    public IPKIconBubbleFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPKIconBubble.class));
        C2500809kJ c2500809kJ = IPKIconBubble.Companion;
        c2500809kJ.getClass();
        C21247917yk c21247917yk = C2500809kJ.LIZJ;
        c2500809kJ.getClass();
        this.displayTestDelegate = new CachedModelProperty<>(getDataNode(), c21247917yk, C2500809kJ.LJIIIZ);
        this.displayIconDelegate = new CachedModelProperty<>(getDataNode(), C2500809kJ.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPKIconBubbleFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        C2500809kJ c2500809kJ = IPKIconBubble.Companion;
        c2500809kJ.getClass();
        C21247917yk c21247917yk = C2500809kJ.LIZJ;
        c2500809kJ.getClass();
        this.displayTestDelegate = new CachedModelProperty<>(getDataNode(), c21247917yk, C2500809kJ.LJIIIZ);
        this.displayIconDelegate = new CachedModelProperty<>(getDataNode(), C2500809kJ.LIZLLL, null);
        getDataNode().initWith(reader, C2500809kJ.LJIIIIZZ);
    }
}
