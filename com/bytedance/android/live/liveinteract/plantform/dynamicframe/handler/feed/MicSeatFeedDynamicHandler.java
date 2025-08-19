package com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.feed;

import X.AbstractC664820Pvh;
import X.C0C3A;
import X.C0C3F;
import X.C0C3I;
import X.C0C58;
import X.C0CI3;
import X.C0CI6;
import X.C0CID;
import X.C0Q21;
import X.C0Q2G;
import X.C315230CHe;
import X.C663070Pss;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C667860Q1l;
import X.C667910Q1q;
import X.C668110Q2k;
import X.C668340Q3h;
import X.C669330Q7c;
import X.InterfaceC1162204Zt;
import X.InterfaceC314510CEk;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.utils.ListDiffUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.feed.datamerge.FeedViewWindowListHelper;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.IMultiScenePreviewStatistics;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MicSeatFeedDynamicHandler extends C0Q21 {
    public final InterfaceC314510CEk LJ;
    public final C669330Q7c LJFF;
    public final String LJI;
    public final Map<String, LayoutConfigModel> LJII;
    public final Map<Integer, List<Integer>> LJIIIIZZ;
    public final HashMap<String, Boolean> LJIIIZ;
    public final HashMap<String, Boolean> LJIIJ;
    public Disposable LJIIJJI;
    public final CompositeDisposable LJIIL;
    public int LJIILIIL;
    public List<? extends AbstractC664820Pvh> LJIILJJIL;
    public List<? extends AbstractC664820Pvh> LJIILL;
    public List<? extends AbstractC664820Pvh> LJIILLIIL;
    public int LJIIZILJ;
    public List<? extends AbstractC664820Pvh> LJIJ;
    public final CompositeDisposable LJIJI;
    public IMultiScenePreviewStatistics LJIJJ;
    public FeedViewWindowListHelper LJIJJLI;
    public boolean LJIL;
    public Integer LJJ;
    public String LJJI;
    public final HashMap<String, Boolean> LJJIFFI;

    @Override // X.C0Q21
    public final void LIZLLL() {
        this.LJIL = true;
    }

    @Override // X.C0Q21
    public final void LJ() {
        if (this.LJIL) {
            LJIILLIIL();
            this.LJIL = false;
        }
    }

    public final MultiLinkFeedDynamicWidgetNew LJIILL() {
        InterfaceC314510CEk interfaceC314510CEk = this.LJ;
        Intrinsics.checkNotNull(interfaceC314510CEk, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkFeedDynamicWidgetNew");
        return (MultiLinkFeedDynamicWidgetNew) interfaceC314510CEk;
    }

    @Override // X.C0Q21
    public final void LIZIZ() {
        BehaviorSubject<List<LinkmicPositionItem>> behaviorSubject;
        Disposable disposableSubscribe;
        C669330Q7c c669330Q7c = this.LJFF;
        if (c669330Q7c != null && (behaviorSubject = c669330Q7c.LJII) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 266), 109))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LIZLLL);
        }
        LJIILLIIL();
    }

    @Override // X.C0Q21
    public final void LIZJ() {
        Disposable disposable;
        super.LIZJ();
        if (C668110Q2k.LIZ.getValue().booleanValue() && (disposable = this.LJIIJJI) != null) {
            disposable.dispose();
        }
        this.LJIIL.clear();
        this.LJIJI.clear();
    }

    public final JsonObject LJIIIZ() {
        C0C3F videoTalkService;
        C0C3I audioTalkService;
        if (LIZ().isLiveTypeAudio()) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService == null || (audioTalkService = iInteractService.getAudioTalkService()) == null) {
                return null;
            }
            return audioTalkService.getLinkmicAreaFrameInfo();
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 == null || (videoTalkService = iInteractService2.getVideoTalkService()) == null) {
            return null;
        }
        return videoTalkService.getLinkmicAreaFrameInfo();
    }

    public final void LJIILLIIL() {
        Observable<Long> observableTimer = Observable.timer(100L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 269), 109)), this.LIZLLL);
    }

    public final void LJIILJJIL() {
        Object next;
        C0CI3 c0ci3;
        JsonArray jsonArray = new JsonArray();
        boolean z = false;
        boolean z2 = false;
        for (Map.Entry<String, Boolean> entry : this.LJIIIZ.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (!Intrinsics.areEqual(this.LJIIJ.get(key), Boolean.valueOf(zBooleanValue))) {
                this.LJIIJ.put(key, Boolean.valueOf(zBooleanValue));
                z2 = true;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("linkmic_id_str", key);
            jsonObject.addProperty("is_speaking", Boolean.valueOf(zBooleanValue));
            jsonArray.add(jsonObject);
        }
        if (z2) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("sei_infos", jsonArray);
            this.LJ.X3("seat", jsonObject2, "seat_frequent", false);
            C669330Q7c c669330Q7c = this.LJFF;
            String str = null;
            if (c669330Q7c != null) {
                Iterator<T> it = c669330Q7c.LJJLJ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C0CI6) next).LIZ.isEnlarged()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C0CI6 c0ci6 = (C0CI6) next;
                if (c0ci6 != null && (c0ci3 = c0ci6.LIZIZ) != null) {
                    str = c0ci3.LIZ;
                }
            }
            boolean zAreEqual = Intrinsics.areEqual(this.LJIIIZ.get(str), Boolean.TRUE);
            Integer num = this.LJJ;
            if (num != null && num.intValue() == 0) {
                z = true;
            }
            LJIIJ(z, zAreEqual);
            this.LJIIJ.clear();
            this.LJIIJ.putAll(this.LJIIIZ);
        }
    }

    public final void LJIIJJI(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZ(this.LJIJ, list)) {
            this.LJIJ = list;
            LJIILL().te(new C664430Pv4("fanticket", null, list, null, null, null, 118));
        }
    }

    public final boolean LJIIIIZZ(List<? extends AbstractC664820Pvh> list) {
        String idString;
        String ownerUserIdString;
        boolean z = false;
        for (AbstractC664820Pvh abstractC664820Pvh : list) {
            if (abstractC664820Pvh instanceof C664550PvG) {
                C664550PvG c664550PvG = (C664550PvG) abstractC664820Pvh;
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user == null || (idString = user.getIdString()) == null) {
                    idString = "";
                }
                if (idString.length() > 0) {
                    C315230CHe c315230CHe = C0C3A.LIZ;
                    C0CI6 c0ci6 = c664550PvG.LJIIJ;
                    IRoom iRoomLIZ = LIZ();
                    if (iRoomLIZ != null) {
                        ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    boolean zLIZ = C0C3A.LIZ(c0ci6, ownerUserIdString);
                    if (!Intrinsics.areEqual(this.LJJIFFI.get(idString), Boolean.valueOf(zLIZ))) {
                        this.LJJIFFI.put(idString, Boolean.valueOf(zLIZ));
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final void LJIILIIL(List<? extends AbstractC664820Pvh> list) {
        String value;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = "";
        }
        List<? extends AbstractC664820Pvh> list2 = this.LJIILLIIL;
        int i = this.LJIIZILJ;
        Integer numLJ = this.LIZJ.LJ();
        int i2 = 0;
        if (numLJ != null) {
            iIntValue = numLJ.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ListDiffUtils.LIZJ(i, iIntValue, list2, list) || !Intrinsics.areEqual(this.LJJI, value)) {
            this.LJIILLIIL = list;
            this.LJJI = value;
            Integer numLJ2 = this.LIZJ.LJ();
            if (numLJ2 != null) {
                iIntValue2 = numLJ2.intValue();
            } else {
                iIntValue2 = 0;
            }
            this.LJIIZILJ = iIntValue2;
            Integer numLJ3 = this.LIZJ.LJ();
            if (numLJ3 != null) {
                iIntValue3 = numLJ3.intValue();
            } else {
                iIntValue3 = 0;
            }
            LJIILL().te(new C664430Pv4("order_sing_visual", new C664440Pv5(i2, iIntValue3, null, 61), list, null, null, null, 116));
        }
    }

    public final void LJII(FeedViewWindowListHelper feedViewWindowListHelper) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Observable observableLJ;
        Disposable disposableSubscribe;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject2;
        Disposable disposableSubscribe2;
        if (feedViewWindowListHelper == null) {
            return;
        }
        this.LJIJJLI = feedViewWindowListHelper;
        this.LJIIL.clear();
        FeedViewWindowListHelper feedViewWindowListHelper2 = this.LJIJJLI;
        if (feedViewWindowListHelper2 != null && (behaviorSubject2 = feedViewWindowListHelper2.LJ) != null && (disposableSubscribe2 = behaviorSubject2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 267), 109))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJIIL);
        }
        C667860Q1l c667860Q1l = C667860Q1l.LIZ;
        if (c667860Q1l.getValue().longValue() > 0) {
            Disposable disposable = this.LJIIJJI;
            if (disposable != null) {
                disposable.dispose();
            }
            Long value = c667860Q1l.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe3 = Observable.interval(0L, value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 268), 109));
            RxUtilKt.LIZIZ(disposableSubscribe3, this.LJIIL);
            this.LJIIJJI = disposableSubscribe3;
        }
        this.LJIJI.clear();
        FeedViewWindowListHelper feedViewWindowListHelper3 = this.LJIJJLI;
        if (feedViewWindowListHelper3 != null && (behaviorSubject = feedViewWindowListHelper3.LJ) != null && (observableLJ = RxUtilKt.LJ(behaviorSubject)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 265), 109))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJIJI);
        }
    }

    public final void LJIIL(List<? extends AbstractC664820Pvh> list) {
        String ownerUserIdString;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            String idString = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Object c663070Pss = (AbstractC664820Pvh) next;
            if (c663070Pss instanceof C664550PvG) {
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                C664550PvG c664550PvG = (C664550PvG) c663070Pss;
                IBaseUser user = c664550PvG.LJIIJ.LIZ.getUser();
                if (user != null) {
                    idString = user.getIdString();
                }
                Map.Entry<Long, ? extends IRoomLinkerContentBridge> entryLJIIJJI = c0c58LJIIL.LJIIJJI(idString);
                if (entryLJIIJJI != null) {
                    c664550PvG.LJIIJ.LIZ.setOtherRoomInfo(entryLJIIJJI);
                }
                z = true;
            } else {
                c663070Pss = new C663070Pss(i, null, null, false, false, false, false, false, false, 1022);
            }
            arrayList.add(c663070Pss);
            i = i2;
        }
        boolean zLJIIIIZZ = LJIIIIZZ(arrayList);
        if (ListDiffUtils.LIZLLL(this.LJIILJJIL, arrayList) && !zLJIIIIZZ) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same guest list return");
        } else {
            this.LJIILJJIL = arrayList;
            if (!C667910Q1q.LIZ.getValue().booleanValue() || z) {
                MultiLinkFeedDynamicWidgetNew multiLinkFeedDynamicWidgetNewLJIILL = LJIILL();
                IRoom iRoomLIZ = LIZ();
                if (iRoomLIZ != null) {
                    ownerUserIdString = iRoomLIZ.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                multiLinkFeedDynamicWidgetNewLJIILL.te(new C664430Pv4("guest_list", null, list, null, null, ownerUserIdString, 54));
            }
        }
        boolean zLJIIIIZZ2 = LJIIIIZZ(list);
        if (ListDiffUtils.LIZLLL(this.LJIILL, list) && !zLJIIIIZZ2) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same seat list return");
            return;
        }
        this.LJIILL = list;
        if (C668340Q3h.LIZ(null, 3)) {
            return;
        }
        LJIILL().te(new C664430Pv4("seat", null, list, null, null, null, 118));
    }

    public final void LJIIJ(boolean z, boolean z2) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", "big_head");
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("display", Boolean.valueOf(z));
        jsonObject2.addProperty("talking", Boolean.valueOf(z2));
        jsonObject.add("data", jsonObject2);
        this.LJ.X3("avatar", jsonObject, "avatar_event", false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MicSeatFeedDynamicHandler(Context context, DataCenter feedDataCenter, C0Q2G feedInfoProvider, InterfaceC314510CEk service, C669330Q7c c669330Q7c) {
        super(context, feedDataCenter, feedInfoProvider);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedDataCenter, "feedDataCenter");
        Intrinsics.checkNotNullParameter(feedInfoProvider, "feedInfoProvider");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LJ = service;
        this.LJFF = c669330Q7c;
        this.LJI = "MicSeatFeedDynamicHandler";
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIL = new CompositeDisposable();
        this.LJIJI = new CompositeDisposable();
        this.LJJI = "";
        this.LJJIFFI = new HashMap<>();
    }
}
