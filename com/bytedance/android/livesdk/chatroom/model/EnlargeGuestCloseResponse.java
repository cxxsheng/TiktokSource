package com.bytedance.android.livesdk.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C264400AHr;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class EnlargeGuestCloseResponse implements InterfaceC2508409lX {
    public static final C264400AHr Companion = new C264400AHr();
    public static final InterfaceC21248117ym<EnlargeGuestCloseResponse> META = new C21247717yi(EnlargeGuestCloseResponse.class, new C21247617yh("webcast.api.linkmic_audience.EnlargeGuestCloseResponse.ResponseData"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EnlargeGuestCloseResponse.class)));
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EnlargeGuestCloseResponse(ProtoReader reader) {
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

    public EnlargeGuestCloseResponse() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
