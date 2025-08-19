package X;

import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.rowcontract.RowRecyclableWidget;
import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0shJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641060shJ extends RowRecyclableWidget {
    public final boolean a = ((Boolean) C0QED.LJI.getValue(null, C0QED.LIZ[5])).booleanValue();
    public final CompositeDisposable b = new CompositeDisposable();
    public C17MI c;
    public Context d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f2e;
    }

    @Override // com.bytedance.android.live.rowcontract.RowRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 1288;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        ALogger.w("ReusableLynxRankEntrance", "onClear");
        C17MI c17mi = this.c;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.c = null;
    }

    public final void Ig() {
        ALogger.w("ReusableLynxRankEntrance", "releaseCard");
        C17MI c17mi = this.c;
        if (c17mi != null) {
            View view = this.contentView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) view, c17mi.Md());
            c17mi.dispose();
        }
        this.c = null;
        this.d = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C17NE<?> c17neM8;
        ALogger.w("ReusableLynxRankEntrance", "onUnload");
        this.b.clear();
        C17MI c17mi = this.c;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.sendJsEvent("onLiveRoomExit", UtilityKotlinExtentionsKt.json());
        }
        View view = this.contentView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.w("ReusableLynxRankEntrance", "onInit");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if (i != 8 && i != 256) {
            return;
        }
        this.contentView.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if (i != 8 && i != 256) {
            return;
        }
        this.contentView.setVisibility(0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableG31;
        Context context;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoad, widget=");
        sb.append(this);
        ALogger.w("ReusableLynxRankEntrance", StringBuilderCache.release(sb));
        if (this.c != null && (context = this.d) != null && context != this.context) {
            ALogger.w("ReusableLynxRankEntrance", "context changed, release old card");
            Ig();
        }
        AnchorMainPostOptUtils.postAfterAllWidgetLoad("createCard", this.dataCenter, this, new Runnable() { // from class: X.0shK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String string;
                IRoom iRoomK6;
                IRoom iRoomK62;
                final C17MI c17miBD;
                String str;
                C1611220rvB c1611220rvBNm0;
                C1641060shJ c1641060shJ = this.a;
                C17MI c17mi = c1641060shJ.c;
                String ownerUserIdString = null;
                if (c17mi == null) {
                    ALogger.w("ReusableLynxRankEntrance", "card not ready, creating...");
                    ALogger.i("ReusableLynxRankEntrance", "create new Card");
                    ReadOnlyProperty readOnlyProperty = C0QED.LIZLLL;
                    KProperty<?>[] kPropertyArr = C0QED.LIZ;
                    String str2 = (String) readOnlyProperty.getValue(null, kPropertyArr[2]);
                    if (c1641060shJ.context == null) {
                        ALogger.e("ReusableLynxRankEntrance", "context is null");
                    } else if (str2 != null && str2.length() != 0) {
                        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
                        if (interfaceC1638000scN != null && (c1611220rvBNm0 = interfaceC1638000scN.Nm0(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_RANK)) != null && c1611220rvBNm0.LIZ) {
                            ALogger.e("ReusableLynxRankEntrance", "canLoadCard is false");
                        } else {
                            IRevBroadcastService iRevBroadcastService = (IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class);
                            IRevBroadcastService.BroadcastBizKey broadcastBizKey = IRevBroadcastService.BroadcastBizKey.MONITOR_RANK_ENTRANCE_CREATE_CARD;
                            iRevBroadcastService.Qt0(broadcastBizKey);
                            if (c1641060shJ.a) {
                                ReadOnlyProperty readOnlyProperty2 = C0QED.LJ;
                                String str3 = (String) readOnlyProperty2.getValue(null, kPropertyArr[3]);
                                if (str3 != null && str3.length() != 0) {
                                    str = (String) readOnlyProperty2.getValue(null, kPropertyArr[3]);
                                } else {
                                    str = (String) readOnlyProperty.getValue(null, kPropertyArr[2]);
                                }
                                Uri uri = Uri.parse(str);
                                C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                                Context context2 = c1641060shJ.context;
                                Intrinsics.checkNotNullExpressionValue(context2, "context");
                                c17miBD = c17ai.IC0(context2, uri, AFLambdaS390S0000000_32.get$arr$(317));
                            } else {
                                C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
                                Context context3 = c1641060shJ.context;
                                Intrinsics.checkNotNullExpressionValue(context3, "context");
                                c17miBD = c17ai2.bD(context3, Uri.parse(str2), null);
                                if (c17miBD == null) {
                                    ALogger.e("ReusableLynxRankEntrance", "failed to create card");
                                }
                            }
                            Runnable runnable = new Runnable() { // from class: X.0shN
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C17NE<?> c17neM8;
                                    C17MI c17mi2 = c17miBD;
                                    if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                                        c17neM8.load();
                                    }
                                }
                            };
                            if (C1614510s0U.LIZ.getValue().booleanValue()) {
                                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(c1641060shJ.dataCenter), runnable);
                            } else {
                                runnable.run();
                            }
                            c1641060shJ.c = c17miBD;
                            c1641060shJ.d = c1641060shJ.context;
                            if (c17miBD != null) {
                                View viewMd = c17miBD.Md();
                                if (viewMd != null) {
                                    C1638160scd.LIZJ(viewMd, -2);
                                }
                                View viewMd2 = c17miBD.Md();
                                if (viewMd2 != null) {
                                    LayoutParamExtensionsKt.LJIIJ(viewMd2, -1);
                                }
                            }
                            ((IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class)).H91(broadcastBizKey);
                        }
                    } else {
                        ALogger.e("ReusableLynxRankEntrance", "schema is null or empty");
                    }
                    c17mi = c1641060shJ.c;
                    if (c17mi == null) {
                        return;
                    }
                }
                View view = this.a.contentView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ((ViewGroup) view).addView(c17mi.Md());
                C1641060shJ c1641060shJ2 = this.a;
                final C17MI c17mi2 = c1641060shJ2.c;
                if (c17mi2 != null) {
                    C17NE<?> c17neM8 = c17mi2.m8();
                    if (c17neM8 != null) {
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString());
                        C15979067i c15979067i = InterfaceC15980067j.LJJLIL;
                        c15979067i.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM != null && (iRoomK62 = interfaceC1642330sjM.k6()) != null) {
                            string = Long.valueOf(iRoomK62.getRoomId()).toString();
                        } else {
                            string = null;
                        }
                        pairArr[1] = TuplesKt.to("room_id", string);
                        c15979067i.getClass();
                        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                        if (interfaceC1642330sjM2 != null && (iRoomK6 = interfaceC1642330sjM2.k6()) != null) {
                            ownerUserIdString = iRoomK6.getOwnerUserIdString();
                        }
                        pairArr[2] = TuplesKt.to("anchor_id", ownerUserIdString);
                        c17neM8.updateGlobalProps(MapsKt__MapsKt.mutableMapOf(pairArr));
                    }
                    if (c1641060shJ2.a) {
                        ((C17AI) C1486800ogV.LIZ(C17AI.class)).qj0(c17mi2);
                    }
                    final C06W1 c06w1LJIIIZ = C1635900sYz.LJIIIZ();
                    if (c06w1LJIIIZ != null) {
                        RxUtilKt.LIZIZ(c06w1LJIIIZ.HO().b.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c17mi2, 945), 424)), c1641060shJ2.b);
                        C17NE<?> c17neM82 = c17mi2.m8();
                        if (c17neM82 != null) {
                            c17neM82.registerMethod("hourRankStateChanged", new AbstractC1417010mrw<C1641090shM, Object>() { // from class: X.0shL
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                                public final Object invoke(Object obj, CallContext context4) {
                                    boolean zBooleanValue;
                                    C1641090shM params = (C1641090shM) obj;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(context4, "context");
                                    Pair<Boolean, Boolean> value = c06w1LJIIIZ.HO().b.getValue();
                                    if (value == null) {
                                        Boolean bool = Boolean.FALSE;
                                        value = TuplesKt.to(bool, bool);
                                    }
                                    boolean zBooleanValue2 = false;
                                    if (Intrinsics.areEqual(params.LIZ(), Boolean.TRUE)) {
                                        C17NE<?> c17neM83 = c17mi2.m8();
                                        if (c17neM83 != null) {
                                            c17neM83.sendJsEvent("hourRankStateChanged", UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("showGlobalRank", value.getFirst()), TuplesKt.to("showVerticalRank", value.getSecond())));
                                            return null;
                                        }
                                        return null;
                                    }
                                    BehaviorSubject<Pair<Boolean, Boolean>> behaviorSubject = c06w1LJIIIZ.HO().a;
                                    Boolean boolLIZIZ = params.LIZIZ();
                                    if (boolLIZIZ != null) {
                                        zBooleanValue = boolLIZIZ.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                                    Boolean boolLIZJ = params.LIZJ();
                                    if (boolLIZJ != null) {
                                        zBooleanValue2 = boolLIZJ.booleanValue();
                                    }
                                    behaviorSubject.onNext(TuplesKt.to(boolValueOf, Boolean.valueOf(zBooleanValue2)));
                                    return null;
                                }
                            });
                        }
                    }
                }
                C17NE<?> c17neM83 = c17mi.m8();
                if (c17neM83 != null) {
                    c17neM83.sendJsEvent("onLiveRoomEnter", UtilityKotlinExtentionsKt.json());
                }
            }
        });
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C314260CDl.class).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 944), 424)), this.b);
        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN != null && (disposableG31 = interfaceC1638000scN.G31(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_RANK, new C1616880s4J() { // from class: X.0seh
            @Override // X.C1616880s4J, X.InterfaceC1611270rvG
            public boolean LIZJ() {
                this.LIZ.Ig();
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableG31, this.b);
        }
    }
}
