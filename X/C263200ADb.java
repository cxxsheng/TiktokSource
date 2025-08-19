package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.HighLightDesc")
/* renamed from: X.0ADb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263200ADb implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("text")
    public String a;

    @SerializedName("highlight_text")
    public String b;

    @SerializedName("highlight_color")
    public String c;
    public final transient ReflectiveFlexDataNode d;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C263200ADb() {
        this("", "", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("text", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("highlight_text", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("highlight_color", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C263200ADb.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.HighLightDesc");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C263200ADb.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C263200ADb(ProtoReader reader) {
        this("", "", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public C263200ADb(String text, String highlightText, String highlightColor) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(highlightText, "highlightText");
        Intrinsics.checkNotNullParameter(highlightColor, "highlightColor");
        this.a = text;
        this.b = highlightText;
        this.c = highlightColor;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
