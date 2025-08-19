package com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler;

import X.AbstractC312010C4u;
import X.AbstractC664820Pvh;
import X.C0C3A;
import X.C0C3F;
import X.C0C3I;
import X.C0C3W;
import X.C0C58;
import X.C0C5I;
import X.C0C7H;
import X.C0C8O;
import X.C0C8P;
import X.C0CAV;
import X.C0CCI;
import X.C0CDX;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0E5W;
import X.C0Q2K;
import X.C0Q4C;
import X.C0Q7B;
import X.C307980BvV;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C309840ByV;
import X.C311230C1u;
import X.C312020C4v;
import X.C312800C7v;
import X.C313420CAf;
import X.C313820CBt;
import X.C313830CBu;
import X.C313840CBv;
import X.C315230CHe;
import X.C663070Pss;
import X.C664430Pv4;
import X.C664440Pv5;
import X.C664550PvG;
import X.C664810Pvg;
import X.C665260PwP;
import X.C665270PwQ;
import X.C665880PxP;
import X.C665950PxW;
import X.C666420PyH;
import X.C666440PyJ;
import X.C666530PyS;
import X.C666850Pyy;
import X.C666920Pz5;
import X.C667070PzK;
import X.C667860Q1l;
import X.C667880Q1n;
import X.C667900Q1p;
import X.C667910Q1q;
import X.C667930Q1s;
import X.C667940Q1t;
import X.C667960Q1v;
import X.C667990Q1y;
import X.C668000Q1z;
import X.C668030Q2c;
import X.C668340Q3h;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1698806eF;
import X.InterfaceC1702406ep;
import X.InterfaceC309820ByT;
import X.InterfaceC309910Byc;
import X.InterfaceC309940Byf;
import X.InterfaceC314510CEk;
import X.InterfaceC667920Q1r;
import X.ViewTreeObserverOnGlobalLayoutListenerC307880BvL;
import X.ViewTreeObserverOnGlobalLayoutListenerC307910BvO;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS72S0200000_15;
import android.content.Context;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animation.universalwidget.utils.ListDiffUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemId;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager;
import com.bytedance.android.live.liveinteract.plantform.datamerge.WindowListHelper;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.SeatUpdateType;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.UpdateLayoutType;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.InteractPlayViewRefreshEvent;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MicSeatDynamicHandler extends AbstractC312010C4u {
    public final InterfaceC314510CEk LIZLLL;
    public final String LJ;
    public HashMap<String, C665270PwQ> LJFF;
    public C666850Pyy LJI;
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
    public boolean LJIJ;
    public List<? extends AbstractC664820Pvh> LJIJI;
    public List<? extends AbstractC664820Pvh> LJIJJ;
    public final CompositeDisposable LJIJJLI;
    public ViewTreeObserverOnGlobalLayoutListenerC307910BvO LJIL;
    public ViewTreeObserverOnGlobalLayoutListenerC307880BvL LJJ;
    public final AObjectS72S0200000_15 LJJI;
    public final C667880Q1n LJJIFFI;
    public String LJJII;
    public final HashMap<String, Boolean> LJJIII;

    public final C667960Q1v LJIJI() {
        InterfaceC314510CEk interfaceC314510CEk = this.LIZLLL;
        Intrinsics.checkNotNull(interfaceC314510CEk, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.dynamicframe.MultiLinkDynamicWidgetNew");
        return (C667960Q1v) interfaceC314510CEk;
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

    @Override // X.AbstractC312010C4u
    public final void LIZLLL() {
        C0CAV c0cavLJJIJIIJI;
        C0CAV c0cavLJJIJIIJI2;
        C0Q7B themeManager;
        int i;
        super.LIZLLL();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        RecyclerView micSeatRecyclerView = null;
        if (iInteractService != null && (themeManager = iInteractService.getThemeManager(C309430Bxq.LJJI())) != null) {
            AObjectS72S0200000_15 aObjectS72S0200000_15 = this.LJJI;
            IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
            if (iRoomLIZLLL != null && iRoomLIZLLL.isLiveTypeAudio()) {
                i = 2;
            } else {
                i = 3;
            }
            themeManager.LJFF(aObjectS72S0200000_15, i);
        }
        this.LJIIL.clear();
        this.LJIJJLI.clear();
        if (LIZIZ()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (c0cavLJJIJIIJI2 = interfaceC309910BycLIZ.LJJIJIIJI()) != null) {
                micSeatRecyclerView = c0cavLJJIJIIJI2.getMicSeatRecyclerView();
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null && (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) != null) {
                micSeatRecyclerView = c0cavLJJIJIIJI.getMicSeatRecyclerView();
            }
        }
        LJII(micSeatRecyclerView);
        LJIIIIZZ(micSeatRecyclerView);
        C0C7H.LJIIJ().LJIIIZ(this.LJJIFFI);
    }

    public final void LJIJ() {
        JsonArray jsonArray = new JsonArray();
        boolean z = false;
        for (Map.Entry<String, Boolean> entry : this.LJIIIZ.entrySet()) {
            String key = entry.getKey();
            boolean zBooleanValue = entry.getValue().booleanValue();
            if (!Intrinsics.areEqual(this.LJIIJ.get(key), Boolean.valueOf(zBooleanValue))) {
                this.LJIIJ.put(key, Boolean.valueOf(zBooleanValue));
                z = true;
            }
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("linkmic_id_str", key);
            jsonObject.addProperty("is_speaking", Boolean.valueOf(zBooleanValue));
            jsonArray.add(jsonObject);
        }
        if (z) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("sei_infos", jsonArray);
            this.LIZLLL.X3("seat", jsonObject2, "seat_frequent", false);
            this.LJIIJ.clear();
            this.LJIIJ.putAll(this.LJIIIZ);
        }
    }

    public final void LJIIL() {
        BaseMultiLinkWindowManager baseMultiLinkWindowManager;
        WindowListHelper windowListHelper;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        Disposable disposableSubscribe;
        this.LJIIL.clear();
        C0CAV c0cavLJI = C309840ByV.LJI();
        if ((c0cavLJI instanceof BaseMultiLinkWindowManager) && (baseMultiLinkWindowManager = (BaseMultiLinkWindowManager) c0cavLJI) != null && (windowListHelper = baseMultiLinkWindowManager.q) != null && (behaviorSubject = windowListHelper.LJ) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 261), 108))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIL);
        }
        C667860Q1l c667860Q1l = C667860Q1l.LIZ;
        if (c667860Q1l.getValue().longValue() > 0) {
            Disposable disposable = this.LJIIJJI;
            if (disposable != null) {
                disposable.dispose();
            }
            Long value = c667860Q1l.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            Disposable disposableSubscribe2 = Observable.interval(0L, value.longValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 264), 108));
            RxUtilKt.LIZIZ(disposableSubscribe2, this.LJIIL);
            this.LJIIJJI = disposableSubscribe2;
        }
    }

    public final void LJII(RecyclerView recyclerView) {
        ViewTreeObserver viewTreeObserver;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJIL);
        }
        this.LJIL = null;
    }

    public final void LJIIIIZZ(RecyclerView recyclerView) {
        ViewTreeObserver viewTreeObserver;
        if (recyclerView != null && (viewTreeObserver = recyclerView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.LJJ);
        }
        this.LJJ = null;
    }

    public final void LJIILLIIL(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZIZ(this.LJIJJ, list)) {
            this.LIZIZ.lambda$put$1("data_multi_lick_dynamic_event_change", new C664430Pv4("avatar_event", null, list, null, null, null, 118));
            this.LJIJJ = list;
        }
    }

    public final void LJIILJJIL(List<? extends AbstractC664820Pvh> list) {
        if (!ListDiffUtils.LIZ(this.LJIJI, list)) {
            this.LJIJI = list;
            LJIJI().Ig(new C664430Pv4("fanticket", null, list, null, null, null, 118), false);
        }
    }

    public final boolean LJI(List<? extends AbstractC664820Pvh> list) {
        String idString;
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
                    boolean zLIZ = C0C3A.LIZ(c664550PvG.LJIIJ, null);
                    if (!Intrinsics.areEqual(this.LJJIII.get(idString), Boolean.valueOf(zLIZ))) {
                        this.LJJIII.put(idString, Boolean.valueOf(zLIZ));
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public final RecyclerView LJIIJ(boolean z) {
        C0CAV c0cavLJJIJIIJI;
        C0CAV c0cavLJJIJIIJI2;
        C0CAV c0cavCommonWindowManager;
        C0CAV c0cavCommonWindowManager2;
        if (z) {
            if (LIZIZ()) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ != null && (c0cavCommonWindowManager2 = interfaceC309820ByTLIZ.commonWindowManager()) != null) {
                    return c0cavCommonWindowManager2.getMicSeatRecyclerView();
                }
                return null;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null && (c0cavCommonWindowManager = iVoiceChatGuestServiceLIZ.commonWindowManager()) != null) {
                return c0cavCommonWindowManager.getMicSeatRecyclerView();
            }
            return null;
        }
        if (LIZIZ()) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null && (c0cavLJJIJIIJI2 = interfaceC309910BycLIZ.LJJIJIIJI()) != null) {
                return c0cavLJJIJIIJI2.getMicSeatRecyclerView();
            }
            return null;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null && (c0cavLJJIJIIJI = interfaceC309940ByfLIZ.LJJIJIIJI()) != null) {
            return c0cavLJJIJIIJI.getMicSeatRecyclerView();
        }
        return null;
    }

    public final void LJIIJJI(C666850Pyy c666850Pyy) {
        C307980BvV c307980BvV;
        if (c666850Pyy.LIZIZ == SeatUpdateType.UPDATE_BY_UID) {
            List<C665270PwQ> list = c666850Pyy.LIZJ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof C665260PwP) {
                    arrayList.add(obj);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            List<C665270PwQ> list2 = c666850Pyy.LIZJ;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof C664810Pvg) {
                    arrayList2.add(obj2);
                }
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (!mutableList.isEmpty()) {
                C666850Pyy c666850Pyy2 = new C666850Pyy(c666850Pyy.LIZ, c666850Pyy.LIZIZ, mutableList);
                this.LJI = c666850Pyy2;
                C307980BvV c307980BvV2 = C311230C1u.LIZ;
                if (c307980BvV2 != null) {
                    c307980BvV2.LJLLL(C666530PyS.LIZIZ, c666850Pyy2);
                }
            }
            if ((!mutableList2.isEmpty()) && (c307980BvV = C311230C1u.LIZ) != null) {
                c307980BvV.LJLLL(C666530PyS.LIZIZ, new C666850Pyy(c666850Pyy.LIZ, c666850Pyy.LIZIZ, mutableList2));
            }
        }
    }

    public final void LJIILL(List<? extends AbstractC664820Pvh> list) {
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
        boolean zLJI = LJI(arrayList);
        if (ListDiffUtils.LIZLLL(this.LJIILJJIL, arrayList) && !zLJI) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same guest list return");
        } else {
            this.LJIILJJIL = arrayList;
            if (!C667910Q1q.LIZ.getValue().booleanValue() || z) {
                LJIJI().Ig(new C664430Pv4("guest_list", null, list, null, null, null, 118), false);
            }
        }
        boolean zLJI2 = LJI(list);
        if (ListDiffUtils.LIZLLL(this.LJIILL, list) && !zLJI2) {
            ALogger.d("BaseMultiLinkWindowManager", "windowListObservable change same seat list return");
            return;
        }
        this.LJIILL = list;
        if (C668340Q3h.LIZ(null, 3)) {
            return;
        }
        LJIJI().Ig(new C664430Pv4("seat", null, list, null, null, null, 118), false);
    }

    public final void LJIIZILJ(List<? extends AbstractC664820Pvh> list) {
        String value;
        boolean zBooleanValue;
        int iIntValue;
        int iIntValue2;
        boolean zBooleanValue2;
        int iIntValue3;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl12;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ == null || (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = "";
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        int i = 0;
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtKl12 = interactiveSongContextLIZIZ2.kl1()) != null) {
            zBooleanValue = interfaceC1162204ZtKl12.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        List<? extends AbstractC664820Pvh> list2 = this.LJIILLIIL;
        int i2 = this.LJIIZILJ;
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (!ListDiffUtils.LIZJ(i2, iIntValue, list2, list) || !Intrinsics.areEqual(this.LJJII, value) || this.LJIJ != zBooleanValue) {
            this.LJIILLIIL = list;
            this.LJJII = value;
            Integer numLJI2 = C309430Bxq.LJI();
            if (numLJI2 != null) {
                iIntValue2 = numLJI2.intValue();
            } else {
                iIntValue2 = 0;
            }
            this.LJIIZILJ = iIntValue2;
            InteractiveSongContext interactiveSongContextLIZIZ3 = C0CID.LIZIZ();
            if (interactiveSongContextLIZIZ3 != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ3.kl1()) != null) {
                zBooleanValue2 = interfaceC1162204ZtKl1.getValue().booleanValue();
            } else {
                zBooleanValue2 = false;
            }
            this.LJIJ = zBooleanValue2;
            Integer numLJI3 = C309430Bxq.LJI();
            if (numLJI3 != null) {
                iIntValue3 = numLJI3.intValue();
            } else {
                iIntValue3 = 0;
            }
            LJIJI().Ig(new C664430Pv4("order_sing_visual", new C664440Pv5(i, iIntValue3, null, 61), list, null, null, null, 116), false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ec  */
    /* JADX WARN: Type inference failed for: r0v121, types: [X.0BvO] */
    /* JADX WARN: Type inference failed for: r0v90, types: [X.0BvL] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.bytedance.ies.sdk.widgets.KVData r15) {
        /*
            Method dump skipped, instructions count: 1112
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler.LJIILIIL(com.bytedance.ies.sdk.widgets.KVData):void");
    }

    public final void LJIJJ(C668030Q2c updateStatus, C0C3W updateCallback) {
        Object value;
        String strLIZ;
        MultiSceneEnterRoomStatisticsUtils multiSceneEnterRoomStatisticsUtils;
        C0CAV c0cavLJ;
        BaseMultiLinkWindowManager baseMultiLinkWindowManager;
        C667900Q1p c667900Q1p;
        InterfaceC1702406ep<C665950PxW> interfaceC1702406epAl1;
        C665950PxW value2;
        InterfaceC1702406ep<C665950PxW> interfaceC1702406epAl12;
        C665950PxW value3;
        List<C665270PwQ> list;
        C0CHZ c0chzLIZIZ;
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(updateStatus, "updateStatus");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        JsonObject jsonObject = updateStatus.LIZLLL;
        if (jsonObject == null) {
            return;
        }
        switch (C0Q2K.LIZ[updateStatus.LIZIZ.ordinal()]) {
            case 1:
                C666850Pyy c666850PyyLIZIZ = C667940Q1t.LIZIZ(updateStatus.LIZLLL, updateStatus.LIZJ);
                if (c666850PyyLIZIZ != null) {
                    if (c666850PyyLIZIZ.LIZIZ == SeatUpdateType.UPDATE_BY_UID && (list = c666850PyyLIZIZ.LIZJ) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            if (obj instanceof C664810Pvg) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C665270PwQ c665270PwQ = (C665270PwQ) it.next();
                            String str = this.LJ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("记录随机数据");
                            sb.append(c665270PwQ.LIZJ());
                            sb.append("---");
                            sb.append(c665270PwQ);
                            ALogger.w(str, StringBuilderCache.release(sb));
                            if (this.LJFF == null) {
                                this.LJFF = new HashMap<>();
                                if (C0C8O.e != null && (c0chzLIZIZ = C0C8P.LIZIZ()) != null && (behaviorSubject = c0chzLIZIZ.LJI) != null && (disposableSubscribe = behaviorSubject.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 290), 108))) != null) {
                                    this.LIZJ.add(disposableSubscribe);
                                }
                            }
                            HashMap<String, C665270PwQ> map = this.LJFF;
                            if (map != null) {
                                map.put(c665270PwQ.LIZJ(), c665270PwQ);
                            }
                        }
                    }
                    if (LIZ().isLiveTypeAudio()) {
                        C0C8O.e.getClass();
                        C0C8O c0c8oLIZ = C0C8P.LIZ();
                        if (c0c8oLIZ != null && (interfaceC1702406epAl12 = c0c8oLIZ.al1()) != null && (value3 = interfaceC1702406epAl12.getValue()) != null) {
                            value3.LJFF(c666850PyyLIZIZ);
                        }
                        LJIIJJI(c666850PyyLIZIZ);
                        break;
                    } else {
                        C0C8O.e.getClass();
                        C0C8O c0c8oLIZ2 = C0C8P.LIZ();
                        if (c0c8oLIZ2 != null && (interfaceC1702406epAl1 = c0c8oLIZ2.al1()) != null && (value2 = interfaceC1702406epAl1.getValue()) != null) {
                            value2.LJFF(c666850PyyLIZIZ);
                        }
                        LJIIJJI(c666850PyyLIZIZ);
                        break;
                    }
                } else {
                    return;
                }
                break;
            case 2:
                Object objFromJson = GsonProtectorUtils.fromJson(C0E5W.LIZJ, (JsonElement) updateStatus.LIZLLL, (Class<Object>) C665880PxP.class);
                C307980BvV c307980BvV = C311230C1u.LIZ;
                if (c307980BvV != null) {
                    c307980BvV.LJLLL(C666440PyJ.LIZIZ, objFromJson);
                    break;
                }
                break;
            case 3:
                if (!C0C5I.LIZ.getValue().booleanValue()) {
                    C667070PzK c667070PzKLJFF = C667940Q1t.LJFF(jsonObject);
                    String str2 = this.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UPDATE_LAYOUT_CONFIG updateConfigObject=");
                    sb2.append(c667070PzKLJFF);
                    ALogger.i(str2, StringBuilderCache.release(sb2));
                    if (c667070PzKLJFF != null) {
                        UpdateLayoutType updateLayoutType = c667070PzKLJFF.LIZ;
                        if (updateLayoutType == UpdateLayoutType.UPDATE) {
                            C307980BvV c307980BvV2 = C311230C1u.LIZ;
                            if (c307980BvV2 != null) {
                                c307980BvV2.LJZ(c667070PzKLJFF, "dynamicLayoutConfig");
                            }
                            Integer numLJI = C309430Bxq.LJI();
                            if (numLJI != null) {
                                int iIntValue = numLJI.intValue();
                                C667990Q1y.h.getClass();
                                C667990Q1y c667990Q1yLIZ = C668000Q1z.LIZ(null);
                                if (c667990Q1yLIZ != null) {
                                    c667990Q1yLIZ.e = new C667900Q1p(C309430Bxq.LJ(), iIntValue);
                                }
                            }
                            ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(c667070PzKLJFF.LIZJ));
                            C0CDX c0cdx = C0CDX.LIZIZ;
                            C313840CBv c313840CBv = new C313840CBv(new C0CCI(C309430Bxq.LJ(), c667070PzKLJFF.LIZIZ), arrayListArrayListOf);
                            C307980BvV c307980BvV3 = C311230C1u.LIZ;
                            if (c307980BvV3 != null) {
                                c307980BvV3.LJLLL(c0cdx, c313840CBv);
                                break;
                            }
                        } else if (updateLayoutType == UpdateLayoutType.RESET) {
                            C307980BvV c307980BvV4 = C311230C1u.LIZ;
                            if (c307980BvV4 != null) {
                                c307980BvV4.LJZ(null, "dynamicLayoutConfig");
                            }
                            C667990Q1y.h.getClass();
                            C667990Q1y c667990Q1yLIZ2 = C668000Q1z.LIZ(null);
                            if (c667990Q1yLIZ2 != null && (c667900Q1p = c667990Q1yLIZ2.e) != null) {
                                C0CDX c0cdx2 = C0CDX.LIZIZ;
                                C313840CBv c313840CBv2 = new C313840CBv(new C0CCI(c667900Q1p.LIZ, c667900Q1p.LIZIZ), null);
                                C307980BvV c307980BvV5 = C311230C1u.LIZ;
                                if (c307980BvV5 != null) {
                                    c307980BvV5.LJLLL(c0cdx2, c313840CBv2);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 4:
                if (!C0C5I.LIZ.getValue().booleanValue()) {
                    Map<String, LayoutConfigModel> mapLJI = C667940Q1t.LJI(jsonObject);
                    ((LinkedHashMap) this.LJII).clear();
                    this.LJII.putAll(mapLJI);
                    C666420PyH c666420PyH = C666420PyH.LIZIZ;
                    C667930Q1s c667930Q1s = new C667930Q1s();
                    C307980BvV c307980BvV6 = C311230C1u.LIZ;
                    if (c307980BvV6 != null) {
                        c307980BvV6.LJLLL(c666420PyH, c667930Q1s);
                    }
                    RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                    break;
                }
                break;
            case 5:
                if (C0C5I.LIZ.getValue().booleanValue()) {
                    Map<Integer, List<Integer>> mapLJIIIIZZ = C667940Q1t.LJIIIIZZ(jsonObject);
                    String str3 = this.LJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("dynamicUpdateUIFeature, current ui_layout: ");
                    sb3.append(C309430Bxq.LJI());
                    sb3.append(" offset_config: ");
                    sb3.append(mapLJIIIIZZ.get(C309430Bxq.LJI()));
                    ALogger.d(str3, StringBuilderCache.release(sb3));
                    ((LinkedHashMap) this.LJIIIIZZ).clear();
                    this.LJIIIIZZ.putAll(mapLJIIIIZZ);
                    C666420PyH c666420PyH2 = C666420PyH.LIZIZ;
                    C667930Q1s c667930Q1s2 = new C667930Q1s();
                    C307980BvV c307980BvV7 = C311230C1u.LIZ;
                    if (c307980BvV7 != null) {
                        c307980BvV7.LJLLL(c666420PyH2, c667930Q1s2);
                    }
                    RxBus.LIZJ().LIZ(new InteractPlayViewRefreshEvent());
                    break;
                }
                break;
            case 6:
                if (C309840ByV.LJFF() != null) {
                    c0cavLJ = C309840ByV.LJFF();
                } else {
                    c0cavLJ = C309840ByV.LJ();
                }
                if ((c0cavLJ instanceof BaseMultiLinkWindowManager) && (baseMultiLinkWindowManager = (BaseMultiLinkWindowManager) c0cavLJ) != null) {
                    baseMultiLinkWindowManager.LJIILL(updateStatus);
                    break;
                }
                break;
            case 7:
                try {
                    String str4 = this.LJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("ITEM_LOAD_DURATION ");
                    sb4.append(updateStatus.LIZLLL);
                    ALogger.i(str4, StringBuilderCache.release(sb4));
                    C0Q4C c0q4c = (C0Q4C) new GsonBuilder().create().fromJson((JsonElement) updateStatus.LIZLLL, C0Q4C.class);
                    InterfaceC1162704Zy<Object> interfaceC1162704ZyLJIIJ = C309360Bxj.LJFF().LJIIJ();
                    if (interfaceC1162704ZyLJIIJ != null) {
                        value = interfaceC1162704ZyLJIIJ.getValue();
                    } else {
                        value = null;
                    }
                    if ((value instanceof MultiSceneEnterRoomStatisticsUtils) && (multiSceneEnterRoomStatisticsUtils = (MultiSceneEnterRoomStatisticsUtils) value) != null) {
                        Intrinsics.checkNotNull(c0q4c);
                        multiSceneEnterRoomStatisticsUtils.handleDynamicViewLoadDuration(c0q4c);
                    }
                    InterfaceC667920Q1r interfaceC667920Q1rLIZLLL = C309840ByV.LIZLLL();
                    if (interfaceC667920Q1rLIZLLL != null) {
                        interfaceC667920Q1rLIZLLL.LIZ(c0q4c);
                    }
                    if (c0q4c == null) {
                        c0q4c = null;
                    }
                    boolean z = C668340Q3h.LIZ;
                    Integer numValueOf = Integer.valueOf(this.LJIILIIL);
                    IRoom value4 = null;
                    InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                    if (room != null) {
                        value4 = room.getValue();
                    }
                    if (C668340Q3h.LJIIIIZZ(numValueOf, 0, value4)) {
                        if (c0q4c == null) {
                            strLIZ = null;
                        } else {
                            strLIZ = c0q4c.LIZ();
                        }
                        if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_GUEST_SEAT_LIST.getValue())) {
                            DataCenter dataCenter = this.LIZIZ;
                            Boolean bool = Boolean.TRUE;
                            dataCenter.lambda$put$1("cmd_multi_enter_room_remove_view_mock", bool);
                            if (C0C5I.LIZ.getValue().booleanValue()) {
                                this.LIZIZ.lambda$put$1("cmd_multi_enter_room_lynx_micseat_remove_view_mock", bool);
                            }
                            this.LIZIZ.lambda$put$1("cmd_voice_chat_room_show_background", new C666920Pz5("observeWindowDraw_immediately"));
                            this.LJIIJ.clear();
                            LJIJ();
                            break;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.dyn.ha.MicSeatDynamicHandler", "dyhlodu", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e(this.LJ, "dynamicHandleLoadDuration gson failed!", e);
                    C312020C4v.LIZIZ(updateCallback, "dynamicHandleLoadDuration gson failed!");
                    break;
                }
                break;
        }
        LJ(updateCallback, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Q1n] */
    public MicSeatDynamicHandler(Context context, DataCenter dataCenter, InterfaceC314510CEk service) {
        super(context, dataCenter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZLLL = service;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MicSeatDynamicHandler-");
        sb.append("room");
        this.LJ = StringBuilderCache.release(sb);
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = new HashMap<>();
        this.LJIIJ = new HashMap<>();
        this.LJIIL = new CompositeDisposable();
        this.LJIJJLI = new CompositeDisposable();
        this.LJJI = new AObjectS72S0200000_15(this, dataCenter, 2);
        this.LJJIFFI = new InterfaceC1698806eF() { // from class: X.0Q1n
            /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
            @Override // X.InterfaceC1698806eF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Integer r6 = (java.lang.Integer) r6
                    com.google.gson.JsonObject r4 = new com.google.gson.JsonObject
                    r4.<init>()
                    r3 = 0
                    r2 = 2
                    if (r6 == 0) goto L35
                    int r1 = r6.intValue()
                    r0 = 1
                    if (r1 == r0) goto L19
                    int r0 = r6.intValue()
                    if (r0 != r2) goto L35
                    r2 = 4
                L19:
                    java.lang.String r1 = "linkmic_audience_status"
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
                    r4.addProperty(r1, r0)
                    java.lang.String r1 = "is_audience"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r4.addProperty(r1, r0)
                    com.bytedance.android.live.liveinteract.plantform.dynamicframe.handler.MicSeatDynamicHandler r0 = r5.a
                    X.0CEk r2 = r0.LIZLLL
                    java.lang.String r1 = "root"
                    java.lang.String r0 = "self_apply_type"
                    r2.X3(r1, r4, r0, r3)
                    return
                L35:
                    r2 = 0
                    goto L19
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C667880Q1n.onChanged(java.lang.Object):void");
            }
        };
        this.LJJII = "";
        this.LJJIII = new HashMap<>();
    }
}
