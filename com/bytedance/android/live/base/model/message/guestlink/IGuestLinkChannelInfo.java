package com.bytedance.android.live.base.model.message.guestlink;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public class IGuestLinkChannelInfo implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f5563m;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("linked_users")
    public List<ILinkmicGuestLinkUser> b;

    @SerializedName("channel_users")
    public List<? extends IBaseUser> c;

    @SerializedName("channel_id")
    public long d;

    @SerializedName("score")
    public long e;

    @SerializedName("score_str")
    public String f;

    @SerializedName("call_duration")
    public long g;

    @SerializedName("start_time_ms")
    public long h;

    @SerializedName("version")
    public long i;

    @SerializedName("link_threshold")
    public long j;

    @SerializedName("channel_user_count")
    public long k;

    @SerializedName("channel_background")
    public IVoiceLiveTheme l;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public IGuestLinkChannelInfo() {
        this.a = new ReflectiveFlexDataNode(this);
        this.f = "";
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestLinkChannelInfo(linkedUsers=");
        sb.append(this.b);
        sb.append(", channelUsers=");
        List<? extends IBaseUser> list = this.c;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", channelId=");
        sb.append(this.d);
        sb.append(", score=");
        sb.append(this.f);
        sb.append(", callDuration=");
        sb.append(this.g);
        sb.append(", startTimeMs=");
        sb.append(this.h);
        sb.append(", version=");
        sb.append(this.i);
        sb.append(", linkThreshold=");
        sb.append(this.j);
        sb.append(", channelUserCount=");
        sb.append(this.k);
        sb.append("), channelBackground=");
        sb.append(this.l);
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("linked_users", 2, new C1607280rop(new C21247617yh("webcast.data.LinkmicGuestLinkUser")), AFLambdaS301S0000000_5.get$arr$(302));
        C21247917yk c21247917yk2 = new C21247917yk("channel_users", 3, new C1607280rop(new C21247617yh("webcast.data.User")), AFLambdaS301S0000000_5.get$arr$(301));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("channel_id", 1, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("score", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("score_str", 10, C260390A2g.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk("call_duration", 5, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("start_time_ms", 6, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("version", 7, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("channel_user_count", 9, c0a2z, null), c21247917yk4, c21247917yk, c21247917yk2, new C21247917yk("channel_background", 11, new C21247617yh("webcast.data.AudioBGData"), AFLambdaS301S0000000_5.get$arr$(300)), new C21247917yk("link_threshold", 8, c0a2z, null), c21247917yk7, c21247917yk3, c21247917yk8, c21247917yk5, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IGuestLinkChannelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.GuestLinkChannelInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f5563m = new C21247717yi(IGuestLinkChannelInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGuestLinkChannelInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.f = "";
        reflectiveFlexDataNode.initWith(reader, f5563m);
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
    }
}
