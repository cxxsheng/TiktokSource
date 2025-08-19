package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AY7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AY7 implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("describe")
    public String a;

    @SerializedName("btn_show")
    public boolean b;

    @SerializedName("btn_text")
    public String c;

    @SerializedName("btn_schema")
    public String d;

    @SerializedName("emoji_icon_select_url")
    public String e;

    @SerializedName("emoji_icon_unselect_url")
    public String f;

    @SerializedName("emoji_tab_name")
    public String g;
    public final transient ReflectiveFlexDataNode h;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public C0AY7() {
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("describe", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("btn_show", 2, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("btn_text", 3, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("emoji_icon_unselect_url", 6, c260390A2g, null), new C21247917yk("btn_schema", 4, c260390A2g, null), new C21247917yk("emoji_icon_select_url", 5, c260390A2g, null), c21247917yk, c21247917yk2, new C21247917yk("emoji_tab_name", 7, c260390A2g, null), c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AY7.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.subscribe.EmojiTabInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C0AY7.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AY7(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }
}
