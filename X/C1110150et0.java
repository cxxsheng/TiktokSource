package X;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0et0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110150et0 {
    public final String LIZ;

    public C1110150et0(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.LIZ = businessId;
    }

    public final Object LIZ(final DesktopRequestData desktopRequestData, Continuation<? super SceneStrategyData> continuation) {
        final C03OO c03oo;
        ConcurrentMap concurrentMap = (ConcurrentMap) ((ConcurrentHashMap) C03ON.LIZ).get(this.LIZ);
        InterfaceC1659530tB6 interfaceC1659530tB6 = null;
        if (concurrentMap != null) {
            c03oo = (C03OO) concurrentMap.get(desktopRequestData.LIZ);
            if (c03oo != null) {
                interfaceC1659530tB6 = c03oo.LIZ;
            }
        } else {
            c03oo = null;
        }
        if (interfaceC1659530tB6 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DesktopAppAlienCardRequestMethod_");
            sb.append(this.LIZ);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetchCard():feedContext is null, sceneDesktopRequestData = ");
            sb2.append(desktopRequestData);
            sb2.append(" ,fetchCardItem = ");
            sb2.append(c03oo);
            ALog.e(strRelease, StringBuilderCache.release(sb2));
            return new SceneStrategyData();
        }
        InterfaceC1659530tB6 interfaceC1659530tB62 = c03oo.LIZ;
        Intrinsics.checkNotNull(interfaceC1659530tB62);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DesktopAppAlienCardRequestMethod_");
        sb3.append(interfaceC1659530tB62.getFeedParamP().getEventType());
        sb3.append('_');
        sb3.append(this.LIZ);
        final String strRelease2 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("fetchCard() called with: businessId = ");
        sb4.append(this.LIZ);
        sb4.append(", sceneDesktopRequestData = ");
        sb4.append(desktopRequestData);
        ALog.i(strRelease2, StringBuilderCache.release(sb4));
        int iLJIIIZ = C0HK6.LJIIIZ();
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("scene_name", desktopRequestData.LIZ);
        linkedHashMap.put("enter_from", desktopRequestData.getEnterFrom());
        linkedHashMap.put("guide_style_type", desktopRequestData.LIZJ);
        linkedHashMap.put("pass_control_level", desktopRequestData.LIZLLL);
        linkedHashMap.put("brand_sys_version", Boxing.boxInt(iLJIIIZ));
        linkedHashMap.put("extra_params", desktopRequestData.LIZIZ());
        AlienCardTemplateManager.LIZ.LJIIIIZZ(this.LIZ, interfaceC1659530tB62, linkedHashMap, new InterfaceC1676670tck() { // from class: X.0et1
            @Override // X.InterfaceC1676670tck
            public final void LIZIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                String str = strRelease2;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fetchCard onFailure: businessId = ");
                sb5.append(this.LIZ.LIZ);
                sb5.append(",sceneDesktopRequestData = ");
                sb5.append(desktopRequestData);
                sb5.append("CardFetchResult = [state:");
                sb5.append(result.LIZ);
                sb5.append(",msg:");
                sb5.append(result.LIZIZ);
                sb5.append(" response:");
                sb5.append(result.LIZJ);
                sb5.append(']');
                ALog.e(str, StringBuilderCache.release(sb5));
                Continuation<SceneStrategyData> continuation2 = safeContinuation;
                SceneStrategyData sceneStrategyData = new SceneStrategyData();
                Result.m1866constructorimpl(sceneStrategyData);
                continuation2.resumeWith(sceneStrategyData);
            }

            @Override // X.InterfaceC1676670tck
            public final void LIZ(C1110170et2 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                AlienCardFetchResponse alienCardFetchResponse = result.LIZJ;
                if (result.LIZ == 1 && alienCardFetchResponse != null && Intrinsics.areEqual(alienCardFetchResponse.LJJLIIIJLJLI(), this.LIZ.LIZ)) {
                    Gson gson = new Gson();
                    try {
                        c03oo.LIZIZ = alienCardFetchResponse.getAwemeList();
                        C1110340etJ c1110340etJ = (C1110340etJ) gson.fromJson(alienCardFetchResponse.getBusinessExtra(), C1110340etJ.class);
                        C1110520etb c1110520etb = new C1110520etb();
                        c1110520etb.LIZJ(desktopRequestData.LIZJ);
                        C1110030eso c1110030eso = new C1110030eso();
                        c1110030eso.LJ(c1110520etb);
                        c1110030eso.LJFF(c1110340etJ);
                        SceneStrategyData sceneStrategyData = new SceneStrategyData();
                        sceneStrategyData.LIZLLL();
                        sceneStrategyData.LJFF(result.LIZIZ);
                        sceneStrategyData.LJ(c1110030eso);
                        Continuation<SceneStrategyData> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(sceneStrategyData);
                        continuation2.resumeWith(sceneStrategyData);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.req6.DesktopAppAlienCardRequestMethod$requestData$2$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e(strRelease2, e);
                        Continuation<SceneStrategyData> continuation3 = safeContinuation;
                        SceneStrategyData sceneStrategyData2 = new SceneStrategyData();
                        Result.m1866constructorimpl(sceneStrategyData2);
                        continuation3.resumeWith(sceneStrategyData2);
                        return;
                    }
                }
                ALog.e(strRelease2, "fetchCard failure,businessId = " + this.LIZ.LIZ + ",sceneDesktopRequestData = " + desktopRequestData + "CardFetchResult = [state:" + result.LIZ + ",msg:" + result.LIZIZ + " response:" + result.LIZJ + ']');
                Continuation<SceneStrategyData> continuation4 = safeContinuation;
                SceneStrategyData sceneStrategyData3 = new SceneStrategyData();
                Result.m1866constructorimpl(sceneStrategyData3);
                continuation4.resumeWith(sceneStrategyData3);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
