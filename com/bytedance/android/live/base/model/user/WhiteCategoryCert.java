package com.bytedance.android.live.base.model.user;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C957530auq;
import X.C957540aur;
import X.C957580auv;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class WhiteCategoryCert implements InterfaceC2508409lX {
    public static final C957540aur Companion = new Object() { // from class: X.0aur
    };
    public static final InterfaceC21248117ym<WhiteCategoryCert> META;
    public static final InterfaceC21252217zR meta_cert_icon;
    public static final InterfaceC21252217zR meta_sub_cert_info;

    @SerializedName("cert_icon")
    public CertIcon certIcon;
    public transient FlexDataNode dataNode;

    @SerializedName("sub_cert_info")
    public SubCertInfo subCertInfo;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WhiteCategoryCert(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public static final class CertIcon implements InterfaceC2508409lX {
        public static final C957530auq Companion = new Object() { // from class: X.0auq
        };
        public static final InterfaceC21248117ym<CertIcon> META;
        public static final InterfaceC21252217zR meta_icon;
        public static final InterfaceC21252217zR meta_text;
        public transient FlexDataNode dataNode;

        @SerializedName("icon")
        public IImageModel icon;

        @SerializedName("text")
        public String text;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public CertIcon(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public CertIcon() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0auq] */
        static {
            C21247917yk c21247917yk = new C21247917yk("text", 1, C260390A2g.LIZJ, null);
            meta_text = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("icon", 2, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(293));
            meta_icon = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CertIcon.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.user.WhiteCategoryCert.CertIcon");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(CertIcon.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public static final class SubCertInfo implements InterfaceC2508409lX {
        public static final C957580auv Companion = new Object() { // from class: X.0auv
        };
        public static final InterfaceC21248117ym<SubCertInfo> META;
        public static final InterfaceC21252217zR meta_background;
        public static final InterfaceC21252217zR meta_cert_status;
        public static final InterfaceC21252217zR meta_desc;
        public static final InterfaceC21252217zR meta_name;
        public static final InterfaceC21252217zR meta_schema;
        public static final InterfaceC21252217zR meta_small_icon;
        public static final InterfaceC21252217zR meta_small_icon_desc;

        @SerializedName("background")
        public IImageModel background;

        @SerializedName("cert_status")
        public int certStatus;
        public transient FlexDataNode dataNode;

        @SerializedName("desc")
        public String desc;

        @SerializedName("name")
        public String name;

        @SerializedName("schema")
        public String schema;

        @SerializedName("small_icon")
        public IImageModel smallIcon;

        @SerializedName("small_icon_desc")
        public String smallIconDesc;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public SubCertInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public SubCertInfo() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.0auv] */
        static {
            C21247917yk c21247917yk = new C21247917yk("cert_status", 1, C260330A2a.LIZJ, null);
            meta_cert_status = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
            meta_name = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("small_icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(297));
            meta_small_icon = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("small_icon_desc", 4, c260390A2g, null);
            meta_small_icon_desc = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("background", 5, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(296));
            meta_background = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("desc", 6, c260390A2g, null);
            meta_desc = c21247917yk6;
            C21247917yk c21247917yk7 = new C21247917yk("schema", 7, c260390A2g, null);
            meta_schema = c21247917yk7;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk7, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk3, c21247917yk6};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(SubCertInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.user.WhiteCategoryCert.SubCertInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 7);
            META = new C21247717yi(SubCertInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public WhiteCategoryCert() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0aur] */
    static {
        C21247917yk c21247917yk = new C21247917yk("cert_icon", 1, new C21247617yh("webcast.api.user.WhiteCategoryCert.CertIcon"), AFLambdaS320S0000000_22.get$arr$(294));
        meta_cert_icon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("sub_cert_info", 2, new C21247617yh("webcast.api.user.WhiteCategoryCert.SubCertInfo"), AFLambdaS320S0000000_22.get$arr$(295));
        meta_sub_cert_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WhiteCategoryCert.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.user.WhiteCategoryCert");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247717yi(WhiteCategoryCert.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
