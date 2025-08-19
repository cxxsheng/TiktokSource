package com.bytedance.android.live.liveinteract.channel.linkcore;

import X.C1637570sbg;
import X.C1E2J;
import X.C1I5W;
import X.C1I5Z;
import X.C2381771I5k;
import X.C309430Bxq;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162304Zu;
import X.InterfaceC2381841I5r;
import Y.AConsumerS139S0100000_52;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.channel.api.IChannelLinkApi;
import com.bytedance.android.live.liveinteract.linksecurity.CheckAudienceLinkersResponse;
import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.link.model.ICheckLinkersResult;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0302200_52;
import kotlin.jvm.internal.ALambdaS2S1100200_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class ChannelLinkSecurityManager {
    public final C1E2J LIZ;
    public long LIZIZ;
    public final CompositeDisposable LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public final CompositeDisposable LJFF;
    public boolean LJI;

    public final void LIZJ() {
        if (this.LIZLLL) {
            return;
        }
        Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZJ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 12), 2)));
        this.LIZLLL = true;
    }

    public final void LIZ() {
        BehaviorSubject<IChannelLinkService.ICurrentUserLinkStatus> behaviorSubjectLJIIIZ;
        IChannelLinkService.ICurrentUserLinkStatus value;
        int silenceStatus;
        LinkSecurityApi.AudioCaptureType audioCaptureType;
        LinkSecurityApi.AudioPublishType audioPublishType;
        long jLJJJJZ = C309430Bxq.LJJJJZ();
        InterfaceC2381841I5r value2 = this.LIZ.el1().getValue();
        if (value2 != null && (behaviorSubjectLJIIIZ = value2.LJIIIZ()) != null && (value = behaviorSubjectLJIIIZ.getValue()) != null && (silenceStatus = value.getSilenceStatus()) != -1) {
            if (value.LIZLLL() == IChannelLinkService.ICurrentUserLinkStatus.AudioCaptureState.OPEN) {
                audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_ING;
            } else {
                audioCaptureType = LinkSecurityApi.AudioCaptureType.AUDIO_CAPTURE_DEVICE_NONE;
            }
            if (value.LIZJ() == IChannelLinkService.ICurrentUserLinkStatus.AudioPublishState.OPEN) {
                audioPublishType = LinkSecurityApi.AudioPublishType.AUDIO_PUBLISH_STATUS_ING;
            } else {
                audioPublishType = LinkSecurityApi.AudioPublishType.AUDIO_PUBLISH_STATUS_NONE;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = this.LIZ.getChannelId().getValue().longValue();
            int iOrdinal = audioCaptureType.ordinal();
            int iOrdinal2 = audioPublishType.ordinal();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", jLJJJJZ);
            jSONObject.put("room_channel_id", jLongValue);
            jSONObject.put("link_type", 2);
            jSONObject.put("silence_status", silenceStatus);
            jSONObject.put("audio_capture_type", iOrdinal);
            jSONObject.put("audio_publish_type", iOrdinal2);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartCheckAudienceLinkers, jSONObject);
            Single<C941030aUE<CheckAudienceLinkersResponse>> singleCheckChannelAudienceLinkers = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).checkChannelAudienceLinkers(jLJJJJZ, 2, silenceStatus, audioCaptureType.ordinal(), audioPublishType.ordinal(), this.LIZ.getChannelId().getValue().longValue());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF.add(singleCheckChannelAudienceLinkers.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS0S0302200_52(jLJJJJZ, this, 2, silenceStatus, audioCaptureType, audioPublishType, jCurrentTimeMillis, 0), 2), new AConsumerS139S0100000_52((Function1) new ALambdaS0S0302200_52(jLJJJJZ, this, 2, silenceStatus, audioCaptureType, audioPublishType, jCurrentTimeMillis, 1), 2)));
        }
        Observable<Long> observableTimer = Observable.timer(Math.max(this.LJ, 5L), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        this.LJFF.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 10), 2)));
    }

    public final void LIZIZ() {
        C1I5Z c1i5zLJJII;
        List list;
        List mutableList;
        long jLJJJJZ = C309430Bxq.LJJJJZ();
        InterfaceC2381841I5r value = this.LIZ.el1().getValue();
        if (value != null && (c1i5zLJJII = value.LJJII()) != null && (list = CollectionsKt___CollectionsKt.toList(c1i5zLJJII.e)) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) != null) {
            if (this.LIZ.cl1().getValue() == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
                C1E2J c1e2j = this.LIZ;
                C1I5W c1i5w = (C1I5W) ((InterfaceC1162304Zu) c1e2j.f.LIZ(c1e2j, C1E2J.f4762m[4])).getValue();
                if (c1i5w != null && !mutableList.contains(c1i5w.LIZLLL)) {
                    String interactId = c1i5w.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(interactId, "interactId");
                    mutableList.add(interactId);
                }
            }
            StringBuilder sb = new StringBuilder();
            Iterator it = mutableList.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsJVMKt.endsWith$default(string, Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, null)) {
                string = string.substring(0, string.length() - 1);
                Intrinsics.checkNotNullExpressionValue(string, "substring(...)");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = this.LIZ.getChannelId().getValue().longValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("room_id", jLJJJJZ);
            jSONObject.put("room_channel_id", jLongValue);
            jSONObject.put("linkmic_id_list", string);
            C2381771I5k.LJIILJJIL(LinkMonitorData.ChannelApiStartCheckLinkers, jSONObject);
            Single<C941030aUE<ICheckLinkersResult>> singleCheckChannelLinkers = ((IChannelLinkApi) LiveClient.get().getService(IChannelLinkApi.class)).checkChannelLinkers(jLJJJJZ, string, "check_linkers_timer", this.LIZ.getChannelId().getValue().longValue());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZJ.add(singleCheckChannelLinkers.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS2S1100200_52(this, jLJJJJZ, string, jCurrentTimeMillis, 0), 2), new AConsumerS139S0100000_52((Function1) new ALambdaS2S1100200_52(this, jLJJJJZ, string, jCurrentTimeMillis, 1), 2)));
        }
        Observable<Long> observableTimer = Observable.timer(Math.max(this.LIZIZ, 5L), TimeUnit.SECONDS);
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        this.LIZJ.add(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS936S0100000_52(this, 11), 2)));
    }

    public ChannelLinkSecurityManager(C1E2J dataContext) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZ = dataContext;
        this.LIZIZ = 20L;
        this.LIZJ = new CompositeDisposable();
        this.LJ = 20L;
        this.LJFF = new CompositeDisposable();
    }
}
