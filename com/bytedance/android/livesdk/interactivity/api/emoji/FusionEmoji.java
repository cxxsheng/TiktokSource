package com.bytedance.android.livesdk.interactivity.api.emoji;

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
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public class FusionEmoji implements InterfaceC2508409lX {
    public static final C21247717yi i;
    public long a;
    public final transient ReflectiveFlexDataNode b;

    @SerializedName("id")
    public Long c;

    @SerializedName("id_str")
    public String d;

    @SerializedName("name")
    public String e;

    @SerializedName("emoji")
    public IImageModel f;

    @SerializedName("desc")
    public String g;

    @SerializedName("origin_emoji")
    public List<String> h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.b;
    }

    public FusionEmoji() {
        this.b = new ReflectiveFlexDataNode(this);
        this.c = 0L;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("id_str", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("name", 3, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("origin_emoji", 6, new C1607280rop(c260390A2g), null), new C21247917yk("emoji", 4, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(247)), c21247917yk2, c21247917yk3, c21247917yk, new C21247917yk("desc", 5, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FusionEmoji.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FusionEmoji");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 6);
        i = new C21247717yi(FusionEmoji.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FusionEmoji(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.b = reflectiveFlexDataNode;
        this.c = 0L;
        reflectiveFlexDataNode.initWith(reader, i);
        if (this.h == null) {
            this.h = new ArrayList();
        }
    }
}
