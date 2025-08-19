package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2578009wl;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class ReportMidiScoreResponseUserInfo implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @IgnoreProtoFieldCheck
    @SerializedName("open_id")
    public final String a;

    @IgnoreProtoFieldCheck
    @SerializedName("uid")
    public final Long b;

    @SerializedName("nickname")
    public final String c;

    @SerializedName("avatar")
    public final IImageModel d;

    @IgnoreProtoFieldCheck
    @SerializedName("uid_str")
    public final String e;

    @IgnoreProtoFieldCheck
    @SerializedName("sec_uid")
    public final String f;
    public final transient ReflectiveFlexDataNode g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReportMidiScoreResponseUserInfo)) {
            return false;
        }
        ReportMidiScoreResponseUserInfo reportMidiScoreResponseUserInfo = (ReportMidiScoreResponseUserInfo) obj;
        return Intrinsics.areEqual(this.a, reportMidiScoreResponseUserInfo.a) && Intrinsics.areEqual(this.b, reportMidiScoreResponseUserInfo.b) && Intrinsics.areEqual(this.c, reportMidiScoreResponseUserInfo.c) && Intrinsics.areEqual(this.d, reportMidiScoreResponseUserInfo.d) && Intrinsics.areEqual(this.e, reportMidiScoreResponseUserInfo.e) && Intrinsics.areEqual(this.f, reportMidiScoreResponseUserInfo.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IImageModel iImageModel = this.d;
        int iHashCode4 = (iHashCode3 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportMidiScoreResponseUserInfo(openUid=");
        sb.append(this.a);
        sb.append(", uid=");
        sb.append(this.b);
        sb.append(", nickName=");
        sb.append(this.c);
        sb.append(", avatar=");
        sb.append(this.d);
        sb.append(", uidStr=");
        sb.append(this.e);
        sb.append(", secUid=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getAvatar() {
        return this.d;
    }

    public final String getNickName() {
        return this.c;
    }

    public final String getSecUid() {
        return this.f;
    }

    public ReportMidiScoreResponseUserInfo() {
        this(null, null, null, null, null, null);
    }

    public final String getUidString() {
        String strLIZ = C2578009wl.LIZ(this.e);
        if (strLIZ == null) {
            return C2578009wl.LIZLLL(this.b, this.a);
        }
        return strLIZ;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("open_id", 5000, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("uid", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk3 = new C21247917yk("nickname", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("avatar", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(528));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, new C21247917yk("sec_uid", 5, c260390A2g, null), c21247917yk, new C21247917yk("uid_str", 4, c260390A2g, null), c21247917yk3, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReportMidiScoreResponseUserInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.ReportMidiScoreResponse.UserInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(ReportMidiScoreResponseUserInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReportMidiScoreResponseUserInfo(ProtoReader reader) {
        this(null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public ReportMidiScoreResponseUserInfo(String str, Long l, String str2, IImageModel iImageModel, String str3, String str4) {
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = iImageModel;
        this.e = str3;
        this.f = str4;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
