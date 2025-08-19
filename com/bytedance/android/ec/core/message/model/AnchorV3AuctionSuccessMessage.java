package com.bytedance.android.ec.core.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("good_pop.Auction_Success")
/* loaded from: classes51.dex */
public final class AnchorV3AuctionSuccessMessage implements InterfaceC2508409lX {
    public static final C21247717yi o;

    @SerializedName("Title")
    public String a;

    @SerializedName("ProductName")
    public String b;

    @SerializedName("ProductPic")
    public String c;

    @SerializedName("Price")
    public long d;

    @SerializedName("Charge")
    public long e;

    @SerializedName("Freight")
    public long f;

    @SerializedName("Total")
    public long g;

    @SerializedName("ButtonLabel")
    public String h;

    @SerializedName("JumpUrl")
    public String i;

    @SerializedName("FreightCollect")
    public String j;

    @SerializedName("LeftPaymentTime")
    public long k;

    @SerializedName("BizId")
    public long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("DepositInfo")
    public String f5295m;
    public final transient ReflectiveFlexDataNode n;

    @SerializedName("ProductId")
    public long productId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorV3AuctionSuccessMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.n = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, o);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.n;
    }

    public AnchorV3AuctionSuccessMessage() {
        this.n = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("Title", 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("ProductId", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("ProductName", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("ProductPic", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("Price", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("Charge", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("Freight", 7, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("Total", 8, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("ButtonLabel", 9, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, new C21247917yk("DepositInfo", 14, c260390A2g, null), c21247917yk6, c21247917yk, new C21247917yk("JumpUrl", 10, c260390A2g, null), c21247917yk2, c21247917yk9, new C21247917yk("FreightCollect", 11, c260390A2g, null), c21247917yk4, c21247917yk5, c21247917yk8, new C21247917yk("LeftPaymentTime", 12, c0a2z, null), new C21247917yk("BizId", 13, C260330A2a.LIZJ, null), c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorV3AuctionSuccessMessage.class));
        C21247617yh c21247617yh = new C21247617yh("good_pop.Auction_Success");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 14);
        o = new C21247717yi(AnchorV3AuctionSuccessMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
