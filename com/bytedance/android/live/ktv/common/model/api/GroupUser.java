package com.bytedance.android.live.ktv.common.model.api;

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
import com.bytedance.android.live.api.IImageModel;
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
public final class GroupUser implements InterfaceC2508409lX {
    public static final C21247717yi j;

    @SerializedName("id")
    public final long a;

    @SerializedName("own_room")
    public final OwnRoom b;

    @SerializedName("nickname")
    public final String c;

    @SerializedName("avatar_thumb")
    public final IImageModel d;

    @SerializedName("secret")
    public final int e;

    @SerializedName("sec_uid")
    public final String f;

    @SerializedName("id_str")
    public final String g;

    @SerializedName("text")
    public final String h;
    public final transient ReflectiveFlexDataNode i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupUser)) {
            return false;
        }
        GroupUser groupUser = (GroupUser) obj;
        return this.a == groupUser.a && Intrinsics.areEqual(this.b, groupUser.b) && Intrinsics.areEqual(this.c, groupUser.c) && Intrinsics.areEqual(this.d, groupUser.d) && this.e == groupUser.e && Intrinsics.areEqual(this.f, groupUser.f) && Intrinsics.areEqual(this.g, groupUser.g) && Intrinsics.areEqual(this.h, groupUser.h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public final int hashCode() {
        long j2 = this.a;
        int i = ((int) (j2 ^ (j2 >>> 32))) * 31;
        OwnRoom ownRoom = this.b;
        int iHashCode = (i + (ownRoom == null ? 0 : ownRoom.hashCode())) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel = this.d;
        int iHashCode3 = (((iHashCode2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31) + this.e) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupUser(id=");
        sb.append(this.a);
        sb.append(", own_room=");
        sb.append(this.b);
        sb.append(", nickname=");
        sb.append(this.c);
        sb.append(", avatar_thumb=");
        sb.append(this.d);
        sb.append(", secret=");
        sb.append(this.e);
        sb.append(", sec_uid=");
        sb.append(this.f);
        sb.append(", id_str=");
        sb.append(this.g);
        sb.append(", text=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getAvatar_thumb() {
        return this.d;
    }

    public final String getNickname() {
        return this.c;
    }

    public final OwnRoom getOwn_room() {
        return this.b;
    }

    public final String getText() {
        return this.h;
    }

    public GroupUser() {
        this(0L, null, null, null, 0, null, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("id", 1, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk2 = new C21247917yk("own_room", 4, new C21247617yh("webcast.api.linkmic_audience.GroupUser.OwnRoom"), AFLambdaS301S0000000_5.get$arr$(506));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("nickname", 2, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("avatar_thumb", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(505));
        C21247917yk c21247917yk5 = new C21247917yk("secret", 5, C260330A2a.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk("sec_uid", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("id_str", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("text", 8, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk5, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GroupUser.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GroupUser");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(GroupUser.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GroupUser(ProtoReader reader) {
        this(0L, null, null, null, 0, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    public GroupUser(long j2, OwnRoom ownRoom, String str, IImageModel iImageModel, int i, String str2, String str3, String str4) {
        this.a = j2;
        this.b = ownRoom;
        this.c = str;
        this.d = iImageModel;
        this.e = i;
        this.f = str2;
        this.g = str3;
        this.h = str4;
        this.i = new ReflectiveFlexDataNode(this);
    }
}
