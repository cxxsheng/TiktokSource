package com.bytedance.android.live.revlink.link.domain.service;

import X.AbstractC20975316vs;
import X.C07VH;
import X.C1639270seQ;
import X.C170D;
import X.C170L;
import X.C17AR;
import X.C20901916k2;
import X.C20924616nh;
import X.C20926316ny;
import X.C20951716s4;
import X.C20954816sZ;
import X.C20962216tl;
import X.C20971216vD;
import X.C20971516vG;
import X.C20971816vJ;
import X.C20973216vX;
import X.C20974716vm;
import X.C20976016vz;
import X.C20976516w4;
import X.C20977516wE;
import X.C20977616wF;
import X.C20977916wI;
import X.C20991216yR;
import X.C20993716yq;
import X.C21000516zw;
import X.C21223317um;
import X.InterfaceC1487320ohL;
import X.InterfaceC1628390sMs;
import X.InterfaceC1641590siA;
import X.InterfaceC20862716di;
import X.InterfaceC20907116ks;
import X.InterfaceC20913416lt;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import X.InterfaceC20961816th;
import X.InterfaceC20973316vY;
import X.InterfaceC20973716vc;
import X.InterfaceC20980616wj;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import android.graphics.RectF;
import android.view.View;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.link.biz.component.AudioAbnormalDetectComponent;
import com.bytedance.android.live.revlink.link.biz.component.AudioPunishComponent;
import com.bytedance.android.live.revlink.link.biz.component.MultiMuteManager;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.CoreContext;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.DomainLaunchTask;
import com.bytedance.android.live.revlink.link.domain.anchorimpl.RenderControl;
import com.bytedance.android.live.revlink.link.domain.streammix.NormalStreamMixStrategy;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RevLinkDomainAnchorService implements C07VH, InterfaceC20980616wj {
    public final InterfaceC20973316vY a;
    public final C20974716vm b;
    public final InterfaceC20923716nY c;
    public final InterfaceC20961816th d;
    public final PushModeManagerService e;
    public final InterfaceC1487320ohL f;
    public final C20971216vD g;
    public final InterfaceC1641590siA h;
    public final InterfaceC1628390sMs i;
    public final RevLinkBizScopeAnchorLaunchService j;
    public final CompositeDisposable k;
    public final NormalStreamMixStrategy l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6145m;
    public final NextLiveData<List<InterfaceC20913416lt>> n;
    public final NextLiveData<List<C20926316ny>> o;
    public final MultiMuteManager p;
    public final C20951716s4 q;
    public final CoreContext r;
    public final RenderControl s;

    /* renamed from: t, reason: collision with root package name */
    public final DomainLaunchTask f6146t;
    public AudioPunishComponent u;
    public AudioAbnormalDetectComponent v;

    @Override // X.C07VH
    public final void onStart() {
        C21223317um.LIZJ(4, "xuzr_log", "RevLinkDomainAnchorService onStart", null);
        DisposableKt.bind(C17AR.LJIIIIZZ(this.a.AG0(), new AnonymousClass1(this)), this.k);
        this.g.LJJIIZI(this.l);
        this.r.LIZ();
        this.f6146t.LIZIZ();
        RevLinkBizScopeAnchorLaunchService revLinkBizScopeAnchorLaunchService = this.j;
        DisposableKt.bind(C17AR.LJI(revLinkBizScopeAnchorLaunchService.a.LJJIII(), new AObjectS521S0100000_43(revLinkBizScopeAnchorLaunchService, 6)), revLinkBizScopeAnchorLaunchService.c);
        revLinkBizScopeAnchorLaunchService.LIZIZ("startBizScope");
        this.l.LIZIZ();
        this.p.LIZIZ();
        AudioPunishComponent audioPunishComponent = new AudioPunishComponent(this.b, this.f, this.r.LJI, this.p);
        this.u = audioPunishComponent;
        audioPunishComponent.LIZIZ();
        if (C21000516zw.LIZ.LJ().getEnable()) {
            AudioAbnormalDetectComponent audioAbnormalDetectComponent = new AudioAbnormalDetectComponent(this.b, this.f, this.r.LJI, this.c);
            this.v = audioAbnormalDetectComponent;
            audioAbnormalDetectComponent.LIZIZ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        C21223317um.LIZJ(4, "xuzr_log", "RevLinkDomainAnchorService onStop", null);
        try {
            this.j.LIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.dom.se.rev32", "osto", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RevLinkDomainAnchorService stop with crash ");
            sb.append(th);
            C21223317um.LIZJ(4, "xuzr_log", StringBuilderCache.release(sb), null);
        }
        this.p.detach();
        this.k.clear();
        CoreContext coreContext = this.r;
        coreContext.LJFF.clear();
        coreContext.LJIIIZ.LJIILIIL();
        coreContext.LJIIJ.LJIILL();
        this.f6146t.detach();
        this.f6145m.clear();
        RenderControl renderControl = this.s;
        if (renderControl.b.getScene() != 1) {
            renderControl.a.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(renderControl.c.getValue()), false);
        }
        this.l.detach();
        AudioPunishComponent audioPunishComponent = this.u;
        if (audioPunishComponent != null) {
            audioPunishComponent.detach();
        }
        AudioAbnormalDetectComponent audioAbnormalDetectComponent = this.v;
        if (audioAbnormalDetectComponent != null) {
            audioAbnormalDetectComponent.detach();
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C20977516wE, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkDomainAnchorService.class, "onLayoutFrameChange", "onLayoutFrameChange(Lcom/bytedance/android/live/revlink/link/core/service/LayoutFrame;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C20977516wE c20977516wE) throws JSONException {
            invoke2(c20977516wE);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C20977516wE c20977516wE) throws JSONException {
            String strRelease;
            String interactId;
            C170L c170l;
            Pair<Integer, Integer> pair;
            C20991216yR c20991216yRLJLJLJ;
            Object obj;
            LiveCore liveCore;
            View currentDisplay;
            InterfaceC20907116ks interfaceC20907116ksQ0;
            IBaseUser user;
            String secUid;
            RevLinkDomainAnchorService revLinkDomainAnchorService = (RevLinkDomainAnchorService) this.receiver;
            revLinkDomainAnchorService.getClass();
            if (c20977516wE != null && c20977516wE.LIZ.size() >= 2) {
                Map<String, C20977916wI> map = c20977516wE.LIZ;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<String, C20977916wI>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getValue().LIZ);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                List<C20926316ny> value = revLinkDomainAnchorService.o.getValue();
                if (value != null) {
                    for (C20926316ny c20926316ny : value) {
                        linkedHashMap.put(c20926316ny.LIZIZ, MicStage.Idle);
                        linkedHashMap2.put(c20926316ny.LIZIZ, c20926316ny);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (true) {
                    strRelease = "";
                    if (!it2.hasNext()) {
                        break;
                    }
                    C20954816sZ c20954816sZ = (C20954816sZ) it2.next();
                    if (linkedHashMap.containsKey(revLinkDomainAnchorService.LIZ(c20954816sZ.LIZ))) {
                        linkedHashMap.put(revLinkDomainAnchorService.LIZ(c20954816sZ.LIZ), MicStage.Reuse);
                        C20926316ny c20926316ny2 = (C20926316ny) linkedHashMap2.get(revLinkDomainAnchorService.LIZ(c20954816sZ.LIZ));
                        if (c20926316ny2 != null) {
                            c20926316ny2.LJIIIZ = c20954816sZ;
                            arrayList2.add(c20926316ny2);
                        }
                    } else {
                        linkedHashMap.put(revLinkDomainAnchorService.LIZ(c20954816sZ.LIZ), MicStage.NewCreated);
                        String strLIZ = revLinkDomainAnchorService.LIZ(c20954816sZ.LIZ);
                        String str = c20954816sZ.LIZ;
                        IAnchorLinkUser guestInfo = revLinkDomainAnchorService.b.LJJLJLI().getGuestInfo(strLIZ, null);
                        C20974716vm c20974716vm = revLinkDomainAnchorService.b;
                        if (guestInfo != null && (user = guestInfo.getUser()) != null && (secUid = user.getSecUid()) != null) {
                            strRelease = secUid;
                        }
                        C20926316ny c20926316ny3 = new C20926316ny(c20954816sZ, c20974716vm, strLIZ, strRelease, str, revLinkDomainAnchorService.b.LJJLJLI(), revLinkDomainAnchorService.c, revLinkDomainAnchorService.d);
                        Iterator<T> it3 = c20926316ny3.LJIIJ.iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC20973716vc) it3.next()).LIZIZ();
                        }
                        arrayList2.add(c20926316ny3);
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() == MicStage.Idle) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it4 = linkedHashMap3.entrySet().iterator();
                while (it4.hasNext()) {
                    C20926316ny c20926316ny4 = (C20926316ny) linkedHashMap2.get(((Map.Entry) it4.next()).getKey());
                    if (c20926316ny4 != null) {
                        Iterator<T> it5 = c20926316ny4.LJIIJ.iterator();
                        while (it5.hasNext()) {
                            ((InterfaceC20973716vc) it5.next()).detach();
                        }
                    }
                }
                revLinkDomainAnchorService.s.LIZ(arrayList2, c20977516wE);
                CoreContext coreContext = revLinkDomainAnchorService.r;
                coreContext.getClass();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it6 = arrayList2.iterator();
                while (it6.hasNext()) {
                    C20926316ny c20926316ny5 = (C20926316ny) it6.next();
                    String strLJ = c20926316ny5.LJ();
                    String str2 = c20926316ny5.LIZIZ;
                    C20954816sZ c20954816sZ2 = c20926316ny5.LJIIIZ;
                    int i = 0;
                    arrayList3.add(new C20971516vG(strLJ, str2, c20954816sZ2.LIZIZ, c20954816sZ2.LIZJ, c20954816sZ2.LIZLLL, c20954816sZ2.LJ, true, c20954816sZ2.LJIIIZ, i, CameraPositionConfigMaxFrameSize.DEFAULT, i));
                }
                C20973216vX c20973216vX = coreContext.LJIIIIZZ;
                IAnchorLinkUser guestInfo2 = coreContext.LIZ.LJJLJLI().getGuestInfo(C20976016vz.LIZIZ(coreContext.LJ.i), null);
                if (guestInfo2 != null) {
                    interactId = guestInfo2.getInteractId();
                } else {
                    interactId = null;
                }
                c20973216vX.LIZ = interactId;
                coreContext.LJIIIIZZ.LIZIZ = Integer.valueOf(coreContext.LJ.i.LIZ.LIZIZ);
                ArrayList arrayList4 = new ArrayList();
                Map<String, C20977916wI> map2 = c20977516wE.LIZ;
                ArrayList arrayList5 = new ArrayList(map2.size());
                Iterator<Map.Entry<String, C20977916wI>> it7 = map2.entrySet().iterator();
                while (it7.hasNext()) {
                    arrayList5.add(it7.next().getValue());
                }
                arrayList4.addAll(arrayList5);
                arrayList4.addAll(c20977516wE.LIZIZ);
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it8 = arrayList4.iterator();
                while (it8.hasNext()) {
                    arrayList6.add(((C20977916wI) it8.next()).LIZ);
                }
                RectF rectFLIZJ = C20976516w4.LIZJ(arrayList6);
                C170D c170d = new C170D(RangesKt___RangesKt.coerceAtMost((int) rectFLIZJ.width(), coreContext.LIZ.LJIJJLI()), RangesKt___RangesKt.coerceAtMost((int) rectFLIZJ.height(), coreContext.LIZ.getContainerHeight()), RangesKt___RangesKt.coerceAtLeast((int) rectFLIZJ.left, 0), RangesKt___RangesKt.coerceAtLeast((int) rectFLIZJ.top, 0));
                ArrayList arrayList7 = new ArrayList();
                Map<String, C20977916wI> map3 = c20977516wE.LIZ;
                ArrayList arrayList8 = new ArrayList(map3.size());
                Iterator<Map.Entry<String, C20977916wI>> it9 = map3.entrySet().iterator();
                while (it9.hasNext()) {
                    arrayList8.add(it9.next().getValue());
                }
                arrayList7.addAll(arrayList8);
                arrayList7.addAll(c20977516wE.LIZIZ);
                C20977916wI c20977916wI = c20977516wE.LIZJ;
                if (c20977916wI != null) {
                    arrayList7.add(c20977916wI);
                }
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                Iterator it10 = arrayList7.iterator();
                while (it10.hasNext()) {
                    arrayList9.add(((C20977916wI) it10.next()).LIZ);
                }
                RectF rectFLIZJ2 = C20976516w4.LIZJ(arrayList9);
                coreContext.LJII.cd().setValue(new C20971816vJ(arrayList3, null, c170d));
                C21223317um.LIZJ(4, "CoreContext", "updateMic with: anchorFrames" + c20977516wE.LIZ + ", audienceFrames: " + c20977516wE.LIZIZ + ",  gameFrame: " + c20977516wE.LIZJ, null);
                coreContext.LIZ.getUiLayout().setValue(coreContext.LJ.i);
                coreContext.LIZ.LIZ().W1().setValue(new C20977616wF(arrayList3, rectFLIZJ2, rectFLIZJ, c20977516wE.LJI, coreContext.LJ.i.LIZ, c20977516wE.LJII));
                revLinkDomainAnchorService.o.setValue(arrayList2);
                revLinkDomainAnchorService.n.setValue(arrayList2);
                if (revLinkDomainAnchorService.f.getRoomContext().sF0().isLiveTypeAudio()) {
                    C20974716vm c20974716vm2 = revLinkDomainAnchorService.b;
                    if (c20974716vm2 == null || (interfaceC20907116ksQ0 = c20974716vm2.q0()) == null || (pair = interfaceC20907116ksQ0.LJIILJJIL()) == null) {
                        pair = new Pair<>(-1, -1);
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("render_size", pair);
                    ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                    Iterator it11 = arrayList2.iterator();
                    while (it11.hasNext()) {
                        arrayList10.add(((InterfaceC20913416lt) it11.next()).LIZJ().toString());
                    }
                    jSONObject.put("mic_state", JSONObject.wrap(arrayList10));
                    InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
                    if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
                        C20993716yq liveCore2 = c20991216yRLJLJLJ.getLiveCore();
                        if (liveCore2 != null) {
                            obj = liveCore2.LIZIZ;
                        } else {
                            obj = null;
                        }
                        if ((obj instanceof LiveCore) && (liveCore = (LiveCore) obj) != null && (currentDisplay = liveCore.getCurrentDisplay()) != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("width:");
                            sb.append(currentDisplay.getWidth());
                            sb.append(", height:");
                            sb.append(currentDisplay.getHeight());
                            strRelease = StringBuilderCache.release(sb);
                        }
                    } else {
                        strRelease = null;
                    }
                    jSONObject.put("surfaceview_info", strRelease);
                    C20924616nh.LJIJI(revLinkDomainAnchorService.b.A(), "audio_pk_render_size_info", jSONObject, null, 4);
                }
                Map<String, C20977916wI> map4 = c20977516wE.LIZ;
                AbstractC20975316vs abstractC20975316vs = c20977516wE.LJFF;
                C20977916wI c20977916wI2 = map4.get(revLinkDomainAnchorService.b.Gc1());
                if (c20977916wI2 != null && (c170l = c20977916wI2.LIZIZ) != null) {
                    Integer num = c170l.LJIILLIIL().get(Integer.valueOf(abstractC20975316vs.LIZJ.ordinal()));
                    if (num == null) {
                        num = c170l.LJIILLIIL().get(Integer.valueOf(IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom.ordinal()));
                    }
                    Integer num2 = c170l.LJIIZILJ().get(Integer.valueOf(abstractC20975316vs.LIZJ.ordinal()));
                    if (num2 == null) {
                        num2 = c170l.LJIIZILJ().get(Integer.valueOf(IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom.ordinal()));
                    }
                    PushModeManagerService pushModeManagerService = revLinkDomainAnchorService.e;
                    int i2 = pushModeManagerService.i;
                    if (num != null && num.intValue() != i2) {
                        num.intValue();
                        if (num2 != null) {
                            num2.intValue();
                            pushModeManagerService.i = num.intValue();
                            pushModeManagerService.j = num2.intValue();
                            pushModeManagerService.k = -1L;
                            pushModeManagerService.LIZ();
                        }
                    }
                }
                revLinkDomainAnchorService.l.LJJJJZI(c20977516wE);
                revLinkDomainAnchorService.g.LJJIFFI();
                revLinkDomainAnchorService.f6145m.clear();
                Scheduler schedulerComputation = Schedulers.computation();
                Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                Observable<Long> observableInterval = Observable.interval(0L, 1000, TimeUnit.MILLISECONDS, schedulerComputation);
                Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
                Observable<Long> observableTake = observableInterval.take(3);
                Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
                DisposableKt.bind(C17AR.LIZ(observableTake).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(revLinkDomainAnchorService, 31), 56)), revLinkDomainAnchorService.f6145m);
            }
        }
    }

    public final boolean LIZIZ(String linkmicId) {
        Intrinsics.checkNotNullParameter(linkmicId, "linkmicId");
        return this.r.LJI.OJ0(linkmicId);
    }

    public final String LIZ(String str) {
        IBaseUser user;
        String strLIZ;
        IAnchorLinkUser iAnchorLinkUserLLILLL = this.b.LJJLJLI().LLILLL(str, true);
        if (iAnchorLinkUserLLILLL == null || (user = iAnchorLinkUserLLILLL.getUser()) == null || (strLIZ = C1639270seQ.LIZ(user)) == null) {
            return "";
        }
        return strLIZ;
    }

    public final C20926316ny LIZJ(String str, String str2) {
        List<C20926316ny> value;
        String strLIZ;
        IAnchorLinkUser guestInfo = this.b.LJJLJLI().getGuestInfo(str, str2);
        Object obj = null;
        if (guestInfo == null || (value = this.o.getValue()) == null) {
            return null;
        }
        Iterator<T> it = value.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str3 = ((C20926316ny) next).LIZIZ;
            IBaseUser user = guestInfo.getUser();
            if (user != null) {
                strLIZ = C1639270seQ.LIZ(user);
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(str3, strLIZ)) {
                obj = next;
                break;
            }
        }
        return (C20926316ny) obj;
    }

    public RevLinkDomainAnchorService(InterfaceC20973316vY layoutContext, C20974716vm context, InterfaceC20923716nY rtcManager, InterfaceC20961816th linkOutManager, AnchorUILayoutManager uiLayoutManager, PushModeManagerService pushManager, InterfaceC1487320ohL roomService, C20971216vD streamMixManager, InterfaceC1641590siA messageService, InterfaceC1628390sMs messageManagerService, RevLinkBizScopeAnchorLaunchService bizLaunchService) {
        C20962216tl c20962216tlEm0;
        Intrinsics.checkNotNullParameter(layoutContext, "layoutContext");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        Intrinsics.checkNotNullParameter(linkOutManager, "linkOutManager");
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(pushManager, "pushManager");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        Intrinsics.checkNotNullParameter(streamMixManager, "streamMixManager");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(bizLaunchService, "bizLaunchService");
        this.a = layoutContext;
        this.b = context;
        this.c = rtcManager;
        this.d = linkOutManager;
        this.e = pushManager;
        this.f = roomService;
        this.g = streamMixManager;
        this.h = messageService;
        this.i = messageManagerService;
        this.j = bizLaunchService;
        this.k = new CompositeDisposable();
        this.l = new NormalStreamMixStrategy(uiLayoutManager, this, context, roomService);
        this.f6145m = new CompositeDisposable();
        this.n = new NextLiveData<>();
        this.o = new NextLiveData<>();
        MultiMuteManager multiMuteManager = new MultiMuteManager(context, this, rtcManager);
        this.p = multiMuteManager;
        this.q = new C20951716s4(multiMuteManager);
        this.r = new CoreContext(context, roomService, messageService, messageManagerService, uiLayoutManager, multiMuteManager);
        this.s = new RenderControl(context.It0(), context);
        InterfaceC20920216mz interfaceC20920216mzLJZ = context.LJZ();
        if (interfaceC20920216mzLJZ != null && (c20962216tlEm0 = interfaceC20920216mzLJZ.em0()) != null) {
            this.f6146t = new DomainLaunchTask(rtcManager, c20962216tlEm0, context, pushManager, uiLayoutManager, roomService, streamMixManager);
            return;
        }
        throw new Error("null instance");
    }
}
