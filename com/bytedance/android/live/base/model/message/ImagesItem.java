package com.bytedance.android.live.base.model.message;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2480809h5;
import X.C260330A2a;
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
public final class ImagesItem implements InterfaceC2508409lX {
    public static final C21247717yi e;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("images")
    public List<IImageModel> b;

    @SerializedName("display_style")
    public int c;

    @SerializedName("tag")
    public C2480809h5 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ImagesItem(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int getDisplayStyle() {
        return this.c;
    }

    public final List<IImageModel> getImages() {
        return this.b;
    }

    public ImagesItem() {
        this.a = new ReflectiveFlexDataNode(this);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("images", 1, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS301S0000000_5.get$arr$(286)), new C21247917yk("display_style", 20, C260330A2a.LIZJ, null), new C21247917yk("tag", 19, new C21247617yh("webcast.data.ImagesTag"), AFLambdaS301S0000000_5.get$arr$(287))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ImagesItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ImagesItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(ImagesItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
