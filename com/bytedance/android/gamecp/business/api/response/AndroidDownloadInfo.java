package com.bytedance.android.gamecp.business.api.response;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2546609rh;
import X.C260330A2a;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.AndroidDownloadInfo")
/* loaded from: classes35.dex */
public final class AndroidDownloadInfo implements InterfaceC2508409lX {
    public static final C21247717yi A;

    @SerializedName("id")
    public Long a;

    @SerializedName("name")
    public String b;

    @SerializedName("icon")
    public String c;

    @SerializedName("download_url")
    public String d;

    @SerializedName("compressed_download_url")
    public String e;

    @SerializedName("micro_pkg_download_url")
    public String f;

    @SerializedName("increment_package_info")
    public C2546609rh g;

    @SerializedName("pkg_name")
    public String h;

    @SerializedName("package_size")
    public Double i;

    @SerializedName("version_code")
    public Integer j;

    @SerializedName("file_length")
    public Long k;

    @SerializedName("ttmd5")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("backup_urls")
    public List<String> f5370m;

    @SerializedName("compressed_backup_urls")
    public List<String> n;

    @SerializedName("micro_pkg_backup_urls")
    public List<String> o;

    @SerializedName("notification_jump_url")
    public String p;

    @SerializedName("need_wifi")
    public Integer q;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String r;

    @SerializedName("task_group")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("start_toast")
    public String f5371t;

    @SerializedName("token")
    public Integer u;

    @SerializedName("compliance_data")
    public String v;

    @SerializedName("trace_id")
    public String w;

    @SerializedName("support_pkg")
    public List<PlatformSupportPkg> x;

    @SerializedName("potential_support_pkg")
    public List<PlatformSupportPkg> y;
    public final transient ReflectiveFlexDataNode z;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.z;
    }

    public AndroidDownloadInfo() {
        this.i = Double.valueOf(0.0d);
        this.f5370m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.r = "{}";
        this.x = new ArrayList();
        this.y = new ArrayList();
        this.z = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("download_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("compressed_download_url", 22, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("micro_pkg_download_url", 23, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("increment_package_info", 28, new C21247617yh("webcast.gamecp.api.IncrementPackageInfo"), AFLambdaS301S0000000_5.get$arr$(19));
        C21247917yk c21247917yk8 = new C21247917yk("pkg_name", 5, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("package_size", 6, C260370A2e.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("version_code", 7, c260330A2a, null);
        C21247917yk c21247917yk11 = new C21247917yk("file_length", 8, c0a2z, null);
        C21247917yk c21247917yk12 = new C21247917yk("ttmd5", 9, c260390A2g, null);
        C21247917yk c21247917yk13 = new C21247917yk("backup_urls", 10, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk14 = new C21247917yk("compressed_backup_urls", 26, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk15 = new C21247917yk("micro_pkg_backup_urls", 27, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk16 = new C21247917yk("notification_jump_url", 11, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("need_wifi", 12, c260330A2a, null);
        C21247917yk c21247917yk18 = new C21247917yk(MiPushMessage.KEY_EXTRA, 13, c260390A2g, null);
        C21247917yk c21247917yk19 = new C21247917yk("task_group", 14, c260390A2g, null);
        C21247917yk c21247917yk20 = new C21247917yk("start_toast", 15, c260390A2g, null);
        C21247917yk c21247917yk21 = new C21247917yk("token", 18, c260330A2a, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk9, c21247917yk3, c21247917yk6, c21247917yk16, c21247917yk19, new C21247917yk("compliance_data", 19, c260390A2g, null), c21247917yk18, c21247917yk4, c21247917yk, c21247917yk7, new C21247917yk("trace_id", 20, c260390A2g, null), c21247917yk12, c21247917yk10, c21247917yk14, c21247917yk15, new C21247917yk("potential_support_pkg", 25, new C1607280rop(new C21247617yh("webcast.gamecp.api.PlatformSupportPkg")), AFLambdaS301S0000000_5.get$arr$(20)), c21247917yk21, new C21247917yk("support_pkg", 24, new C1607280rop(new C21247617yh("webcast.gamecp.api.PlatformSupportPkg")), AFLambdaS301S0000000_5.get$arr$(21)), c21247917yk8, c21247917yk17, c21247917yk20, c21247917yk2, c21247917yk5, c21247917yk11, c21247917yk13};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AndroidDownloadInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.AndroidDownloadInfo");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 25);
        A = new C21247717yi(AndroidDownloadInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AndroidDownloadInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.i = Double.valueOf(0.0d);
        this.f5370m = new ArrayList();
        this.n = new ArrayList();
        this.o = new ArrayList();
        this.r = "{}";
        this.x = new ArrayList();
        this.y = new ArrayList();
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.z = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, A);
        if (this.f5370m == null) {
            this.f5370m = new ArrayList();
        }
        if (this.n == null) {
            this.n = new ArrayList();
        }
        if (this.o == null) {
            this.o = new ArrayList();
        }
        if (this.x == null) {
            this.x = new ArrayList();
        }
        if (this.y == null) {
            this.y = new ArrayList();
        }
    }
}
