package com.bytedance.android.live.liveinteract.chatroom.chatroom.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2559009th;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class FastMatchV2Tag implements InterfaceC2508409lX {
    public static final C2559009th Companion = new Object() { // from class: X.09th
    };
    public static final InterfaceC21248117ym<FastMatchV2Tag> META;
    public static final InterfaceC21252217zR meta_tag_image;
    public static final InterfaceC21252217zR meta_tag_text;
    public static final InterfaceC21252217zR meta_tag_type;
    public transient FlexDataNode dataNode;

    @SerializedName("tag_image")
    public IImageModel tagImage;

    @SerializedName("tag_text")
    public String tagText;

    @SerializedName("tag_type")
    public int tagType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FastMatchV2Tag(ProtoReader reader) {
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

    public FastMatchV2Tag() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09th] */
    static {
        C21247917yk c21247917yk = new C21247917yk("tag_type", 1, C260330A2a.LIZJ, null);
        meta_tag_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("tag_text", 2, C260390A2g.LIZJ, null);
        meta_tag_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(576));
        meta_tag_image = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FastMatchV2Tag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.FastMatchV2Tag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(FastMatchV2Tag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
