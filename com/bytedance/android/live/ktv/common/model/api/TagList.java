package com.bytedance.android.live.ktv.common.model.api;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.depend.message.TagDressPageItem;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class TagList implements InterfaceC2508409lX {
    public static final C21247717yi d;

    @SerializedName("tags")
    public final List<TagDressPageItem> a;

    @SerializedName("avatar")
    public final IImageModel b;
    public final transient ReflectiveFlexDataNode c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagList)) {
            return false;
        }
        TagList tagList = (TagList) obj;
        return Intrinsics.areEqual(this.a, tagList.a) && Intrinsics.areEqual(this.b, tagList.b);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final int hashCode() {
        List<TagDressPageItem> list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        IImageModel iImageModel = this.b;
        return iHashCode + (iImageModel != null ? iImageModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagList(tags=");
        sb.append(this.a);
        sb.append(", avatar=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IImageModel getAvatar() {
        return this.b;
    }

    public final List<TagDressPageItem> getTags() {
        return this.a;
    }

    public TagList() {
        this(null, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("avatar", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(531)), new C21247917yk("tags", 1, new C1607280rop(new C21247617yh("webcast.data.TagDressPageItem")), AFLambdaS301S0000000_5.get$arr$(532))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TagList.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv_profit.GetDressPageListResponse.TagList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        d = new C21247717yi(TagList.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TagList(ProtoReader reader) {
        this(null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, d);
    }

    public TagList(List<TagDressPageItem> list, IImageModel iImageModel) {
        this.a = list;
        this.b = iImageModel;
        this.c = new ReflectiveFlexDataNode(this);
    }
}
