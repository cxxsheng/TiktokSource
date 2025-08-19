package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.TeamPlayPopup")
/* renamed from: X.09Uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2423309Uu implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("highlight_words")
    public List<String> c;

    @SerializedName("button_text")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C2423309Uu() {
        this.a = "";
        this.b = "";
        this.d = "";
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("highlight_words", 3, new C1607280rop(c260390A2g), null), new C21247917yk("button_text", 4, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null), new C21247917yk(MiPushMessage.KEY_CONTENT, 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2423309Uu.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TeamPlayPopup");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C2423309Uu.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2423309Uu(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
