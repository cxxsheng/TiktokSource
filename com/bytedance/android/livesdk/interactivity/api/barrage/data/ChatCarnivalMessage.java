package com.bytedance.android.livesdk.interactivity.api.barrage.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2430809Xr;
import X.C260390A2g;
import X.C630990OiE;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import X.InterfaceC915640ZpH;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class ChatCarnivalMessage implements InterfaceC915640ZpH, InterfaceC2508409lX {
    public static final C21247717yi D;

    @SerializedName("support_show_type")
    public long A;

    @SerializedName("highlight_area_priority_config")
    public C2430809Xr B;

    @SerializedName("orientations")
    public long C;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("common")
    public ICommonMessageData b;

    @SerializedName("notify_type")
    public long c;

    @SerializedName("anchor_start_timestamp")
    public long d;

    @SerializedName("anchor_start_second")
    public long e;

    @SerializedName("user_start_timestamp")
    public long f;

    @SerializedName("user_start_second")
    public long g;

    @SerializedName("duration")
    public long h;

    @SerializedName("background_color")
    public String i;

    @SerializedName("title_image")
    public IImageModel j;

    @SerializedName("pre_content")
    public String k;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("move_speed")
    public long f6573m;

    @SerializedName("chat_style")
    public List<ChatItem> n;

    @SerializedName("egg_style")
    public List<EggItem> o;

    @SerializedName(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH)
    public long p;

    @SerializedName("word_orientation")
    public long q;

    @SerializedName("move_direction")
    public long r;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("egg_show_range")
    public List<Long> f6574t;

    @SerializedName("size_and_alpha")
    public List<Long> u;

    @SerializedName("vertical_offset")
    public List<Long> v;

    @SerializedName("word_color")
    public String w;

    @SerializedName("show_webp")
    public long x;

    @SerializedName("use_privilege_region")
    public long y;

    @SerializedName("can_open_contour")
    public long z;

    @Override // X.InterfaceC915640ZpH
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC915640ZpH
    public final Map<String, String> LIZJ() {
        return this.s;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJFF() {
        return this.C;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJIILIIL() {
        return this.r;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.InterfaceC915640ZpH
    public final C2430809Xr getHighlightAreaPriorityConfig() {
        return this.B;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LIZIZ() {
        return this.x;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LIZLLL() {
        return this.f6573m;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJ() {
        return this.c;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJI() {
        return this.w;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJII() {
        return this.l;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJIIIZ() {
        return this.i;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJIIJ() {
        return this.y;
    }

    @Override // X.InterfaceC915640ZpH
    public final IImageModel LJIIJJI() {
        return this.j;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJIIL() {
        return this.k;
    }

    @Override // X.InterfaceC915640ZpH
    public final boolean LJIIIIZZ() {
        if (this.z == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC915640ZpH
    public final long getMessageId() {
        ICommonMessageData iCommonMessageData = this.b;
        if (iCommonMessageData != null) {
            return iCommonMessageData.getMessageId();
        }
        return 0L;
    }

    public ChatCarnivalMessage() {
        this.a = new ReflectiveFlexDataNode(this);
        this.w = "#FFFFFF";
        this.A = 2L;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJIILJJIL() {
        long j = this.f;
        if (j == 0) {
            return this.h;
        }
        long j2 = (j * 1000) + this.h;
        C630990OiE.LIZ.getClass();
        return j2 - (C630990OiE.LIZIZ + System.currentTimeMillis());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(CameraPositionSearchWaitTime.DEFAULT));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("notify_type", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("anchor_start_timestamp", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("anchor_start_second", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("user_start_timestamp", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("user_start_second", 6, c0a2z, null);
        C21247917yk c21247917yk7 = new C21247917yk("duration", 7, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("background_color", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("title_image", 9, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(203));
        C21247917yk c21247917yk10 = new C21247917yk("pre_content", 10, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk(MiPushMessage.KEY_CONTENT, 11, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("move_speed", 13, c0a2z, null);
        C21247917yk c21247917yk13 = new C21247917yk("chat_style", 14, new C1607280rop(new C21247617yh("webcast.im.ChatItem")), AFLambdaS330S0000000_32.get$arr$(199));
        C21247917yk c21247917yk14 = new C21247917yk("egg_style", 15, new C1607280rop(new C21247617yh("webcast.im.EggItem")), AFLambdaS330S0000000_32.get$arr$(201));
        C21247917yk c21247917yk15 = new C21247917yk(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, 21, c0a2z, null);
        C21247917yk c21247917yk16 = new C21247917yk("word_orientation", 16, c0a2z, null);
        C21247917yk c21247917yk17 = new C21247917yk("move_direction", 17, c0a2z, null);
        C21247917yk c21247917yk18 = new C21247917yk(MiPushMessage.KEY_EXTRA, 27, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk19 = new C21247917yk("egg_show_range", 18, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk20 = new C21247917yk("size_and_alpha", 19, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk21 = new C21247917yk("vertical_offset", 20, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk22 = new C21247917yk("word_color", 22, c260390A2g, null);
        C21247917yk c21247917yk23 = new C21247917yk("show_webp", 23, c0a2z, null);
        C21247917yk c21247917yk24 = new C21247917yk("use_privilege_region", 24, c0a2z, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("can_open_contour", 25, c0a2z, null), new C21247917yk("highlight_area_priority_config", 28, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS330S0000000_32.get$arr$(202)), new C21247917yk("orientations", 12, c0a2z, null), c21247917yk13, c21247917yk11, c21247917yk7, c21247917yk23, c21247917yk2, c21247917yk15, c21247917yk, c21247917yk5, c21247917yk10, c21247917yk14, c21247917yk18, new C21247917yk("support_show_type", 26, c0a2z, null), c21247917yk3, c21247917yk16, c21247917yk9, c21247917yk4, c21247917yk24, c21247917yk19, c21247917yk22, c21247917yk6, c21247917yk17, c21247917yk12, c21247917yk20, c21247917yk8, c21247917yk21};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ChatCarnivalMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.ChatCarnivalMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 28);
        D = new C21247717yi(ChatCarnivalMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChatCarnivalMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.w = "#FFFFFF";
        this.A = 2L;
        reflectiveFlexDataNode.initWith(reader, D);
        if (this.n == null) {
            this.n = new ArrayList();
        }
        if (this.o == null) {
            this.o = new ArrayList();
        }
        if (this.s == null) {
            this.s = new LinkedHashMap();
        }
        if (this.f6574t == null) {
            this.f6574t = new ArrayList();
        }
        if (this.u == null) {
            this.u = new ArrayList();
        }
        if (this.v == null) {
            this.v = new ArrayList();
        }
    }
}
