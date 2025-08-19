package X;

import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeLongPressPanelEntranceExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088650eKK {
    public static void LIZ(LongPressPanelParams params, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJI() && ((C1088640eKJ) PCResumeLongPressPanelEntranceExp.LIZ.getValue()).LIZJ() == 2) {
            ArrayList arrayList = (ArrayList) list;
            Iterator it = arrayList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((LongPressPanelAbsModule) it.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_PC_RESUME) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Iterator it2 = arrayList.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (((LongPressPanelAbsModule) it2.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_LISTEN_AWEME) {
                    if (i2 >= 0 && i >= 0) {
                        Object objRemove = arrayList.remove(i);
                        Iterator it3 = arrayList.iterator();
                        int i3 = 0;
                        while (it3.hasNext()) {
                            if (((LongPressPanelAbsModule) it3.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_LISTEN_AWEME) {
                                if (i3 >= 0) {
                                    arrayList.add(i3 + 1, objRemove);
                                    return;
                                }
                                return;
                            }
                            i3++;
                        }
                        return;
                    }
                    return;
                }
                i2++;
            }
        }
    }
}
