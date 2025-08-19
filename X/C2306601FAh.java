package X;

import Y.AComparatorS78S0000000_25;
import Y.AComparatorS806S0100000_25;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import com.ss.android.ugc.aweme.commerce.mall.homepage.model.RequestSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FAh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2306601FAh implements C0XTY {
    public int a;
    public C2306751FAw b;
    public final List<C2306761FAx> c = new ArrayList();
    public final Map<String, Integer> d = new LinkedHashMap();

    @Override // X.C0XTY
    public final boolean LIZ() {
        return true;
    }

    @Override // X.C0XTY
    @Deprecated(message = "use onTabVisibilityChange")
    public final void LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
    }

    @Override // X.C0XTY
    public final void LIZJ(final C853410XTc tabVisibilityParam) {
        Intrinsics.checkNotNullParameter(tabVisibilityParam, "tabVisibilityParam");
        if (tabVisibilityParam.LIZLLL) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FAi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC2306631FAk interfaceC2306631FAk;
                int iIntValue;
                C853410XTc c853410XTc = tabVisibilityParam;
                C2306601FAh c2306601FAh = this;
                try {
                    if (!C2306651FAm.LIZ()) {
                        ALog.i("mall_message", "disable compensator");
                    } else {
                        if (c853410XTc.LIZIZ) {
                            int i = c2306601FAh.a;
                            if (C2306621FAj.LIZ == null) {
                                C2306621FAj.LIZ = Integer.valueOf(ABManager.getInstance().getIntValue(true, "mall_tab_bubble_compensate_count", 31744, 1));
                            }
                            Integer num = C2306621FAj.LIZ;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            if (i < iIntValue && (!((ArrayList) c2306601FAh.c).isEmpty())) {
                                List<C2306761FAx> list = c2306601FAh.c;
                                ArrayList arrayList = new ArrayList();
                                Iterator it = ((ArrayList) list).iterator();
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    if (C2306601FAh.LIZLLL((C2306761FAx) next)) {
                                        arrayList.add(next);
                                    }
                                }
                                C2306761FAx c2306761FAx = (C2306761FAx) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS806S0100000_25(new AComparatorS78S0000000_25(45), 0)));
                                if (c2306761FAx != null) {
                                    c2306601FAh.a++;
                                    InterfaceC2306641FAl interfaceC2306641FAl = c2306761FAx.LJ;
                                    if (interfaceC2306641FAl != null) {
                                        interfaceC2306641FAl.LIZ();
                                    }
                                    ((ArrayList) c2306601FAh.c).clear();
                                }
                            }
                        }
                        if (c853410XTc.LIZ) {
                            C2306751FAw c2306751FAw = c2306601FAh.b;
                            if (c2306751FAw != null && (interfaceC2306631FAk = c2306751FAw.LJI) != null) {
                                interfaceC2306631FAk.LIZ();
                            }
                            c2306601FAh.b = null;
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.ho.BubbleBadgeCompensator$onTabVisibilityChange$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    Result.m1866constructorimpl(ResultKt.createFailure(e));
                }
            }
        });
    }

    public static boolean LIZLLL(C2306761FAx c2306761FAx) {
        MallBubbleMessage mallBubbleMessage;
        if (c2306761FAx == null || (mallBubbleMessage = c2306761FAx.LIZ) == null) {
            return false;
        }
        if (c2306761FAx.LJFF != RequestSource.MESSAGE_SPLIT || mallBubbleMessage.getMsgType() != 1) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jCurrentTimeMillis < mallBubbleMessage.getMsgShowStartTime() || jCurrentTimeMillis > mallBubbleMessage.getMsgShowEndTime()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(String priorityStr) {
        Intrinsics.checkNotNullParameter(priorityStr, "priorityStr");
        int i = 0;
        if (priorityStr.length() == 0) {
            return;
        }
        for (Object obj : StringsKt__StringsKt.split$default((CharSequence) priorityStr, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            this.d.put(obj, Integer.valueOf(i));
            i = i2;
        }
    }
}
