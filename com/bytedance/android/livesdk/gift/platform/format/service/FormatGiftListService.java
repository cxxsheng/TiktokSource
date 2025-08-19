package com.bytedance.android.livesdk.gift.platform.format.service;

import X.AbstractC1639400sed;
import X.C07VH;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1639390sec;
import X.C1640740sgn;
import X.C1643180skj;
import X.C1643570slM;
import X.C1650630swk;
import X.C17HY;
import X.InterfaceC1487320ohL;
import X.InterfaceC1648460stF;
import Y.AConsumerS119S0100000_32;
import android.os.SystemClock;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel$mSyncGiftListCallback$1;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatGiftListService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes27.dex */
public final class FormatGiftListService implements C07VH {
    public final GiftScope a;
    public final InterfaceC1487320ohL b;
    public final Lazy c;
    public final List<IGiftPage> d;
    public final CompositeDisposable e;
    public final Gson f;
    public boolean g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.dispose();
        this.e.clear();
    }

    public final void LIZ(AbstractC1639400sed abstractC1639400sed) {
        if (((ArrayList) this.d).isEmpty()) {
            if (this.g) {
                abstractC1639400sed.LIZIZ(this.d);
                return;
            } else {
                this.g = true;
                this.e.add(Single.create(new SingleOnSubscribe() { // from class: X.0sJs
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<C1643570slM> e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        this.LIZ.getClass();
                        try {
                            C1643570slM c1643570slM = (C1643570slM) this.LIZ.f.fromJson((String) new PluginProperty("format_gift_list_response", "").LIZ(), C1643570slM.class);
                            if (c1643570slM != null) {
                                e.onSuccess(c1643570slM);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.for.se.FormatGiftListService$loadLocalFormatGiftList$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, abstractC1639400sed, 137), 244), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, abstractC1639400sed, 138), 244)));
                return;
            }
        }
        abstractC1639400sed.LIZIZ(this.d);
    }

    public FormatGiftListService(GiftScope scope, InterfaceC1487320ohL revRoomService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        this.a = scope;
        this.b = revRoomService;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(174));
        this.d = new ArrayList();
        this.e = new CompositeDisposable();
        this.f = GsonHelper.get();
    }

    public final void LIZIZ(int i, final FormatGiftListViewModel$mSyncGiftListCallback$1 formatGiftListViewModel$mSyncGiftListCallback$1) {
        Pair<String, String> pairBuildBDNetworkTag;
        long toUserId;
        if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
            return;
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        Object objLJFF = null;
        if (((Boolean) this.c.getValue()).booleanValue()) {
            pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.format.service.FormatGiftListService$generateHeaderTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            });
        } else {
            pairBuildBDNetworkTag = null;
        }
        try {
            GiftScope giftScopeLIZ = C1650630swk.LIZ();
            if (giftScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZ, InterfaceC1648460stF.class);
            }
            InterfaceC1648460stF interfaceC1648460stF = (InterfaceC1648460stF) objLJFF;
            if (interfaceC1648460stF != null) {
                toUserId = interfaceC1648460stF.getToUserId();
            } else {
                toUserId = 0;
            }
            C17HY c17hy = C17HY.LIZ;
            C1643180skj c1643180skj = new C1643180skj();
            c17hy.getClass();
            C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
            Long l = 0L;
            c1635670sYc.LIZ("room_id", l.toString());
            Long l2 = 0L;
            c1635670sYc.LIZ("to_room_id", l2.toString());
            Integer num = 4096;
            c1635670sYc.LIZ("gift_scene", num.toString());
            c1635670sYc.LIZ("to_user_id", Long.valueOf(toUserId).toString());
            c1635670sYc.LIZ("anchor_id", Long.valueOf(toUserId).toString());
            c1635670sYc.LIZ("fetch_giftlist_from", Integer.valueOf(i).toString());
            if (pairBuildBDNetworkTag != null) {
                C1639390sec c1639390sec = new C1639390sec(c1643180skj.LIZ);
                Object first = pairBuildBDNetworkTag.first;
                Intrinsics.checkNotNullExpressionValue(first, "first");
                Object second = pairBuildBDNetworkTag.second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                c1639390sec.LIZ((String) first, (String) second);
            }
            Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/list/", TypesJVMKt.getJavaType(Reflection.typeOf(C1643570slM.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
            if (observableLJJIZ != null) {
                GiftManagerKt.LIZ.getClass();
                final int i2 = 4096;
                this.e.add(observableLJJIZ.compose(GiftManagerKt.LJJIIZ(false)).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<ExtraResponse<C1643570slM, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.format.service.FormatGiftListService$syncFormatGiftList$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<C1643570slM, Extra> extraResponse) throws Throwable {
                        final C1643570slM c1643570slM;
                        List<IGiftPage> list;
                        List<IGiftPage> list2;
                        ExtraResponse<C1643570slM, Extra> extraResponse2 = extraResponse;
                        final FormatGiftListService formatGiftListService = this.this$0;
                        if (extraResponse2 != null) {
                            c1643570slM = extraResponse2.LIZJ;
                        } else {
                            c1643570slM = null;
                        }
                        int i3 = i2;
                        final AbstractC1639400sed abstractC1639400sed = formatGiftListViewModel$mSyncGiftListCallback$1;
                        formatGiftListService.getClass();
                        if (c1643570slM != null && (list = c1643570slM.LIZJ) != null && list.size() != 0) {
                            ((ArrayList) formatGiftListService.d).clear();
                            if (c1643570slM != null && (list2 = c1643570slM.LIZJ) != null) {
                                ((ArrayList) formatGiftListService.d).addAll(list2);
                            }
                            Single.create(new SingleOnSubscribe() { // from class: X.0sea
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<Object> singleEmitter) {
                                    AbstractC1639400sed abstractC1639400sed2 = abstractC1639400sed;
                                    if (abstractC1639400sed2 != null) {
                                        abstractC1639400sed2.LIZIZ(formatGiftListService.d);
                                    }
                                }
                            }).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver());
                            Single.create(new SingleOnSubscribe() { // from class: X.0sJt
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter<Object> singleEmitter) {
                                    C1643570slM c1643570slM2 = c1643570slM;
                                    if (c1643570slM2 != null) {
                                        FormatGiftListService formatGiftListService2 = formatGiftListService;
                                        formatGiftListService2.getClass();
                                        C289910BHu.LJ(new PluginProperty("format_gift_list_response", ""), GsonProtectorUtils.toJson(formatGiftListService2.f, c1643570slM2));
                                    }
                                }
                            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                        } else {
                            C1640740sgn.LIZ.LJ(0, i3, "response.data is empty");
                        }
                        C1640740sgn.LJFF(i2, SystemClock.uptimeMillis() - jUptimeMillis);
                        return Unit.INSTANCE;
                    }
                }, 244), new AConsumerS119S0100000_32((Function1) AFLambdaS377S0000000_19.get$arr$(86), 244)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.for.se.FormatGiftListService", "syncFormatGiftList", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
