package com.bytedance.android.livesdk.dislike.preload.loader.watchlater;

import X.C07N2;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.distribution.PreviewPanelWidget")
/* loaded from: classes51.dex */
public final class LongPanelWidget implements C07N2, InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("id")
    public int b;

    @SerializedName("icon")
    public ImageModel c;

    @SerializedName("display_text")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LongPanelWidget(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.C07N2
    public final String getDisplayText() {
        return this.d;
    }

    @Override // X.C07N2
    public final ImageModel getIcon() {
        return this.c;
    }

    @Override // X.C07N2
    public final int getId() {
        return this.b;
    }

    public LongPanelWidget() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1018)), new C21247917yk("id", 1, C260330A2a.LIZJ, null), new C21247917yk("display_text", 3, C260390A2g.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LongPanelWidget.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.distribution.PreviewPanelWidget");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(LongPanelWidget.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
