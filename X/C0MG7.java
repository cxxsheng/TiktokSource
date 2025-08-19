package X;

import Y.AConsumerS100S0100000_13;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIGroupPhotoModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.AIPublishModel;
import com.ss.android.ugc.aweme.im.sdk.chat.setting.IMAIGroupPhotoSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS6S1000100_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MG7, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MG7 {
    public static volatile AIGroupPhotoConfig LIZ;
    public static volatile boolean LIZIZ;

    public static AIGroupPhotoConfig LIZ() {
        AIGroupPhotoConfig aIGroupPhotoConfig;
        if (LIZ != null) {
            AIGroupPhotoConfig aIGroupPhotoConfig2 = LIZ;
            Intrinsics.checkNotNull(aIGroupPhotoConfig2);
            aIGroupPhotoConfig2.LJJLJLI();
            AIGroupPhotoConfig aIGroupPhotoConfig3 = LIZ;
            Intrinsics.checkNotNull(aIGroupPhotoConfig3);
            return aIGroupPhotoConfig3;
        }
        try {
            IMKevaConfig.Companion.getClass();
            aIGroupPhotoConfig = (AIGroupPhotoConfig) GsonUtil.LIZ(C1750190vXK.LIZ().getAIPhotoTemplateData(), AIGroupPhotoConfig.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.aig9", "gaiphtemd", "java/lang/Exception", ProfileManager.VERSION);
            aIGroupPhotoConfig = null;
        }
        LIZ = aIGroupPhotoConfig;
        if (LIZ != null) {
            AIGroupPhotoConfig aIGroupPhotoConfig4 = LIZ;
            Intrinsics.checkNotNull(aIGroupPhotoConfig4);
            aIGroupPhotoConfig4.LJJLJLI();
            AIGroupPhotoConfig aIGroupPhotoConfig5 = LIZ;
            Intrinsics.checkNotNull(aIGroupPhotoConfig5);
            return aIGroupPhotoConfig5;
        }
        Lazy lazy = IMAIGroupPhotoSettings.LIZIZ;
        ((AIGroupPhotoConfig) lazy.getValue()).LJJLJLI();
        return (AIGroupPhotoConfig) lazy.getValue();
    }

    public static AIGroupPhotoModel LIZJ(boolean z) {
        if (z) {
            return LIZ().LJJLIIIJLJLI();
        }
        return LIZ().LJJLIIIJLLLLLLLZ();
    }

    public static AIPublishModel LIZIZ(String str) {
        AIGroupPhotoConfig aIGroupPhotoConfigLIZ = LIZ();
        List<AIPublishModel> listLJJLIIJ = aIGroupPhotoConfigLIZ.LJJLIIJ();
        if (listLJJLIIJ != null) {
            for (AIPublishModel aIPublishModel : listLJJLIIJ) {
                if (CollectionsKt___CollectionsKt.contains(aIPublishModel.getStyleIdList(), str)) {
                    return aIPublishModel;
                }
            }
        }
        if (C1748690vUu.LIZIZ(aIGroupPhotoConfigLIZ.LJJLIIJ())) {
            return aIGroupPhotoConfigLIZ.LJJLIIJ().get(0);
        }
        return null;
    }

    public static void LIZLLL(int i, long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        IMKevaConfig.Companion.getClass();
        int lastGetAIPhotoTemplateDataVersion = C1750190vXK.LIZ().getLastGetAIPhotoTemplateDataVersion();
        Lazy lazy = IMAIGroupPhotoSettings.LIZIZ;
        if (lastGetAIPhotoTemplateDataVersion >= ((AIGroupPhotoConfig) lazy.getValue()).getVersion()) {
            long lastGetAIPhotoTemplateDataTime = C1750190vXK.LIZ().getLastGetAIPhotoTemplateDataTime();
            long lastGetAIPhotoTemplateDataRequestInterval = C1750190vXK.LIZ().getLastGetAIPhotoTemplateDataRequestInterval();
            long jCurrentTimeMillis = System.currentTimeMillis() - lastGetAIPhotoTemplateDataTime;
            if (jCurrentTimeMillis <= lastGetAIPhotoTemplateDataRequestInterval) {
                IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not load data since localVersion: ");
                sb.append(lastGetAIPhotoTemplateDataVersion);
                sb.append(" >= settingVersion: ");
                sb.append(((AIGroupPhotoConfig) lazy.getValue()).getVersion());
                sb.append(". interval ");
                sb.append(jCurrentTimeMillis);
                sb.append(" <= settingInterval ");
                sb.append(lastGetAIPhotoTemplateDataRequestInterval);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                LIZIZ = false;
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.SHOOT_TOGETHER, "loadAIPhotoTemplateData", null);
        try {
            LIZIZ = true;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            ChatRoomApiUtil.LIZ.getAIPhotoTemplateData(j, i, conversationId).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS6S1000100_13(jCurrentTimeMillis2, conversationId, 0), 83), new AConsumerS100S0100000_13((Function1) new ALambdaS6S1000100_13(jCurrentTimeMillis2, conversationId, 1), 83));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.aig9", "loaiphtemd", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag2 = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("catch loadAIPhotoTemplateData error: ");
            sb2.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            LIZIZ = false;
        }
    }
}
