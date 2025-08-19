package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AW2;
import com.bytedance.android.live.api.IImageModel;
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
public class IPanelTitleFlexImpl extends FlexModelBase<IPanelTitle> implements IPanelTitle, C07WH {
    public final String desc;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final String iconSchema;
    public final String tag;
    public final String title;
    public final IImageModel titleIcon;
    public NullableCachedModelProperty<IImageModel> titleIconDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public IImageModel getTitleIcon() {
        return this.titleIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public String getDesc() {
        FlexDataNode dataNode = getDataNode();
        IPanelTitle.Companion.getClass();
        return (String) dataNode.get(C0AW2.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public String getIconSchema() {
        FlexDataNode dataNode = getDataNode();
        IPanelTitle.Companion.getClass();
        return (String) dataNode.get(C0AW2.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public String getTag() {
        FlexDataNode dataNode = getDataNode();
        IPanelTitle.Companion.getClass();
        return (String) dataNode.get(C0AW2.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IPanelTitle
    public String getTitle() {
        FlexDataNode dataNode = getDataNode();
        IPanelTitle.Companion.getClass();
        return (String) dataNode.get(C0AW2.LIZIZ, "");
    }

    public IPanelTitleFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPanelTitle.class));
        IPanelTitle.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW2.LIZLLL, null);
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW2.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPanelTitleFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IPanelTitle.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW2.LIZLLL, null);
        this.titleIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AW2.LJFF, null);
        getDataNode().initWith(reader, C0AW2.LJII);
    }
}
