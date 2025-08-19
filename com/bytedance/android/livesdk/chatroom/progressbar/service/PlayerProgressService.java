package com.bytedance.android.livesdk.chatroom.progressbar.service;

import X.C06XZ;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1716306h4;
import X.C1718006hL;
import X.C1827406yz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1716506h6;
import X.InterfaceC212618182j;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegmentScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeOnlyTaSegments;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes34.dex */
public final class PlayerProgressService implements IPlayerProgressService {
    public C1718006hL LIZ;
    public final List<InterfaceC1716506h6> LIZIZ = new ArrayList();
    public Disposable LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void pause() {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AFl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AFl1 = c1718006hL.fl1()) != null) {
            interfaceC1616790s4AFl1.LIZ(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void removeOnlyTaSegment() {
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (vSSeekBarMarkRepelStack = c1718006hL.z) != null) {
            vSSeekBarMarkRepelStack.LIZ("VS_ONLY_TA");
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void resume() {
        InterfaceC1616790s4A<Boolean> interfaceC1616790s4AFl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AFl1 = c1718006hL.fl1()) != null) {
            interfaceC1616790s4AFl1.LIZ(Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final IQuality seekWithForceResolution() {
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null) {
            return c1718006hL.C;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final Long getCurrentDisplayTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtAl1 = c1718006hL.al1()) != null) {
            return interfaceC1162204ZtAl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final Long getCurrentTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final boolean getHighLightDisplayStatus() {
        String first;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        Pair<String, List<C1827406yz>> pairLIZJ;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (vSSeekBarMarkRepelStack = c1718006hL.z) != null && (pairLIZJ = vSSeekBarMarkRepelStack.LIZJ()) != null) {
            first = pairLIZJ.getFirst();
        } else {
            first = null;
        }
        return Intrinsics.areEqual(first, "VS_HIGH_LIGHT");
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final boolean getOnlyTaDisplayStatus() {
        String first;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        Pair<String, List<C1827406yz>> pairLIZJ;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (vSSeekBarMarkRepelStack = c1718006hL.z) != null && (pairLIZJ = vSSeekBarMarkRepelStack.LIZJ()) != null) {
            first = pairLIZJ.getFirst();
        } else {
            first = null;
        }
        return Intrinsics.areEqual(first, "VS_ONLY_TA");
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final Long getTotalTimeInContext() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtPl1 = c1718006hL.pl1()) != null) {
            return interfaceC1162204ZtPl1.getValue();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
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

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final boolean isAtLatest() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null) {
            return interfaceC1162204ZtZk1.getValue().booleanValue();
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void onProgressGestureEndTouch() {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(1));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void onProgressGestureStartTouch() {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(0));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void removeHighLightList() {
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null) {
            c1718006hL.z.LIZ("VS_HIGH_LIGHT");
            c1718006hL.cl1().setValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final boolean seekToNearestOnlyTaSegment() {
        Long value;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
            value = interfaceC1162204ZtBl1.getValue();
        } else {
            value = null;
        }
        return seekToNextOnlyTaSegment(value);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekToFirstHighLight() {
        C1718006hL c1718006hL;
        InterfaceC1162704Zy<List<EpisodeHighLight>> interfaceC1162704ZyCl1;
        List<EpisodeHighLight> value;
        EpisodeHighLight episodeHighLight;
        if (getHighLightDisplayStatus() && (c1718006hL = this.LIZ) != null && (interfaceC1162704ZyCl1 = c1718006hL.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null && (episodeHighLight = (EpisodeHighLight) CollectionsKt___CollectionsKt.firstOrNull((List) value)) != null) {
            seekTo(episodeHighLight.location);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekToRandomHighLight() {
        C1718006hL c1718006hL;
        InterfaceC1162704Zy<List<EpisodeHighLight>> interfaceC1162704ZyCl1;
        List<EpisodeHighLight> value;
        List listShuffled;
        EpisodeHighLight episodeHighLight;
        if (getHighLightDisplayStatus() && (c1718006hL = this.LIZ) != null && (interfaceC1162704ZyCl1 = c1718006hL.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null && (listShuffled = CollectionsKt__CollectionsJVMKt.shuffled(value)) != null && (episodeHighLight = (EpisodeHighLight) CollectionsKt___CollectionsKt.firstOrNull(listShuffled)) != null) {
            seekTo(episodeHighLight.location);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekToFirstOnlyTaSegment() {
        C1718006hL c1718006hL;
        InterfaceC1162304Zu interfaceC1162304Zu;
        EpisodeOnlyTaSegments episodeOnlyTaSegments;
        List<EpisodeOnlyTaSegmentScope> list;
        if (getOnlyTaDisplayStatus() && (c1718006hL = this.LIZ) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1718006hL.B.LIZ(c1718006hL, C1718006hL.F[23])) != null && (episodeOnlyTaSegments = (EpisodeOnlyTaSegments) interfaceC1162304Zu.getValue()) != null && (list = episodeOnlyTaSegments.scopes) != null && (!list.isEmpty())) {
            seekTo(episodeOnlyTaSegments.scopes.get(0).startOffset * 1000);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void updateHighLightTotalTime() {
        String first;
        List list;
        final C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && c1718006hL.z.LIZJ() != null) {
            Pair<String, List<C1827406yz>> pairLIZJ = c1718006hL.z.LIZJ();
            Object obj = null;
            if (pairLIZJ != null) {
                first = pairLIZJ.getFirst();
            } else {
                first = null;
            }
            if (Intrinsics.areEqual(first, "VS_HIGH_LIGHT")) {
                VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack = c1718006hL.z;
                ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(c1718006hL, 230);
                vSSeekBarMarkRepelStack.getClass();
                Iterator<T> it = vSSeekBarMarkRepelStack.LIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Pair) next).getFirst(), "VS_HIGH_LIGHT")) {
                        obj = next;
                        break;
                    }
                }
                Pair pair = (Pair) obj;
                if (pair != null && (list = (List) pair.getSecond()) != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        aLambdaS887S0100000_3.invoke(it2.next());
                    }
                }
                vSSeekBarMarkRepelStack.LIZ = "notify_change_type_update";
                vSSeekBarMarkRepelStack.LIZJ.onNext(vSSeekBarMarkRepelStack);
                ALogger.v("IVSProgressService", new InterfaceC212618182j() { // from class: X.06hm
                    @Override // X.InterfaceC212618182j
                    public final String generate() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateHighLightTotalTime info: totalTime = ");
                        sb.append(c1718006hL.pl1().getValue().longValue());
                        sb.append(",startLimit = ");
                        sb.append(c1718006hL.dl1().getValue().longValue());
                        return StringBuilderCache.release(sb);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void addProgressChangeListener(InterfaceC1716506h6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).add(listener);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void removeProgressChangeListener(InterfaceC1716506h6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZIZ).remove(listener);
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void handleProgressListener(KFunction<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator<InterfaceC1716506h6> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function1) action).invoke(it.next());
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekTo(long j) {
        InterfaceC1616790s4A<Long> interfaceC1616790s4AJl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AJl1 = c1718006hL.jl1()) != null) {
            interfaceC1616790s4AJl1.LIZ(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void setAtLatest(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtZk1 = c1718006hL.Zk1()) != null) {
            interfaceC1162204ZtZk1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void setThumbProcessViewEnable(boolean z) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtMl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1162204ZtMl1 = c1718006hL.ml1()) != null) {
            interfaceC1162204ZtMl1.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final boolean seekToNextOnlyTaSegment(Long l) {
        C1718006hL c1718006hL;
        EpisodeOnlyTaSegments episodeOnlyTaSegments;
        List<EpisodeOnlyTaSegmentScope> list;
        Object next;
        if (getOnlyTaDisplayStatus() && l != null && (c1718006hL = this.LIZ) != null && (episodeOnlyTaSegments = (EpisodeOnlyTaSegments) ((InterfaceC1162304Zu) c1718006hL.B.LIZ(c1718006hL, C1718006hL.F[23])).getValue()) != null && (list = episodeOnlyTaSegments.scopes) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((EpisodeOnlyTaSegmentScope) next).startOffset * 1000 > l.longValue()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (((EpisodeOnlyTaSegmentScope) next) != null) {
                seekTo(r5.startOffset * 1000);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void showThumbProcessViewDelay(long j) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtNl1;
        C1718006hL c1718006hL = this.LIZ;
        if ((c1718006hL == null || (interfaceC1162204ZtNl1 = c1718006hL.nl1()) == null || interfaceC1162204ZtNl1.getValue().intValue() != 0) && this.LIZJ == null) {
            Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LIZJ = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 229), 136));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final C1718006hL provideContext(DataCenter dataCenter) {
        String string;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1718006hL.E.getClass();
        C1718006hL c1718006hLLIZ = C06XZ.LIZ(dataCenter);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("provide context:");
        sb.append(c1718006hLLIZ);
        ALogger.d("IVSProgressService", StringBuilderCache.release(sb));
        if (c1718006hLLIZ != null && !c1718006hLLIZ.isCleared()) {
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null && c1718006hL.hashCode() == c1718006hLLIZ.hashCode()) {
                ALogger.d("IVSProgressService", "provide same context ,skip refresh");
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
                ALogger.w("IVSProgressService", StringBuilderCache.release(sb2));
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
        ALogger.e("IVSProgressService", StringBuilderCache.release(sb3));
        return c1718006hLLIZ;
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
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
                int iLJ = C1621630sBy.LJ(R.color.__res_0x7f062398);
                C1621630sBy.LJ(R.color.__res_0x7f062399);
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
            ALogger.d("IVSProgressService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void setOnlyTaSegment(EpisodeOnlyTaSegments segments) {
        Intrinsics.checkNotNullParameter(segments, "segments");
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null) {
            ((InterfaceC1162304Zu) c1718006hL.B.LIZ(c1718006hL, C1718006hL.F[23])).setValue(segments);
            List<EpisodeOnlyTaSegmentScope> scopes = segments.scopes;
            Intrinsics.checkNotNullExpressionValue(scopes, "scopes");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scopes, 10));
            for (EpisodeOnlyTaSegmentScope episodeOnlyTaSegmentScope : scopes) {
                long j = episodeOnlyTaSegmentScope.startOffset * 1000;
                long j2 = episodeOnlyTaSegmentScope.stopOffset * 1000;
                String str = segments.taNickname;
                if (str == null) {
                    str = "";
                }
                arrayList.add(new C1827406yz(str, c1718006hL.pl1().getValue().longValue(), j, j2, 0L, C1621630sBy.LJ(R.color.__res_0x7f062391), null, 0, false, false, false, 15824));
            }
            c1718006hL.z.LIZLLL(new Pair<>("VS_ONLY_TA", arrayList));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOnlyTaSegment:push mark size:");
            sb.append(arrayList.size());
            ALogger.d("IVSProgressService", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void onProgressGestureTracking(long j, long j2) {
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        C1718006hL c1718006hL = this.LIZ;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null) {
            interfaceC1616790s4AIl1.LIZ(new C1716306h4(2, j, j2));
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final <T> void handleProgressListener2(KFunction<Unit> action, T param) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(param, "param");
        Iterator<InterfaceC1716506h6> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function2) action).invoke(it.next(), param);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekToHighLight(Context context, EpisodeHighLight highLight) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(highLight, "highLight");
        VideoContext.getVideoContext(context).seekTo(highLight.location);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to do seekToHighLight:");
        sb.append(highLight.description);
        ALogger.w("IVSProgressService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final void seekToOnlyTaByScope(Context context, EpisodeOnlyTaSegmentScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        VideoContext.getVideoContext(context).seekTo(scope.startOffset);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to do seekToOnlyTaByScope:");
        sb.append(scope.startOffset);
        ALogger.w("IVSProgressService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService
    public final <T, R> void handleProgressListener3(KFunction<Unit> action, T param1, R param2) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(param1, "param1");
        Intrinsics.checkNotNullParameter(param2, "param2");
        Iterator<InterfaceC1716506h6> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((Function3) action).invoke(it.next(), param1, param2);
        }
    }
}
