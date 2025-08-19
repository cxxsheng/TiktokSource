package com.bytedance.android.gamecp.business.download.custommade;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2526909oW;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.BeforeInstallGuideDesc")
/* loaded from: classes51.dex */
public final class BeforeInstallGuideDesc implements Serializable, InterfaceC2508409lX {
    public static final C2526909oW Companion = new Object() { // from class: X.09oW
    };
    public static final InterfaceC21248117ym<BeforeInstallGuideDesc> META;
    public static final InterfaceC21252217zR meta_img;
    public static final InterfaceC21252217zR meta_title;
    public transient FlexDataNode dataNode;

    @SerializedName("img")
    public String img;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.img;
    }

    public final BeforeInstallGuideDesc copy(String str, String str2) {
        return new BeforeInstallGuideDesc(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BeforeInstallGuideDesc)) {
            return false;
        }
        BeforeInstallGuideDesc beforeInstallGuideDesc = (BeforeInstallGuideDesc) obj;
        return Intrinsics.areEqual(this.title, beforeInstallGuideDesc.title) && Intrinsics.areEqual(this.img, beforeInstallGuideDesc.img);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.img;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public BeforeInstallGuideDesc() {
        this("", "");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeforeInstallGuideDesc");
        sb.append("(title = ");
        sb.append(this.title);
        sb.append(", img = ");
        sb.append(this.img);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09oW] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        meta_title = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("img", 2, c260390A2g, null);
        meta_img = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(BeforeInstallGuideDesc.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.BeforeInstallGuideDesc");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(BeforeInstallGuideDesc.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BeforeInstallGuideDesc(ProtoReader reader) {
        this("", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public BeforeInstallGuideDesc(String str, String str2) {
        this.title = str;
        this.img = str2;
        this.dataNode = new ReflectiveFlexDataNode(this);
    }
}
