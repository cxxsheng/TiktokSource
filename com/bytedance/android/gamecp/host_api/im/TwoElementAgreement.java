package com.bytedance.android.gamecp.host_api.im;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.TwoElementAgreement")
/* loaded from: classes51.dex */
public final class TwoElementAgreement implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("agreement_text")
    public final String agreementText;

    @SerializedName("agreement_url")
    public final String agreementUrl;

    public final Object[] LIZ() {
        return new Object[]{this.agreementText, this.agreementUrl};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TwoElementAgreement) {
            return CheckNpe.checkEqual(((TwoElementAgreement) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TwoElementAgreement:%s,%s", LIZ());
    }

    public TwoElementAgreement() {
        this("", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("agreement_url", 2, c260390A2g, null), new C21247917yk("agreement_text", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TwoElementAgreement.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TwoElementAgreement");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        b = new C21247717yi(TwoElementAgreement.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TwoElementAgreement(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
    }

    public TwoElementAgreement(String agreementText, String agreementUrl) {
        Intrinsics.checkNotNullParameter(agreementText, "agreementText");
        Intrinsics.checkNotNullParameter(agreementUrl, "agreementUrl");
        this.agreementText = agreementText;
        this.agreementUrl = agreementUrl;
        this.a = new ReflectiveFlexDataNode(this);
    }
}
