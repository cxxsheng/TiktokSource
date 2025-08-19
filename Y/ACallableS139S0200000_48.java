package Y;

import X.AbstractC2243321CkR;
import X.AbstractC2248521Csp;
import X.C1743890vNA;
import X.C1754050vdY;
import X.C1918950zvW;
import X.C2243311CkQ;
import X.C2243451Cke;
import X.C2243471Ckg;
import X.C2247821Crh;
import X.C2256131DCe;
import X.C2256141DCf;
import X.C561410LtI;
import X.C848150X8w;
import android.app.Activity;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.face2face.shake.FamiliarShakeAction;
import com.ss.android.ugc.aweme.following.api.FollowerApi;
import com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.messagecard.birthdaywishes.BirthDayWishPushHandler;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushProcessor.ImInnerPushCacheMsgProcessor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public class ACallableS139S0200000_48 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object call$2(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        return ((AbstractC2248521Csp) aCallableS139S0200000_48.l0).lambda$transferValue$0((IESSettingsProxy) aCallableS139S0200000_48.l1);
    }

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
            case 8:
                return call$8(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        ((FamiliarShakeAction) aCallableS139S0200000_48.l0).LJIIIZ((Activity) aCallableS139S0200000_48.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        ((BirthDayWishPushHandler) aCallableS139S0200000_48.l0).requestPushRequest((InnerPushMessage) aCallableS139S0200000_48.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        ImInnerPushManager.INSTANCE.onGetModifyPropertyMsg((Message) aCallableS139S0200000_48.l0, (C1743890vNA) aCallableS139S0200000_48.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        ((ImInnerPushCacheMsgProcessor) aCallableS139S0200000_48.l0).LIZ((List) aCallableS139S0200000_48.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        FollowerApi followerApi = ((C2256131DCe) aCallableS139S0200000_48.l1).h;
        C2256141DCf c2256141DCf = (C2256141DCf) aCallableS139S0200000_48.l0;
        return followerApi.fetchFollowingList(c2256141DCf.LIZ, c2256141DCf.LIZIZ, c2256141DCf.LIZLLL, c2256141DCf.LIZJ, c2256141DCf.LJ, c2256141DCf.LJFF, c2256141DCf.LJI, c2256141DCf.LJII).get();
    }

    public static final Object call$3(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        if (((C2243311CkQ) aCallableS139S0200000_48.l0).LIZ() != null) {
            AbstractC2243321CkR abstractC2243321CkR = (AbstractC2243321CkR) aCallableS139S0200000_48.l1;
            C2243451Cke c2243451Cke = abstractC2243321CkR.c;
            String componentId = c2243451Cke.LIZIZ;
            C2243471Ckg config = abstractC2243321CkR.b;
            String triggerIdentify = c2243451Cke.LIZJ;
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(triggerIdentify, "triggerIdentify");
            Task.callInBackground(new ACallableS4S2100000_19(componentId, config, triggerIdentify, 1));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS139S0200000_48 r6) {
        /*
            java.lang.Object r4 = r6.l0
            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent r4 = (com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent) r4
            java.lang.Object r2 = r6.l1
            java.util.List r2 = (java.util.List) r2
            r4.getClass()
            boolean r5 = X.C2209831BUc.LJIIL()
            X.1BTG r3 = X.C1BTG.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r0 = 91
            r1.append(r0)
            java.lang.String r0 = r4.a
            r1.append(r0)
            java.lang.String r0 = "]doTryDegradeActivity, isInHomeTab: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ActivityTab"
            r3.LIZLLL(r0, r1)
            r3 = 0
            if (r5 != 0) goto L4b
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r0 = r4.d
            r0.LJIILIIL(r2)
            r4.e = r3
        L3a:
            r3 = 1
        L3b:
            java.lang.Object r2 = r6.l0
            com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent r2 = (com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MFHomeActivityComponent) r2
            r1 = 0
            if (r3 == 0) goto L46
            r0 = r1
        L43:
            r2.f = r0
            return r1
        L46:
            java.lang.Object r0 = r6.l1
            java.util.List r0 = (java.util.List) r0
            goto L43
        L4b:
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            if (r0 == 0) goto L7c
            int r1 = r0.EM0(r3)
        L57:
            X.1BPs r0 = X.C2208691BPs.LIZ
            r0.getClass()
            java.lang.String r1 = X.C2208691BPs.LIZJ(r1)
            if (r1 != 0) goto L64
            java.lang.String r1 = ""
        L64:
            X.1BTA r0 = X.C1BTA.LIZIZ
            boolean r0 = r0.LJIILLIIL(r1)
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r0 = r4.d
            boolean r0 = r0.LJJI(r1)
            if (r0 != 0) goto L3b
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r0 = r4.d
            r0.LJIILIIL(r2)
            r4.e = r3
            goto L3a
        L7c:
            r1 = -1
            goto L57
        L7e:
            com.ss.android.ugc.aweme.activitytab.IActivityTopicTabService r0 = r4.d
            r0.LJIILIIL(r2)
            r4.e = r3
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS139S0200000_48.call$4(Y.ACallableS139S0200000_48):java.lang.Object");
    }

    public static final Object call$8(ACallableS139S0200000_48 aCallableS139S0200000_48) {
        C1918950zvW c1918950zvWLJJLJ;
        Long lValueOf;
        C2247821Crh c2247821Crh = (C2247821Crh) aCallableS139S0200000_48.l0;
        DynamicAreaInfoResponse dynamicAreaInfoResponse = (DynamicAreaInfoResponse) aCallableS139S0200000_48.l1;
        c2247821Crh.getClass();
        boolean z = false;
        if (dynamicAreaInfoResponse != null && dynamicAreaInfoResponse.LJJLJ() != null && ((c1918950zvWLJJLJ = dynamicAreaInfoResponse.LJJLJ()) == null || !c1918950zvWLJJLJ.LJ())) {
            String strLJIIZILJ = c2247821Crh.LJIIZILJ();
            if (TextUtils.isEmpty(strLJIIZILJ)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the uid is empty sessionInfo type ");
                sb.append(c2247821Crh.LIZIZ.getChatType());
                IMLog.LIZJ(StringBuilderCache.release(sb));
            } else {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_last_shop_view_dot_show_time");
                sb2.append(strLJIIZILJ);
                long j = c1754050vdYLJ.LIZ.getLong(StringBuilderCache.release(sb2), -1L);
                AhaUtil.Companion.getClass();
                c2247821Crh.LJIIL = C848150X8w.LIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("the uid ");
                sb3.append(strLJIIZILJ);
                sb3.append("  the lastTimeLocal ");
                sb3.append(j);
                sb3.append(" dateToady ");
                C561410LtI c561410LtI = c2247821Crh.LJIIL;
                if (c561410LtI != null) {
                    lValueOf = Long.valueOf(c561410LtI.LIZ);
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                sb3.append(' ');
                IMLog.i(StringBuilderCache.release(sb3));
                C561410LtI c561410LtI2 = c2247821Crh.LJIIL;
                if (c561410LtI2 != null && j == c561410LtI2.LIZ) {
                    z = true;
                }
                z = !z;
            }
        }
        return Boolean.valueOf(z);
    }

    public ACallableS139S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
