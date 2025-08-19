package com.bytedance.android.live.liveinteract.plantform.model;

import X.C0A1U;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.InterfaceC21248117ym;
import X.InterfaceC2508409lX;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class HonorIconContent implements InterfaceC2508409lX {
    public static final C0A1U Companion = new Object() { // from class: X.0A1U
    };
    public static final InterfaceC21248117ym<HonorIconContent> META = new C21247717yi(HonorIconContent.class, new C21247617yh("webcast.data.HonorIconContent"), new ArrayList(), C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HonorIconContent.class)));
    public transient FlexDataNode dataNode;
    public IImageModel icon;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HonorIconContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public static /* synthetic */ void getIcon$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final IImageModel getIcon() {
        return this.icon;
    }

    public HonorIconContent() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final void setIcon(IImageModel iImageModel) {
        this.icon = iImageModel;
    }
}
