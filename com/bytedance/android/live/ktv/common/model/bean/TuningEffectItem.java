package com.bytedance.android.live.ktv.common.model.bean;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class TuningEffectItem implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("name")
    public final String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("icon")
    public final IImageModel c;

    @SerializedName("conf")
    public final IImageModel d;

    @SerializedName("version")
    public final int e;
    public boolean f;
    public final transient ReflectiveFlexDataNode g;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e) * 31) + (this.f ? 1231 : 1237);
    }

    public final IImageModel getConf() {
        return this.d;
    }

    public final IImageModel getIcon() {
        return this.c;
    }

    public final String getName() {
        return this.a;
    }

    public final String getTitle() {
        return this.b;
    }

    public final int getVersion() {
        return this.e;
    }

    public final boolean isSelected() {
        return this.f;
    }

    public final boolean isDummy() {
        return Intrinsics.areEqual(this.a, "none");
    }

    public TuningEffectItem() {
        this("none", "原声", IImageModel.CC.instantiate(), IImageModel.CC.instantiate(), 1, false);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TuningEffectItem(name='");
        sb.append(this.a);
        sb.append("', title='");
        sb.append(this.b);
        sb.append("', icon=");
        sb.append(this.c);
        sb.append(", conf=");
        sb.append(this.d);
        sb.append(", version=");
        sb.append(this.e);
        sb.append(", isSelected=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("name", 1, c260390A2g, null), new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(383)), new C21247917yk("conf", 4, new C21247617yh("webcast.data.Image"), AFLambdaS320S0000000_22.get$arr$(382)), new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null), new C21247917yk("version", 5, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(TuningEffectItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.ktv.GetTuningInfoResponse.EffectItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        h = new C21247717yi(TuningEffectItem.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setSelected(boolean z) {
        this.f = z;
    }

    public final boolean equals(Object obj) {
        TuningEffectItem tuningEffectItem;
        if (obj instanceof TuningEffectItem) {
            tuningEffectItem = (TuningEffectItem) obj;
        } else {
            tuningEffectItem = null;
        }
        if (tuningEffectItem == null || !Intrinsics.areEqual(tuningEffectItem.a, this.a) || tuningEffectItem.e != this.e) {
            return false;
        }
        return true;
    }

    public static TuningEffectItem LIZ(TuningEffectItem tuningEffectItem) {
        String name = tuningEffectItem.a;
        String title = tuningEffectItem.b;
        IImageModel icon = tuningEffectItem.c;
        IImageModel conf = tuningEffectItem.d;
        int i = tuningEffectItem.e;
        boolean z = tuningEffectItem.f;
        tuningEffectItem.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(conf, "conf");
        return new TuningEffectItem(name, title, icon, conf, i, z);
    }

    public final boolean LIZIZ(TuningEffectItem newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (this.f == newItem.f && Intrinsics.areEqual(this.b, newItem.b) && Intrinsics.areEqual(this.c, newItem.c) && Intrinsics.areEqual(this.d, newItem.d) && this.e == newItem.e) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TuningEffectItem(ProtoReader reader) {
        this("none", "原声", IImageModel.CC.instantiate(), IImageModel.CC.instantiate(), 1, false);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public TuningEffectItem(String name, String title, IImageModel icon, IImageModel conf, int i, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(conf, "conf");
        this.a = name;
        this.b = title;
        this.c = icon;
        this.d = conf;
        this.e = i;
        this.f = z;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
