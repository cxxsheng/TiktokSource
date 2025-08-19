package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPMultiDeviceResumeModule;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment;
import com.ss.android.ugc.aweme.feed.multi_device_resume.ab.PCResumeLongPressPanelEntranceExp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eKL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088660eKL {
    public static void LIZ(LongPressPanelParams params, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        if (MultiDeviceResumeNewExperiment.LIZLLL()) {
            try {
                Iterator it = ((ArrayList) list).iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (((LongPressPanelAbsModule) it.next()).LJJ() == LPPMultiDeviceResumeModule.h.getValue()) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Object value = MultiDeviceResumeNewExperiment.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String str = (String) value;
                if (Intrinsics.areEqual(str, "cast")) {
                    if (i < 0) {
                        return;
                    }
                    ArrayList arrayList = (ArrayList) list;
                    LongPressPanelAbsModule longPressPanelAbsModule = (LongPressPanelAbsModule) arrayList.remove(i);
                    Iterator it2 = arrayList.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (((LongPressPanelAbsModule) it2.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_CAST) {
                                break;
                            } else {
                                i2++;
                            }
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    Iterator it3 = ((ArrayList) list).iterator();
                    int i3 = 0;
                    while (true) {
                        if (it3.hasNext()) {
                            if (((LongPressPanelAbsModule) it3.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PHONE) {
                                break;
                            } else {
                                i3++;
                            }
                        } else {
                            i3 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        ((ArrayList) list).add(i2 + 1, longPressPanelAbsModule);
                        return;
                    } else {
                        if (i3 >= 0) {
                            ((ArrayList) list).add(i3 + 1, longPressPanelAbsModule);
                            return;
                        }
                        return;
                    }
                }
                if (!Intrinsics.areEqual(str, "watch_later") || i < 0) {
                    return;
                }
                ArrayList arrayList2 = (ArrayList) list;
                LongPressPanelAbsModule longPressPanelAbsModule2 = (LongPressPanelAbsModule) arrayList2.remove(i);
                Iterator it4 = arrayList2.iterator();
                int i4 = 0;
                while (true) {
                    if (it4.hasNext()) {
                        if (((LongPressPanelAbsModule) it4.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_ADD_WATCH_LATER) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                Iterator it5 = ((ArrayList) list).iterator();
                int i5 = 0;
                while (true) {
                    if (it5.hasNext()) {
                        if (((LongPressPanelAbsModule) it5.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_AUTO_PLAY_PHONE) {
                            break;
                        } else {
                            i5++;
                        }
                    } else {
                        i5 = -1;
                        break;
                    }
                }
                if (i4 >= 0) {
                    ((ArrayList) list).add(i4 + 1, longPressPanelAbsModule2);
                    return;
                } else {
                    if (i5 >= 0) {
                        ((ArrayList) list).add(i5 + 1, longPressPanelAbsModule2);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.lon1.mod1.bu.ho.lpp4", "adjlppmuldevres3mod2sor", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (params.LJI() && ((C1088640eKJ) PCResumeLongPressPanelEntranceExp.LIZ.getValue()).LIZJ() == 3) {
            ArrayList arrayList3 = (ArrayList) list;
            Iterator it6 = arrayList3.iterator();
            int i6 = 0;
            while (true) {
                if (it6.hasNext()) {
                    if (((LongPressPanelAbsModule) it6.next()).LJJ() == LPPMultiDeviceResumeModule.h.getValue()) {
                        break;
                    } else {
                        i6++;
                    }
                } else {
                    i6 = -1;
                    break;
                }
            }
            Iterator it7 = arrayList3.iterator();
            int i7 = 0;
            while (true) {
                if (it7.hasNext()) {
                    if (((LongPressPanelAbsModule) it7.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_PC_RESUME) {
                        break;
                    } else {
                        i7++;
                    }
                } else {
                    i7 = -1;
                    break;
                }
            }
            if (i6 >= 0 && i7 >= 0) {
                Object objRemove = arrayList3.remove(i6);
                Iterator it8 = arrayList3.iterator();
                int i8 = 0;
                while (it8.hasNext()) {
                    if (((LongPressPanelAbsModule) it8.next()).LJJ() == LPPFeedbackAndControlSpace.PRIORITY_PC_RESUME) {
                        if (i8 >= 0) {
                            arrayList3.add(i8 + 1, objRemove);
                            return;
                        }
                        return;
                    }
                    i8++;
                }
            }
        }
    }
}
