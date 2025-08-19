package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A1V;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GuestHonorInfo implements InterfaceC2508409lX {
    public static final C0A1V Companion = new Object() { // from class: X.0A1V
    };
    public static final InterfaceC21248117ym<GuestHonorInfo> META = new C21247717yi(GuestHonorInfo.class, new C21247617yh("webcast.data.GuestHonorInfo"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GuestHonorInfo.class)));
    public transient FlexDataNode dataNode;
    public HonorIconContent iconList;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuestHonorInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static /* synthetic */ void getIconList$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final HonorIconContent getIconList() {
        return this.iconList;
    }

    public GuestHonorInfo() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final void setIconList(HonorIconContent honorIconContent) {
        this.iconList = honorIconContent;
    }
}
