package com.bytedance.android.live.base.model.feedback;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.C263490AEe;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard.Option")
/* loaded from: classes51.dex */
public final class Option implements InterfaceC2508409lX {
    public static final C263490AEe Companion = new C263490AEe();
    public static final InterfaceC21248117ym<Option> META;
    public static final InterfaceC21252217zR meta_key;
    public static final InterfaceC21252217zR meta_negative;
    public static final InterfaceC21252217zR meta_sub_question_id;
    public static final InterfaceC21252217zR meta_text;
    public static final InterfaceC21252217zR meta_toast_text;
    public transient FlexDataNode dataNode;

    @SerializedName("key")
    public String key;

    @SerializedName("negative")
    public Boolean negative;

    @SerializedName("sub_question_id")
    public Long question;

    @SerializedName("text")
    public String text;

    @SerializedName("toast_text")
    public String toastText;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Option(ProtoReader reader) {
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

    public Option() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("key", 1, c260390A2g, null);
        meta_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("text", 2, c260390A2g, null);
        meta_text = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("sub_question_id", 3, C0A2Z.LIZJ, null);
        meta_sub_question_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("negative", 4, C260360A2d.LIZJ, null);
        meta_negative = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("toast_text", 5, c260390A2g, null);
        meta_toast_text = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Option.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard.Option");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(Option.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
