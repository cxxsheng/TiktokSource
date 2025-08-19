package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268590AXu implements InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("common")
    public ICommonMessageData a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName("trayColor")
    public C2577809wj c;

    @SerializedName("user_start_timestamp")
    public long d;

    @SerializedName("user_start_second")
    public long e;

    @SerializedName("duration")
    public long f;

    @SerializedName("jump_detail")
    public C0AKA g;

    @SerializedName("prepare_content")
    public String h;

    @SerializedName("prepare_duration")
    public long i;

    @SerializedName("finish_content")
    public String j;

    @SerializedName("finish_duration")
    public long k;

    @SerializedName("highlight_area_priority_config")
    public C2430809Xr l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f1346m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f1346m;
    }

    public C268590AXu() {
        this.f = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.i = PageSessionHandleDelay.DEFAULT;
        this.k = PageSessionHandleDelay.DEFAULT;
        this.f1346m = new ReflectiveFlexDataNode(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LikeEggMessage(content=");
        sb.append(this.b);
        sb.append(", trayColor=");
        sb.append(this.c);
        sb.append(", userStartTimestamp=");
        sb.append(this.d);
        sb.append(", userStartSecond=");
        sb.append(this.e);
        sb.append(", duration=");
        sb.append(this.f);
        sb.append(", jumpDetail=");
        sb.append(this.g);
        sb.append(", prepareContent=");
        sb.append(this.h);
        sb.append(", prepareDuration=");
        sb.append(this.i);
        sb.append(", finishContent=");
        sb.append(this.j);
        sb.append(", finishDuration=");
        sb.append(this.k);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 255, new C21247617yh("webcast.im.Common"), new AObjectS15S0000000_5(458));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("trayColor", 2, new C21247617yh("webcast.im.LikeEggTrayColor"), new AObjectS15S0000000_5(459));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("user_start_timestamp", 3, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("user_start_second", 4, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("duration", 5, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("jump_detail", 6, new C21247617yh("webcast.im.LikeEggJumpDetail"), new AObjectS15S0000000_5(460));
        C21247917yk c21247917yk8 = new C21247917yk("prepare_content", 7, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("prepare_duration", 8, c0a2z, null);
        C21247917yk c21247917yk10 = new C21247917yk("finish_content", 9, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk7, c21247917yk, c21247917yk4, new C21247917yk("highlight_area_priority_config", 11, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), new AObjectS15S0000000_5(461)), c21247917yk9, c21247917yk5, new C21247917yk("finish_duration", 10, c0a2z, null), c21247917yk10, c21247917yk2, c21247917yk3, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C268590AXu.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LikeEggSyncData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        n = new C21247717yi(C268590AXu.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C268590AXu(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.f = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.i = PageSessionHandleDelay.DEFAULT;
        this.k = PageSessionHandleDelay.DEFAULT;
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f1346m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
    }
}
