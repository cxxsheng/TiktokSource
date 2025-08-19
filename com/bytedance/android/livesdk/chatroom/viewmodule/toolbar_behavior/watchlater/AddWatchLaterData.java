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

@ProtoMessage("webcast.api.distribution.AddWatchLaterData")
/* loaded from: classes51.dex */
public final class AddWatchLaterData implements C07L9, InterfaceC2508409lX {
    public static final C21247717yi f;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("button_text")
    public String b;

    @SerializedName("toast")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("display_text")
    public String e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AddWatchLaterData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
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
        return this.e;
    }

    @Override // X.C07L9
    public final ImageModel getIcon() {
        return this.d;
    }

    @Override // X.C07L9
    public final String getToast() {
        return this.c;
    }

    public AddWatchLaterData() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("toast", 2, c260390A2g, null), new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1001)), new C21247917yk("button_text", 1, c260390A2g, null), new C21247917yk("display_text", 4, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AddWatchLaterData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.distribution.AddWatchLaterData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(AddWatchLaterData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
