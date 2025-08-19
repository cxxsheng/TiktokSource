package com.bytedance.android.livesdk.chatroom.replay.player;

import X.AnonymousClass0701;
import X.AnonymousClass0717;
import X.C071T;
import X.C073D;
import X.C073F;
import X.C07VH;
import X.C1637570sbg;
import X.C1739306km;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1407100mbx;
import X.InterfaceC1810006wB;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS32S0100100_3;

/* loaded from: classes34.dex */
public final class ReplayPreRequestService implements InterfaceC1407100mbx, AnonymousClass0717, C07VH {
    public final Map<String, C073F> a = new LinkedHashMap();
    public final LruCache<Long, Pair<String, Long>> b = new LruCache<>(10);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public ReplayPreRequestService() {
        new LruCache(2);
    }

    @Override // X.InterfaceC1407100mbx, X.AnonymousClass0717
    public final void LIZIZ(Long l) {
        if (l == null) {
            return;
        }
        this.a.remove(l.toString());
    }

    @Override // X.InterfaceC1407100mbx, X.AnonymousClass0717
    public final void LIZ(Long l, C073F c073f) {
        C073D c073dLIZIZ;
        Episode episodeLIZIZ;
        if (l != null && c073f != null) {
            this.a.put(l.toString(), c073f);
            C071T c071tLIZLLL = C1739306km.LIZLLL();
            String first = null;
            if (c071tLIZLLL != null && (c073dLIZIZ = c071tLIZLLL.LIZIZ()) != null && (episodeLIZIZ = c073dLIZIZ.LIZIZ(l.longValue())) != null) {
                c073f.LIZ(l.longValue(), episodeLIZIZ.getPlayVideoModel());
                return;
            }
            long jLongValue = l.longValue();
            Pair<String, Long> pair = this.b.get(l);
            if (pair != null) {
                first = pair.getFirst();
            }
            c073f.LIZ(jLongValue, first);
        }
    }

    public final void LIZLLL(long j, Episode episode) {
        String first;
        if (episode != null) {
            String playVideoModel = episode.getPlayVideoModel();
            if (playVideoModel != null) {
                this.b.put(Long.valueOf(j), new Pair<>(playVideoModel, Long.valueOf(System.currentTimeMillis())));
                C073F c073f = (C073F) ((LinkedHashMap) this.a).get(String.valueOf(j));
                if (c073f != null) {
                    Pair<String, Long> pair = this.b.get(Long.valueOf(j));
                    if (pair != null) {
                        first = pair.getFirst();
                    } else {
                        first = null;
                    }
                    c073f.LIZ(j, first);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pre request video info ");
                sb.append(playVideoModel);
                ALogger.d("ReplayPreRequestService", StringBuilderCache.release(sb));
            }
            IImageModel iImageModel = episode.background;
            if (iImageModel != null) {
                VSApplicationScope scope = VSScopeUtil.INSTANCE.getScope();
                ScopeManager.LIZ.getClass();
                InterfaceC1810006wB interfaceC1810006wB = (InterfaceC1810006wB) ScopeManager.LJFF(scope, InterfaceC1810006wB.class);
                if (interfaceC1810006wB != null) {
                    interfaceC1810006wB.LIZ(j, iImageModel);
                }
            }
        }
    }

    @Override // X.InterfaceC1407100mbx
    public final void preRequestVideoBySchema(String str, boolean z) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("enter_from_merge");
        String queryParameter2 = uri.getQueryParameter("enter_method");
        String queryParameter3 = uri.getQueryParameter("replay_id");
        if (queryParameter3 != null && !TextUtils.isEmpty(queryParameter3)) {
            try {
                long j = Long.parseLong(queryParameter3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append('-');
                sb.append(queryParameter2);
                LIZJ(j, null, "", StringBuilderCache.release(sb), null, z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pl.rep99", "pre1revibsc", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pre request by episode id faild ");
                sb2.append(e.getMessage());
                ALogger.e("ReplayPreRequestService", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // X.AnonymousClass0717
    public final String LIZJ(long j, String str, String str2, String str3, String str4, boolean z) {
        Episode episodeLIZIZ;
        long jLongValue;
        C073D c073dLIZIZ;
        C071T c071tLIZLLL = C1739306km.LIZLLL();
        String first = null;
        if (c071tLIZLLL != null && (c073dLIZIZ = c071tLIZLLL.LIZIZ()) != null) {
            episodeLIZIZ = c073dLIZIZ.LIZIZ(j);
        } else {
            episodeLIZIZ = null;
        }
        if (episodeLIZIZ != null) {
            C073F c073f = (C073F) ((LinkedHashMap) this.a).get(String.valueOf(j));
            if (c073f != null) {
                c073f.LIZ(j, episodeLIZIZ.getPlayVideoModel());
            }
            return "already_has_data";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Pair<String, Long> pair = this.b.get(Long.valueOf(j));
        if (pair != null) {
            jLongValue = pair.getSecond().longValue();
        } else {
            jLongValue = 0;
        }
        if (jCurrentTimeMillis - jLongValue < ReplayABSettingKeys.LIVE_REPLAY_ENTER_OPTIMIZE.getValue().getRidCacheDuration() * 60000) {
            C073F c073f2 = (C073F) ((LinkedHashMap) this.a).get(String.valueOf(j));
            if (c073f2 != null) {
                Pair<String, Long> pair2 = this.b.get(Long.valueOf(j));
                if (pair2 != null) {
                    first = pair2.getFirst();
                }
                c073f2.LIZ(j, first);
            }
            return "already_has_data";
        }
        this.b.remove(Long.valueOf(j));
        if (z) {
            Observable<C941030aUE<ReplayVideoInfoApi.EpisodeInfoResponseData>> observablePreGetEpisode = ((ReplayVideoInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoInfoApi.class)).preGetEpisode(Long.valueOf(j), "pre_load_video_info", str, str2, str3, str4, null);
            if (observablePreGetEpisode != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observablePreGetEpisode.compose(new C945080aal());
                if (observableCompose != 0) {
                    observableCompose.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 4), 180), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(204), 180));
                    return "pre_request_before_enter";
                }
                return "pre_request_before_enter";
            }
            return "pre_request_before_enter";
        }
        Observable<C941030aUE<Episode>> castScreenInfo = ((ReplayVideoInfoApi) AnonymousClass0701.LJIILIIL().getService(ReplayVideoInfoApi.class)).getCastScreenInfo(j, "pre_load_video_info", str, str2, str3, str4);
        if (castScreenInfo != null) {
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            Observable<R> observableCompose2 = castScreenInfo.compose(new C945080aal());
            if (observableCompose2 != 0) {
                observableCompose2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS32S0100100_3(this, j, 5), 180), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(205), 180));
                return "pre_request";
            }
            return "pre_request";
        }
        return "pre_request";
    }
}
