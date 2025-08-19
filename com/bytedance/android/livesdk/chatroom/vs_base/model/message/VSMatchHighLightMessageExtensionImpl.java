package com.bytedance.android.livesdk.chatroom.vs_base.model.message;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IMatchHighLightMessage;
import com.bytedance.android.livesdk.chatroom.vs_base.model.message.VSMatchHighLightMessage;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes34.dex */
public class VSMatchHighLightMessageExtensionImpl extends ModelExtensionBase<IMatchHighLightMessage, VSMatchHighLightMessage> implements VSMatchHighLightMessage, C07WH {
    public final List<EpisodeHighLight> points;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VSMatchHighLightMessageExtensionImpl(IMatchHighLightMessage flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
    }

    @Override // com.bytedance.android.live.base.model.message.IMatchHighLightMessage
    public final ICommonMessageData getBaseMessage() {
        return getFlexInstance().getBaseMessage();
    }

    @Override // com.bytedance.android.live.base.model.message.IMatchHighLightMessage
    public final long getTargetSei() {
        return getFlexInstance().getTargetSei();
    }

    public VSMatchHighLightMessageExtensionImpl() {
        this((IMatchHighLightMessage) ((FlexModel) C21248617yr.LIZLLL(IMatchHighLightMessage.class)));
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.model.message.VSMatchHighLightMessage
    public List<EpisodeHighLight> getPoints() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        VSMatchHighLightMessage.Companion.getClass();
        return (List) dataNode.get(VSMatchHighLightMessage.Companion.LIZIZ, arrayList);
    }
}
