package com.bytedance.android.live.profit.vip;

import X.C07WH;
import X.C0AY6;
import X.C0AY7;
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
public class IInfoResponseFlexImpl extends FlexModelBase<IInfoResponse> implements IInfoResponse, C07WH {
    public final List<IEmoji> emojiList;
    public final long emojiStatus;
    public final C0AY7 emojiTabInfo;
    public NullableCachedModelProperty<C0AY7> emojiTabInfoDelegate;

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public C0AY7 getEmojiTabInfo() {
        return this.emojiTabInfoDelegate.getValue();
    }

    public IInfoResponseFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IInfoResponse.class));
        IInfoResponse.Companion.getClass();
        this.emojiTabInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AY6.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public List<IEmoji> getEmojiList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IInfoResponse.Companion.getClass();
        List<IEmoji> list = (List) dataNode.get(C0AY6.LIZJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.vip.IInfoResponse
    public long getEmojiStatus() {
        FlexDataNode dataNode = getDataNode();
        IInfoResponse.Companion.getClass();
        return ((Long) dataNode.get(C0AY6.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IInfoResponseFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IInfoResponse.Companion.getClass();
        this.emojiTabInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AY6.LIZLLL, null);
        getDataNode().initWith(reader, C0AY6.LJ);
    }
}
