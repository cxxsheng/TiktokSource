package com.bytedance.android.live.base.model.message.guestlink;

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
import com.bytedance.android.live.base.model.user.IBaseUser;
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
public final class ILinkmicGuestLinkUser implements InterfaceC2508409lX {
    public static final C21247717yi j;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("user")
    public IBaseUser b;

    @SerializedName("score")
    public long c;

    @SerializedName("score_str")
    public String d;

    @SerializedName("user_role")
    public int e;

    @SerializedName("audience_linkmic_role")
    public int f;

    @SerializedName("link_type")
    public long g;

    @SerializedName("is_background")
    public long h;

    @SerializedName("linkmic_id_str")
    public String i;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final boolean LIZ() {
        if (this.f == LinkmicGuestLinkUserRoleBefore.LinkmicGuestLinkUserRoleBefore_Guest.getValue()) {
            return true;
        }
        return false;
    }

    public ILinkmicGuestLinkUser() {
        this.a = new ReflectiveFlexDataNode(this);
        this.d = "";
        this.e = LinkmicGuestLinkUserRole.LinkmicGuestLinkUserRole_Unknown.getValue();
        this.f = LinkmicGuestLinkUserRoleBefore.LinkmicGuestLinkUserRoleBefore_Audience.getValue();
        this.i = "";
    }

    public final String toString() {
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLinkUser(user=");
        IBaseUser iBaseUser = this.b;
        String nickName = null;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        sb.append(idString);
        sb.append(':');
        IBaseUser iBaseUser2 = this.b;
        if (iBaseUser2 != null) {
            nickName = iBaseUser2.getNickName();
        }
        sb.append(nickName);
        sb.append(", score=");
        sb.append(this.d);
        sb.append(", userRole=");
        sb.append(this.e);
        sb.append(", userRoleBefore: ");
        sb.append(this.f);
        sb.append(", linkType: ");
        sb.append(this.g);
        sb.append(", isBackground:");
        sb.append(this.h);
        sb.append(", linkmicIdStr: ");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(319));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("score", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("score_str", 5, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("user_role", 3, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("audience_linkmic_role", 4, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("link_type", 7, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("is_background", 9, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("linkmic_id_str", 8, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk7, c21247917yk, c21247917yk3, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkmicGuestLinkUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicGuestLinkUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(ILinkmicGuestLinkUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicGuestLinkUser(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.d = "";
        this.e = LinkmicGuestLinkUserRole.LinkmicGuestLinkUserRole_Unknown.getValue();
        this.f = LinkmicGuestLinkUserRoleBefore.LinkmicGuestLinkUserRoleBefore_Audience.getValue();
        this.i = "";
        reflectiveFlexDataNode.initWith(reader, j);
    }
}
