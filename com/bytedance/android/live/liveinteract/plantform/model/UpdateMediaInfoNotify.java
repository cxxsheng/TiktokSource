package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2585609xz;
import X.C260360A2d;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class UpdateMediaInfoNotify extends FlexModelBase<IUpdateMediaInfoNotify> implements IUpdateMediaInfoNotify, InterfaceC2508409lX, C07WH {
    public static final C2585609xz Companion = new C2585609xz();
    public static final InterfaceC21248117ym<UpdateMediaInfoNotify> META;
    public static final InterfaceC21252217zR meta_need_update;
    public static final InterfaceC21252217zR meta_position;

    @SerializedName("need_update")
    public final boolean needUpdate;

    @SerializedName("position")
    public final long position;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpdateMediaInfoNotify(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IUpdateMediaInfoNotify
    public boolean getNeedUpdate() {
        return ((Boolean) getDataNode().get(meta_need_update, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IUpdateMediaInfoNotify
    public long getPosition() {
        return ((Long) getDataNode().get(meta_position, 0L)).longValue();
    }

    public UpdateMediaInfoNotify() {
        super(IUpdateMediaInfoNotify.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("need_update", 1, C260360A2d.LIZJ, null);
        meta_need_update = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("position", 2, C0A2Z.LIZJ, null);
        meta_position = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(UpdateMediaInfoNotify.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.UpdateMediaInfoNotify");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(UpdateMediaInfoNotify.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
