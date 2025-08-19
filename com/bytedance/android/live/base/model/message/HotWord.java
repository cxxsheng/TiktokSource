package com.bytedance.android.live.base.model.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.HotWord")
/* loaded from: classes51.dex */
public final class HotWord implements InterfaceC2508409lX {
    public static final C21247717yi k;
    public Long a;
    public Long b;
    public final transient ReflectiveFlexDataNode c;

    @SerializedName("sequence_id")
    public Long d;

    @SerializedName("repeat_count")
    public Long e;

    @SerializedName("display_count")
    public String f;

    @SerializedName("mock_counter")
    public Boolean g;

    @SerializedName("pre_content")
    public String h;

    @SerializedName("rtf_content")
    public IText i;

    @SerializedName("show_duration")
    public Long j;

    public final IText getContent() {
        return this.i;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.c;
    }

    public final String getDisplayCount() {
        return this.f;
    }

    public final Boolean getMockCounter() {
        return this.g;
    }

    public final String getPreContent() {
        return this.h;
    }

    public final Long getRepeatCount() {
        return this.e;
    }

    public final Long getShowDuration() {
        return this.j;
    }

    public final Long getMsgId() {
        return this.a;
    }

    public final Long getSwitchDuration() {
        return this.b;
    }

    public HotWord() {
        this.c = new ReflectiveFlexDataNode(this);
        this.g = Boolean.FALSE;
        this.j = Long.valueOf(PageSessionHandleDelay.DEFAULT);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("sequence_id", 1, c0a2z, null);
        C21247917yk c21247917yk2 = new C21247917yk("repeat_count", 2, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("mock_counter", 4, C260360A2d.LIZJ, null), new C21247917yk("pre_content", 5, c260390A2g, null), new C21247917yk("rtf_content", 6, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(248)), c21247917yk, c21247917yk2, new C21247917yk("show_duration", 7, c0a2z, null), new C21247917yk("display_count", 3, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(HotWord.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.HotWord");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        k = new C21247717yi(HotWord.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final void setMsgId(Long l) {
        this.a = l;
    }

    public final void setSwitchDuration(Long l) {
        this.b = l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotWord(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.c = reflectiveFlexDataNode;
        this.g = Boolean.FALSE;
        this.j = Long.valueOf(PageSessionHandleDelay.DEFAULT);
        reflectiveFlexDataNode.initWith(reader, k);
    }
}
