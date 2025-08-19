package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.android.ug.expore.suggestion.SuggestionCacheUtils;
import com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy;
import com.bytedance.android.ug.expore.suggestion.oppo.card.DailyRecommendStrategy$updateDataAsync$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import com.bytedance.user.engagement.service.model.DonationType;
import com.bytedance.user.engagement.service.model.ServiceCard;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONObject;

/* renamed from: X.0I0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463730I0i extends BaseCardStrategy {
    public long LIZJ;
    public final TransmitHandler LIZLLL;

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final String LIZ() {
        return "dailyRecommend";
    }

    public C463730I0i() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DailyRecommendStrategy_<init>_handler");
        this.LIZLLL = transmitHandler;
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LJ() {
        ServiceCard serviceCard = new ServiceCard("536875654", "custom_card", -1, null, "preload_card", "Launcher");
        if (LJIIL(C463700I0f.LIZ(serviceCard)).isEmpty()) {
            C463150HzC.LIZ(4, "OppoSeedlingCard", "preload data for daily recommend");
            LJIILJJIL(serviceCard, null, false);
        } else {
            C463150HzC.LIZ(4, "OppoSeedlingCard", "no need preLoad data, ");
        }
    }

    public static LinkedList LJIIL(String featureName) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get cache item message list, cacheKey is: ");
        sb.append(featureName);
        C463150HzC.LIZ(4, "OppoSeedlingCard", StringBuilderCache.release(sb));
        Lazy lazy = SuggestionCacheUtils.LIZ;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Keva kevaLIZ = SuggestionCacheUtils.LIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("item_message_list_");
        sb2.append(featureName);
        String string = kevaLIZ.getString(StringBuilderCache.release(sb2), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (TextUtils.isEmpty(string)) {
            return new LinkedList();
        }
        try {
            Object objFromJson = GsonUtil.getGson().fromJson(string, new TypeToken<LinkedList<C463750I0k>>() { // from class: X.0I0o
            }.getType());
            Intrinsics.checkNotNull(objFromJson);
            return (LinkedList) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.opp.car.dai6", "gcaitmeli", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parse cache message body exception");
            sb3.append(e.getMessage());
            sb3.append(" + ");
            sb3.append(string);
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb3));
            return new LinkedList();
        }
    }

    public final LinkedList<C463750I0k> LJIILIIL(ServiceCard serviceCard) {
        List<C463750I0k> listLIZ;
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get message from server, featureName is ");
        sb.append("dailyRecommend");
        LIZIZ(serviceCard, StringBuilderCache.release(sb));
        C463400Hzb c463400Hzb = new C463400Hzb("dailyRecommend", null, DonationType.CLIENT, null, null, null);
        int i = UserEngagementManager.LIZ;
        C0I0L c0i0lRequestCardShowData = C463200HzH.LIZ.LIZIZ().requestCardShowData(c463400Hzb);
        if (c0i0lRequestCardShowData != null && (strLIZIZ = GsonUtils.LIZIZ(c0i0lRequestCardShowData)) != null) {
            Lazy lazy = SuggestionCacheUtils.LIZ;
            Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
            String featureName = C463700I0f.LIZ(serviceCard);
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            Keva kevaLIZ = SuggestionCacheUtils.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("message_body_");
            sb2.append(featureName);
            kevaLIZ.storeString(StringBuilderCache.release(sb2), strLIZIZ);
        }
        LinkedList<C463750I0k> linkedList = new LinkedList<>();
        if (c0i0lRequestCardShowData != null && (listLIZ = c0i0lRequestCardShowData.LIZ()) != null) {
            linkedList.addAll(listLIZ);
        }
        if (!linkedList.isEmpty()) {
            Lazy lazy2 = SuggestionCacheUtils.LIZ;
            Intrinsics.checkNotNullParameter(serviceCard, "serviceCard");
            String featureName2 = C463700I0f.LIZ(serviceCard);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(featureName2, "featureName");
            Keva kevaLIZ2 = SuggestionCacheUtils.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("update_time_");
            sb3.append(featureName2);
            kevaLIZ2.storeLong(StringBuilderCache.release(sb3), jCurrentTimeMillis);
        }
        return linkedList;
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LJI(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        super.LJI(card, jSONObject);
        LJIILJJIL(card, jSONObject, true);
    }

    @Override // com.bytedance.android.ug.expore.suggestion.oppo.card.BaseCardStrategy
    public final void LIZLLL(ServiceCard card, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(card, "card");
        super.LIZLLL(card, jSONObject);
        ServiceCard serviceCard = this.LIZIZ;
        if (serviceCard != null && !Intrinsics.areEqual(serviceCard.getIndexId(), card.getIndexId())) {
            LIZIZ(card, "card index not match, stop execution");
        } else {
            LJIILJJIL(card, jSONObject, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(com.bytedance.user.engagement.service.model.ServiceCard r10, kotlin.coroutines.Continuation r11) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C463730I0i.LJIIJJI(com.bytedance.user.engagement.service.model.ServiceCard, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void LJIILJJIL(final ServiceCard serviceCard, final JSONObject jSONObject, boolean z) {
        Runnable runnable = new Runnable() { // from class: X.0I0j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZJ = System.currentTimeMillis();
                C463730I0i c463730I0i = this.a;
                ServiceCard serviceCard2 = serviceCard;
                JSONObject jSONObject2 = jSONObject;
                c463730I0i.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new DailyRecommendStrategy$updateDataAsync$1(c463730I0i, serviceCard2, jSONObject2, null), 3, null);
            }
        };
        QmiHandler.removeCallbacksAndMessages2(this.LIZLLL, null);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        if (jCurrentTimeMillis < 5000 && !z) {
            this.LIZLLL.postDelayed(runnable, 5000 - jCurrentTimeMillis);
        } else {
            runnable.run();
        }
    }
}
