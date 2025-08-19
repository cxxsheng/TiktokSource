package X;

import com.bytedance.android.annie.bridge.method.abs.IResultModel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rewarded_ad.jsbridge.idl.NotifyFeedAdRewardPendantProgressResultModel;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdTimer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21489418wb extends AbstractC945640abf {
    public static final /* synthetic */ int LJFF = 0;
    public final Aweme LIZIZ;
    public final Function0<RewardedAdTimer> LIZJ;
    public InterfaceC1131130fQq LIZLLL;
    public Disposable LJ;

    @Override // X.AbstractC945640abf
    public final Map<String, BaseStatefulMethod.Provider> LIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("initFeedAdRewardPendant", new BaseStatefulMethod.Provider() { // from class: X.18wc
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C21489418wb c21489418wb = this.a;
                return new AbstractC1412800ml9<C1420620mxl, C21489018wX>(c21489418wb, c21489418wb.LIZIZ, c21489418wb.LIZJ) { // from class: X.18wW
                    public final C21489418wb a;
                    public final Aweme b;
                    public final Function0<RewardedAdTimer> c;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                        this.a.LIZLLL = null;
                    }

                    /* JADX WARN: Type inference failed for: r1v1, types: [X.18wX, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v5, types: [X.18wX, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v3, types: [X.18wY] */
                    /* JADX WARN: Type inference failed for: r4v1, types: [X.18wX, java.lang.Object] */
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        String string;
                        InspireInfo inspireInfo;
                        C1420620mxl params = (C1420620mxl) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a.LIZLLL = new C21254617zp(context);
                        IRoom liveRoom = this.b.getLiveRoom();
                        JsonObject jsonObject = null;
                        if (liveRoom == null || (string = liveRoom.getIdStr()) == null) {
                            User author = this.b.getAuthor();
                            if (author != null) {
                                string = Long.valueOf(author.roomId).toString();
                            } else {
                                string = null;
                            }
                        }
                        if (!Intrinsics.areEqual(params.LIZ(), string)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId != ");
                            sb.append(string);
                            String strRelease = StringBuilderCache.release(sb);
                            ?? r1 = new IResultModel() { // from class: X.18wX

                                @SerializedName("code")
                                public Number LIZ;

                                @SerializedName("msg")
                                public String LIZIZ;

                                @SerializedName("data")
                                public C21489118wY LIZJ;

                                @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
                                public final String empty() {
                                    return IResultModel.DefaultImpls.empty(this);
                                }

                                public final void LIZ(Number number) {
                                    this.LIZ = number;
                                }

                                public final void LIZIZ(C21489118wY c21489118wY) {
                                    this.LIZJ = c21489118wY;
                                }

                                public final void LIZJ(String str) {
                                    this.LIZIZ = str;
                                }
                            };
                            r1.LIZ(0);
                            r1.LIZJ(strRelease);
                            finishWithResult(r1);
                            return;
                        }
                        RewardedAdTimer rewardedAdTimerInvoke = this.c.invoke();
                        if (rewardedAdTimerInvoke != null && !rewardedAdTimerInvoke.LIZIZ()) {
                            ?? r4 = new IResultModel() { // from class: X.18wX

                                @SerializedName("code")
                                public Number LIZ;

                                @SerializedName("msg")
                                public String LIZIZ;

                                @SerializedName("data")
                                public C21489118wY LIZJ;

                                @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
                                public final String empty() {
                                    return IResultModel.DefaultImpls.empty(this);
                                }

                                public final void LIZ(Number number) {
                                    this.LIZ = number;
                                }

                                public final void LIZIZ(C21489118wY c21489118wY) {
                                    this.LIZJ = c21489118wY;
                                }

                                public final void LIZJ(String str) {
                                    this.LIZIZ = str;
                                }
                            };
                            r4.LIZ(1);
                            ?? r2 = new Object() { // from class: X.18wY

                                @SerializedName("isSuccess")
                                public Boolean LIZ;

                                @SerializedName("watchedTime")
                                public Number LIZIZ;

                                @SerializedName("inspireTime")
                                public Number LIZJ;

                                @SerializedName("inspireInfo")
                                public JsonObject LIZLLL;

                                public final void LIZ(JsonObject jsonObject2) {
                                    this.LIZLLL = jsonObject2;
                                }

                                public final void LIZIZ(Number number) {
                                    this.LIZJ = number;
                                }

                                public final void LIZJ(Boolean bool) {
                                    this.LIZ = bool;
                                }

                                public final void LIZLLL(Number number) {
                                    this.LIZIZ = number;
                                }
                            };
                            r2.LIZJ(Boolean.TRUE);
                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                            r2.LIZLLL(Long.valueOf(timeUnit.toSeconds(rewardedAdTimerInvoke.LIZ)));
                            r2.LIZIZ(Long.valueOf(timeUnit.toSeconds(rewardedAdTimerInvoke.LIZIZ)));
                            Gson gson = GsonUtil.getGson();
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
                            if (awemeRawAdLIZIZ != null) {
                                inspireInfo = awemeRawAdLIZIZ.getInspireInfo();
                            } else {
                                inspireInfo = null;
                            }
                            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(gson, inspireInfo);
                            if (jsonTree instanceof JsonObject) {
                                jsonObject = (JsonObject) jsonTree;
                            }
                            r2.LIZ(jsonObject);
                            r4.LIZIZ(r2);
                            finishWithResult(r4);
                            return;
                        }
                        ?? r12 = new IResultModel() { // from class: X.18wX

                            @SerializedName("code")
                            public Number LIZ;

                            @SerializedName("msg")
                            public String LIZIZ;

                            @SerializedName("data")
                            public C21489118wY LIZJ;

                            @Override // com.bytedance.android.annie.bridge.method.abs.IResultModel
                            public final String empty() {
                                return IResultModel.DefaultImpls.empty(this);
                            }

                            public final void LIZ(Number number) {
                                this.LIZ = number;
                            }

                            public final void LIZIZ(C21489118wY c21489118wY) {
                                this.LIZJ = c21489118wY;
                            }

                            public final void LIZJ(String str) {
                                this.LIZIZ = str;
                            }
                        };
                        r12.LIZ(0);
                        r12.LIZJ("timer is null or finished");
                        finishWithResult(r12);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21489418wb, "jsBridgeManager");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(timerProvider, "timerProvider");
                        this.a = c21489418wb;
                        this.b = aweme;
                        this.c = timerProvider;
                    }
                };
            }
        }), TuplesKt.to("notifyFeedAdRewardPendantProgress", new BaseStatefulMethod.Provider() { // from class: X.18wd
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                C21489418wb c21489418wb = this.a;
                return new AbstractC1412810mlA<C21484918vs, NotifyFeedAdRewardPendantProgressResultModel>(c21489418wb, c21489418wb.LIZIZ, c21489418wb.LIZJ) { // from class: X.18wU
                    public final C21489418wb a;
                    public final Aweme b;
                    public final Function0<RewardedAdTimer> c;

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void onTerminate() {
                        this.a.LIZLLL = null;
                    }

                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object obj, CallContext context) {
                        String string;
                        long jIntValue;
                        C21484918vs params = (C21484918vs) obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a.LIZLLL = new C21254617zp(context);
                        IRoom liveRoom = this.b.getLiveRoom();
                        if (liveRoom == null || (string = liveRoom.getIdStr()) == null) {
                            User author = this.b.getAuthor();
                            if (author != null) {
                                string = Long.valueOf(author.roomId).toString();
                            } else {
                                string = null;
                            }
                        }
                        if (!Intrinsics.areEqual(params.LIZ(), string)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("roomId != ");
                            sb.append(string);
                            String strRelease = StringBuilderCache.release(sb);
                            NotifyFeedAdRewardPendantProgressResultModel notifyFeedAdRewardPendantProgressResultModel = new NotifyFeedAdRewardPendantProgressResultModel();
                            notifyFeedAdRewardPendantProgressResultModel.LIZ(NotifyFeedAdRewardPendantProgressResultModel.Code.Failed);
                            notifyFeedAdRewardPendantProgressResultModel.LIZIZ(strRelease);
                            finishWithResult(notifyFeedAdRewardPendantProgressResultModel);
                            return;
                        }
                        RewardedAdTimer rewardedAdTimerInvoke = this.c.invoke();
                        if (rewardedAdTimerInvoke != null && !rewardedAdTimerInvoke.LIZIZ()) {
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            Integer numLIZIZ = params.LIZIZ();
                            if (numLIZIZ != null) {
                                jIntValue = numLIZIZ.intValue();
                            } else {
                                jIntValue = 0;
                            }
                            rewardedAdTimerInvoke.LJI(timeUnit.toMillis(jIntValue));
                            finishWithSuccess();
                            return;
                        }
                        NotifyFeedAdRewardPendantProgressResultModel notifyFeedAdRewardPendantProgressResultModel2 = new NotifyFeedAdRewardPendantProgressResultModel();
                        notifyFeedAdRewardPendantProgressResultModel2.LIZ(NotifyFeedAdRewardPendantProgressResultModel.Code.Failed);
                        notifyFeedAdRewardPendantProgressResultModel2.LIZIZ("timer is null or finished");
                        finishWithResult(notifyFeedAdRewardPendantProgressResultModel2);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21489418wb, "jsBridgeManager");
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Intrinsics.checkNotNullParameter(timerProvider, "timerProvider");
                        this.a = c21489418wb;
                        this.b = aweme;
                        this.c = timerProvider;
                    }
                };
            }
        }));
    }

    public C21489418wb(Aweme aweme, Function0<RewardedAdTimer> timerProvider) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(timerProvider, "timerProvider");
        this.LIZIZ = aweme;
        this.LIZJ = timerProvider;
        this.LIZ = true;
    }

    public final void LIZJ(int i, String str, boolean z) {
        Long lValueOf;
        int i2;
        Pair[] pairArr = new Pair[4];
        IRoom liveRoom = this.LIZIZ.getLiveRoom();
        if (liveRoom != null) {
            lValueOf = Long.valueOf(liveRoom.getId());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("roomId", lValueOf);
        if (z) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        pairArr[1] = TuplesKt.to("status", Integer.valueOf(i2));
        pairArr[2] = TuplesKt.to("inspireNum", Integer.valueOf(i));
        pairArr[3] = TuplesKt.to("errorMsg", str);
        JSONObject jSONObject = new JSONObject(MapsKt__MapsKt.mapOf(pairArr));
        InterfaceC1131130fQq interfaceC1131130fQq = this.LIZLLL;
        if (interfaceC1131130fQq != null) {
            interfaceC1131130fQq.sendEvent("onFeedAdRewardPendantStatusUpdate", jSONObject);
        }
        EventCenter.enqueueEvent(new Event("onFeedAdRewardPendantStatusUpdate", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
    }
}
