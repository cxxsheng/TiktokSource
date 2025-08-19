package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C2455509d0;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicStarWishCloseContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkMicStarWishCloseContent extends FlexModelBase<ILinkMicStarWishCloseContent> implements ILinkMicStarWishCloseContent, InterfaceC2508409lX, C07WH {
    public static final C2455509d0 Companion = new C2455509d0();
    public static final InterfaceC21248117ym<LinkMicStarWishCloseContent> META = new C21247817yj(LinkMicStarWishCloseContent.class, new C21247617yh("webcast.im.LinkmicStarWishCloseContent"), new ArrayList(), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkMicStarWishCloseContent.class)));

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkMicStarWishCloseContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public LinkMicStarWishCloseContent() {
        super(ILinkMicStarWishCloseContent.class);
    }
}
