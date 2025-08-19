package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AUG;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerKickOutContentFlexImpl extends FlexModelBase<ILinkerKickOutContent> implements ILinkerKickOutContent, C07WH {
    public final String fromUserId;

    public ILinkerKickOutContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerKickOutContent.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.ILinkerKickOutContent
    public String getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerKickOutContent.Companion.getClass();
        Long l = (Long) dataNode.get(C0AUG.LIZIZ, null);
        if (l == null) {
            return null;
        }
        return l.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerKickOutContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerKickOutContent.Companion.getClass();
        dataNode.initWith(reader, C0AUG.LIZJ);
    }
}
