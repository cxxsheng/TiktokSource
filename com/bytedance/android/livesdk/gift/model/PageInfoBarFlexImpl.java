package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C265260AKz;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PageInfoBarFlexImpl extends FlexModelBase<PageInfoBar> implements PageInfoBar, C07WH {
    public final String barColor;
    public final long currentPercentage;
    public final long targetPercentage;

    public PageInfoBarFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PageInfoBar.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfoBar
    public String getBarColor() {
        FlexDataNode dataNode = getDataNode();
        PageInfoBar.Companion.getClass();
        return (String) dataNode.get(C265260AKz.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfoBar
    public long getCurrentPercentage() {
        FlexDataNode dataNode = getDataNode();
        PageInfoBar.Companion.getClass();
        return ((Long) dataNode.get(C265260AKz.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageInfoBar
    public long getTargetPercentage() {
        FlexDataNode dataNode = getDataNode();
        PageInfoBar.Companion.getClass();
        return ((Long) dataNode.get(C265260AKz.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageInfoBarFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PageInfoBar.Companion.getClass();
        dataNode.initWith(reader, C265260AKz.LJ);
    }
}
