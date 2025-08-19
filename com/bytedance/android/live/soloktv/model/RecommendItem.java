package com.bytedance.android.live.soloktv.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
public final class RecommendItem implements InterfaceC2508409lX {
    public static final C21247717yi e;

    @SerializedName("user")
    public final IBaseUser a;

    @SerializedName("inroom_user_count")
    public final Integer b;

    @SerializedName("singing_song_txt")
    public final String c;
    public final transient ReflectiveFlexDataNode d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendItem)) {
            return false;
        }
        RecommendItem recommendItem = (RecommendItem) obj;
        return Intrinsics.areEqual(this.a, recommendItem.a) && Intrinsics.areEqual(this.b, recommendItem.b) && Intrinsics.areEqual(this.c, recommendItem.c);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.d;
    }

    public final int hashCode() {
        IBaseUser iBaseUser = this.a;
        int iHashCode = (iBaseUser == null ? 0 : iBaseUser.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendItem(user=");
        sb.append(this.a);
        sb.append(", onlineCount=");
        sb.append(this.b);
        sb.append(", singText=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getOnlineCount() {
        return this.b;
    }

    public final String getSingText() {
        return this.c;
    }

    public final IBaseUser getUser() {
        return this.a;
    }

    public RecommendItem() {
        this(null, null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("inroom_user_count", 2, C0A2Z.LIZJ, null), new C21247917yk("singing_song_txt", 3, C260390A2g.LIZJ, null), new C21247917yk("user", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(692))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RecommendItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.PersonalKaraokeKtvLiveRoomRecommendResponse.RecommendItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        e = new C21247717yi(RecommendItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RecommendItem(ProtoReader reader) {
        this(null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.d = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, e);
    }

    public RecommendItem(IBaseUser iBaseUser, Integer num, String str) {
        this.a = iBaseUser;
        this.b = num;
        this.c = str;
        this.d = new ReflectiveFlexDataNode(this);
    }
}
