package com.bytedance.android.gamecp.business.download.custommade.bean;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2527109oY;
import X.C260330A2a;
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
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InInstallGuide")
/* loaded from: classes51.dex */
public final class InInstallGuide implements Serializable, InterfaceC2508409lX {
    public static final C2527109oY Companion = new Object() { // from class: X.09oY
    };
    public static final InterfaceC21248117ym<InInstallGuide> META;
    public static final InterfaceC21252217zR meta_attract_user_install_text;
    public static final InterfaceC21252217zR meta_package_guide_text;
    public static final InterfaceC21252217zR meta_stay_duration_second;

    @SerializedName("attract_user_install_text")
    public String attractUserInstallText;
    public transient FlexDataNode dataNode;

    @SerializedName("package_guide_text")
    public String packageGuideText;

    @SerializedName("stay_duration_second")
    public Integer stayDuration;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public InInstallGuide() {
        this.stayDuration = 0;
        this.packageGuideText = "";
        this.attractUserInstallText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InInstallGuide");
        sb.append("(stayDuration = ");
        sb.append(this.stayDuration);
        sb.append(",packageGuideText = ");
        sb.append(this.packageGuideText);
        sb.append(", attractUserInstallText = ");
        sb.append(this.attractUserInstallText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09oY] */
    static {
        C21247917yk c21247917yk = new C21247917yk("stay_duration_second", 1, C260330A2a.LIZJ, null);
        meta_stay_duration_second = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("package_guide_text", 2, c260390A2g, null);
        meta_package_guide_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("attract_user_install_text", 3, c260390A2g, null);
        meta_attract_user_install_text = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InInstallGuide.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GetFloatWindowInstallGuideResponse.InInstallGuide");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247717yi(InInstallGuide.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InInstallGuide(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.stayDuration = 0;
        this.packageGuideText = "";
        this.attractUserInstallText = "";
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }
}
