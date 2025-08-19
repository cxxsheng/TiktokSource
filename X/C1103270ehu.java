package X;

import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103270ehu {
    public final InterfaceC1095200eUt LIZ;
    public List<String> LIZIZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [T, X.0ei5] */
    public C1103270ehu() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new InterfaceC1095200eUt() { // from class: X.0ei5
                @Override // X.InterfaceC1095200eUt
                public final List<String> LIZIZ() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("feed_recommend");
                    arrayList.add("feed_follow");
                    arrayList.add("familiar_tab");
                    arrayList.add("video_detail");
                    arrayList.add("feed_double_column");
                    return arrayList;
                }

                @Override // X.InterfaceC1095200eUt
                public final List<String> LIZ(List<String> pageList) {
                    Intrinsics.checkNotNullParameter(pageList, "pageList");
                    ArrayList arrayList = new ArrayList();
                    for (String str : pageList) {
                        switch (str.hashCode()) {
                            case -1825315135:
                                if (!str.equals("friend_moment")) {
                                    arrayList.add(str);
                                    break;
                                } else {
                                    arrayList.add("familiar_tab");
                                    break;
                                }
                            case -1335224239:
                                if (!str.equals("detail")) {
                                    arrayList.add(str);
                                    break;
                                } else {
                                    arrayList.add("video_detail");
                                    break;
                                }
                            case -1268958287:
                                if (!str.equals("follow")) {
                                    arrayList.add(str);
                                    break;
                                } else {
                                    arrayList.add("feed_follow");
                                    break;
                                }
                            case 989204668:
                                if (!str.equals("recommend")) {
                                    arrayList.add(str);
                                    break;
                                } else {
                                    arrayList.add("feed_recommend");
                                    break;
                                }
                            default:
                                arrayList.add(str);
                                break;
                        }
                    }
                    return arrayList;
                }
            };
        }
        InterfaceC1095200eUt interfaceC1095200eUt = (InterfaceC1095200eUt) callScope.getCallResult().value;
        this.LIZ = interfaceC1095200eUt;
        this.LIZIZ = interfaceC1095200eUt.LIZIZ();
    }
}
