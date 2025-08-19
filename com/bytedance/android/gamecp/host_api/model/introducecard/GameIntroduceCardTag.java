package com.bytedance.android.gamecp.host_api.model.introducecard;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.IntroduceCardTag")
/* loaded from: classes51.dex */
public final class GameIntroduceCardTag implements InterfaceC2508409lX {
    public static final C21247717yi b;
    public final transient ReflectiveFlexDataNode a;

    @SerializedName("icon_url")
    public final String iconUrl;

    @SerializedName("sub_text")
    public final String subText;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GameIntroduceCardTag)) {
            return false;
        }
        GameIntroduceCardTag gameIntroduceCardTag = (GameIntroduceCardTag) obj;
        return Intrinsics.areEqual(this.iconUrl, gameIntroduceCardTag.iconUrl) && Intrinsics.areEqual(this.subText, gameIntroduceCardTag.subText);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.iconUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subText;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameIntroduceCardTag(iconUrl=");
        sb.append(this.iconUrl);
        sb.append(", subText=");
        sb.append(this.subText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public GameIntroduceCardTag() {
        this(null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("icon_url", 1, c260390A2g, null), new C21247917yk("sub_text", 2, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameIntroduceCardTag.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.IntroduceCardTag");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        b = new C21247717yi(GameIntroduceCardTag.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameIntroduceCardTag(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.a = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, b);
    }

    public GameIntroduceCardTag(String str, String str2) {
        this.iconUrl = str;
        this.subText = str2;
        this.a = new ReflectiveFlexDataNode(this);
    }
}
