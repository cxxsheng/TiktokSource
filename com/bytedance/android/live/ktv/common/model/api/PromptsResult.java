package com.bytedance.android.live.ktv.common.model.api;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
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
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class PromptsResult implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("prompt")
    public final String a;

    @SerializedName("prompt_with_earphone")
    public final String b;

    @SerializedName("succeed_song_id_list")
    public final List<Long> c;

    @SerializedName("in_song_waiting_list")
    public final boolean d;
    public final transient ReflectiveFlexDataNode e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromptsResult)) {
            return false;
        }
        PromptsResult promptsResult = (PromptsResult) obj;
        return Intrinsics.areEqual(this.a, promptsResult.a) && Intrinsics.areEqual(this.b, promptsResult.b) && Intrinsics.areEqual(this.c, promptsResult.c) && this.d == promptsResult.d;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Long> list = this.c;
        return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + (this.d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromptsResult(prompt=");
        sb.append(this.a);
        sb.append(", promptWithEarphone=");
        sb.append(this.b);
        sb.append(", songIdList=");
        sb.append(this.c);
        sb.append(", isInWaitingList=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPrompt() {
        return this.a;
    }

    public final String getPromptWithEarphone() {
        return this.b;
    }

    public final List<Long> getSongIdList() {
        return this.c;
    }

    public PromptsResult() {
        this("", "", null, false);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("in_song_waiting_list", 4, C260360A2d.LIZJ, null), new C21247917yk("prompt_with_earphone", 2, c260390A2g, null), new C21247917yk("prompt", 1, c260390A2g, null), new C21247917yk("succeed_song_id_list", 3, new C1607280rop(C0A2Z.LIZJ), null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PromptsResult.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.AddSongResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(PromptsResult.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PromptsResult(ProtoReader reader) {
        this("", "", null, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public PromptsResult(String str, String str2, List<Long> list, boolean z) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = z;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
