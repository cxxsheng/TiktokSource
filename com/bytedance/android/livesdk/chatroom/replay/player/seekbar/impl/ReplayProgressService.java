package com.bytedance.android.livesdk.chatroom.replay.player.seekbar.impl;

import X.C06XZ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1716306h4;
import X.C1718006hL;
import X.C1827406yz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1616790s4A;
import X.InterfaceC1716706h8;
import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.toolbar.widget.ReplayScheduleCloseTimeManager;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes34.dex */
public final class ReplayProgressService implements IReplayInnerProgressService {
    public C1718006hL LIZ;
    public final List<InterfaceC1716706h8> LIZIZ = new ArrayList();
    public Disposable LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final boolean isScheduleCloseDialogShowing() {
        return ReplayScheduleCloseTimeManager.LIZIZ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void pause() {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AFl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AFl1 = c1718006hL.fl1()) != null) {
            interfaceC1616790s4AFl1.LIZ(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void resume() {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AFl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AFl1 = c1718006hL.fl1()) != null) {
            interfaceC1616790s4AFl1.LIZ(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final Long getCurrentDisplayTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtAl1 = c1718006hL.al1()) != null) {
            return interfaceC1162204ZtAl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final Long getCurrentTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final Long getTotalTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtPl1 = c1718006hL.pl1()) != null) {
            return interfaceC1162204ZtPl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void hideThumbProcessView() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1;
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtNl1 = c1718006hL.nl1()) != null) {
            interfaceC1162204ZtNl1.setValue(8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void onProgressGestureEndTouch() {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(1));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void onProgressGestureStartTouch() {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(0));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void addProgressChangeListener(InterfaceC1716706h8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(listener);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void removeProgressChangeListener(InterfaceC1716706h8 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).remove(listener);
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void handleProgressListener(KFunction<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<InterfaceC1716706h8> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function1) action).invoke(it.next());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void seekTo(long j) {
        InterfaceC1616790s4A<Long> interfaceC1616790s4AJl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AJl1 = c1718006hL.jl1()) != null) {
            interfaceC1616790s4AJl1.LIZ(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void setAtLatest(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void setThumbProcessViewEnable(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtMl1 = c1718006hL.ml1()) != null) {
            interfaceC1162204ZtMl1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void showThumbProcessViewDelay(long j) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1;
        C1718006hL c1718006hL = this.LIZ;
        if ((c1718006hL == null || (interfaceC1162204ZtNl1 = c1718006hL.nl1()) == null || interfaceC1162204ZtNl1.getValue().intValue() != 0) && this.LIZJ == null) {
            Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZJ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 348), 184));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final C1718006hL provideContext(DataCenter dataCenter) {
        String string;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1718006hL.E.getClass();
        C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provide context:");
        sb.append(c1718006hLLIZ);
        ALogger.d("IReplayProgressService", StringBuilderCache.release(sb));
        if (c1718006hLLIZ != null && !c1718006hLLIZ.isCleared()) {
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null && c1718006hL.hashCode() == c1718006hLLIZ.hashCode()) {
                ALogger.d("IReplayProgressService", "provide same context ,skip refresh");
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refresh context:from ");
                C1718006hL c1718006hL2 = this.LIZ;
                if (c1718006hL2 != null) {
                    string = c1718006hL2.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                sb2.append(" to ");
                sb2.append(c1718006hLLIZ);
                ALogger.w("IReplayProgressService", StringBuilderCache.release(sb2));
                this.LIZ = c1718006hLLIZ;
                Boolean bool = Boolean.TRUE;
                Object obj = dataCenter.get("cmd_first_show_at_latest", (String) bool);
                Boolean bool2 = Boolean.FALSE;
                if (Intrinsics.areEqual(obj, bool2)) {
                    C1718006hL c1718006hL3 = this.LIZ;
                    if (c1718006hL3 != null && (interfaceC1162204ZtZk1 = c1718006hL3.Zk1()) != null) {
                        interfaceC1162204ZtZk1.setValue(bool2);
                    }
                    dataCenter.lambda$put$1("cmd_first_show_at_latest", bool);
                    return c1718006hLLIZ;
                }
            }
            return c1718006hLLIZ;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("provide cleared context:");
        sb3.append(c1718006hLLIZ);
        sb3.append(",skip refresh");
        ALogger.e("IReplayProgressService", StringBuilderCache.release(sb3));
        return c1718006hLLIZ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void setHighLightList(List<? extends EpisodeHighLight> list) {
        int i;
        IImageModel iImageModel;
        long j;
        Intrinsics.checkNotNullParameter(list, "list");
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null) {
            c1718006hL.cl1().setValue(list);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (EpisodeHighLight episodeHighLight : list) {
                long j2 = episodeHighLight.location * 1000;
                String str = episodeHighLight.description;
                if (str == null) {
                    str = "";
                }
                if (episodeHighLight.smallImage != null && episodeHighLight.type == 2) {
                    i = 3;
                } else {
                    i = 2;
                }
                long jLongValue = c1718006hL.pl1().getValue().longValue();
                long jLongValue2 = c1718006hL.dl1().getValue().longValue();
                int iLJ = C1621630sBy.LJ(R.color.__res_0x7f062221);
                C1621630sBy.LJ(R.color.__res_0x7f062222);
                if (i == 3) {
                    iImageModel = episodeHighLight.smallImage;
                } else {
                    iImageModel = null;
                }
                boolean z = episodeHighLight.hot;
                long j3 = episodeHighLight.locationEnd;
                if (j3 <= 0) {
                    j = j2;
                } else {
                    j = j3 * 1000;
                }
                arrayList.add(new C1827406yz(str, jLongValue, j2, j, jLongValue2, iLJ, iImageModel, i, true, z, true, 2304));
            }
            c1718006hL.z.LIZLLL(new Pair<>("VS_HIGH_LIGHT", arrayList));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setHighLightList:push mark size:");
            sb.append(arrayList.size());
            sb.append(", context: ");
            sb.append(this.LIZ);
            ALogger.d("IReplayProgressService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final void onProgressGestureTracking(long j, long j2) {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(2, j, j2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final <T> void handleProgressListener2(KFunction<Unit> action, T param) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<InterfaceC1716706h8> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function2) action).invoke(it.next(), param);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final <T, R> void handleProgressListener3(KFunction<Unit> action, T param1, R param2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        Iterator<InterfaceC1716706h8> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function3) action).invoke(it.next(), param1, param2);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService
    public final <T, R, E> void handleProgressListener3(KFunction<Unit> action, T param1, R param2, E param3) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        Intrinsics.checkNotNullParameter(param3, "param3");
        Iterator<InterfaceC1716706h8> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function4) action).invoke(it.next(), param1, param2, param3);
        }
    }
}
