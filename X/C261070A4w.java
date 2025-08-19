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

@ProtoMessage("webcast.api.room.DisableInfo")
/* renamed from: X.0A4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261070A4w implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("disable_edit_title")
    public boolean a;

    @SerializedName("disable_edit_cover")
    public boolean b;

    @SerializedName("disable_edit_title_toast")
    public String c;

    @SerializedName("disable_edit_cover_toast")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C261070A4w() {
        this.c = "";
        this.d = "";
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("disable_edit_title", 1, c260360A2d, null);
        C21247917yk c21247917yk2 = new C21247917yk("disable_edit_cover", 2, c260360A2d, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("disable_edit_cover_toast", 4, c260390A2g, null), c21247917yk, c21247917yk2, new C21247917yk("disable_edit_title_toast", 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C261070A4w.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.room.DisableInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C261070A4w.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C261070A4w(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.c = "";
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
