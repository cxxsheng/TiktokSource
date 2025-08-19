package X;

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
/* renamed from: X.09ae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2440909ae implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("agreement_text")
    public final String a;

    @SerializedName("agreement_url")
    public final String b;
    public final transient ReflectiveFlexDataNode c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2440909ae) {
            return CheckNpe.checkEqual(((C2440909ae) obj).LIZ(), LIZ());
        }
        return false;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TwoElementAgreement:%s,%s", LIZ());
    }

    public C2440909ae() {
        this("", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("agreement_url", 2, c260390A2g, null), new C21247917yk("agreement_text", 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2440909ae.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.TwoElementAgreement");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(C2440909ae.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2440909ae(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public C2440909ae(String agreementText, String agreementUrl) {
        Intrinsics.checkNotNullParameter(agreementText, "agreementText");
        Intrinsics.checkNotNullParameter(agreementUrl, "agreementUrl");
        this.a = agreementText;
        this.b = agreementUrl;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
