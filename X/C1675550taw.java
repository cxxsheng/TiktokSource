package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0taw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675550taw {
    public static Aweme LIZIZ;
    public static final C1675550taw LIZ = new C1675550taw();
    public static final Map<Integer, WeakReference<C1675570tay>> LIZJ = new LinkedHashMap();

    public static boolean LJII(Aweme aweme) {
        Set<String> set = C1675600tb1.LIZ;
        return C1675600tb1.LIZJ(aweme);
    }

    public static boolean LIZIZ(String str, String str2) {
        Keva kevaLIZ = C1024240ceR.LIZ(str, false);
        long j = kevaLIZ.getLong("time_card_show", 0L);
        if (j == 0) {
            return false;
        }
        int i = kevaLIZ.getInt("time_limit_counter", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iLIZLLL = C780720Ud9.LIZIZ(str, str2).LIZLLL(str);
        float f = 60;
        if (jCurrentTimeMillis >= j + ((long) (C780720Ud9.LIZIZ(str, str2).LIZIZ(str, str2) * f * f * 1000)) || i < iLIZLLL) {
            return false;
        }
        return true;
    }

    public static C1675570tay LJI(Fragment fragment, String str) {
        FragmentActivity activity;
        ViewModel viewModel;
        C1675570tay c1675570tay;
        if (!fragment.isDetached() && fragment.getActivity() != null && (activity = fragment.getActivity()) != null && activity.getApplication() != null) {
            Reference reference = (Reference) ((LinkedHashMap) LIZJ).get(Integer.valueOf(fragment.hashCode()));
            if (reference == null || (c1675570tay = (C1675570tay) reference.get()) == null) {
                try {
                    viewModel = ViewModelProviders.of(fragment).get((Class<ViewModel>) C1675570tay.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.fee373", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
                    viewModel = null;
                }
                c1675570tay = (C1675570tay) viewModel;
                if (c1675570tay == null) {
                    return null;
                }
                LIZJ.put(Integer.valueOf(fragment.hashCode()), new WeakReference<>(c1675570tay));
                c1675570tay.e = str;
            }
            return c1675570tay;
        }
        LIZJ.remove(Integer.valueOf(fragment.hashCode()));
        return null;
    }

    public static boolean LIZ(int i, InterfaceC1659530tB6 interfaceC1659530tB6, String str) {
        String eventType;
        Fragment fragmentP;
        C1675570tay c1675570tayLJI;
        int i2;
        FeedParam paramP;
        if (interfaceC1659530tB6 == null || (paramP = interfaceC1659530tB6.getParamP()) == null || (eventType = paramP.getEventType()) == null) {
            eventType = "";
        }
        if (C780720Ud9.LIZIZ(eventType, str).LIZ(eventType, str) && LIZIZ(eventType, str)) {
            return true;
        }
        if (C780720Ud9.LIZIZ(eventType, str).LJFF(eventType, str) && interfaceC1659530tB6 != null && (fragmentP = interfaceC1659530tB6.getFragmentP()) != null && (c1675570tayLJI = LJI(fragmentP, eventType)) != null) {
            List<Aweme> listV3 = interfaceC1659530tB6.feedDataContext().v3();
            int size = listV3.size();
            int currentPosition = interfaceC1659530tB6.feedDataContext().getCurrentPosition();
            if (i <= 0) {
                i2 = size;
            } else {
                i2 = i + currentPosition;
            }
            int i3 = currentPosition + 1;
            if (i3 >= 0 && i3 <= size && i2 >= 0) {
                int iLIZJ = C780720Ud9.LIZIZ(eventType, str).LIZJ(eventType, str);
                int i4 = c1675570tayLJI.g;
                int i5 = c1675570tayLJI.f;
                while (true) {
                    if (i3 < size) {
                        if (i3 == i2) {
                            if (i4 + 1 <= iLIZJ && i5 + 1 > 1) {
                                return true;
                            }
                        } else {
                            Aweme aweme = listV3.get(i3);
                            if (!c1675570tayLJI.Yk1(aweme)) {
                                if (LJII(aweme)) {
                                    i4++;
                                    if (i4 <= iLIZJ) {
                                        i5++;
                                    } else {
                                        i4 = 1;
                                        i5 = i4;
                                    }
                                } else if (i4 > 0 && (i4 = i4 + 1) > iLIZJ) {
                                    i4 = 0;
                                    i5 = i4;
                                }
                            }
                            i3++;
                        }
                    } else {
                        if (i3 < i2) {
                            i4 += i2 - i3;
                        }
                        if (i4 + 1 <= iLIZJ && i5 + 1 > 1) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String LIZJ(String eventType, List list, int i, Fragment fragment) {
        Aweme aweme;
        C1675570tay c1675570tayLJI;
        boolean z;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (list != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            aweme = null;
        }
        if (!C780720Ud9.LJ(aweme, eventType) || list == null || (c1675570tayLJI = LJI(fragment, eventType)) == null) {
            return null;
        }
        if (i == 4) {
            z = true;
        } else {
            z = false;
        }
        return LJ(eventType, list, c1675570tayLJI, fragment, 0, true, z, (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(1:74)(2:4|(1:6)(2:45|(1:47)(2:48|(1:73)(2:52|(1:54)(2:55|(1:72)(2:59|(1:61)(2:62|(1:71)(2:68|(1:70)(0)))))))))|(1:(1:9)(1:42))(1:(1:44))|(17:36|(0)(2:39|(2:17|(1:21)))|22|(1:24)|(1:34)|35|107|75|(4:(1:80)|81|(2:84|82)|109)|87|(4:105|89|(2:92|90)|110)|95|(1:97)|(1:99)|(1:101)(1:104)|102|103)(1:13)|14|(1:16)(0)|17|(2:19|21)|22|(0)|(5:26|28|30|32|34)|35|107|75|(5:77|(0)|81|(1:82)|109)|87|(0)|95|(0)|(0)|(0)(0)|102|103) */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x011b, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x011c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.f.ali.fee373", "tryTrackAlienCardFrequencyControl", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0130 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006c A[PHI: r13
      0x006c: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String) binds: [B:37:0x0069, B:15:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1 A[Catch: Exception -> 0x011b, TryCatch #1 {Exception -> 0x011b, blocks: (B:75:0x00e1, B:77:0x00e7, B:80:0x00f1, B:81:0x00f7, B:82:0x00ff, B:84:0x0105), top: B:107:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0105 A[Catch: Exception -> 0x011b, LOOP:0: B:82:0x00ff->B:84:0x0105, LOOP_END, TRY_LEAVE, TryCatch #1 {Exception -> 0x011b, blocks: (B:75:0x00e1, B:77:0x00e7, B:80:0x00f1, B:81:0x00f7, B:82:0x00ff, B:84:0x0105), top: B:107:0x00e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(java.lang.String r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, boolean r16, boolean r17, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675550taw.LJIIIIZZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType):java.lang.String");
    }

    public final ReplaceResult LIZLLL(String eventType, List<Aweme> list, List<? extends Aweme> newItemList, int i, int i2, Fragment fragment) {
        Aweme aweme;
        int iIndexOf;
        Integer numValueOf;
        String aid;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Aweme aweme2 = LIZIZ;
        if (aweme2 != null) {
            if (newItemList.size() == 1) {
                String aid2 = aweme2.getAid();
                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(newItemList, 0);
                if (aweme3 != null) {
                    aid = aweme3.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid2, aid)) {
                    return null;
                }
            }
            LIZIZ = null;
        }
        if (C780720Ud9.LJ((Aweme) CollectionsKt___CollectionsKt.getOrNull(newItemList, 0), eventType) && newItemList.size() == 1 && i == i2 && (!(newItemList instanceof Collection) || !newItemList.isEmpty())) {
            Iterator<T> it = newItemList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Aweme aweme4 = (Aweme) it.next();
                LIZ.getClass();
                if (LJII(aweme4)) {
                    C1675570tay c1675570tayLJI = LJI(fragment, eventType);
                    if (c1675570tayLJI != null && (aweme = c1675570tayLJI.a) != null && (iIndexOf = list.indexOf(aweme)) >= 0 && (numValueOf = Integer.valueOf(iIndexOf + 1)) != null) {
                        int iIntValue = numValueOf.intValue();
                        Aweme aweme5 = newItemList.get(0);
                        getClass();
                        String strLJ = LJ(eventType, list, c1675570tayLJI, fragment, iIntValue, false, false, aweme5);
                        if (strLJ == null) {
                            ReplaceResult replaceResult = new ReplaceResult();
                            replaceResult.LIZ = 0;
                            return replaceResult;
                        }
                        ReplaceResult replaceResult2 = new ReplaceResult();
                        replaceResult2.LIZ = 1;
                        replaceResult2.LIZIZ = strLJ;
                        return replaceResult2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x034e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r23, java.util.List r24, X.C1675570tay r25, androidx.fragment.app.Fragment r26, int r27, boolean r28, boolean r29, com.ss.android.ugc.aweme.feed.model.Aweme r30) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675550taw.LJ(java.lang.String, java.util.List, X.0tay, androidx.fragment.app.Fragment, int, boolean, boolean, com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }
}
