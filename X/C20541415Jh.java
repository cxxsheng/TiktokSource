package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar.IImSkyEyeChatBarApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar.IMSkyEyeMinTimeForSequentialChatBarShowSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20541415Jh {
    public static final C20541415Jh LIZ = new C20541415Jh();
    public static final C20541315Jg LIZIZ = new C20541315Jg(((Number) IMSkyEyeMinTimeForSequentialChatBarShowSettings.LIZ.getValue()).longValue());
    public static String LIZJ = "";

    public static void LIZ() {
        if (!Intrinsics.areEqual(LIZJ, "")) {
            IMLog.i("SkyEyeChatBar finishChatBar");
            LIZJ = "";
        }
    }

    public static void LIZIZ(C20541415Jh c20541415Jh, C20541515Ji chatBarConfigInfo, String str, boolean z, int i) {
        int i2;
        long jLongValue;
        int iIntValue;
        boolean z2 = z;
        String reportValue = str;
        if ((i & 2) != 0) {
            reportValue = "";
        }
        if ((i & 4) != 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        c20541415Jh.getClass();
        Intrinsics.checkNotNullParameter(chatBarConfigInfo, "chatBarConfigInfo");
        Intrinsics.checkNotNullParameter(reportValue, "reportValue");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyEyeChatBar handleChatBarResultEvent, reportValue=");
        sb.append(reportValue);
        sb.append(" isShowEvent=");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
        Long lLIZ = chatBarConfigInfo.LIZIZ.LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        String interventionCode = chatBarConfigInfo.LIZLLL;
        String bizScene = chatBarConfigInfo.LIZJ;
        long j = chatBarConfigInfo.LJFF;
        String oppoUserId = chatBarConfigInfo.LJI;
        Integer numLJI = chatBarConfigInfo.LIZ.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -1;
        }
        String strLJIIJJI = GsonUtil.LJIIJJI(CollectionsKt__CollectionsJVMKt.listOf(new C1098060eZV(Integer.valueOf(iIntValue), Integer.valueOf(i2), reportValue, null)));
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        String strLJIIJJI2 = GsonUtil.LJIIJJI(chatBarConfigInfo.LIZIZ);
        if (strLJIIJJI2 == null) {
            strLJIIJJI2 = "";
        }
        if (z2) {
            C20541315Jg c20541315Jg = LIZIZ;
            c20541315Jg.getClass();
            Intrinsics.checkNotNullParameter(interventionCode, "interventionCode");
            Intrinsics.checkNotNullParameter(bizScene, "bizScene");
            Intrinsics.checkNotNullParameter(oppoUserId, "oppoUserId");
            Keva kevaLIZ = c20541315Jg.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c20541315Jg.LIZLLL);
            sb2.append('-');
            sb2.append(jLongValue);
            sb2.append('-');
            sb2.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb2), bizScene);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c20541315Jg.LJ);
            sb3.append('-');
            sb3.append(jLongValue);
            sb3.append('-');
            sb3.append(interventionCode);
            kevaLIZ.storeLong(StringBuilderCache.release(sb3), j);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(c20541315Jg.LJFF);
            sb4.append('-');
            sb4.append(jLongValue);
            sb4.append('-');
            sb4.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb4), oppoUserId);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(c20541315Jg.LJI);
            sb5.append('-');
            sb5.append(jLongValue);
            sb5.append('-');
            sb5.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb5), strLJIIJJI);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(c20541315Jg.LJII);
            sb6.append('-');
            sb6.append(jLongValue);
            sb6.append('-');
            sb6.append(interventionCode);
            kevaLIZ.storeString(StringBuilderCache.release(sb6), strLJIIJJI2);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(c20541315Jg.LIZJ);
            sb7.append('-');
            sb7.append(jLongValue);
            sb7.append('-');
            sb7.append(interventionCode);
            kevaLIZ.storeInt(StringBuilderCache.release(sb7), 1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(c20541315Jg.LIZIZ);
            sb8.append('-');
            sb8.append(j);
            kevaLIZ.storeLong(StringBuilderCache.release(sb8), jCurrentTimeMillis);
        }
        IImSkyEyeChatBarApi.LIZ.getClass();
        C1831510xeU.LIZJ(IImSkyEyeChatBarApi.Companion.LIZIZ.getValue().uploadInterventionResult(bizScene, j, oppoUserId, 1, strLJIIJJI, strLJIIJJI2), new ApiObserver<BaseResponse>() { // from class: X.0UYN
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
            }
        }, null);
    }
}
