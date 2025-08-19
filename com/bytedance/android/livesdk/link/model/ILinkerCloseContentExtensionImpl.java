package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C21248617yr;
import X.C262340A9t;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerCloseContentExtensionImpl extends ModelExtensionBase<com.bytedance.android.livesdk.message.linker.ILinkerCloseContent, ILinkerCloseContent> implements ILinkerCloseContent, C07WH {
    public final int reason;
    public final int source;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerCloseContentExtensionImpl(com.bytedance.android.livesdk.message.linker.ILinkerCloseContent flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    public ILinkerCloseContentExtensionImpl() {
        this((com.bytedance.android.livesdk.message.linker.ILinkerCloseContent) ((FlexModel) C21248617yr.LIZLLL(com.bytedance.android.livesdk.message.linker.ILinkerCloseContent.class)));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerCloseContent
    public int getReason() {
        FlexDataNode dataNode = getDataNode();
        ILinkerCloseContent.Companion.getClass();
        return ((Integer) dataNode.get(C262340A9t.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerCloseContent
    public int getSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkerCloseContent.Companion.getClass();
        return ((Integer) dataNode.get(C262340A9t.LIZIZ, 0)).intValue();
    }
}
