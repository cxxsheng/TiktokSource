package com.bytedance.android.livesdk.interactivity.api.quickcomment;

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
public final class FixedChatInfo implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("fixed_chat_list")
    public List<String> a;

    @SerializedName("fixed_emoji_list")
    public List<EmojiDetail> b;

    @SerializedName("title_color")
    public String c;

    @SerializedName("text_default_color")
    public String d;

    @SerializedName("text_selected_color")
    public String e;

    @SerializedName("cancel_icon")
    public IImageModel f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public FixedChatInfo() {
        this.d = "";
        this.e = "";
        this.g = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("fixed_chat_list", 1, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk2 = new C21247917yk("fixed_emoji_list", 2, new C1607280rop(new C21247617yh("webcast.im.FixedChatInfo.EmojiDetail")), AFLambdaS330S0000000_32.get$arr$(305));
        C21247917yk c21247917yk3 = new C21247917yk("title_color", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("text_default_color", 4, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, new C21247917yk("cancel_icon", 6, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(304)), c21247917yk2, c21247917yk3, new C21247917yk("text_selected_color", 5, c260390A2g, null), c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(FixedChatInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.FixedChatInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(FixedChatInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FixedChatInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.d = "";
        this.e = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
        if (this.a == null) {
            this.a = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
    }
}
