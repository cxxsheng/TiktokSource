package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater;

import X.C07L9;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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

@ProtoMessage("webcast.api.distribution.CancelWatchLaterData")
/* loaded from: classes51.dex */
public final class CancelWatchLaterData implements C07L9, InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("button_text")
    public String b;

    @SerializedName("icon")
    public ImageModel c;

    @SerializedName("display_text")
    public String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CancelWatchLaterData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.C07L9
    public final String LIZ() {
        return this.b;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.C07L9
    public final String getDisplayText() {
        return this.d;
    }

    @Override // X.C07L9
    public final ImageModel getIcon() {
        return this.c;
    }

    @Override // X.C07L9
    public final String getToast() {
        return null;
    }

    public CancelWatchLaterData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("button_text", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1003));
        C21247917yk c21247917yk3 = new C21247917yk("display_text", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CancelWatchLaterData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.distribution.CancelWatchLaterData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(CancelWatchLaterData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
