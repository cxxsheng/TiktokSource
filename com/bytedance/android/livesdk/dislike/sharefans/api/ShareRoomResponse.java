package com.bytedance.android.livesdk.dislike.sharefans.api;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C2514909ma;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.distribution.ShareRoomResponse")
/* loaded from: classes51.dex */
public final class ShareRoomResponse implements InterfaceC2508409lX {
    public static final C2514909ma Companion = new Object() { // from class: X.09ma
    };
    public static final InterfaceC21248117ym<ShareRoomResponse> META = new C21247717yi(ShareRoomResponse.class, new C21247617yh("webcast.api.distribution.ShareRoomResponse"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShareRoomResponse.class)));
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShareRoomResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public ShareRoomResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
