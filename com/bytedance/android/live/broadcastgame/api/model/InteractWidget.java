package com.bytedance.android.live.broadcastgame.api.model;

import X.C0A2Z;
import X.C0E5W;
import X.C1440410nTg;
import X.C1462940o41;
import X.C1464280o6B;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2448509bs;
import X.C260330A2a;
import X.C260390A2g;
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
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.InteractWidget")
/* loaded from: classes25.dex */
public final class InteractWidget implements InterfaceC1462530o3M, InterfaceC1462510o3K, InterfaceC1462390o38, InterfaceC2508409lX {
    public static final C21247717yi n;

    @SerializedName("interact_id")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("desc")
    public String c;

    @SerializedName("icon")
    public ImageModel d;

    @SerializedName("jump_schema")
    public String e;

    @SerializedName("label")
    public List<C2448509bs> f;

    @SerializedName("status")
    public int g;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String h;

    @SerializedName("game_extra")
    public String i;
    public boolean j;
    public C1464280o6B k;
    public final C1462940o41 l;

    /* renamed from: m, reason: collision with root package name */
    public final transient ReflectiveFlexDataNode f5712m;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f5712m;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractWidget(interactId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", desc=");
        sb.append(this.c);
        sb.append(", icon=");
        sb.append(this.d);
        sb.append(", jumpSchema=");
        sb.append(this.e);
        sb.append(", label=");
        sb.append(this.f);
        sb.append(", status=");
        sb.append(this.g);
        sb.append(", extra=");
        sb.append(this.h);
        sb.append(", gameCardExtra=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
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

    public final String LJFF() {
        return C1440410nTg.LIZ(this.a, this.b, LJ(), this.h);
    }

    public InteractWidget() {
        this(0, "", "", null, "", new ArrayList(), 0, "", "");
    }

    @Override // X.InterfaceC1462510o3K
    public final String LIZ() {
        if (!this.l.LIZJ) {
            return String.valueOf(this.a);
        }
        return LJFF();
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.b.hashCode() * 31;
        ImageModel imageModel = this.d;
        if (imageModel != null) {
            iHashCode = imageModel.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((iHashCode2 + iHashCode) * 31) + this.h.hashCode();
    }

    public final C1464280o6B LJ() {
        if (!this.j) {
            String str = this.h;
            if (str != null && str.length() != 0) {
                try {
                    JsonObject asJsonObject = C0E5W.LIZLLL.parse(this.h).getAsJsonObject();
                    asJsonObject.addProperty("game_name", this.b);
                    asJsonObject.addProperty("anchor_live_version", Integer.valueOf(C468020IGv.LIZ));
                    C1464280o6B c1464280o6B = (C1464280o6B) GsonHelper.get().fromJson((JsonElement) asJsonObject, C1464280o6B.class);
                    this.k = c1464280o6B;
                    if (c1464280o6B != null && this.a == InteractID.EffectGame.getValue()) {
                        asJsonObject.addProperty("game_identifier", Long.valueOf(c1464280o6B.LJIIJJI()));
                    }
                    asJsonObject.toString();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.mo.int78", "ingaexfie", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.j = true;
        }
        return this.k;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("interact_id", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("desc", 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk(MiPushMessage.KEY_EXTRA, 100, c260390A2g, null), new C21247917yk("game_extra", 101, c260390A2g, null), c21247917yk2, new C21247917yk("icon", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(458)), new C21247917yk("jump_schema", 5, c260390A2g, null), new C21247917yk("label", 6, new C1607280rop(new C21247617yh("webcast.data.InteractWidgetLabel")), AFLambdaS301S0000000_5.get$arr$(459)), c21247917yk, c21247917yk3, new C21247917yk("status", 21, C260330A2a.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(InteractWidget.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.InteractWidget");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        n = new C21247717yi(InteractWidget.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractWidget(ProtoReader reader) {
        this(0, "", "", null, "", new ArrayList(), 0, "", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.l = new C1462940o41(0);
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f5712m = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, n);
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
        if (!Intrinsics.areEqual(InteractWidget.class, cls) || !(obj instanceof InteractEntranceCell)) {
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
        if (Intrinsics.areEqual(str, str2) && Intrinsics.areEqual(LJFF(), interactEntranceCell.LJI())) {
            return true;
        }
        return false;
    }

    public InteractWidget(int i, String name, String desc, ImageModel imageModel, String jumpSchema, List<C2448509bs> label, int i2, String extra, String gameCardExtra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(jumpSchema, "jumpSchema");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(gameCardExtra, "gameCardExtra");
        this.a = i;
        this.b = name;
        this.c = desc;
        this.d = imageModel;
        this.e = jumpSchema;
        this.f = label;
        this.g = i2;
        this.h = extra;
        this.i = gameCardExtra;
        this.l = new C1462940o41(0);
        this.f5712m = new ReflectiveFlexDataNode(this);
    }
}
