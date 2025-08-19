package Y;

import X.AbstractC2330141G2v;
import X.C19512111Fk;
import X.C1F4I;
import X.C2318831Fiw;
import X.C537890KwS;
import X.InterfaceC2330151G2w;
import android.app.Activity;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.video.local.LocalVideoCache;
import com.ss.android.ugc.aweme.video.local.LocalVideoPlayerManager;
import com.ss.android.ugc.aweme.video.local.LocalVideoUrlModel;
import com.ss.android.ugc.aweme.video.util.IsolatedCacheStorageManager;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.internal.format.OptionalFormatStructure;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class AObjectS337S0100000_50 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public AObjectS337S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$4(AObjectS337S0100000_50 aObjectS337S0100000_50, Object obj) {
        ((Runnable) aObjectS337S0100000_50.l0).run();
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FMG] */
    public static final Object invoke$2(AObjectS337S0100000_50 aObjectS337S0100000_50, Object obj) {
        final LocalVideoPlayerManager localVideoPlayerManager = (LocalVideoPlayerManager) aObjectS337S0100000_50.l0;
        final LocalVideoUrlModel localVideoUrlModel = (LocalVideoUrlModel) obj;
        localVideoPlayerManager.getClass();
        IsolatedCacheStorageManager.LIZ(localVideoUrlModel, new Function1() { // from class: X.1FMG
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                LocalVideoUrlModel localVideoUrlModel2;
                LocalVideoPlayerManager localVideoPlayerManager2 = localVideoPlayerManager;
                LocalVideoUrlModel model = localVideoUrlModel;
                String newPath = (String) obj2;
                localVideoPlayerManager2.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[LocalVideoPlayerManager:putVideo] update cache path to ");
                sb.append(newPath);
                C1FFQ.LIZIZ(StringBuilderCache.release(sb));
                LocalVideoCache localVideoCache = localVideoPlayerManager2.a;
                localVideoCache.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(newPath, "newPath");
                if (model.getSourceId() != null && (localVideoUrlModel2 = localVideoCache.LIZ.get(model.getSourceId())) != null) {
                    localVideoUrlModel2.localPath = newPath;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[LocalVideoCache:updateCachePath] newPath=");
                    sb2.append(newPath);
                    C1FFQ.LIZIZ(StringBuilderCache.release(sb2));
                }
                localVideoPlayerManager2.LJI();
                return null;
            }
        });
        return null;
    }

    public static final Object invoke$5(AObjectS337S0100000_50 aObjectS337S0100000_50, Object obj) {
        C2318831Fiw c2318831Fiw = (C2318831Fiw) aObjectS337S0100000_50.l0;
        CallScope callScope = (CallScope) obj;
        c2318831Fiw.getClass();
        callScope.on(3, new ARunnableS386S0100000_50(c2318831Fiw, 18));
        return callScope.onDefault(new ARunnableS386S0100000_50(c2318831Fiw, 19));
    }

    public static final Object invoke$3(AObjectS337S0100000_50 aObjectS337S0100000_50, Object obj) {
        OptionalFormatStructure this$0 = (OptionalFormatStructure) aObjectS337S0100000_50.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Iterator it = ((ArrayList) this$0.LIZJ).iterator();
        while (it.hasNext()) {
            C1F4I c1f4i = (C1F4I) it.next();
            c1f4i.LIZ.LIZJ(obj, c1f4i.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS337S0100000_50 aObjectS337S0100000_50, Object obj) throws JSONException {
        AbstractC2330141G2v abstractC2330141G2v = (AbstractC2330141G2v) aObjectS337S0100000_50.l0;
        Activity activityLIZ = C537890KwS.LIZ(abstractC2330141G2v.LIZ);
        if (activityLIZ == null) {
            abstractC2330141G2v.LIZ(-1, "responseLocation's activity is null");
        } else {
            InterfaceC2330151G2w profileLocationWrapperV3 = C19512111Fk.LIZIZ.parseProfileLocationWrapperV3(activityLIZ, abstractC2330141G2v.LIZIZ.Zk1());
            if (profileLocationWrapperV3 == null) {
                abstractC2330141G2v.LIZ(-3, "profileLocationWrapper is null");
            } else {
                StringBuilder sb = new StringBuilder();
                if (!TextUtils.isEmpty(profileLocationWrapperV3.LIZ().getCountry())) {
                    sb.append(profileLocationWrapperV3.LIZ().getCountry());
                    sb.append("·");
                }
                if (!TextUtils.isEmpty(profileLocationWrapperV3.LIZ().getProvince())) {
                    sb.append(profileLocationWrapperV3.LIZ().getProvince());
                    sb.append("·");
                }
                if (!TextUtils.isEmpty(profileLocationWrapperV3.LIZ().getCity())) {
                    sb.append(profileLocationWrapperV3.LIZ().getCity());
                    sb.append("·");
                }
                if (!TextUtils.isEmpty(profileLocationWrapperV3.LIZ().getDistrict())) {
                    sb.append(profileLocationWrapperV3.LIZ().getDistrict());
                    sb.append("·");
                }
                sb.deleteCharAt(sb.lastIndexOf("·"));
                String string = sb.toString();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("area_str", string);
                    abstractC2330141G2v.LIZIZ(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.sel13", "res1loc1", "org/json/JSONException", ProfileManager.VERSION);
                    abstractC2330141G2v.LIZ(-4, "responseLocation has some exception: " + e.toString());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS337S0100000_50 r10, java.lang.Object r11) {
        /*
            com.bytedance.im.core.model.IMError r11 = (com.bytedance.im.core.model.IMError) r11
            r9 = 0
            if (r11 != 0) goto L14
            java.lang.Object r4 = r10.l0
            com.byted.mgl.merge.service.api.im.BdpImGroupService$JoinUnionGroupListener r4 = (com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener) r4
            java.lang.String r3 = "F"
            java.lang.String r2 = "internal error"
            r1 = 21001(0x5209, float:2.9429E-41)
            r0 = 6
            r4.onFailed(r1, r0, r3, r2)
            return r9
        L14:
            r7 = 1
            java.lang.Object[] r2 = new java.lang.Object[r7]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onJoinResultCallback: imError="
            r1.append(r0)
            java.lang.String r0 = r11.toString()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8 = 0
            r2[r8] = r0
            java.lang.String r6 = "RouterImpl"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r2)
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Exception -> L3d
            java.lang.String r0 = r11.getCheckMsg()     // Catch: java.lang.Exception -> L3d
            r3.<init>(r0)     // Catch: java.lang.Exception -> L3d
            goto L4a
        L3d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.min3.me.dep1.ut.ImGroupFailureUtil"
            java.lang.String r2 = "convertError"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r3 = r9
        L4a:
            java.lang.String r2 = "status_code"
            if (r3 == 0) goto Lb8
            int r1 = r3.optInt(r2)
            java.lang.String r0 = "status_msg"
            java.lang.String r0 = r3.optString(r0)
            if (r0 != 0) goto L5e
        L5a:
            java.lang.String r0 = r11.getStatusMsg()
        L5e:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.1EvI r5 = X.C2301001EvH.LIZ(r1, r0)
            java.lang.Object[] r4 = new java.lang.Object[r7]
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "JoinResultCallBack res="
            r3.append(r0)
            int r0 = r5.LIZIZ
            r3.append(r0)
            java.lang.String r1 = " "
            r3.append(r1)
            int r0 = r5.LIZJ
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r5.LIZLLL
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r5.LJ
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4[r8] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r6, r4)
            boolean r0 = r5.LIZ
            if (r0 == 0) goto Lc5
            org.json.JSONObject r1 = new org.json.JSONObject
            java.lang.String r0 = r11.getCheckMsg()
            r1.<init>(r0)
            int r0 = r11.getCode()
            if (r0 != 0) goto Lbd
            int r0 = r11.getStatus()
            if (r0 != 0) goto Lbd
            int r0 = r1.optInt(r2)
            if (r0 != 0) goto Lbd
            return r9
        Lb8:
            int r1 = r11.getCode()
            goto L5a
        Lbd:
            java.lang.Object r0 = r10.l0
            com.byted.mgl.merge.service.api.im.BdpImGroupService$JoinUnionGroupListener r0 = (com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener) r0
            r0.onSuccess()
            return r9
        Lc5:
            java.lang.Object r4 = r10.l0
            com.byted.mgl.merge.service.api.im.BdpImGroupService$JoinUnionGroupListener r4 = (com.byted.mgl.merge.service.api.im.BdpImGroupService.JoinUnionGroupListener) r4
            int r3 = r5.LIZIZ
            int r2 = r5.LIZJ
            java.lang.String r1 = r5.LIZLLL
            java.lang.String r0 = r5.LJ
            r4.onFailed(r3, r2, r1, r0)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS337S0100000_50.invoke$1(Y.AObjectS337S0100000_50, java.lang.Object):java.lang.Object");
    }
}
