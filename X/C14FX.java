package X;

import com.ss.android.ugc.aweme.feed.settings.BillboardPopupSettings;
import com.ss.ugc.aweme.LabelAction;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14FX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14FX {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list, String str) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(str, ((C14FZ) obj).LIZ)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static List LIZIZ(C20274414Ep produceParam, StaticLabelInfo staticLabelInfo) {
        LabelDataMap labelDataMap;
        LabelData labelData;
        C14FZ c14fz;
        Object next;
        Intrinsics.checkNotNullParameter(produceParam, "produceParam");
        Intrinsics.checkNotNullParameter(staticLabelInfo, "staticLabelInfo");
        List<LabelAction> list = staticLabelInfo.actions;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (LabelAction labelAction : list) {
                List<LabelDataMap> list2 = staticLabelInfo.dataMap;
                if (list2 != null) {
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            String str = ((LabelDataMap) next).key;
                            if (str != null && Intrinsics.areEqual(str, labelAction.dataRef)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    labelDataMap = (LabelDataMap) next;
                } else {
                    labelDataMap = null;
                }
                int i = labelAction.actionType;
                final String str2 = labelAction.eventId;
                if (str2 == null) {
                    str2 = "";
                }
                if (labelDataMap != null) {
                    labelData = labelDataMap.data;
                } else {
                    labelData = null;
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    if (i == 6 && BillboardPopupSettings.LIZIZ) {
                                        final ALambdaS513S0200000_40 aLambdaS513S0200000_40 = new ALambdaS513S0200000_40(produceParam, labelData, 24);
                                        c14fz = new C14FZ(str2, aLambdaS513S0200000_40) { // from class: X.14Fa
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(str2, aLambdaS513S0200000_40);
                                                Intrinsics.checkNotNullParameter(str2, "eventId");
                                                Intrinsics.checkNotNullParameter(aLambdaS513S0200000_40, "listener");
                                            }
                                        };
                                    }
                                } else {
                                    final ALambdaS497S0200000_24 aLambdaS497S0200000_24 = new ALambdaS497S0200000_24(produceParam, labelData, 103);
                                    c14fz = new C14FZ(str2, aLambdaS497S0200000_24) { // from class: X.14Fa
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(str2, aLambdaS497S0200000_24);
                                            Intrinsics.checkNotNullParameter(str2, "eventId");
                                            Intrinsics.checkNotNullParameter(aLambdaS497S0200000_24, "listener");
                                        }
                                    };
                                }
                            } else {
                                final ALambdaS497S0200000_24 aLambdaS497S0200000_242 = new ALambdaS497S0200000_24(produceParam, labelData, 101);
                                c14fz = new C14FZ(str2, aLambdaS497S0200000_242) { // from class: X.14Fa
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(str2, aLambdaS497S0200000_242);
                                        Intrinsics.checkNotNullParameter(str2, "eventId");
                                        Intrinsics.checkNotNullParameter(aLambdaS497S0200000_242, "listener");
                                    }
                                };
                            }
                        } else {
                            final ALambdaS497S0200000_24 aLambdaS497S0200000_243 = new ALambdaS497S0200000_24(produceParam, labelData, 102);
                            c14fz = new C14FZ(str2, aLambdaS497S0200000_243) { // from class: X.14Fa
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(str2, aLambdaS497S0200000_243);
                                    Intrinsics.checkNotNullParameter(str2, "eventId");
                                    Intrinsics.checkNotNullParameter(aLambdaS497S0200000_243, "listener");
                                }
                            };
                        }
                    } else {
                        final ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(produceParam, 483);
                        c14fz = new C14FZ(str2, aLambdaS908S0100000_24) { // from class: X.14Fa
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(str2, aLambdaS908S0100000_24);
                                Intrinsics.checkNotNullParameter(str2, "eventId");
                                Intrinsics.checkNotNullParameter(aLambdaS908S0100000_24, "listener");
                            }
                        };
                    }
                } else {
                    final ALambdaS497S0200000_24 aLambdaS497S0200000_244 = new ALambdaS497S0200000_24(produceParam, labelData, 100);
                    c14fz = new C14FZ(str2, aLambdaS497S0200000_244) { // from class: X.14Fa
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(str2, aLambdaS497S0200000_244);
                            Intrinsics.checkNotNullParameter(str2, "eventId");
                            Intrinsics.checkNotNullParameter(aLambdaS497S0200000_244, "listener");
                        }
                    };
                }
                arrayList.add(c14fz);
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
