package com.bytedance.android.livehostapi.business;

import X.InterfaceC1449520niN;
import X.InterfaceC1479170oUC;
import X.InterfaceC921430Zyc;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveFeedbackManager;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes25.dex */
public interface IHostLiveAd extends IService, InterfaceC1479170oUC, InterfaceC921430Zyc, IHostLiveAdForSaas {
    void callInjectAdController();

    void callInjectMessage();

    void callInjectWindmillController();

    ILiveFeedbackManager createFeedbackManager(LiveFeedbackParams liveFeedbackParams);

    String getHostDomain();

    InterfaceC1449520niN getLiveAdLandingPageDialogFragment(Context context, Bundle bundle, FragmentManager fragmentManager);

    @Override // X.InterfaceC921430Zyc
    /* bridge */ /* synthetic */ List getRoomBackendHandlers();

    Pair<Boolean, String> handleOpenUrl(String str, boolean z, Context context);

    void livePlayerReceivedBroadcastFinishMsg();

    Boolean openMiniApp(Context context, String str, boolean z, Map<String, String> map);

    void putWebcastFeedRawAdStr(long j, String str);

    /* renamed from: com.bytedance.android.livehostapi.business.IHostLiveAd$-CC, reason: invalid class name */
    /* loaded from: classes23.dex */
    public final /* synthetic */ class CC {
        public static void $default$callInjectAdController(IHostLiveAd iHostLiveAd) {
        }

        public static void $default$callInjectMessage(IHostLiveAd iHostLiveAd) {
        }

        public static void $default$callInjectWindmillController(IHostLiveAd iHostLiveAd) {
        }

        public static ILiveFeedbackManager $default$createFeedbackManager(IHostLiveAd iHostLiveAd, LiveFeedbackParams liveFeedbackParams) {
            return null;
        }

        public static void $default$livePlayerReceivedBroadcastFinishMsg(IHostLiveAd iHostLiveAd) {
        }

        public static void $default$putWebcastFeedRawAdStr(IHostLiveAd iHostLiveAd, long j, String str) {
        }
    }
}
