package com.bytedance.android.livesdk.gift.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GiftConfirmInfo implements InterfaceC2508409lX {
    public static final C21247717yi g;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("text")
    public String c;

    @SerializedName("cancel_button_text")
    public String d;

    @SerializedName("confirm_button_text")
    public String e;

    @SerializedName("confirm_type")
    public long f;

    public final long getConfirmType() {
        return this.f;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public GiftConfirmInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cancel_button_text", 3, c260390A2g, null), new C21247917yk("confirm_button_text", 4, c260390A2g, null), new C21247917yk("text", 2, c260390A2g, null), new C21247917yk("confirm_type", 5, C260330A2a.LIZJ, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GiftConfirmInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftConfirmInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(GiftConfirmInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftConfirmInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.b = "";
        this.c = "";
        this.d = "";
        this.e = "";
        reflectiveFlexDataNode.initWith(reader, g);
    }
}
