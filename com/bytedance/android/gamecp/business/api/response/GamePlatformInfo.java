package com.bytedance.android.gamecp.business.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2495809jV;
import X.C260330A2a;
import X.C260360A2d;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GamePlatformInfo")
/* loaded from: classes51.dex */
public final class GamePlatformInfo implements InterfaceC2508409lX {
    public static final C21247717yi r;

    @SerializedName("platform")
    public Integer a;

    @SerializedName("package_permission_url")
    public String b;

    @SerializedName("privacy_polity_url")
    public String c;

    @SerializedName("product_desc_url")
    public String d;

    @SerializedName("download_info")
    public AndroidDownloadInfo e;

    @SerializedName("package_info")
    public C2495809jV f;

    @SerializedName("developer")
    public String g;

    @SerializedName("active_link")
    public String h;

    @SerializedName("open_game_url")
    public String i;

    @SerializedName("game_stage_type")
    public Integer j;

    @SerializedName("is_download_support")
    public Boolean k;

    @SerializedName("download_status")
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("publisher")
    public String f5372m;

    @SerializedName("game_name")
    public String n;

    @SerializedName("icp_registration")
    public String o;

    @SerializedName("icp_filing_entity_name")
    public String p;
    public final transient ReflectiveFlexDataNode q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GamePlatformInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.q = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, r);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.q;
    }

    public GamePlatformInfo() {
        this.q = new ReflectiveFlexDataNode(this);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("platform", 1, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("package_permission_url", 30, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("privacy_polity_url", 31, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("product_desc_url", 35, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("download_info", 32, new C21247617yh("webcast.gamecp.api.AndroidDownloadInfo"), AFLambdaS301S0000000_5.get$arr$(22));
        C21247917yk c21247917yk6 = new C21247917yk("package_info", 33, new C21247617yh("webcast.gamecp.api.AndroidPackageInfo"), AFLambdaS301S0000000_5.get$arr$(23));
        C21247917yk c21247917yk7 = new C21247917yk("developer", 34, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("active_link", 62, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("open_game_url", 63, c260390A2g, null);
        C21247917yk c21247917yk10 = new C21247917yk("game_stage_type", 91, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("is_download_support", 92, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk12 = new C21247917yk("download_status", 93, c260330A2a, null);
        C21247917yk c21247917yk13 = new C21247917yk("publisher", 36, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("game_name", 90, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("icp_registration", 37, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("icp_filing_entity_name", 38, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk8, c21247917yk4, c21247917yk5, c21247917yk16, c21247917yk10, c21247917yk, c21247917yk11, c21247917yk2, c21247917yk14, c21247917yk3, c21247917yk12, c21247917yk13, c21247917yk7, c21247917yk15, c21247917yk6, c21247917yk9};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GamePlatformInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GamePlatformInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        r = new C21247717yi(GamePlatformInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
