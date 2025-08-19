package com.bytedance.android.livesdk.gift.fastgift;

import X.C0E5W;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1429760nCV;
import X.C1484260ocP;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1643310skw;
import X.C1643740sld;
import X.C1644020sm5;
import X.C1644030sm6;
import X.C1644050sm8;
import X.C1644110smE;
import X.C1644150smI;
import X.C1644200smN;
import X.C1644440sml;
import X.C1644670sn8;
import X.C1647920ssN;
import X.C1649350sug;
import X.C20936016pX;
import X.C21163017l3;
import X.C21223317um;
import X.C2481609hD;
import X.C658270Pl8;
import X.C946800adX;
import X.InterfaceC1162304Zu;
import X.InterfaceC15980067j;
import X.InterfaceC1640520sgR;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1644400smh;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class FastGiftViewModel extends ViewModel {
    public final Lazy A;
    public IRoom a;
    public boolean b;
    public final MutableLiveData<IGift> c = new MutableLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(495));
    public final MutableLiveData<Integer> h;
    public final MutableLiveData<Boolean> i;
    public final MutableLiveData<Boolean> j;
    public GiftTransaction k;
    public IGift l;

    /* renamed from: m, reason: collision with root package name */
    public C1644050sm8 f6455m;
    public final C1644440sml n;
    public final BehaviorSubject<Boolean> o;
    public final CompositeDisposable p;
    public final CompositeDisposable q;
    public final CompositeDisposable r;
    public InterfaceC1641580si9 s;

    /* renamed from: t, reason: collision with root package name */
    public C1644050sm8 f6456t;
    public long u;
    public String v;
    public int w;
    public String x;
    public String y;
    public final Lazy z;

    public final boolean el1() {
        return ((Boolean) this.z.getValue()).booleanValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.p.dispose();
        this.q.dispose();
        super.onCleared();
    }

    public final boolean Zk1() {
        IRoomAuthStatus roomAuthStatus;
        IRoom iRoom = this.a;
        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null) {
            return roomAuthStatus.isEnableGift();
        }
        return false;
    }

    public final long bl1() {
        if (il1()) {
            GiftManagerKt.LIZ.getClass();
            return GiftManagerKt.LJIILJJIL();
        }
        IGift iGiftAl1 = al1();
        if (iGiftAl1 != null) {
            return iGiftAl1.getId();
        }
        return 0L;
    }

    public final int dl1() {
        int i = this.w;
        if (i != 0) {
            return i;
        }
        if (C21163017l3.LIZ(C21163017l3.LIZIZ()).LJJIIJZLJL()) {
            return 1;
        }
        return 2;
    }

    public static String fl1() {
        String strE30;
        if (C1644110smE.LIZ().LIZ()) {
            return "All";
        }
        int[] iArrLIZJ = C1644110smE.LIZ().LIZJ();
        if (iArrLIZJ.length > 0) {
            int i = iArrLIZJ[0];
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1644400smh interfaceC1644400smh = (InterfaceC1644400smh) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1644400smh.class);
            if (interfaceC1644400smh != null && (strE30 = interfaceC1644400smh.e30(i)) != null) {
                return strE30;
            }
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashSet<String> cl1() {
        if (el1()) {
            return (HashSet) C1649350sug.LIZLLL.getValue(null, C1649350sug.LIZ[2]);
        }
        return (HashSet) C1649350sug.LJ.getValue(null, C1649350sug.LIZ[3]);
    }

    public final void hl1() {
        if (this.s == null) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1641580si9 interfaceC1641580si9 = (InterfaceC1641580si9) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641580si9.class);
            if (interfaceC1641580si9 != null) {
                C2481609hD.LIZIZ.getClass();
                Disposable disposableSubscribe = interfaceC1641580si9.i91(C2481609hD.LJJIZ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new FastGiftViewModel$initMessageObserver$1$1(this), 181));
                if (disposableSubscribe != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.r);
                }
            } else {
                interfaceC1641580si9 = null;
            }
            this.s = interfaceC1641580si9;
        }
    }

    public final boolean il1() {
        GiftManagerKt.LIZ.getClass();
        C1643310skw c1643310skw = (C1643310skw) C1486800ogV.LIZ(C1643310skw.class);
        if (!GiftUtilsKt.LJIJJLI()) {
            C1644150smI c1644150smILJIIIZ = c1643310skw.LJIIIZ();
            if (c1644150smILJIIIZ != null && c1644150smILJIIIZ.LJFF > 0) {
                return true;
            }
            return false;
        }
        C1644150smI c1644150smILJIL = GiftManagerKt.LJIL();
        if (c1644150smILJIL != null && c1644150smILJIL.LJFF > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void gl1() {
        HashSet<String> hashSetCl1 = cl1();
        if (el1()) {
            hashSetCl1.clear();
        }
        hashSetCl1.add(this.y);
        if (el1()) {
            KProperty<Object>[] kPropertyArr = C1649350sug.LIZ;
            C1649350sug.LIZLLL.setValue(null, C1649350sug.LIZ[2], hashSetCl1);
        } else {
            KProperty<Object>[] kPropertyArr2 = C1649350sug.LIZ;
            C1649350sug.LJ.setValue(null, C1649350sug.LIZ[3], hashSetCl1);
        }
        Preference preference = C1649350sug.LIZJ;
        KProperty<?>[] kPropertyArr3 = C1649350sug.LIZ;
        HashMap map = (HashMap) preference.getValue(null, kPropertyArr3[1]);
        map.put(fl1(), C946800adX.LIZ.format(new Date()));
        preference.setValue(null, kPropertyArr3[1], map);
    }

    public FastGiftViewModel() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.h = mutableLiveData;
        this.i = new MutableLiveData<>();
        Boolean bool = Boolean.FALSE;
        this.j = new MutableLiveData<>(bool);
        this.n = new C1644440sml(null, null, 7);
        BehaviorSubject<Boolean> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(bool);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.o = behaviorSubjectCreateDefault;
        this.p = new CompositeDisposable();
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.q = compositeDisposable;
        this.r = new CompositeDisposable();
        this.v = "";
        this.x = "";
        this.y = "";
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(120));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(119));
        if (WidgetFrameworkOptHelper.LIZJ()) {
            compositeDisposable.add(RxBus.LIZJ().LIZ.ofType(C1643740sld.class).observeOn(RxUtil.LIZ).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 278), 181)));
        } else {
            kl1(C1643740sld.class);
        }
        kl1(C1647920ssN.class);
        kl1(C1429760nCV.class);
        mutableLiveData.setValue(0);
        hl1();
    }

    public final IGift al1() {
        List<IToolbarComponentData> toolbarDataList;
        Object next;
        JsonObject asJsonObject;
        IGift iGiftLJIIL = GiftManagerKt.LJIIL();
        if (iGiftLJIIL == null) {
            if (C1644030sm6.LIZIZ()) {
                iGiftLJIIL = this.l;
                if (iGiftLJIIL == null) {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (toolbarDataList = interfaceC1642330sjM.getToolbarDataList()) != null) {
                        Iterator<T> it = toolbarDataList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((IToolbarComponentData) next).getId() == 29) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IToolbarComponentData iToolbarComponentData = (IToolbarComponentData) next;
                        if (iToolbarComponentData != null) {
                            try {
                                JsonElement jsonElement = C0E5W.LIZLLL.parse(iToolbarComponentData.getExtraData());
                                if (jsonElement != null) {
                                    asJsonObject = jsonElement.getAsJsonObject();
                                } else {
                                    asJsonObject = null;
                                }
                                IGift iGift = (IGift) GsonHelper.get().fromJson((JsonElement) asJsonObject, IGift.class);
                                this.l = iGift;
                                if (iGift != null) {
                                    iGift.enableImageFormatOpt(((Boolean) this.A.getValue()).booleanValue());
                                }
                                GiftManagerKt giftManagerKt = GiftManagerKt.LIZ;
                                IGift iGift2 = this.l;
                                giftManagerKt.getClass();
                                ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LLZLLIL(iGift2);
                                GiftManagerKt.LJJIII = iGift2;
                                return this.l;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.fas2.fas6", "gfas1gimodfex", "java/lang/Throwable", ProfileManager.VERSION);
                                C21223317um.LIZIZ("FastGiftViewModel", "Error parsing json", th);
                            }
                        }
                    }
                }
            }
            return null;
        }
        return iGiftLJIIL;
    }

    public final void onRechargeDialogPaySuccessEvent(C1647920ssN c1647920ssN) {
        this.w = 2;
    }

    public final <T> void kl1(Class<T> cls) {
        this.q.add(RxBus.LIZJ().LIZIZ(cls).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 279), 181)));
    }

    public final void jl1(C1644050sm8 c1644050sm8) {
        long j;
        Object objCreateFailure;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str = c1644050sm8.LIZIZ;
        Long lValueOf = null;
        if (str != null && str.length() > 0 && Long.parseLong(str) > 0) {
            j = Long.parseLong(str);
        } else {
            j = 1;
        }
        try {
            c1644050sm8.LIZLLL = (C1644200smN) GsonHelper.get().fromJson(c1644050sm8.LIZJ, C1644200smN.class);
            IGift iGift = (IGift) GsonHelper.get().fromJson(c1644050sm8.LIZ, IGift.class);
            if (iGift != null) {
                lValueOf = Long.valueOf(iGift.getId());
            }
            c1644050sm8.LJFF = lValueOf;
            c1644050sm8.LJ = iGift;
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.fas2.to.fas17", "con32", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("processFastTaskGiftModel onFailure  ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            C1484260ocP.LIZIZ("FastGiftViewModel", StringBuilderCache.release(sb), false);
        }
        this.f6455m = c1644050sm8;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.g1.LIZ(giftContextLIZIZ, GiftContext.p2[65])) != null) {
            interfaceC1162304Zu.setValue(this.f6455m);
        }
        this.r.add(Single.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 277), 181)));
    }

    public final void onOpenPopupGiftDialogEvent(C1429760nCV c1429760nCV) {
        boolean z;
        String str;
        this.x = c1429760nCV.LIZ;
        if (dl1() == 2) {
            z = true;
        } else {
            z = false;
        }
        GiftManagerKt.LIZ.getClass();
        long jLJIILJJIL = GiftManagerKt.LJIILJJIL();
        String clickSource = c1429760nCV.LIZ;
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        HashMap map = new HashMap();
        map.put("gift_id", String.valueOf(jLJIILJJIL));
        map.put("click_source", clickSource);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_charged", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_norecharge_gift_guide_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            ((LiveData) this.g.getValue()).setValue(Boolean.TRUE);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ll1(java.lang.Boolean r57) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.fastgift.FastGiftViewModel.ll1(java.lang.Boolean):void");
    }

    public final void onUpdateFastGiftEvent(C1643740sld c1643740sld) {
        IRoom iRoom;
        IMainRoom iMainRoom;
        Map<String, String> anchorAbMap;
        String str = null;
        if (C1644030sm6.LIZIZ() && ((Boolean) C1644110smE.LJ.getValue(null, C1644110smE.LIZ[3])).booleanValue()) {
            if (C1644030sm6.LIZIZ() && ((Boolean) C1644020sm5.LJIIIIZZ.getValue(null, C1644020sm5.LIZ[7])).booleanValue()) {
                GiftManagerKt.LIZ.getClass();
                if ((GiftManagerKt.LJJIII() && c1643740sld.LIZIZ != 1) || c1643740sld.LIZ == null) {
                    return;
                }
                if (C1644110smE.LIZIZ().LIZJ() && C1644110smE.LIZIZ().LIZIZ() > 0) {
                    GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0smM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.o.onNext(Boolean.TRUE);
                        }
                    }, C1644110smE.LIZIZ().LIZIZ());
                    return;
                } else {
                    this.o.onNext(Boolean.TRUE);
                    return;
                }
            }
            return;
        }
        GiftManagerKt.LIZ.getClass();
        if (GiftManagerKt.LJJIII() && c1643740sld.LIZIZ != 1) {
            return;
        }
        int i = c1643740sld.LIZIZ;
        if (i == 2 || i == 1) {
            this.d.postValue(Boolean.valueOf(c1643740sld.LIZJ));
        }
        this.c.postValue(c1643740sld.LIZ);
        if (c1643740sld.LIZ == null) {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
            return;
        }
        if (!Zk1() && ((iRoom = this.a) == null || !iRoom.isMediaRoom())) {
            IRoom iRoom2 = this.a;
            if (iRoom2 != null && (iMainRoom = (IMainRoom) iRoom2.castToOrNull(IMainRoom.class)) != null && (anchorAbMap = iMainRoom.getAnchorAbMap()) != null) {
                str = anchorAbMap.get("gift_hide_tip");
            }
            if (Intrinsics.areEqual(str, "2")) {
                ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJFF(RevToolbarButton.FastGift);
                return;
            }
        }
        if (C1644110smE.LIZIZ().LIZJ() && C1644110smE.LIZIZ().LIZIZ() > 0) {
            GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.0smC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJ(RevToolbarButton.FastGift);
                }
            }, C1644110smE.LIZIZ().LIZIZ());
        } else {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LJ(RevToolbarButton.FastGift);
        }
    }

    public final void Yk1(IRoom iRoom, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = iRoom;
        Object obj = dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.b = ((Boolean) obj).booleanValue();
    }
}
