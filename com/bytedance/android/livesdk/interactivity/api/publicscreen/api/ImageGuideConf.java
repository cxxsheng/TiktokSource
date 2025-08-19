package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ImageGuideConf implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("image_id")
    public String a;

    @SerializedName("image")
    public IImageModel b;

    @SerializedName("text")
    public String c;

    @SerializedName("trigger_words")
    public List<String> d;

    @SerializedName("begin_time")
    public long e;

    @SerializedName("end_time")
    public long f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public ImageGuideConf() {
        this.a = "";
        this.c = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("image_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1089));
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("trigger_words", 4, new C1607280rop(c260390A2g), null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("begin_time", 10, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("end_time", 11, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImageGuideConf.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ChatImageGuideInfo.ImageGuideConf");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(ImageGuideConf.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImageGuideConf(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.c = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.d == null) {
            this.d = new ArrayList();
        }
    }
}
