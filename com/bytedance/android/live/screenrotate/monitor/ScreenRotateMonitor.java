package com.bytedance.android.live.screenrotate.monitor;

import X.C07VR;
import X.C07VS;
import X.C1621630sBy;
import X.C2237351Cao;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.api.ssposter.util.QrCodeConfigHelper;
import com.bytedance.android.live.screenrotate.rotate.ScreenRotateContext;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.IScreenRotateMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ScreenRotateMonitor implements IScreenRotateMonitor {
    public int LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public final StringBuilder LIZLLL;
    public WeakReference<Function0<Boolean>> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public boolean LJIIIZ;

    public static C07VR LIZ() {
        ScreenRotateContext.i.getClass();
        return ScreenRotateContext.Companion.LIZIZ(null);
    }

    public ScreenRotateMonitor() {
        int i;
        Resources resources;
        Configuration configuration;
        Context contextLJI = C1621630sBy.LJI();
        if (contextLJI != null && (resources = contextLJI.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
            i = configuration.orientation;
        } else {
            i = 0;
        }
        this.LIZ = i;
        this.LIZLLL = new StringBuilder();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(47));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(46));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(48));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(45));
    }

    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    public final void release() {
        String string;
        DataCenter dataCenter;
        Room room;
        String ownerUserIdString;
        DataCenter dataCenter2;
        Room room2;
        this.LJ = null;
        if (this.LJIIIZ && this.LIZLLL.length() > 0 && !LIZJ(false)) {
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ("screen_rotate_trace", "live_screen_rotate");
            c929660aBtLIZ.LJ = "webcast_client_community";
            c929660aBtLIZ.LJIIIZ = 0;
            String str = "";
            c929660aBtLIZ.LJIIJ = "";
            C07VR c07vrLIZ = LIZ();
            if (c07vrLIZ == null || (dataCenter2 = c07vrLIZ.getDataCenter()) == null || (room2 = DataCenterExtensionsKt.room(dataCenter2)) == null || (string = Long.valueOf(room2.getRoomId()).toString()) == null) {
                string = "";
            }
            c929660aBtLIZ.LJI = string;
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
            C07VR c07vrLIZ2 = LIZ();
            if (c07vrLIZ2 != null && (dataCenter = c07vrLIZ2.getDataCenter()) != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
                str = ownerUserIdString;
            }
            c929660aBtLIZ.LJII = str;
            C2237351Cao c2237351CaoLIZ = c929660aBtLIZ.LIZ();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log", this.LIZLLL.toString());
            C914880Zo3.LIZIZ(c2237351CaoLIZ, jSONObject);
        }
        StringsKt.clear(this.LIZLLL);
    }

    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    public final void bindInteractionCallback(Function0<Boolean> checkUIShow) {
        Intrinsics.checkNotNullParameter(checkUIShow, "checkUIShow");
        WeakReference<Function0<Boolean>> weakReference = this.LJ;
        if (weakReference == null || weakReference.get() == null) {
            this.LJ = new WeakReference<>(checkUIShow);
        }
    }

    public static String LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return "竖屏";
            }
            if (num.intValue() == 1) {
                return "横屏";
            }
            if (num.intValue() == 2) {
                return "反向横屏";
            }
            return "unknown";
        }
        return "unknown";
    }

    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    public final void markClickToRotate(int i) {
        StringBuilder sb = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("click to ");
        sb2.append(LIZIZ(Integer.valueOf(i)));
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    public final void markSensorToRotate(int i) {
        this.LIZIZ = Integer.valueOf(i);
        StringBuilder sb = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sensor to ");
        sb2.append(LIZIZ(Integer.valueOf(i)));
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onConfigurationChanged(android.content.res.Configuration r7) {
        /*
            r6 = this;
            java.lang.String r0 = "newConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r5 = r7.orientation
            int r0 = r6.LIZ
            if (r0 == r5) goto L33
            java.lang.StringBuilder r4 = r6.LIZLLL
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onConfigurationChanged回调，屏幕方向为："
            r3.append(r0)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            if (r2 == 0) goto L54
            int r0 = r2.intValue()
            if (r0 != 0) goto L36
            java.lang.String r0 = "undefined"
        L24:
            r3.append(r0)
            r0 = 10
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.append(r0)
        L33:
            r6.LIZ = r5
            return
        L36:
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L40
            java.lang.String r0 = "竖屏"
            goto L24
        L40:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L4a
            java.lang.String r0 = "横屏"
            goto L24
        L4a:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L54
            java.lang.String r0 = "square"
            goto L24
        L54:
            java.lang.String r0 = "unknown"
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.screenrotate.monitor.ScreenRotateMonitor.onConfigurationChanged(android.content.res.Configuration):void");
    }

    public static boolean LIZJ(boolean z) {
        C07VS c07vs = C07VS.LIZ;
        List<String> listLJIIIIZZ = c07vs.getValue().LJIIIIZZ();
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        if (listLJIIIIZZ.contains(currentUserIdStr)) {
            return false;
        }
        double dNextDouble = Random.Default.nextDouble();
        double dDoubleValue = 0.1d;
        if (z) {
            if (c07vs.getValue().LIZLLL()) {
                Double dValueOf = Double.valueOf(c07vs.getValue().LJ());
                double dDoubleValue2 = dValueOf.doubleValue();
                if (dDoubleValue2 > 0.0d && dDoubleValue2 < 1.0d) {
                    dDoubleValue = dValueOf.doubleValue();
                }
                if (dNextDouble <= dDoubleValue) {
                    return false;
                }
            }
        } else if (c07vs.getValue().LJI()) {
            Double dValueOf2 = Double.valueOf(c07vs.getValue().LJII());
            double dDoubleValue3 = dValueOf2.doubleValue();
            if (dDoubleValue3 > 0.0d && dDoubleValue3 < 1.0d) {
                dDoubleValue = dValueOf2.doubleValue();
            }
            if (dNextDouble <= dDoubleValue) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0110  */
    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityReqOrientationChanged(int r12) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.screenrotate.monitor.ScreenRotateMonitor.onActivityReqOrientationChanged(int):void");
    }

    @Override // com.bytedance.android.livesdkapi.util.IScreenRotateMonitor
    public final void markHandledRotateEvent(int i, String str) {
        this.LIZJ = Integer.valueOf(i);
        StringBuilder sb = this.LIZLLL;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("处理直播转屏事件：");
        sb2.append(LIZIZ(Integer.valueOf(i)));
        sb.append(StringBuilderCache.release(sb2));
        if (str != null && QrCodeConfigHelper.LIZIZ(str)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("，来源：");
            sb3.append(str);
            String strRelease = StringBuilderCache.release(sb3);
            if (strRelease != null) {
                this.LIZLLL.append(strRelease);
            }
        }
        this.LIZLLL.append("\n");
    }
}
