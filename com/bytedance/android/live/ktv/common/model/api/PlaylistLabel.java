package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PlaylistLabel implements InterfaceC2508409lX {
    public static final Companion Companion = new Companion();
    public static final C21247717yi j;
    public static final String k;

    @SerializedName("name")
    public final String a;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String b;

    @SerializedName("with_style")
    public final int c;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> d;

    @SerializedName("title_font")
    public final PlayListTabTitleFont e;

    @SerializedName("icon_url")
    public String f;

    @SerializedName("tab_type")
    public final int g;

    @SerializedName("sub_tabs")
    public final List<PlaylistLabel> h;
    public final transient ReflectiveFlexDataNode i;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlaylistLabel)) {
            return false;
        }
        PlaylistLabel playlistLabel = (PlaylistLabel) obj;
        return Intrinsics.areEqual(this.a, playlistLabel.a) && Intrinsics.areEqual(this.b, playlistLabel.b) && this.c == playlistLabel.c && Intrinsics.areEqual(this.d, playlistLabel.d) && Intrinsics.areEqual(this.e, playlistLabel.e) && Intrinsics.areEqual(this.f, playlistLabel.f) && this.g == playlistLabel.g && Intrinsics.areEqual(this.h, playlistLabel.h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.i;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31;
        Map<String, String> map = this.d;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        PlayListTabTitleFont playListTabTitleFont = this.e;
        int iHashCode3 = (iHashCode2 + (playListTabTitleFont == null ? 0 : playListTabTitleFont.hashCode())) * 31;
        String str = this.f;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.g) * 31;
        List<PlaylistLabel> list = this.h;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaylistLabel(name=");
        sb.append(this.a);
        sb.append(", description=");
        sb.append(this.b);
        sb.append(", withStyle=");
        sb.append(this.c);
        sb.append(", extra=");
        sb.append(this.d);
        sb.append(", titleFont=");
        sb.append(this.e);
        sb.append(", iconUrl=");
        sb.append(this.f);
        sb.append(", tabType=");
        sb.append(this.g);
        sb.append(", subLabelList=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class Companion {
        public final String getEXTRA_KEY_ACTIVITY_ID() {
            return PlaylistLabel.k;
        }
    }

    public final List<PlaylistLabel> LIZ() {
        return this.h;
    }

    public final String getDescription() {
        return this.b;
    }

    public final Map<String, String> getExtra() {
        return this.d;
    }

    public final String getIconUrl() {
        return this.f;
    }

    public final String getName() {
        return this.a;
    }

    public final int getTabType() {
        return this.g;
    }

    public final PlayListTabTitleFont getTitleFont() {
        return this.e;
    }

    public final int getWithStyle() {
        return this.c;
    }

    public PlaylistLabel() {
        this("", "", 0, null, null, null, 0, null);
    }

    public final boolean isGroupLabel() {
        if (this.h == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("name", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_DESC, 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("title_font", 5, new C21247617yh("webcast.api.ktv.PlayListTabTitleFont"), AFLambdaS301S0000000_5.get$arr$(526)), new C21247917yk("icon_url", 6, c260390A2g, null), new C21247917yk("sub_tabs", 8, new C1607280rop(new C21247617yh("webcast.api.ktv.PlaylistTab")), AFLambdaS301S0000000_5.get$arr$(525)), new C21247917yk("tab_type", 7, C260330A2a.LIZJ, null), new C21247917yk("with_style", 3, C0A2Z.LIZJ, null), new C21247917yk(MiPushMessage.KEY_EXTRA, 4, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlaylistLabel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.PlaylistTab");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        j = new C21247717yi(PlaylistLabel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        k = "activity_id";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlaylistLabel(ProtoReader reader) {
        this("", "", 0, null, null, null, 0, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.i = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, j);
    }

    public PlaylistLabel(String name, String description, int i, Map<String, String> map, PlayListTabTitleFont playListTabTitleFont, String str, int i2, List<PlaylistLabel> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(description, "description");
        this.a = name;
        this.b = description;
        this.c = i;
        this.d = map;
        this.e = playListTabTitleFont;
        this.f = str;
        this.g = i2;
        this.h = list;
        this.i = new ReflectiveFlexDataNode(this);
    }
}
