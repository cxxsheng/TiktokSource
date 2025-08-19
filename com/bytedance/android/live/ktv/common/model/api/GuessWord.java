package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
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
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class GuessWord implements InterfaceC2508409lX {
    public static final C21247717yi g;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("pos")
    public List<GuessWordPos> b;

    @SerializedName("color")
    public String c;

    @SerializedName("group_id")
    public String d;
    public String e;
    public final transient ReflectiveFlexDataNode f;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GuessWord)) {
            return false;
        }
        GuessWord guessWord = (GuessWord) obj;
        return Intrinsics.areEqual(this.a, guessWord.a) && Intrinsics.areEqual(this.b, guessWord.b) && Intrinsics.areEqual(this.c, guessWord.c) && Intrinsics.areEqual(this.d, guessWord.d) && Intrinsics.areEqual(this.e, guessWord.e);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List<GuessWordPos> list = this.b;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuessWord(content=");
        sb.append(this.a);
        sb.append(", poses=");
        sb.append(this.b);
        sb.append(", color=");
        sb.append(this.c);
        sb.append(", groupId=");
        sb.append(this.d);
        sb.append(", imprId=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getColor() {
        return this.c;
    }

    public final String getContent() {
        return this.a;
    }

    public final String getGroupId() {
        return this.d;
    }

    public final String getImprId() {
        return this.e;
    }

    public final List<GuessWordPos> getPoses() {
        return this.b;
    }

    public GuessWord() {
        this("", new ArrayList(), "#EBA825", "", "");
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_CONTENT, 1, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("color", 3, c260390A2g, null), new C21247917yk("pos", 2, new C1607280rop(new C21247617yh("webcast.api.ktv.SearchSongSugResponse.SugWord.Pos")), AFLambdaS301S0000000_5.get$arr$(507)), new C21247917yk("group_id", 4, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GuessWord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.SearchSongSugResponse.SugWord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        g = new C21247717yi(GuessWord.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setImprId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GuessWord(ProtoReader reader) {
        this("", new ArrayList(), "#EBA825", "", "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.f = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, g);
    }

    public GuessWord(String content, List<GuessWordPos> list, String color, String groupId, String imprId) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(imprId, "imprId");
        this.a = content;
        this.b = list;
        this.c = color;
        this.d = groupId;
        this.e = imprId;
        this.f = new ReflectiveFlexDataNode(this);
    }
}
