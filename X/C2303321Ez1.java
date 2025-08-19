package X;

import android.os.SystemClock;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.page.observe.AppStatusObserver;
import com.bytedance.android.btm.impl.page.observe.AppStatusObserverV2;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ez1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303321Ez1 {
    public static volatile boolean LIZ;
    public static BtmChainRecorder LIZIZ;
    public static C1F09 LIZJ;
    public static long LJ;
    public static final C2303321Ez1 LJFF = new C2303321Ez1();
    public static String LIZLLL = "";

    public final C1F09 LIZ() {
        if (LIZJ == null) {
            LIZLLL();
        }
        C1F09 c1f09 = LIZJ;
        if (c1f09 == null) {
            Intrinsics.throwNpe();
        }
        return c1f09;
    }

    public final BtmChainRecorder LIZJ() {
        if (LIZIZ == null) {
            LIZLLL();
        }
        BtmChainRecorder btmChainRecorder = LIZIZ;
        if (btmChainRecorder == null) {
            Intrinsics.throwNpe();
        }
        return btmChainRecorder;
    }

    public static InterfaceC2214971Bfo LIZIZ() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LIZ() == 1) {
            return AppStatusObserverV2.l;
        }
        return AppStatusObserver.j;
    }

    public final synchronized void LIZLLL() {
        if (!LIZ) {
            LIZ = true;
            LIZIZ = new BtmChainRecorder();
            LIZJ = new C1F09();
            LIZLLL = String.valueOf(System.currentTimeMillis());
            LJ = SystemClock.elapsedRealtime();
        }
    }
}
