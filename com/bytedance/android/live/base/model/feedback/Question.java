package com.bytedance.android.live.base.model.feedback;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C263500AEf;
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
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard.Question")
/* loaded from: classes51.dex */
public final class Question implements InterfaceC2508409lX {
    public static final C263500AEf Companion = new C263500AEf();
    public static final InterfaceC21248117ym<Question> META;
    public static final InterfaceC21252217zR meta_options;
    public static final InterfaceC21252217zR meta_question_id;
    public static final InterfaceC21252217zR meta_question_key;
    public static final InterfaceC21252217zR meta_question_text;
    public static final InterfaceC21252217zR meta_room_cards;
    public static final InterfaceC21252217zR meta_type;
    public transient FlexDataNode dataNode;

    @SerializedName("options")
    public List<Option> options;

    @SerializedName("question_id")
    public Long questionId;

    @SerializedName("question_key")
    public String questionKey;

    @SerializedName("question_text")
    public String questionText;

    @SerializedName("room_cards")
    public List<RoomCardStruct> rooms;

    @SerializedName("type")
    public Long type;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Question(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.options == null) {
            this.options = new ArrayList();
        }
        if (this.rooms == null) {
            this.rooms = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public Question() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("question_key", 1, c260390A2g, null);
        meta_question_key = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("question_text", 2, c260390A2g, null);
        meta_question_text = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("type", 3, c0a2z, null);
        meta_type = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("options", 4, new C1607280rop(new C21247617yh("webcast.data.FeedbackCard.Option")), AFLambdaS301S0000000_5.get$arr$(215));
        meta_options = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("question_id", 5, c0a2z, null);
        meta_question_id = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_cards", 6, new C1607280rop(new C21247617yh("webcast.data.FeedbackCard.RoomCardStruct")), AFLambdaS301S0000000_5.get$arr$(216));
        meta_room_cards = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk4, c21247917yk6, c21247917yk3, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Question.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard.Question");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247717yi(Question.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
