package com.bytedance.android.live.broadcastgame.api.model;

import X.C0A2T;
import X.C0A2Z;
import X.C0E5W;
import X.C1440410nTg;
import X.C1462940o41;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2448509bs;
import X.C2456309d8;
import X.C2477809gb;
import X.C260330A2a;
import X.C260390A2g;
import X.C263200ADb;
import X.C468020IGv;
import X.InterfaceC1462390o38;
import X.InterfaceC1462510o3K;
import X.InterfaceC1462530o3M;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.api.stamp.InteractEntranceCell")
/* loaded from: classes25.dex */
public final class InteractEntranceCell implements InterfaceC1462530o3M, InterfaceC1462510o3K, InterfaceC1462390o38, InterfaceC2508409lX {
    public static final C21247717yi x;

    @SerializedName("interact_type")
    public int a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String b;

    @SerializedName("desc")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("group_id")
    public long e;

    @SerializedName("call_server_scenes")
    public List<String> f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;

    @SerializedName("labels")
    public List<C2477809gb> h;

    @SerializedName("button")
    public C0A2T i;

    @SerializedName("game_card_extra")
    public String j;

    @SerializedName("extend_extra")
    public String k;

    @SerializedName("icon_label")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("select_keys")
    public List<String> f5710m;

    @SerializedName("title_label")
    public String n;

    @SerializedName("highlight_label")
    public List<C2456309d8> o;

    @SerializedName("highlight_desc")
    public List<C263200ADb> p;
    public boolean q;
    public C1464280o6B r;
    public List<C2448509bs> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5711t;
    public int u;
    public final C1462940o41 v;
    public final transient ReflectiveFlexDataNode w;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.w;
    }

    public final String toString() {
        return "InteractEntranceCell(interactType=" + this.a + ", title=" + this.b + ", desc=" + this.c + ", icon=" + this.d + ", groupType=" + this.e + ", serverScenes=" + this.f + ", extra=" + this.g + ", labels=" + this.h + ", rightButton=" + this.i + ", gameCardExtra=" + this.j + ", extendExtra=" + this.k + ", iconLabel=" + this.l + ", selectKeys=" + this.f5710m + ", titleLabel=" + this.n + ", highlightLabel=" + this.o + ", highlightDesc=" + this.p + ')';
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class AppPrivilege {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AppPrivilege[] $VALUES;
        public static final AppPrivilege BIND_DCD;
        public static final AppPrivilege BIND_SELF_MOUNT;
        public final String value;

        public static EnumEntries<AppPrivilege> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static AppPrivilege[] values() {
            return (AppPrivilege[]) $VALUES.clone();
        }

        static {
            AppPrivilege appPrivilege = new AppPrivilege("BIND_SELF_MOUNT", 0, "bind_self");
            BIND_SELF_MOUNT = appPrivilege;
            AppPrivilege appPrivilege2 = new AppPrivilege("BIND_DCD", 1, "bind_dcd");
            BIND_DCD = appPrivilege2;
            AppPrivilege[] appPrivilegeArr = {appPrivilege, appPrivilege2};
            $VALUES = appPrivilegeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(appPrivilegeArr);
        }

        public static AppPrivilege valueOf(String str) {
            return (AppPrivilege) Enum.valueOf(AppPrivilege.class, str);
        }

        public AppPrivilege(String str, int i, String str2) {
            this.value = str2;
        }
    }

    @Override // X.InterfaceC1462390o38
    public final int LIZLLL() {
        return this.a;
    }

    @Override // X.InterfaceC1462390o38
    public final C1464280o6B LIZIZ() {
        return LJ();
    }

    @Override // X.InterfaceC1462390o38
    public final List<Long> LIZJ() {
        C1464280o6B c1464280o6BLJ = LJ();
        if (c1464280o6BLJ != null) {
            return c1464280o6BLJ.LJLJL;
        }
        return null;
    }

    public final String LJI() {
        return C1440410nTg.LIZ(this.a, this.b, LJ(), this.g);
    }

    @Override // X.InterfaceC1462510o3K
    public final String LIZ() {
        if (!this.v.LIZJ) {
            return String.valueOf(this.a);
        }
        return LJI();
    }

    public final String getRecommendReason() {
        try {
            String strOptString = new JSONObject(this.k).optString("recommend_reason", "");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int23", "grec2rea3", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.b.hashCode() * 31;
        ImageModel imageModel = this.d;
        int iHashCode3 = 0;
        if (imageModel != null) {
            iHashCode = imageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = (iHashCode2 + iHashCode) * 31;
        String str = this.g;
        if (str != null) {
            iHashCode3 = str.hashCode();
        }
        return i + iHashCode3;
    }

    public InteractEntranceCell() {
        this(0, "", "", null, 0L, new ArrayList(), "", new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList());
    }

    public final boolean LJFF() {
        try {
            return Intrinsics.areEqual(new JSONObject(this.k).optString("app_privilege", ""), AppPrivilege.BIND_SELF_MOUNT.getValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int23", "gisbisel2mou", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final C1464280o6B LJ() {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        String asString;
        if (!this.q) {
            String str = this.g;
            if (str != null && str.length() != 0) {
                try {
                    JsonObject asJsonObject2 = C0E5W.LIZLLL.parse(this.g).getAsJsonObject();
                    asJsonObject2.addProperty("game_name", this.b);
                    asJsonObject2.addProperty("anchor_live_version", Integer.valueOf(C468020IGv.LIZ));
                    if (InteractID.OpenMicroGame.getValue() == this.a && (asJsonObject = asJsonObject2.getAsJsonObject("micro_game_info")) != null && (jsonElement = asJsonObject.get("game_id")) != null && (asString = jsonElement.getAsString()) != null) {
                        asJsonObject2.addProperty(Constants.APP_ID, asString);
                    }
                    C1464280o6B c1464280o6B = (C1464280o6B) GsonHelper.get().fromJson((JsonElement) asJsonObject2, C1464280o6B.class);
                    this.r = c1464280o6B;
                    if (c1464280o6B != null && this.a == InteractID.EffectGame.getValue()) {
                        asJsonObject2.addProperty("game_identifier", Long.valueOf(c1464280o6B.LJIIJJI()));
                    }
                    asJsonObject2.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int23", "ingaexfie", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.q = true;
        }
        return this.r;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("interact_type", 1, C260330A2a.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("desc", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(86));
        C21247917yk c21247917yk5 = new C21247917yk("group_id", 5, C0A2Z.LIZJ, null);
        C21247917yk c21247917yk6 = new C21247917yk("call_server_scenes", 6, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 99, c260390A2g, null);
        C21247917yk c21247917yk8 = new C21247917yk("labels", 7, new C1607280rop(new C21247617yh("webcast.api.stamp.InteractLabel")), AFLambdaS301S0000000_5.get$arr$(455));
        C21247917yk c21247917yk9 = new C21247917yk("button", 8, new C21247617yh("webcast.api.stamp.RightButton"), AFLambdaS301S0000000_5.get$arr$(452));
        C21247917yk c21247917yk10 = new C21247917yk("game_card_extra", 100, c260390A2g, null);
        C21247917yk c21247917yk11 = new C21247917yk("extend_extra", 101, c260390A2g, null);
        C21247917yk c21247917yk12 = new C21247917yk("icon_label", 9, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("highlight_label", 13, new C1607280rop(new C21247617yh("webcast.api.stamp.HighLightLabel")), AFLambdaS301S0000000_5.get$arr$(454)), new C21247917yk("select_keys", 10, new C1607280rop(c260390A2g), null), c21247917yk, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk12, c21247917yk11, c21247917yk8, c21247917yk9, c21247917yk10, c21247917yk5, c21247917yk7, c21247917yk3, new C21247917yk("title_label", 11, c260390A2g, null), new C21247917yk("highlight_desc", 12, new C1607280rop(new C21247617yh("webcast.api.stamp.HighLightDesc")), AFLambdaS301S0000000_5.get$arr$(453))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractEntranceCell.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.InteractEntranceCell");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        x = new C21247717yi(InteractEntranceCell.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final C1463530o4y LJII() throws JSONException {
        String str;
        JSONObject jSONObjectPut;
        List arrayList;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        String str3;
        JSONObject jSONObjectPut2;
        List arrayList2;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        List arrayList3;
        String str4;
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it = this.s.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            C2448509bs c2448509bs = (C2448509bs) it.next();
            if (c2448509bs != null && (str4 = c2448509bs.a) != null) {
                str = str4;
            }
            arrayList4.add(str);
        }
        List<Long> list = null;
        if (this.a != InteractID.OpenGame.getValue() && this.a != InteractID.SonicMiniGame.getValue()) {
            if (this.a != InteractID.InteractLoki.getValue() && this.a != InteractID.InteractGamePlus.getValue() && this.a != InteractID.InteractMiniApp.getValue()) {
                int i = this.a;
                String str5 = this.b;
                if (str5 == null) {
                    str5 = "";
                }
                ImageModel imageModel = this.d;
                if (imageModel == null || (arrayList3 = imageModel.mUrls) == null) {
                    arrayList3 = new ArrayList();
                }
                long j = this.e;
                C1464280o6B c1464280o6BLJ = LJ();
                if (c1464280o6BLJ != null) {
                    list = c1464280o6BLJ.LJLJL;
                }
                String str6 = this.g;
                if (str6 != null) {
                    str = str6;
                }
                C1463530o4y c1463530o4y = new C1463530o4y(i, str5, arrayList3, 0L, j, list, str);
                C1462940o41 c1462940o41 = this.v;
                Intrinsics.checkNotNullParameter(c1462940o41, "<set-?>");
                c1463530o4y.i = c1462940o41;
                c1463530o4y.j = this.f5711t;
                c1463530o4y.n = this.u;
                String string = arrayList4.toString();
                Intrinsics.checkNotNullParameter(string, "<set-?>");
                c1463530o4y.f3379m = string;
                c1463530o4y.q = this.f;
                return c1463530o4y;
            }
            String str7 = this.g;
            if (str7 != null) {
                try {
                    JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str7);
                    C0A2T c0a2t = this.i;
                    if (c0a2t != null) {
                        str2 = c0a2t.b;
                    } else {
                        str2 = null;
                    }
                    rawSeiJsonObject.put("button_schema_url", str2);
                    C0A2T c0a2t2 = this.i;
                    if (c0a2t2 != null) {
                        str3 = c0a2t2.c;
                    } else {
                        str3 = null;
                    }
                    jSONObjectPut2 = rawSeiJsonObject.put("button_extra", str3);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int23", "tint4it", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                jSONObjectPut2 = null;
            }
            int i2 = this.a;
            String str8 = this.b;
            if (str8 == null) {
                str8 = "";
            }
            ImageModel imageModel2 = this.d;
            if (imageModel2 == null || (arrayList2 = imageModel2.mUrls) == null) {
                arrayList2 = new ArrayList();
            }
            long j2 = this.e;
            C1464280o6B c1464280o6BLJ2 = LJ();
            if (c1464280o6BLJ2 != null) {
                list = c1464280o6BLJ2.LJLJL;
            }
            if (jSONObjectPut2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut2)) != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
            }
            C1463530o4y c1463530o4y2 = new C1463530o4y(i2, str8, arrayList2, 0L, j2, list, str);
            C1462940o41 c1462940o412 = this.v;
            Intrinsics.checkNotNullParameter(c1462940o412, "<set-?>");
            c1463530o4y2.i = c1462940o412;
            c1463530o4y2.j = this.f5711t;
            c1463530o4y2.n = this.u;
            String string2 = arrayList4.toString();
            Intrinsics.checkNotNullParameter(string2, "<set-?>");
            c1463530o4y2.f3379m = string2;
            return c1463530o4y2;
        }
        String str9 = this.g;
        if (str9 != null) {
            try {
                JSONObject rawSeiJsonObject2 = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str9);
                rawSeiJsonObject2.put("game_card_extra", this.j);
                jSONObjectPut = rawSeiJsonObject2.put("desc", this.c);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.bro2.api.mo.int23", "tint4it", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONObjectPut = null;
        }
        int i3 = this.a;
        String str10 = this.b;
        if (str10 == null) {
            str10 = "";
        }
        ImageModel imageModel3 = this.d;
        if (imageModel3 == null || (arrayList = imageModel3.mUrls) == null) {
            arrayList = new ArrayList();
        }
        long j3 = this.e;
        C1464280o6B c1464280o6BLJ3 = LJ();
        if (c1464280o6BLJ3 != null) {
            list = c1464280o6BLJ3.LJLJL;
        }
        if (jSONObjectPut != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut)) != null) {
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        C1463530o4y c1463530o4y3 = new C1463530o4y(i3, str10, arrayList, 0L, j3, list, str);
        C1462940o41 c1462940o413 = this.v;
        Intrinsics.checkNotNullParameter(c1462940o413, "<set-?>");
        c1463530o4y3.i = c1462940o413;
        c1463530o4y3.j = this.f5711t;
        c1463530o4y3.n = this.u;
        String string3 = arrayList4.toString();
        Intrinsics.checkNotNullParameter(string3, "<set-?>");
        c1463530o4y3.f3379m = string3;
        return c1463530o4y3;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        String str;
        if (this == obj) {
            return true;
        }
        String str2 = null;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(InteractEntranceCell.class, cls) || !(obj instanceof InteractEntranceCell)) {
            return false;
        }
        InteractEntranceCell interactEntranceCell = (InteractEntranceCell) obj;
        if (!Intrinsics.areEqual(this.b, interactEntranceCell.b)) {
            return false;
        }
        ImageModel imageModel = this.d;
        if (imageModel != null) {
            str = imageModel.mUri;
        } else {
            str = null;
        }
        ImageModel imageModel2 = interactEntranceCell.d;
        if (imageModel2 != null) {
            str2 = imageModel2.mUri;
        }
        if (Intrinsics.areEqual(str, str2) && Intrinsics.areEqual(LJI(), interactEntranceCell.LJI())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractEntranceCell(ProtoReader reader) {
        this(0, "", "", null, 0L, new ArrayList(), "", new ArrayList(), null, "", "", null, new ArrayList(), null, new ArrayList(), new ArrayList());
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.s = new ArrayList();
        this.u = -1;
        this.v = new C1462940o41(0);
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.w = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, x);
    }

    public InteractEntranceCell(int i, String title, String str, ImageModel imageModel, long j, List<String> list, String str2, List<C2477809gb> list2, C0A2T c0a2t, String str3, String str4, String str5, List<String> list3, String str6, List<C2456309d8> list4, List<C263200ADb> list5) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.a = i;
        this.b = title;
        this.c = str;
        this.d = imageModel;
        this.e = j;
        this.f = list;
        this.g = str2;
        this.h = list2;
        this.i = c0a2t;
        this.j = str3;
        this.k = str4;
        this.l = str5;
        this.f5710m = list3;
        this.n = str6;
        this.o = list4;
        this.p = list5;
        this.s = new ArrayList();
        this.u = -1;
        this.v = new C1462940o41(0);
        this.w = new ReflectiveFlexDataNode(this);
    }
}
