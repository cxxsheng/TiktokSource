package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AKH;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class DIYPageEnterButtonFlexImpl extends FlexModelBase<DIYPageEnterButton> implements DIYPageEnterButton, C07WH {
    public boolean locked;
    public String schema;
    public IText text;
    public NullableCachedModelProperty<IText> textDelegate;

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public IText getText() {
        return this.textDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public void setText(IText iText) {
        this.textDelegate.setValue(iText);
    }

    public DIYPageEnterButtonFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(DIYPageEnterButton.class));
        DIYPageEnterButton.Companion.getClass();
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKH.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public boolean getLocked() {
        FlexDataNode dataNode = getDataNode();
        DIYPageEnterButton.Companion.getClass();
        return ((Boolean) dataNode.get(C0AKH.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        DIYPageEnterButton.Companion.getClass();
        return (String) dataNode.get(C0AKH.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public void setSchema(String str) {
        FlexDataNode dataNode = getDataNode();
        DIYPageEnterButton.Companion.getClass();
        dataNode.set(C0AKH.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.DIYPageEnterButton
    public void setLocked(boolean z) {
        FlexDataNode dataNode = getDataNode();
        DIYPageEnterButton.Companion.getClass();
        dataNode.set(C0AKH.LIZLLL, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DIYPageEnterButtonFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        DIYPageEnterButton.Companion.getClass();
        this.textDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AKH.LIZIZ, null);
        getDataNode().initWith(reader, C0AKH.LJ);
    }
}
