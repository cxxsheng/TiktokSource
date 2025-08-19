package com.bytedance.android.livesdk.chatroom.progressbar.highlight;

import X.AnonymousClass0638;
import X.AnonymousClass0701;
import X.C04W4;
import X.C06XK;
import X.C06ZD;
import X.C07JV;
import X.C1712206gP;
import X.C1718006hL;
import X.C1721006hp;
import X.C1827406yz;
import X.InterfaceC1162204Zt;
import X.InterfaceC1665506Xi;
import X.InterfaceC1702406ep;
import X.InterfaceC1716506h6;
import X.InterfaceC18484075r;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.progress.service.IPlayerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.model.message.VSMatchHighLightMessage;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdk.vs.model.VSRoom;
import com.bytedance.android.livesdk.vs.model.message.VSBaseMessage;
import com.bytedance.android.livesdk.vs.model.message.VSMessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MatchHighLightWidget extends LiveRecyclableWidget implements OnMessageListener {
    public final CompositeDisposable a = new CompositeDisposable();
    public IPlayerProgressService b;
    public InterfaceC1665506Xi c;
    public C1718006hL d;
    public final C1721006hp e;
    public Integer f;
    public Disposable g;
    public Long h;
    public Disposable i;
    public final PublishSubject<Object> j;
    public final List<EpisodeHighLight> k;
    public C06XK l;

    /* renamed from: m, reason: collision with root package name */
    public final MatchHighLightWidget$mProgressListener$1 f6279m;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        IPlayerProgressService iPlayerProgressService = this.b;
        if (iPlayerProgressService != null) {
            iPlayerProgressService.removeProgressChangeListener(this.f6279m);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.06hp] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightWidget$mProgressListener$1] */
    public MatchHighLightWidget() {
        final Set setEmptySet = SetsKt__SetsKt.emptySet();
        final Set of = SetsKt__SetsJVMKt.setOf(C1712206gP.LIZ(VSMessageType.INSTANCE.getMATCHLIVE_HIGHLIGHT_POINT_MESSAGE()));
        this.e = new AnonymousClass0638(setEmptySet, of) { // from class: X.06hp
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                this.d.Ig(iMessage);
            }
        };
        PublishSubject<Object> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.j = publishSubjectCreate;
        this.k = new ArrayList();
        this.f6279m = new InterfaceC1716506h6() { // from class: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightWidget$mProgressListener$1
            @Override // X.InterfaceC1716506h6
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LJJIJL() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LLIILZL() {
            }

            @Override // X.InterfaceC1716506h6
            public final void S() {
            }

            @Override // X.InterfaceC1716506h6
            public final void U() {
            }

            @Override // X.InterfaceC1716506h6
            public final void W() {
            }

            @Override // X.InterfaceC1716506h6
            public final void X() {
            }

            @Override // X.InterfaceC1716506h6
            public final void Y(boolean z) {
            }

            @Override // X.InterfaceC1716506h6
            public final void onPlayPause() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716506h6
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1716506h6
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI;
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
                InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                if (interfaceC18484075rLJIIJJI != null && (interfaceC1702406epLJIIJJI = interfaceC18484075rLJIIJJI.LJIIJJI(this.LIZ.dataCenter)) != null) {
                    interfaceC1702406epLJIIJJI.LIZ(new ALambdaS887S0100000_3(episodeHighLight, 225));
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void T(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI;
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
                Intrinsics.checkNotNullParameter(pair, "pair");
                InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                if (interfaceC18484075rLJIIJJI != null && (interfaceC1702406epLJIIJJI = interfaceC18484075rLJIIJJI.LJIIJJI(this.LIZ.dataCenter)) != null) {
                    interfaceC1702406epLJIIJJI.LIZ(new ALambdaS887S0100000_3(episodeHighLight, 226));
                }
            }

            @Override // X.InterfaceC1716506h6
            public final void V(EpisodeHighLight episodeHighLight, Pair<Integer, Boolean> pair) {
                InterfaceC1702406ep<C06ZD> interfaceC1702406epLJIIJJI;
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
                Intrinsics.checkNotNullParameter(pair, "pair");
                InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                if (interfaceC18484075rLJIIJJI != null && (interfaceC1702406epLJIIJJI = interfaceC18484075rLJIIJJI.LJIIJJI(this.LIZ.dataCenter)) != null) {
                    interfaceC1702406epLJIIJJI.LIZ(new ALambdaS887S0100000_3(episodeHighLight, 227));
                }
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        IMessageManager iMessageManagerLJIIJJI = C1712206gP.LIZIZ().LJIIJJI(this.dataCenter);
        if (iMessageManagerLJIIJJI instanceof IReplayMessageManager) {
            ((IReplayMessageManager) iMessageManagerLJIIJJI).removeReplayMessageListener(this.e);
        }
        if (iMessageManagerLJIIJJI != null) {
            iMessageManagerLJIIJJI.removeMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getMATCHLIVE_HIGHLIGHT_POINT_MESSAGE()), this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtLIZIZ;
        this.a.clear();
        Integer num = this.f;
        Integer value = null;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtLIZIZ = c07jvLJIJI.LIZIZ()) != null) {
            value = interfaceC1162204ZtLIZIZ.getValue();
        }
        if (Intrinsics.areEqual(num, value)) {
            IMessageManager iMessageManagerLJIIJJI = C1712206gP.LIZIZ().LJIIJJI(this.dataCenter);
            if (iMessageManagerLJIIJJI instanceof IReplayMessageManager) {
                ((IReplayMessageManager) iMessageManagerLJIIJJI).removeReplayMessageListener(this.e);
            }
            if (iMessageManagerLJIIJJI != null) {
                iMessageManagerLJIIJJI.removeMessageListener(C1712206gP.LIZ(VSMessageType.INSTANCE.getMATCHLIVE_HIGHLIGHT_POINT_MESSAGE()), this);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Ig(iMessage);
    }

    public final void Ig(IMessage iMessage) {
        String messageMethod;
        VSBaseMessage vSBaseMessage;
        C04W4 value;
        Integer numValueOf;
        Long lValueOf;
        Long lValueOf2;
        long startTime;
        IRoom iRoomLJ;
        VSRoom vSRoom;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        Pair<String, List<C1827406yz>> pairLIZJ;
        ICommonMessageData baseMessage;
        List<EpisodeHighLight> points;
        InterfaceC1162204Zt<C04W4> interfaceC1162204ZtLJJ;
        FlexModel flexModel;
        Long lValueOf3 = null;
        if (iMessage != null) {
            messageMethod = iMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        if (Intrinsics.areEqual(messageMethod, C1712206gP.LIZ(VSMessageType.INSTANCE.getMATCHLIVE_HIGHLIGHT_POINT_MESSAGE()))) {
            if ((iMessage instanceof FlexModel) && (flexModel = (FlexModel) iMessage) != null) {
                vSBaseMessage = (VSBaseMessage) ModelUtilsKt.callCastToWithoutTypeChecking(flexModel, VSMatchHighLightMessage.class);
            } else {
                vSBaseMessage = null;
            }
            VSMatchHighLightMessage vSMatchHighLightMessage = (VSMatchHighLightMessage) vSBaseMessage;
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1162204ZtLJJ = c07jvLJIJI.LJJ()) != null) {
                value = interfaceC1162204ZtLJJ.getValue();
            } else {
                value = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage,size:");
            if (vSMatchHighLightMessage != null && (points = vSMatchHighLightMessage.getPoints()) != null) {
                numValueOf = Integer.valueOf(points.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(",createTime=");
            if (vSMatchHighLightMessage != null && (baseMessage = vSMatchHighLightMessage.getBaseMessage()) != null) {
                lValueOf = Long.valueOf(baseMessage.getCreateTime());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            sb.append(",targetSei=");
            if (vSMatchHighLightMessage != null) {
                lValueOf2 = Long.valueOf(vSMatchHighLightMessage.getTargetSei());
            } else {
                lValueOf2 = null;
            }
            sb.append(lValueOf2);
            sb.append(",seiTs:");
            if (value != null) {
                lValueOf3 = Long.valueOf(value.LIZ);
            }
            sb.append(lValueOf3);
            ALogger.i("MatchHighLightWidget", StringBuilderCache.release(sb));
            if (vSMatchHighLightMessage != null) {
                C1718006hL c1718006hL = this.d;
                if (c1718006hL == null || (vSSeekBarMarkRepelStack = c1718006hL.z) == null || (pairLIZJ = vSSeekBarMarkRepelStack.LIZJ()) == null || Intrinsics.areEqual(pairLIZJ.getFirst(), "VS_HIGH_LIGHT")) {
                    DataCenter dataCenter = this.dataCenter;
                    if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (vSRoom = (VSRoom) iRoomLJ.castToOrNull(VSRoom.class)) != null) {
                        startTime = vSRoom.getStartTime();
                    } else {
                        startTime = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleHighLightMessage roomStartTime: ");
                    sb2.append(startTime);
                    ALogger.i("MatchHighLightWidget", StringBuilderCache.release(sb2));
                    List<EpisodeHighLight> points2 = vSMatchHighLightMessage.getPoints();
                    if (points2 != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(points2, 10));
                        for (EpisodeHighLight episodeHighLight : points2) {
                            episodeHighLight.type = 2;
                            episodeHighLight.location -= startTime;
                            episodeHighLight.locationEnd -= startTime;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("handleHighLightMessage onePoint: ");
                            sb3.append(episodeHighLight.description);
                            sb3.append('(');
                            sb3.append(episodeHighLight.location);
                            sb3.append(')');
                            ALogger.i("MatchHighLightWidget", StringBuilderCache.release(sb3));
                            arrayList.add(episodeHighLight);
                        }
                        ((ArrayList) this.k).clear();
                        ((ArrayList) this.k).addAll(arrayList);
                        this.j.onNext(new Object());
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r6) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.progressbar.highlight.MatchHighLightWidget.onLoad(java.lang.Object[]):void");
    }
}
