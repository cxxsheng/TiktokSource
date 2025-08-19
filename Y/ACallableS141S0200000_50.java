package Y;

import X.C1022180cb7;
import X.C1BTG;
import X.C1D5G;
import X.C1FL7;
import X.C1FSQ;
import X.C1FSR;
import X.C1FSZ;
import X.C2309221FKj;
import X.C2309261FKn;
import X.C2309311FKs;
import X.C2310841FQp;
import X.C2333761GGt;
import X.C2333821GGz;
import X.InterfaceC1005100c9Z;
import X.InterfaceC2309271FKo;
import X.InterfaceC2311231FSc;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTabBubbleUiRes;
import com.ss.android.ugc.aweme.activitytab.event.ActivityTabBubbleUpdateResult;
import com.ss.android.ugc.aweme.activitytab.title.ActivityTopicBubbleTimeManager;
import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.business.ActivityHomeTab;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ACallableS141S0200000_50 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        C1FL7 c1fl7 = (C1FL7) aCallableS141S0200000_50.l0;
        if (!c1fl7.LIZJ.LIZ && c1fl7.LIZ) {
            ((ActivityHomeTab) aCallableS141S0200000_50.l1).LJJLIIIJLJLI(true, c1fl7);
            return null;
        }
        ((ActivityHomeTab) aCallableS141S0200000_50.l1).LJJLIIIJLJLI(false, c1fl7);
        return null;
    }

    public static final Object call$7(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        C2310841FQp c2310841FQp = (C2310841FQp) aCallableS141S0200000_50.l0;
        if (c2310841FQp.LIZJ(c2310841FQp.LIZIZ, (Boolean) aCallableS141S0200000_50.l1)) {
            Task.call(new ACallableS436S0100000_50((C2310841FQp) aCallableS141S0200000_50.l0, 7), Task.UI_THREAD_EXECUTOR);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        C2333821GGz c2333821GGz = (C2333821GGz) aCallableS141S0200000_50.l0;
        ArrayList arrayList = (ArrayList) aCallableS141S0200000_50.l1;
        c2333821GGz.getClass();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Aweme aweme = (Aweme) arrayList.get(i);
            if (aweme == null || C2333821GGz.LJI(aweme) || aweme.isAd() || aweme.getActivityPendant() != null) {
                break;
            }
            arrayList2.add(aweme.getAid());
            Object objMoveWeakAwemeManagerReference = aweme.moveWeakAwemeManagerReference();
            if (objMoveWeakAwemeManagerReference instanceof C2333761GGt) {
                C2333761GGt c2333761GGt = (C2333761GGt) objMoveWeakAwemeManagerReference;
                c2333761GGt.LIZ = null;
                c2333761GGt.LIZIZ = null;
                c2333761GGt.LIZJ = null;
            }
        }
        return arrayList2;
    }

    public static final Object call$1(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        try {
            C1FSZ c1fsz = (C1FSZ) aCallableS141S0200000_50.l0;
            PrioritySerialTaskScheduler callback = (PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1;
            c1fsz.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (!c1fsz.LJ.get()) {
                c1fsz.LJ.set(true);
                callback.LIZJ(c1fsz);
            }
            if (c1fsz.LIZLLL()) {
                c1fsz.LIZ(3);
                c1fsz.LIZJ(callback);
                callback.LIZIZ(c1fsz);
            } else {
                c1fsz.LIZ(2);
                c1fsz.LIZIZ(callback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dep4.do.per2.PrioritySerialTaskScheduler$onRunNextTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            InterfaceC2311231FSc interfaceC2311231FSc = ((PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).LJ;
            if (interfaceC2311231FSc != null) {
                interfaceC2311231FSc.LIZ(e);
            }
            ((PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).getClass();
            CukaieManifest.LJFF().LIZ(e);
            ((PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).LIZ((C1FSZ) aCallableS141S0200000_50.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        try {
            C1FSQ c1fsq = (C1FSQ) aCallableS141S0200000_50.l0;
            com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler callback = (com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1;
            c1fsq.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (!c1fsq.LJ.get()) {
                c1fsq.LJ.set(true);
                callback.LJI(c1fsq);
            }
            if (c1fsq.LIZJ()) {
                c1fsq.LIZ(3);
                callback.LIZ(c1fsq);
            } else {
                c1fsq.LIZ(2);
                c1fsq.LIZIZ(callback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.dow.per2.PrioritySerialTaskScheduler$onRunNextTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            C1FSR c1fsr = ((com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).LJ;
            if (c1fsr != null) {
                c1fsr.LIZ(e);
            }
            ((com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).getClass();
            ((com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler) aCallableS141S0200000_50.l1).LIZIZ((C1FSQ) aCallableS141S0200000_50.l0);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS141S0200000_50 r11) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS141S0200000_50.call$3(Y.ACallableS141S0200000_50):java.lang.Object");
    }

    public static final Object call$4(ACallableS141S0200000_50 aCallableS141S0200000_50) {
        ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager;
        final ActivityHomeTab activityHomeTab = (ActivityHomeTab) aCallableS141S0200000_50.l0;
        final C2309311FKs c2309311FKs = (C2309311FKs) aCallableS141S0200000_50.l1;
        activityHomeTab.getClass();
        C2309261FKn c2309261FKn = c2309311FKs.LIZIZ;
        final String str = c2309261FKn.LIZ;
        final ActivityTabBubbleUiRes activityTabBubbleUiRes = c2309261FKn.LIZIZ;
        String str2 = "";
        if (activityHomeTab.b.LJIJ(false)) {
            String strTabId = activityHomeTab.tabId();
            String str3 = activityHomeTab.l;
            if (str3 != null) {
                str2 = str3;
            }
            C2309221FKj.LIZJ(strTabId, str2, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), "in_tab", false);
            if (!activityHomeTab.LJJLI() && (activityTopicBubbleTimeManager = activityHomeTab.d) != null) {
                activityTopicBubbleTimeManager.LJIIJ(activityTabBubbleUiRes.getCid(), false);
            }
            C1BTG.LIZIZ.LIZLLL("ActivityTab", "showBubble: already in tab");
            InterfaceC2309271FKo interfaceC2309271FKo = c2309311FKs.LIZLLL;
            if (interfaceC2309271FKo != null) {
                interfaceC2309271FKo.LIZ(ActivityTabBubbleUpdateResult.ALREADY_IN_TAB);
                return null;
            }
            return null;
        }
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showBubble: ");
        sb.append(str);
        sb.append(" -> ");
        sb.append(activityHomeTab.l);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(str, activityHomeTab.l)) {
            String strTabId2 = activityHomeTab.tabId();
            String str4 = activityHomeTab.l;
            if (str4 != null) {
                str2 = str4;
            }
            C2309221FKj.LIZJ(strTabId2, str2, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), "activity_changed", false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showBubble: activityChanged: ");
            sb2.append(str);
            sb2.append(" -> ");
            sb2.append(activityHomeTab.l);
            c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
            InterfaceC2309271FKo interfaceC2309271FKo2 = c2309311FKs.LIZLLL;
            if (interfaceC2309271FKo2 == null) {
                return null;
            }
            interfaceC2309271FKo2.LIZ(ActivityTabBubbleUpdateResult.ACTIVITY_ID_ERROR);
            return null;
        }
        if (TextUtils.isEmpty(activityTabBubbleUiRes.getBubbleText())) {
            String strTabId3 = activityHomeTab.tabId();
            String str5 = activityHomeTab.l;
            if (str5 != null) {
                str2 = str5;
            }
            C2309221FKj.LIZJ(strTabId3, str2, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), "failed_msg_text_empty", false);
            c1btg.LIZ("ActivityTab", "showBubble: bubble text empty");
            InterfaceC2309271FKo interfaceC2309271FKo3 = c2309311FKs.LIZLLL;
            if (interfaceC2309271FKo3 == null) {
                return null;
            }
            interfaceC2309271FKo3.LIZ(ActivityTabBubbleUpdateResult.BUBBLE_TEXT_EMPTY);
            return null;
        }
        InterfaceC2309271FKo interfaceC2309271FKo4 = c2309311FKs.LIZLLL;
        if (interfaceC2309271FKo4 != null) {
            interfaceC2309271FKo4.LIZ(ActivityTabBubbleUpdateResult.SUCCESS);
        }
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility == null) {
            return null;
        }
        String strTabId4 = activityHomeTab.tabId();
        String bubbleText = activityTabBubbleUiRes.getBubbleText();
        if (bubbleText != null) {
            str2 = bubbleText;
        }
        C1022180cb7 c1022180cb7 = new C1022180cb7(strTabId4, str2, 5);
        c1022180cb7.LIZ(activityTabBubbleUiRes.getId());
        mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1FKm
            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
                InterfaceC1005100c9Z interfaceC1005100c9Z = c2309311FKs.LJ;
                if (interfaceC1005100c9Z != null) {
                    interfaceC1005100c9Z.LIZ();
                }
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
                InterfaceC1005100c9Z interfaceC1005100c9Z = c2309311FKs.LJ;
                if (interfaceC1005100c9Z != null) {
                    interfaceC1005100c9Z.onDismiss();
                }
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
                C1D5G mPFHomeTabBubbleAbility2;
                ActivityTopicBubbleTimeManager activityTopicBubbleTimeManager2;
                String strTabId5 = activityHomeTab.tabId();
                String str6 = activityHomeTab.l;
                if (str6 == null) {
                    str6 = "";
                }
                C2309221FKj.LIZJ(strTabId5, str6, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), "", true);
                if (!activityHomeTab.LJJLI() && (activityTopicBubbleTimeManager2 = activityHomeTab.d) != null) {
                    activityTopicBubbleTimeManager2.LJIIJ(activityTabBubbleUiRes.getCid(), true);
                }
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hideBubble onShow: activityChanged: ");
                sb3.append(str);
                sb3.append(" -> ");
                sb3.append(activityHomeTab.l);
                c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb3));
                if (!Intrinsics.areEqual(str, activityHomeTab.l) && (mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility()) != null) {
                    mPFHomeTabBubbleAbility2.Bh1(activityHomeTab.tabId());
                }
                InterfaceC1005100c9Z interfaceC1005100c9Z = c2309311FKs.LJ;
                if (interfaceC1005100c9Z != null) {
                    interfaceC1005100c9Z.onShow();
                }
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                String strTabId5 = activityHomeTab.tabId();
                String str6 = activityHomeTab.l;
                if (str6 == null) {
                    str6 = "";
                }
                C2309221FKj.LIZJ(strTabId5, str6, activityTabBubbleUiRes.getId(), activityTabBubbleUiRes.getCid(), failMessage, false);
                C1BTG c1btg2 = C1BTG.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("showBubble failed: ");
                sb3.append(failMessage);
                c1btg2.LIZLLL("ActivityTab", StringBuilderCache.release(sb3));
                InterfaceC1005100c9Z interfaceC1005100c9Z = c2309311FKs.LJ;
                if (interfaceC1005100c9Z != null) {
                    interfaceC1005100c9Z.onFail(failMessage);
                }
            }
        });
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0232 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS141S0200000_50 r11) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS141S0200000_50.call$6(Y.ACallableS141S0200000_50):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS141S0200000_50(Object obj, C1FSZ<Object, Object> c1fsz, PrioritySerialTaskScheduler<Object, Object> prioritySerialTaskScheduler) {
        this.$t = prioritySerialTaskScheduler;
        this.l0 = obj;
        this.l1 = c1fsz;
    }
}
