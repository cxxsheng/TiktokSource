package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260370A2e;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PlayListTabTitleFont implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName("start_color")
    public String a;

    @SerializedName("end_color")
    public String b;

    @SerializedName("angle")
    public Double c;

    @SerializedName("text_size_unselect")
    public Long d;

    @SerializedName("text_size_selected")
    public Long e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayListTabTitleFont)) {
            return false;
        }
        PlayListTabTitleFont playListTabTitleFont = (PlayListTabTitleFont) obj;
        return Intrinsics.areEqual(this.a, playListTabTitleFont.a) && Intrinsics.areEqual(this.b, playListTabTitleFont.b) && Intrinsics.areEqual((Object) this.c, (Object) playListTabTitleFont.c) && Intrinsics.areEqual(this.d, playListTabTitleFont.d) && Intrinsics.areEqual(this.e, playListTabTitleFont.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayListTabTitleFont(startColor=");
        sb.append(this.a);
        sb.append(", endColor=");
        sb.append(this.b);
        sb.append(", angle=");
        sb.append(this.c);
        sb.append(", textSizeUnselect=");
        sb.append(this.d);
        sb.append(", textSizeSelected=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double getAngle() {
        return this.c;
    }

    public final String getEndColor() {
        return this.b;
    }

    public final String getStartColor() {
        return this.a;
    }

    public final Long getTextSizeSelected() {
        return this.e;
    }

    public final Long getTextSizeUnselect() {
        return this.d;
    }

    public PlayListTabTitleFont() {
        this(null, null, null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("start_color", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("end_color", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("angle", 3, C260370A2e.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("text_size_unselect", 4, c0a2z, null), new C21247917yk("text_size_selected", 5, c0a2z, null), c21247917yk, c21247917yk3, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PlayListTabTitleFont.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.PlayListTabTitleFont");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        g = new C21247717yi(PlayListTabTitleFont.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PlayListTabTitleFont(ProtoReader reader) {
        this(null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public PlayListTabTitleFont(String str, String str2, Double d, Long l, Long l2) {
        this.a = str;
        this.b = str2;
        this.c = d;
        this.d = l;
        this.e = l2;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
