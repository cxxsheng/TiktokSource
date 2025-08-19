package X;

import android.app.Activity;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.adreward.AdRewardService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.11Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19527711Lk implements AdRewardService {
    public final void LIZ(String str) {
        CJHostService cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class);
        if (cJHostService != null) {
            if (cJHostService.isLocalTestChannel() || cJHostService.hostIsDebug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), str, 0));
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.adreward.AdRewardService
    public final void openAdReward(final Context context, final int i, final String adFrom, final String creatorId, final String moreRewardInfos, String retentionModel, final AdRewardService.AdRewardCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adFrom, "adFrom");
        Intrinsics.checkNotNullParameter(creatorId, "creatorId");
        Intrinsics.checkNotNullParameter(moreRewardInfos, "moreRewardInfos");
        Intrinsics.checkNotNullParameter(retentionModel, "retentionModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C19761912Dm c19761912Dm = (C19761912Dm) GsonProtectorUtils.fromJson(Json.INSTANCE.getGson(), retentionModel, C19761912Dm.class);
        RewardedAdSdkService.LIZ().loadRewardVideoAdV2((Activity) context, adFrom, creatorId, i, c19761912Dm, new InterfaceC21456618rJ() { // from class: X.11yZ
            @Override // X.InterfaceC21456618rJ
            public final void onSuccess() {
                final int size;
                this.LIZ.LIZ("请求成功");
                CJHelper.LIZJ().i("CJAdRewardServiceImpl", "请求成功");
                final C19527711Lk c19527711Lk = this.LIZ;
                Context context2 = context;
                int i2 = i;
                String str = adFrom;
                String str2 = creatorId;
                C19761912Dm c19761912Dm2 = c19761912Dm;
                Intrinsics.checkNotNull(c19761912Dm2);
                String str3 = moreRewardInfos;
                final AdRewardService.AdRewardCallback adRewardCallback = callback;
                c19527711Lk.getClass();
                final JsonArray asJsonArray = GsonProtectorUtils.parse(new JsonParser(), str3).getAsJsonArray();
                if (asJsonArray != null) {
                    size = asJsonArray.size();
                } else {
                    size = 0;
                }
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("moreRewardInfo is ");
                sb.append(str3);
                sb.append("，showRewardAgainTimes is ");
                sb.append(size);
                aLogServiceLIZJ.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb));
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                iRewardedAdSdkServiceLIZ.showRewardVideoAdV2((Activity) context2, str, str2, i2, c19761912Dm2, new InterfaceC21457118rO() { // from class: X.11ya
                    @Override // X.InterfaceC21457118rO
                    public final void onSuccess() {
                        c19527711Lk.LIZ("打开成功");
                        CJHelper.LIZJ().i("CJAdRewardServiceImpl", "打开成功");
                    }

                    @Override // X.InterfaceC21457118rO
                    public final void onClose() {
                        c19527711Lk.LIZ("关闭");
                        C12CW c12cw = objectRef.element;
                        if (c12cw != null) {
                            adRewardCallback.onResult(1, "", c12cw.LIZJ);
                            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("关闭, rewardedTimes: ");
                            sb2.append(c12cw.LIZJ);
                            aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb2));
                        }
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC21457118rO
                    public final void LIZ(C12CW params) {
                        Integer numValueOf;
                        Integer numValueOf2;
                        Intrinsics.checkNotNullParameter(params, "params");
                        C19527711Lk c19527711Lk2 = c19527711Lk;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("观看完成");
                        sb2.append(params.LIZJ);
                        sb2.append((char) 27425);
                        c19527711Lk2.LIZ(StringBuilderCache.release(sb2));
                        objectRef.element = params;
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("completeResult rewardedTimes: ");
                        C12CW c12cw = objectRef.element;
                        Integer numValueOf3 = null;
                        if (c12cw != null) {
                            numValueOf = Integer.valueOf(c12cw.LIZJ);
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        sb3.append(", inspireTime: ");
                        C12CW c12cw2 = objectRef.element;
                        if (c12cw2 != null) {
                            numValueOf2 = Integer.valueOf(c12cw2.LIZIZ);
                        } else {
                            numValueOf2 = null;
                        }
                        sb3.append(numValueOf2);
                        sb3.append(", watchTime: ");
                        C12CW c12cw3 = objectRef.element;
                        if (c12cw3 != null) {
                            numValueOf3 = Integer.valueOf(c12cw3.LIZ);
                        }
                        sb3.append(numValueOf3);
                        aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC21457118rO
                    public final void LIZIZ(int i3, int i4) {
                        C19527711Lk c19527711Lk2 = c19527711Lk;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("展示");
                        sb2.append(i3);
                        c19527711Lk2.LIZ(StringBuilderCache.release(sb2));
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("展示");
                        sb3.append(i3);
                        aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb3));
                    }

                    @Override // X.InterfaceC21457118rO
                    public final void onError(int i3, String str4, JSONObject jSONObject) {
                        C19527711Lk c19527711Lk2 = c19527711Lk;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("打开失败 code=");
                        sb2.append(i3);
                        sb2.append(" msg=");
                        sb2.append(str4);
                        c19527711Lk2.LIZ(StringBuilderCache.release(sb2));
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("打开失败 code=");
                        sb3.append(i3);
                        sb3.append(" msg=");
                        sb3.append(str4);
                        aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb3));
                        AdRewardService.AdRewardCallback adRewardCallback2 = adRewardCallback;
                        if (str4 == null) {
                            str4 = "";
                        }
                        adRewardCallback2.onResult(0, str4, 0);
                    }
                }, new InterfaceC1149120ftr() { // from class: X.11zY
                    @Override // X.InterfaceC1149120ftr
                    public final void LIZIZ(int i3, C18PW callback2) {
                        JsonElement jsonObject;
                        JsonElement jsonObject2;
                        JsonElement jsonObject3;
                        JsonElement jsonElement;
                        JsonObject asJsonObject;
                        JsonElement jsonElement2;
                        JsonObject asJsonObject2;
                        JsonElement jsonElement3;
                        JsonObject asJsonObject3;
                        Intrinsics.checkNotNullParameter(callback2, "callback");
                        C19527711Lk c19527711Lk2 = c19527711Lk;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("请求第");
                        sb2.append(i3);
                        sb2.append("次奖励");
                        c19527711Lk2.LIZ(StringBuilderCache.release(sb2));
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("getNextRewardInfo， rewardedTimes is ");
                        sb3.append(i3);
                        sb3.append(", showRewardAgainTimes is ");
                        sb3.append(size);
                        aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb3));
                        if (i3 < size) {
                            Json json = Json.INSTANCE;
                            Gson gson = json.getGson();
                            JsonArray jsonArray = asJsonArray;
                            if (jsonArray == null || (jsonElement3 = jsonArray.get(i3)) == null || (asJsonObject3 = jsonElement3.getAsJsonObject()) == null || (jsonObject = asJsonObject3.get("closeButtonModal")) == null) {
                                jsonObject = new JsonObject();
                            }
                            C19761912Dm c19761912Dm3 = (C19761912Dm) GsonProtectorUtils.fromJson(gson, jsonObject, C19761912Dm.class);
                            Gson gson2 = json.getGson();
                            JsonArray jsonArray2 = asJsonArray;
                            if (jsonArray2 == null || (jsonElement2 = jsonArray2.get(i3)) == null || (asJsonObject2 = jsonElement2.getAsJsonObject()) == null || (jsonObject2 = asJsonObject2.get("retentionModal")) == null) {
                                jsonObject2 = new JsonObject();
                            }
                            C19761912Dm c19761912Dm4 = (C19761912Dm) GsonProtectorUtils.fromJson(gson2, jsonObject2, C19761912Dm.class);
                            c19761912Dm4.LJFF(c19761912Dm3.LIZ());
                            c19761912Dm4.LJIILL(c19761912Dm3.LJ());
                            c19761912Dm4.LJI(c19761912Dm3.LIZIZ());
                            c19761912Dm4.LJII(c19761912Dm3.LIZJ());
                            Gson gson3 = json.getGson();
                            JsonArray jsonArray3 = asJsonArray;
                            if (jsonArray3 == null || (jsonElement = jsonArray3.get(i3)) == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (jsonObject3 = asJsonObject.get("oneMoreModal")) == null) {
                                jsonObject3 = new JsonObject();
                            }
                            C19761912Dm c19761912Dm5 = (C19761912Dm) GsonProtectorUtils.fromJson(gson3, jsonObject3, C19761912Dm.class);
                            Intrinsics.checkNotNull(c19761912Dm5);
                            Intrinsics.checkNotNull(c19761912Dm4);
                            callback2.LIZ(c19761912Dm5, c19761912Dm4);
                            CJHelper.LIZJ().i("CJAdRewardServiceImpl", "再得success");
                            return;
                        }
                        CJHelper.LIZJ().i("CJAdRewardServiceImpl", "getNextRewardInfo， error");
                        callback2.onError("机会已用完");
                    }

                    @Override // X.InterfaceC1149120ftr
                    public final void LIZ(C19761912Dm c19761912Dm3, int i3, C19862512gm callback2) {
                        Intrinsics.checkNotNullParameter(callback2, "callback");
                        C19527711Lk c19527711Lk2 = c19527711Lk;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("发放第");
                        sb2.append(i3);
                        sb2.append("次再得奖励 ");
                        sb2.append(c19761912Dm3.LIZLLL());
                        c19527711Lk2.LIZ(StringBuilderCache.release(sb2));
                        ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("发放第");
                        sb3.append(i3);
                        sb3.append("次再得奖励 ");
                        sb3.append(c19761912Dm3.LIZLLL());
                        aLogServiceLIZJ2.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb3));
                    }
                }, null, null);
            }

            @Override // X.InterfaceC21456618rJ
            public final void onError(int i2, String str, JSONObject jSONObject) {
                C19527711Lk c19527711Lk = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求失败 code=");
                sb.append(i2);
                sb.append(" msg=");
                sb.append(str);
                c19527711Lk.LIZ(StringBuilderCache.release(sb));
                ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("请求失败 code=");
                sb2.append(i2);
                sb2.append(" msg=");
                sb2.append(str);
                aLogServiceLIZJ.i("CJAdRewardServiceImpl", StringBuilderCache.release(sb2));
                AdRewardService.AdRewardCallback adRewardCallback = callback;
                if (str == null) {
                    str = "";
                }
                adRewardCallback.onResult(0, str, 0);
            }
        }, null, null);
    }
}
