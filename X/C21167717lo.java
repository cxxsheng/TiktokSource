package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.recharge.platform.business.model.exchange.IExchangeResultRevenueInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21167717lo extends Extra implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("source")
    public String a;

    @SerializedName("rebate_message")
    public String b;

    @SerializedName("marketing_data")
    public IExchangeResultRevenueInfo c;
    public final transient ReflectiveFlexDataNode d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21167717lo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public C21167717lo() {
        this.d = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("source", 1, c260390A2g, null), new C21247917yk("rebate_message", 2, c260390A2g, null), new C21247917yk("marketing_data", 3, new C21247617yh("webcast.api.wallet.IncomeExchangeResult.MarketingData"), new AObjectS46S0000000_43(320))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C21167717lo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.IncomeExchangeResult.ResponseExtra");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(C21167717lo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
