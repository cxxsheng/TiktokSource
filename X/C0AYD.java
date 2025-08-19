package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AYD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AYD implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("display_text")
    public IText a;

    @SerializedName("display_text_bg_color")
    public String b;

    @SerializedName("box_img")
    public IImageModel c;

    @SerializedName("bg_img")
    public IImageModel d;

    @SerializedName("scheme_url")
    public String e;

    @SerializedName("animate")
    public boolean f;

    @SerializedName("box_id")
    public Long g;

    @SerializedName("available_box_count")
    public Long h;
    public final transient ReflectiveFlexDataNode i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public C0AYD() {
        this.g = 0L;
        this.h = 0L;
        this.i = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("display_text", 1, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(180));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("display_text_bg_color", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("box_img", 3, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(184));
        C21247917yk c21247917yk4 = new C21247917yk("bg_img", 4, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(188));
        C21247917yk c21247917yk5 = new C21247917yk("scheme_url", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("animate", 6, C260360A2d.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("box_id", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("available_box_count", 8, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk2, c21247917yk5, c21247917yk8, c21247917yk4, c21247917yk3, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C0AYD.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GiftBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(C0AYD.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0AYD(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.g = 0L;
        this.h = 0L;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
