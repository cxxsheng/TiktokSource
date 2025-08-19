package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiCreator;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643430P5m implements InterfaceC641520OzD {
    public final C1464610o6i LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final InterfaceC639380Ovl LIZJ;
    public final C644570P9w LIZLLL;
    public Config LJ;
    public boolean LJFF;
    public boolean LJI;
    public String LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public final CompositeDisposable LJIIJ;

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg c641810Ozg, C641880Ozn c641880Ozn) {
        return false;
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<C641740OzZ> list) {
        C639350Ovi c639350OviLIZIZ;
        String str;
        ArrayList arrayList;
        C1465740o8X c1465740o8X = this.LIZ.LJIIIZ;
        if (c1465740o8X != null && c1465740o8X.LJII) {
            c639350OviLIZIZ = new C639350Ovi(0);
        } else {
            c639350OviLIZIZ = this.LIZJ.LIZIZ(this.LIZIZ.getFirst().intValue(), this.LIZIZ.getSecond().intValue());
        }
        C644570P9w c644570P9w = this.LIZLLL;
        if (c644570P9w != null) {
            str = c644570P9w.LJIIIIZZ;
        } else {
            str = null;
        }
        List<C641740OzZ> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        if (mutableList != null) {
            for (C641740OzZ c641740OzZ : mutableList) {
                if (Intrinsics.areEqual(c641740OzZ.LIZIZ, str)) {
                    if (this.LJFF) {
                        if (c639350OviLIZIZ.LJFF == 8) {
                            c641740OzZ.LIZ = 1;
                            c641740OzZ.LJFF = 0.0d;
                            c641740OzZ.LJI = 0.0d;
                            c641740OzZ.LIZLLL = 0.0d;
                            c641740OzZ.LJ = 0.0d;
                            c641740OzZ.LJIIIZ = true;
                            c641740OzZ.LJIIL = 1;
                        } else {
                            c641740OzZ.LIZ = 1;
                            float f = c639350OviLIZIZ.LIZJ;
                            float f2 = c639350OviLIZIZ.LIZ;
                            double d = f - f2;
                            float f3 = c639350OviLIZIZ.LIZLLL;
                            float f4 = c639350OviLIZIZ.LIZIZ;
                            c641740OzZ.LJFF = d;
                            c641740OzZ.LJI = f3 - f4;
                            c641740OzZ.LIZLLL = f2;
                            c641740OzZ.LJ = f4;
                            c641740OzZ.LJIIIZ = true;
                            c641740OzZ.LJIIL = 1;
                        }
                    } else {
                        c641740OzZ.LIZ = 1;
                        c641740OzZ.LJFF = 1.0d;
                        c641740OzZ.LJI = 1.0d;
                        c641740OzZ.LIZLLL = 0.0d;
                        c641740OzZ.LJ = 0.0d;
                        c641740OzZ.LJIIL = 1;
                    }
                } else {
                    c641740OzZ.LJIIL = 0;
                    if (C1467060oAf.LIZJ(this.LIZ.LJII.LIZIZ)) {
                        c641740OzZ.LJIILLIIL = 2;
                    }
                }
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveSeiCreator.LIZ(mutableList, this.LJ, 0L));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        this.LJII = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (mutableList != null) {
            for (C641740OzZ c641740OzZ2 : mutableList) {
                if (!Intrinsics.areEqual(c641740OzZ2.LIZIZ, str) && this.LJI && IsNotNullOrEmptyKt.isNotNullOrEmpty(this.LJIIIZ)) {
                    c641740OzZ2.LIZJ = "";
                    c641740OzZ2.LJIJI = "";
                    c641740OzZ2.LIZIZ = "";
                    c641740OzZ2.LJJ = this.LJIIIZ;
                }
            }
            arrayList = new ArrayList();
            for (Object obj : mutableList) {
                if (Intrinsics.areEqual(((C641740OzZ) obj).LIZIZ, str)) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        C1465740o8X c1465740o8X2 = this.LIZ.LJIIIZ;
        if (c1465740o8X2 != null && c1465740o8X2.LJI && arrayList != null) {
            mutableList.removeAll(arrayList);
        }
        ((ArrayList) list).clear();
        if (mutableList == null) {
            mutableList = new ArrayList();
        }
        ((ArrayList) list).addAll(mutableList);
        C1465740o8X c1465740o8X3 = this.LIZ.LJIIIZ;
        if (c1465740o8X3 != null && c1465740o8X3.LJI) {
            ArrayList arrayList2 = new ArrayList();
            for (C641740OzZ c641740OzZ3 : list) {
                if (!Intrinsics.areEqual(c641740OzZ3.LIZIZ, str)) {
                    arrayList2.add(c641740OzZ3);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C641740OzZ c641740OzZ4 = (C641740OzZ) it.next();
                int i3 = this.LJIIIIZZ;
                c641740OzZ4.LJIIL = i3;
                this.LJIIIIZZ = i3 ^ 1;
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LiveSeiCreator.LIZ(list, this.LJ, 0L));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mix stream, rtcSeiJson = ");
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        sb.append(", isFirstRemoteVideoArrived = ");
        sb.append(this.LJFF);
        XplayLog.LIZJ("XplayStreamMixer", StringBuilderCache.release(sb));
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    public C643430P5m(C1464610o6i newEnv, Pair<Integer, Integer> xplayCanvasSize, InterfaceC639380Ovl xplayLittleWindowCastManager, C644570P9w c644570P9w) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayCanvasSize, "xplayCanvasSize");
        Intrinsics.checkNotNullParameter(xplayLittleWindowCastManager, "xplayLittleWindowCastManager");
        this.LIZ = newEnv;
        this.LIZIZ = xplayCanvasSize;
        this.LIZJ = xplayLittleWindowCastManager;
        this.LIZLLL = c644570P9w;
        this.LJII = "";
        this.LJIIJ = new CompositeDisposable();
    }
}
