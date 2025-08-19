package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.security.text_correction.CorrectionResult")
/* renamed from: X.09vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2570009vT implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("idx_of_text")
    public int a;

    @SerializedName("original_word")
    public String b;

    @SerializedName("replace_words")
    public List<String> c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2570009vT(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C2570009vT() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("idx_of_text", 1, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("replace_words", 3, new C1607280rop(c260390A2g), null), c21247917yk, new C21247917yk("original_word", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2570009vT.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.security.text_correction.CorrectionResult");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C2570009vT.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
