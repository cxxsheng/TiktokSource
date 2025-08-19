package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17mT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21171817mT extends Extra implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("is_first_income_exchange")
    public boolean a;

    @SerializedName("hide_combine_exchange")
    public boolean b;

    @SerializedName("hide_cash_exchange")
    public boolean c;

    @SerializedName("gift_panel_type")
    public int d;
    public final transient ReflectiveFlexDataNode e;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21171817mT(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public C21171817mT() {
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("gift_panel_type", 5, C0A2Z.LIZJ, null), new C21247917yk("is_first_income_exchange", 1, c260360A2d, null), new C21247917yk("hide_combine_exchange", 3, c260360A2d, null), new C21247917yk("hide_cash_exchange", 4, c260360A2d, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C21171817mT.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryIncomeResult.QueryIncomeResultExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(C21171817mT.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
