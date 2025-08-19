package com.bytedance.android.livesdk.interactivity.api.barrage.data;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2430809Xr;
import X.C260330A2a;
import X.C260360A2d;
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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes27.dex */
public final class GeneralCarnivalMessage implements InterfaceC915640ZpH, InterfaceC2508409lX {
    public static final C21247717yi B;
    public static final long C;

    @SerializedName("highlight_area_priority_config")
    public C2430809Xr A;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("common")
    public ICommonMessageData b;

    @SerializedName("seq_id")
    public long c;

    @SerializedName("user_start_timestamp_milliseconds")
    public long d;

    @SerializedName("user_start_milliseconds")
    public long e;

    @SerializedName("duration")
    public long f;

    @SerializedName("min_remaining_duration")
    public long g;

    @SerializedName("background_color")
    public String h;

    @SerializedName("word_color")
    public String i;

    @SerializedName("title_image")
    public IImageModel j;

    @SerializedName("show_webp")
    public long k;

    @SerializedName("pre_content")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String f6575m;

    @SerializedName("countdown_exit")
    public boolean n;

    @SerializedName("exit_content")
    public String o;

    @SerializedName("exit_countdown_duration")
    public long p;

    @SerializedName("can_jump")
    public boolean q;

    @SerializedName("schema")
    public String r;

    @SerializedName("move_speed")
    public long s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("egg_style")
    public List<CarnivalEggItem> f6576t;

    @SerializedName("danmaku_style_map")
    public Map<Integer, CarnivalDanmakuItemList> u;

    @SerializedName("egg_show_range")
    public List<Long> v;

    @SerializedName("use_privilege_region")
    public long w;

    @SerializedName("can_open_contour")
    public long x;

    @SerializedName("special_danmaku_play")
    public SpecialDanmakuPlay y;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> z;

    @Override // X.InterfaceC915640ZpH
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC915640ZpH
    public final Map<String, String> LIZJ() {
        return this.z;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJ() {
        return 2L;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJFF() {
        return 0L;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJIILIIL() {
        return 0L;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    @Override // X.InterfaceC915640ZpH
    public final C2430809Xr getHighlightAreaPriorityConfig() {
        return this.A;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LIZIZ() {
        return this.k;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LIZLLL() {
        return this.s;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJI() {
        return this.i;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJII() {
        return this.f6575m;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJIIIZ() {
        return this.h;
    }

    @Override // X.InterfaceC915640ZpH
    public final long LJIIJ() {
        return this.w;
    }

    @Override // X.InterfaceC915640ZpH
    public final IImageModel LJIIJJI() {
        return this.j;
    }

    @Override // X.InterfaceC915640ZpH
    public final String LJIIL() {
        return this.l;
    }

    public GeneralCarnivalMessage() {
        this.a = new ReflectiveFlexDataNode(this);
        this.i = "#FFFFFF";
    }

    @Override // X.InterfaceC915640ZpH
    public final boolean LJIIIIZZ() {
        if (this.x == C) {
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

    @Override // X.InterfaceC915640ZpH
    public final long LJIILJJIL() {
        long j = this.d;
        if (j == 0) {
            return this.f;
        }
        long j2 = j + this.f;
        C630990OiE.LIZ.getClass();
        return j2 - (C630990OiE.LIZIZ + System.currentTimeMillis());
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS330S0000000_32.get$arr$(205));
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("seq_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("user_start_timestamp_milliseconds", 3, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("user_start_milliseconds", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("duration", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("min_remaining_duration", 6, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("background_color", 7, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("word_color", 8, c260390A2g, null);
        C21247917yk c21247917yk9 = new C21247917yk("title_image", 9, new C21247617yh("webcast.data.Image"), AFLambdaS330S0000000_32.get$arr$(210));
        C21247917yk c21247917yk10 = new C21247917yk("show_webp", 10, c0a2z, null);
        C21247917yk c21247917yk11 = new C21247917yk("pre_content", 11, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk(MiPushMessage.KEY_CONTENT, 12, c260390A2g, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk13 = new C21247917yk("countdown_exit", 13, c260360A2d, null);
        C21247917yk c21247917yk14 = new C21247917yk("exit_content", 14, c260390A2g, null);
        C21247917yk c21247917yk15 = new C21247917yk("exit_countdown_duration", 15, c0a2z, null);
        C21247917yk c21247917yk16 = new C21247917yk("can_jump", 16, c260360A2d, null);
        C21247917yk c21247917yk17 = new C21247917yk("schema", 17, c260390A2g, null);
        C21247917yk c21247917yk18 = new C21247917yk("move_speed", 18, c0a2z, null);
        C21247917yk c21247917yk19 = new C21247917yk("egg_style", 21, new C1607280rop(new C21247617yh("webcast.im.GeneralCarnivalMessage.CarnivalEggItem")), AFLambdaS330S0000000_32.get$arr$(207));
        C21247917yk c21247917yk20 = new C21247917yk("danmaku_style_map", 19, new C1607300ror(C260330A2a.LIZJ, new C21247617yh("webcast.im.GeneralCarnivalMessage.CarnivalDanmakuItemList")), AFLambdaS330S0000000_32.get$arr$(206));
        C21247917yk c21247917yk21 = new C21247917yk("egg_show_range", 22, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk22 = new C21247917yk("use_privilege_region", 20, c0a2z, null);
        C21247917yk c21247917yk23 = new C21247917yk("can_open_contour", 23, c0a2z, null);
        C21247917yk c21247917yk24 = new C21247917yk("special_danmaku_play", 24, new C21247617yh("webcast.im.GeneralCarnivalMessage.SpecialDanmakuPlay"), AFLambdaS330S0000000_32.get$arr$(209));
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk17, c21247917yk23, new C21247917yk("highlight_area_priority_config", 26, new C21247617yh("webcast.data.HighlightAreaPriorityConfig"), AFLambdaS330S0000000_32.get$arr$(208)), c21247917yk6, c21247917yk12, c21247917yk16, c21247917yk5, c21247917yk10, c21247917yk4, c21247917yk, c21247917yk11, c21247917yk19, new C21247917yk(MiPushMessage.KEY_EXTRA, 25, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk9, c21247917yk22, c21247917yk8, c21247917yk21, c21247917yk3, c21247917yk14, c21247917yk24, c21247917yk15, c21247917yk18, c21247917yk7, c21247917yk13, c21247917yk2, c21247917yk20};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GeneralCarnivalMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.GeneralCarnivalMessage");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 26);
        B = new C21247717yi(GeneralCarnivalMessage.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        C = 1L;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GeneralCarnivalMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        this.i = "#FFFFFF";
        reflectiveFlexDataNode.initWith(reader, B);
        if (this.f6576t == null) {
            this.f6576t = new ArrayList();
        }
        if (this.u == null) {
            this.u = new LinkedHashMap();
        }
        if (this.v == null) {
            this.v = new ArrayList();
        }
        if (this.z == null) {
            this.z = new LinkedHashMap();
        }
    }
}
