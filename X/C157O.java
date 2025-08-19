package X;

import Y.ARunnableS377S0100000_41;
import Y.ARunnableS46S0101000_41;
import android.app.Application;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.newmedia.redbadge.RedBadgerManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.INoticeFlavorService;
import com.ss.android.ugc.aweme.NoticeFlavorServiceDefaultImpl;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeAbTestManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.157O, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157O implements InterfaceC1277040jEB, ByteXGenericLifecycleObserver {
    public static volatile C157O j;
    public final boolean a;
    public volatile int b;
    public ConcurrentHashMap<Integer, Integer> c;
    public final AtomicInteger d;
    public int[] e;
    public Application f;
    public long g;
    public TransmitHandler h;
    public final AtomicBoolean i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public static C157O LJ() {
        if (j == null) {
            synchronized (C157O.class) {
                if (j == null) {
                    j = new C157O();
                }
            }
        }
        return j;
    }

    @Override // X.InterfaceC1277040jEB
    public final void LIZ() {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_manageronFront", null);
        this.b = 0;
        TransmitHandler transmitHandler = this.h;
        if (transmitHandler == null) {
            IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_manageronFront mHandler is null", null);
        } else {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    public final Application LIZIZ() {
        if (!this.a) {
            return null;
        }
        if (this.f == null) {
            this.f = C1740710vI2.LIZIZ();
        }
        return this.f;
    }

    public C157O() {
        boolean z;
        String str = Build.BRAND;
        boolean zEqualsIgnoreCase = "oppo".equalsIgnoreCase(str);
        boolean zEqualsIgnoreCase2 = "vivo".equalsIgnoreCase(str);
        if (!zEqualsIgnoreCase && !zEqualsIgnoreCase2) {
            z = false;
        } else {
            z = true;
        }
        this.a = z;
        this.b = -1;
        this.c = new ConcurrentHashMap<>();
        this.d = new AtomicInteger(0);
        this.g = 0L;
        this.i = new AtomicBoolean(false);
    }

    public final int LIZJ() {
        int[] iArr = this.e;
        if (iArr == null || this.c == null) {
            return 0;
        }
        int iIntValue = 0;
        for (int iIntValue2 : iArr) {
            Integer numLJJLIIIJJIZ = PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJJIZ(iIntValue2);
            if (numLJJLIIIJJIZ != null) {
                iIntValue2 = numLJJLIIIJJIZ.intValue();
            }
            Integer num = this.c.get(Integer.valueOf(iIntValue2));
            if (num != null) {
                iIntValue += num.intValue();
            }
        }
        return iIntValue;
    }

    public final void LIZLLL() {
        INoticeFlavorService iNoticeFlavorServiceLIZ;
        if (!this.a) {
            return;
        }
        int oppoRedPointAppearMode = NoticeAbTestManager.LIZ.getOppoRedPointAppearMode();
        if (oppoRedPointAppearMode != 1 && oppoRedPointAppearMode != 2) {
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeFlavorService.class, false);
        if (serviceFromMap != null) {
            iNoticeFlavorServiceLIZ = (INoticeFlavorService) serviceFromMap;
        } else {
            iNoticeFlavorServiceLIZ = NoticeFlavorServiceDefaultImpl.LIZ();
        }
        this.e = iNoticeFlavorServiceLIZ.LJII();
    }

    public final void LJFF() {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managerreSetRedPoint", null);
        this.d.set(LIZJ());
        LJII(this.d.get());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oppo_red_point_manager过了 ");
        sb.append(this.g);
        sb.append(" 秒后将红点数设置为：");
        sb.append(this.d.get());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
    }

    @Override // X.InterfaceC1277040jEB
    public final void onBack() {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_manageronBack", null);
        if (this.h == null) {
            IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_manageronBack mHandler is null", null);
            return;
        }
        this.b = 1;
        if (!C1857550yKU.LIZJ()) {
            return;
        }
        long j2 = this.g;
        if (j2 == 0) {
            LJFF();
        } else {
            if (j2 <= 0) {
                return;
            }
            this.h.postDelayed(new ARunnableS377S0100000_41(this, 4), j2);
        }
    }

    public final void LJII(int i) {
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managerstart showRedPointToIcon", null);
        if (C1857550yKU.LIZJ() && this.a && LIZIZ() != null && this.a) {
            NoticeAbTestManager noticeAbTestManager = NoticeAbTestManager.LIZ;
            if (noticeAbTestManager.getOppoRedPointAppearMode() != 3 && noticeAbTestManager.getOppoRedPointAppearMode() != 0) {
                if (this.h == null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "OvRedPointManager_getHandler_mHandler");
                    this.h = transmitHandler;
                    LIZLLL();
                }
                if (this.h != null) {
                    if (this.b != 0 || this.g == 0) {
                        if (i > 0) {
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJJIFFI("show_type", "request_message");
                            c1849320y7D.LJIL(i, "red_badge_num");
                            C1866710yZG.LJFF("red_badge_show", c1849320y7D.builder());
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("oppo_red_point_managerset shown count to ");
                        sb.append(i);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        RedBadgerManager.inst().applyCount(this.f, i);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1277040jEB
    public final void init(Application application) {
        if (this.i.getAndSet(true)) {
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managerstrat init", null);
        if (!this.a) {
            IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managerinit abort, because it isn't ov device", null);
            return;
        }
        if (application == null) {
            return;
        }
        this.f = application;
        NoticeAbTestManager noticeAbTestManager = NoticeAbTestManager.LIZ;
        if (noticeAbTestManager.getOppoRedPointAppearMode() == 3) {
            IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_manageropenRandomRedPoint", null);
            if (LIZIZ() != null) {
                C441100HBh c441100HBhLIZ = C441030HBa.LIZ(LIZIZ().getApplicationContext()).LIZ.LIZ();
                c441100HBhLIZ.LIZIZ("is_desktop_red_badge_show", true);
                c441100HBhLIZ.LIZ();
                return;
            }
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managercloseRandomRedPoint", null);
        if (LIZIZ() != null) {
            C441100HBh c441100HBhLIZ2 = C441030HBa.LIZ(LIZIZ().getApplicationContext()).LIZ.LIZ();
            c441100HBhLIZ2.LIZIZ("is_desktop_red_badge_show", false);
            c441100HBhLIZ2.LIZ();
        }
        if (noticeAbTestManager.getOppoRedPointAppearMode() == 0) {
            return;
        }
        if (noticeAbTestManager.getOppoRedPointAppearAgainTimeInterval() == 0) {
            PlatformAbility.LIZIZ.getAwemePush().LJ();
        }
        this.g = noticeAbTestManager.getOppoRedPointAppearAgainTimeInterval() * 1000;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OvRedPointManager_init_mHandler");
        this.h = transmitHandler;
        LIZLLL();
        IMLog2.LJIIJ(iMModuleTag, "oppo_red_point_managerinit finished", null);
    }

    public final void LJI(int i, int i2) {
        ConcurrentHashMap<Integer, Integer> concurrentHashMap = this.c;
        if (concurrentHashMap != null && this.a) {
            concurrentHashMap.put(Integer.valueOf(i), Integer.valueOf(i2));
            int iLIZJ = LIZJ();
            IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("oppo_red_point_managersetNoticeUnReadCount：type：");
            sb.append(i);
            sb.append(" count：");
            sb.append(i2);
            sb.append(" 原来的数目是：");
            sb.append(this.d.get());
            sb.append(" 新的数目是：");
            sb.append(iLIZJ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (iLIZJ != this.d.get()) {
                if (iLIZJ >= 100 && this.d.get() >= 100) {
                    return;
                }
                PlatformAbility.LIZIZ.getPerfOpt().LJII(new ARunnableS46S0101000_41(this, iLIZJ, 0));
                this.d.set(iLIZJ);
            }
        }
    }
}
