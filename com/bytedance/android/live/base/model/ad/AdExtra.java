package com.bytedance.android.live.base.model.ad;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263480AEd;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.feed.AdExtra")
/* loaded from: classes51.dex */
public final class AdExtra implements InterfaceC2508409lX {
    public static final C263480AEd Companion = new C263480AEd();
    public static final InterfaceC21248117ym<AdExtra> META;
    public static final InterfaceC21252217zR meta_raw_data;
    public transient FlexDataNode dataNode;

    @SerializedName("raw_data")
    public String rawData;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdExtra(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public AdExtra() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public final LiveAdRawData getRawAdData() {
        if (this.rawData == null) {
            return null;
        }
        try {
            return (LiveAdRawData) GsonHelper.get().fromJson(this.rawData, LiveAdRawData.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ba.mo.ad.ade4", "graadd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("raw_data", 1, C260390A2g.LIZJ, null);
        meta_raw_data = c21247917yk;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AdExtra.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.feed.AdExtra");
        ArrayList arrayList = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList.add(interfaceC21252217zR);
        }
        META = new C21247717yi(AdExtra.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
