package com.bytedance.android.gamecp.business.comment.data;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@IgnoreProtoFieldCheck
@ProtoMessage("webcast.gamecp.api.EvaluationDetail")
/* loaded from: classes51.dex */
public final class CommentDetailApi extends CommentDetail {
    public static final C21247717yi o;

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("highlight_index_list", 5, new C1607280rop(new C21247617yh("webcast.data.CommentHighlightIndex")), AFLambdaS301S0000000_5.get$arr$(33)), new C21247917yk("outside_comment_info", 4, new C1607280rop(new C21247617yh("webcast.data.CommentInfo")), AFLambdaS301S0000000_5.get$arr$(34))};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CommentDetailApi.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.EvaluationDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        o = new C21247717yi(CommentDetailApi.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
