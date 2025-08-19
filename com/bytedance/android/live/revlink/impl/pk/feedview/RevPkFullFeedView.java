package com.bytedance.android.live.revlink.impl.pk.feedview;

import X.AnonymousClass1700;
import X.AnonymousClass1703;
import X.AnonymousClass1721;
import X.AnonymousClass1764;
import X.C04QN;
import X.C0XNL;
import X.C0ZN8;
import X.C1621630sBy;
import X.C170T;
import X.C171G;
import X.C172A;
import X.C17AW;
import X.C17B0;
import X.C17B2;
import X.C17B3;
import X.C17BI;
import X.C17BO;
import X.C17C3;
import X.C17C4;
import X.C17C7;
import X.C17CL;
import X.C17CM;
import X.C17CS;
import X.C17D9;
import X.C17DO;
import X.C17DR;
import X.C17DV;
import X.C17E2;
import X.C17E6;
import X.C17EZ;
import X.C17FF;
import X.C17FL;
import X.C17FV;
import X.C17M1;
import X.C17M3;
import X.C17M4;
import X.C17MI;
import X.C17NE;
import X.C21028217An;
import X.C21028517Aq;
import X.C21029117Aw;
import X.C21029417Az;
import X.C21032117Ca;
import X.C21034317Cw;
import X.C21038717Eo;
import X.C21038817Ep;
import X.C21041817Ft;
import X.C21042017Fv;
import X.C21042117Fw;
import X.C21223317um;
import X.C284150AyA;
import X.C671140QEb;
import X.InterfaceC1638720sdX;
import X.InterfaceC21036817Dv;
import X.InterfaceC21036917Dw;
import X.InterfaceC21038517Em;
import X.InterfaceC21057717Lw;
import X.InterfaceC654510Pf4;
import X.ViewTreeObserverOnGlobalLayoutListenerC21029217Ax;
import Y.AOSubscribeS780S0100000_42;
import Y.AObjectS134S0000000_43;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revlink.impl.pk.feedview.bridge.FeedPkBridgePresenter;
import com.bytedance.android.live.revlink.impl.pk.feedview.machine.FeedPkMachinePresenter;
import com.bytedance.android.live.revlink.impl.pk.ui.IMProgressBarLayout;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RevPkFullFeedView extends FrameLayout implements C17M1 {
    public final int a;
    public final InterfaceC21036817Dv b;
    public final C17C3 c;
    public FeedPkWidget d;
    public long e;
    public boolean f;
    public IRoom g;
    public final C17BO h;
    public final C21029417Az i;
    public final C21028517Aq j;
    public final boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final C21032117Ca f6111m;
    public InterfaceC654510Pf4 n;
    public final AnonymousClass1764 o;
    public final Lazy p;

    @Override // X.C17M1
    public final void LJ() {
    }

    @Override // X.C17M1
    public final void LJJIJLIJ(String str) {
    }

    @Override // X.C17M1
    public final void LJJJJJ() {
    }

    @Override // X.C17M1
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // X.C17M1
    public String getFeedViewName() {
        return "RevPkFullFeedView";
    }

    public C17EZ getIMultiFeedView() {
        return null;
    }

    @Override // X.C17M1
    public List<String> getImCacheTags() {
        return null;
    }

    @Override // X.C17M1
    public C04QN getIPkFeedView() {
        return this.d;
    }

    @Override // X.C17M1
    public InterfaceC654510Pf4 getKtvComponentFeedView() {
        return this.n;
    }

    public final int getShowFrom() {
        return this.a;
    }

    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    @Override // X.C17M1
    public final void LIZIZ() {
        LJIIIIZZ(new AObjectS134S0000000_43(148));
    }

    @Override // X.C17M1
    public final Observable<C17C4> LJJIJIL() {
        Observable<C17C4> observableCreate = Observable.create(new AOSubscribeS780S0100000_42(this, 5));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // X.C17M1
    public final void onViewHolderUnSelected() {
        LJIIIIZZ(new AObjectS134S0000000_43(149));
    }

    private final boolean getInnerMovePlayer() {
        InterfaceC21036817Dv interfaceC21036817Dv = this.b;
        if (interfaceC21036817Dv == null || interfaceC21036817Dv.getInnerMovePlayer()) {
            return true;
        }
        C671140QEb c671140QEb = C671140QEb.LIZ;
        c671140QEb.getClass();
        if (!((Boolean) C671140QEb.LJIIJ.getValue(c671140QEb, C671140QEb.LIZIZ[8])).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.C17M1
    public final void LJIJI() {
        IRoom iRoom;
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            FeedPkMachinePresenter feedPkMachinePresenter = feedPkWidget.c.LJIIIIZZ;
            if (feedPkMachinePresenter.LJFF && (iRoom = feedPkMachinePresenter.LIZJ) != null) {
                feedPkMachinePresenter.LIZJ(iRoom, new C17B0(feedPkMachinePresenter));
            }
            C17AW c17aw = feedPkWidget.h;
            if (c17aw != null) {
                c17aw.LIZLLL();
                C172A c172a = c17aw.LJIIIZ;
                if (c172a != null) {
                    C172A.LIZJ(c172a.LIZJ, c172a.LIZLLL);
                }
            }
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
            boolean z = true;
            if (feedPkLynxWidget != null) {
                feedPkLynxWidget.C = true;
                feedPkLynxWidget.LJIILJJIL();
                feedPkLynxWidget.LJIILIIL("resume");
            }
            C17B2 c17b2 = feedPkWidget.f;
            if (c17b2 != null) {
                c17b2.LJIIIIZZ = true;
                C21029117Aw c21029117AwLIZIZ = c17b2.LIZIZ();
                if (!c17b2.LJIIIIZZ || !c17b2.LJII) {
                    z = false;
                }
                if (c21029117AwLIZIZ.LIZLLL != z) {
                    if (!c21029117AwLIZIZ.LIZJ()) {
                        c21029117AwLIZIZ.LIZ.setVisibility(4);
                    }
                    c21029117AwLIZIZ.LIZLLL = z;
                }
            }
        }
    }

    @Override // X.C17M1
    public final void LJIIIZ() {
        C17BI c17bi;
        C17NE<?> c17neM8;
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            C17AW c17aw = feedPkWidget.h;
            if (c17aw != null) {
                c17aw.LIZJ();
            }
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
            boolean z = false;
            if (feedPkLynxWidget != null) {
                feedPkLynxWidget.C = false;
                feedPkLynxWidget.o.clear();
                C17MI c17mi = feedPkLynxWidget.u;
                if (c17mi != null) {
                    c17mi.dispose();
                }
                feedPkLynxWidget.u = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(feedPkLynxWidget.a);
                for (C17MI c17mi2 : feedPkLynxWidget.i.values()) {
                    if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                        c17neM8.dispose();
                    }
                }
            }
            C17B2 c17b2 = feedPkWidget.f;
            if (c17b2 != null) {
                c17b2.LJIIIIZZ = false;
                C21029117Aw c21029117AwLIZIZ = c17b2.LIZIZ();
                if (c17b2.LJIIIIZZ && c17b2.LJII) {
                    z = true;
                }
                if (c21029117AwLIZIZ.LIZLLL != z) {
                    if (!c21029117AwLIZIZ.LIZJ()) {
                        c21029117AwLIZIZ.LIZ.setVisibility(4);
                    }
                    c21029117AwLIZIZ.LIZLLL = z;
                }
            }
            if (AnonymousClass1703.LIZ.LIZ() && (c17bi = feedPkWidget.c) != null) {
                c17bi.LJ.LIZ();
                c17bi.LJFF.LIZ();
                c17bi.LJII.LIZ();
                c17bi.LJI.LIZ();
            }
        }
    }

    @Override // X.C17M1
    public final void reset() {
        boolean z;
        ViewTreeObserver viewTreeObserver;
        IMProgressBarLayout iMProgressBarLayout;
        C17NE<?> c17neM8;
        InterfaceC21036817Dv interfaceC21036817Dv;
        MediatorLiveData playerEvent;
        Object parent;
        View view;
        ViewParent parent2;
        ViewTreeObserver viewTreeObserver2;
        C17BO c17bo = this.h;
        if (c17bo != null) {
            C17CS c17cs = c17bo.LJ;
            c17cs.LIZJ = false;
            ViewTreeObserver viewTreeObserver3 = c17cs.LIZ.getViewTreeObserver();
            if (viewTreeObserver3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver3, c17cs.LJFF);
            }
            View view2 = c17cs.LIZLLL;
            if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, c17cs.LJFF);
            }
            c17cs.LIZLLL = null;
            c17bo.LIZ.LJ.removeObserver(c17bo.LJFF);
        }
        C21028517Aq c21028517Aq = this.j;
        if (c21028517Aq != null) {
            c21028517Aq.LIZJ.LJ = null;
            C21029417Az c21029417Az = c21028517Aq.LIZIZ;
            c21029417Az.LJFF = null;
            c21029417Az.LJI = null;
            c21029417Az.LJII = null;
            c21029417Az.LJIIIIZZ = null;
            c21028517Aq.LIZ();
            c21028517Aq.LIZ.LIZLLL.setValue(null);
            c21028517Aq.LIZJ.LIZ(null);
            c21028517Aq.LJFF = false;
            IRenderView iRenderView = c21028517Aq.LIZLLL;
            if (iRenderView != null && (parent2 = iRenderView.getParent()) != null) {
                parent = parent2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                view.setBackgroundColor(0);
            }
        }
        C21032117Ca c21032117Ca = this.f6111m;
        if (c21032117Ca != null && (interfaceC21036817Dv = c21032117Ca.LIZIZ) != null && (playerEvent = interfaceC21036817Dv.getPlayerEvent()) != null) {
            playerEvent.removeObserver(c21032117Ca.LIZJ);
        }
        this.o.LIZ();
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            feedPkWidget.d.LJIIZILJ.setValue(new C17C4(0, 29));
            feedPkWidget.e.LJI.removeObserver(feedPkWidget.f6110m);
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
            if (feedPkLynxWidget != null) {
                C17MI c17mi = feedPkLynxWidget.u;
                if (c17mi != null) {
                    c17mi.dispose();
                }
                feedPkLynxWidget.u = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(feedPkLynxWidget.a);
                for (C17MI c17mi2 : feedPkLynxWidget.i.values()) {
                    if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                        c17neM8.dispose();
                    }
                }
                feedPkLynxWidget.k.clear();
                feedPkLynxWidget.o.dispose();
                C171G c171g = feedPkLynxWidget.r;
                if (c171g != null) {
                    c171g.LIZIZ();
                }
            }
            C17AW c17aw = feedPkWidget.h;
            if (c17aw != null) {
                c17aw.LIZJ();
            }
            C17B2 c17b2 = feedPkWidget.f;
            c17b2.LJII = false;
            C21029117Aw c21029117AwLIZIZ = c17b2.LIZIZ();
            if (c17b2.LJII && c17b2.LJIIIIZZ) {
                z = true;
            } else {
                z = false;
            }
            if (c21029117AwLIZIZ.LIZLLL != z) {
                if (!c21029117AwLIZIZ.LIZJ()) {
                    c21029117AwLIZIZ.LIZ.setVisibility(4);
                }
                c21029117AwLIZIZ.LIZLLL = z;
            }
            C17E2 c17e2 = (C17E2) c17b2.LJI.getValue();
            if (c17e2 != null && (iMProgressBarLayout = c17e2.LIZ) != null) {
                iMProgressBarLayout.setVisibility(8);
            }
            ViewTreeObserverOnGlobalLayoutListenerC21029217Ax viewTreeObserverOnGlobalLayoutListenerC21029217Ax = c17b2.LJIIJ;
            ViewGroup viewGroupLIZIZ = viewTreeObserverOnGlobalLayoutListenerC21029217Ax.LIZIZ();
            if (viewGroupLIZIZ != null && (viewTreeObserver = viewGroupLIZIZ.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, viewTreeObserverOnGlobalLayoutListenerC21029217Ax);
            }
            IRenderView iRenderView2 = viewTreeObserverOnGlobalLayoutListenerC21029217Ax.d;
            if (iRenderView2 != null) {
                iRenderView2.LJFF(viewTreeObserverOnGlobalLayoutListenerC21029217Ax);
            }
            viewTreeObserverOnGlobalLayoutListenerC21029217Ax.d = null;
            C21028217An c21028217An = feedPkWidget.e;
            C17BI c17bi = c21028217An.LIZIZ;
            c17bi.LIZIZ = null;
            c17bi.LIZJ = null;
            c17bi.LIZLLL = null;
            FeedPkBridgePresenter feedPkBridgePresenter = c21028217An.LIZJ;
            feedPkBridgePresenter.LIZIZ = null;
            feedPkBridgePresenter.LIZ = false;
            Disposable disposable = feedPkBridgePresenter.LJIILIIL;
            if (disposable != null) {
                disposable.dispose();
            }
            if (feedPkBridgePresenter.LIZJ != null && feedPkBridgePresenter.LJ) {
                feedPkBridgePresenter.LIZLLL.clear();
                feedPkBridgePresenter.LJ = false;
            }
            c21028217An.LJFF();
            C17E6 c17e6 = feedPkWidget.j;
            if (c17e6 != null) {
                c17e6.LIZ();
            }
            C17BI c17bi2 = feedPkWidget.c;
            c17bi2.LJ.LIZ();
            c17bi2.LJFF.LIZ();
            c17bi2.LJII.LIZ();
            c17bi2.LJI.LIZ();
            feedPkWidget.k.dispose();
            feedPkWidget.a.LIZLLL.removeObserver(feedPkWidget.g);
        }
        this.d = null;
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.n;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.reset();
        }
    }

    public final void LJI() throws JSONException, Resources.NotFoundException {
        String str;
        boolean z;
        Pair<Integer, Integer> pair;
        C21042017Fv c21042017FvLIZ;
        FeedPkWidget feedPkWidget;
        String str2;
        C0ZN8 c0zn8LJFF;
        RectF rectF;
        RectF rectF2;
        Matrix matrix;
        C17DR c17dr;
        IRoom iRoom;
        boolean z2;
        boolean z3;
        C17C7 c17c7LIZ;
        InterfaceC21036917Dw interfaceC21036917Dw;
        int iLIZ;
        boolean z4;
        String str3 = this.l;
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        if (str3 == null) {
            str = "";
        } else {
            str = str3;
        }
        RevSeiFrame seiFrame = C284150AyA.LIZ(str, false, 6);
        C21029417Az c21029417Az = this.i;
        c21029417Az.getClass();
        Intrinsics.checkNotNullParameter(seiFrame, "seiFrame");
        c21029417Az.LJFF = seiFrame;
        if (c21029417Az.LIZIZ) {
            Context context = c21029417Az.LIZ.LIZ;
            boolean z5 = !OrientationUtils.LJIIL();
            int iLJJI = C1621630sBy.LJJI();
            if (C17CL.LIZ() == DeviceType.NORMAL_MOBILE) {
                int iLJJII = C1621630sBy.LJJII();
                Intrinsics.checkNotNullParameter(context, "context");
                iLIZ = C17FL.LIZ(context, z5, iLJJII);
            } else {
                iLIZ = C17CM.LIZ(context, z5, false);
            }
            if (iLIZ > iLJJI) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z5 != z4) {
                iLJJI = iLIZ;
                iLIZ = iLJJI;
            }
            pair = TuplesKt.to(Integer.valueOf(iLJJI), Integer.valueOf(iLIZ));
        } else {
            FrameLayout frameLayout = c21029417Az.LIZ.LIZIZ;
            boolean z6 = !OrientationUtils.LJIIL();
            int width = frameLayout.getWidth();
            int height = frameLayout.getHeight();
            if (height > width) {
                z = true;
            } else {
                z = false;
            }
            if (z6 != z) {
                width = height;
                height = width;
            }
            pair = TuplesKt.to(Integer.valueOf(width), Integer.valueOf(height));
        }
        c21029417Az.LJIIIZ = pair;
        RevSeiFrame revSeiFrame = c21029417Az.LJFF;
        if (revSeiFrame != null && pair != null && pair.getFirst().intValue() != 0 && pair.getSecond().intValue() != 0) {
            C21034317Cw c21034317Cw = c21029417Az.LIZLLL;
            boolean z7 = !OrientationUtils.LJIIL();
            Pair<Integer, Integer> pair2 = c21029417Az.LJIIIZ;
            if (pair2 != null && (c17dr = c21029417Az.LJIIJ) != null && (iRoom = c21029417Az.LJ) != null) {
                boolean zIsLiveTypeAudio = iRoom.isLiveTypeAudio();
                if (iRoom.getStreamType() == LiveMode.SCREEN_RECORD) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (iRoom.isThirdParty() && (iRoom.getVRType() == 1 || iRoom.getVRType() == 2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C21038817Ep c21038817Ep = c21029417Az.LIZJ;
                c21038817Ep.LJIIIIZZ = zIsLiveTypeAudio;
                c21038817Ep.LJIIIZ = z2;
                c21038817Ep.LJII = z3;
                c21038817Ep.LJ = c17dr;
                C21038817Ep c21038817Ep2 = c21029417Az.LIZJ;
                c21038817Ep2.LJIILJJIL = c21029417Az.LJIIJJI;
                DeviceType deviceType = C17CL.LIZ();
                Intrinsics.checkNotNullParameter(deviceType, "deviceType");
                c21038817Ep2.LJFF = deviceType;
                C21038817Ep c21038817Ep3 = c21029417Az.LIZJ;
                int iIntValue = pair2.getFirst().intValue();
                c21038817Ep3.LIZIZ = pair2.getSecond().intValue();
                c21038817Ep3.LIZ = iIntValue;
                C21038817Ep c21038817Ep4 = c21029417Az.LIZJ;
                c21038817Ep4.LJI = z7;
                c21038817Ep4.LJIIJ = revSeiFrame;
                c21029417Az.LIZJ.LIZJ();
                InterfaceC21038517Em interfaceC21038517Em = c21034317Cw.LIZ;
                if (interfaceC21038517Em != null) {
                    c21034317Cw.LIZJ.getClass();
                    C17FV c17fvLIZ = interfaceC21038517Em.LIZ();
                    if (c17fvLIZ instanceof C21038717Eo) {
                        interfaceC21036917Dw = new InterfaceC21036917Dw() { // from class: X.17El
                            public final C21038617En LIZ = new Object() { // from class: X.17En
                            };

                            @Override // X.InterfaceC21036917Dw
                            public final C17C7 LIZ(InterfaceC21038517Em client) {
                                Intrinsics.checkNotNullParameter(client, "client");
                                C17FV c17fvLIZ2 = client.LIZ();
                                if (!(c17fvLIZ2 instanceof C21038717Eo)) {
                                    return null;
                                }
                                RectF playerArea = ((C21038717Eo) c17fvLIZ2).LIZ;
                                C21038617En c21038617En = this.LIZ;
                                RectF grid = client.LIZIZ();
                                int iLJIJJLI = client.LJIJJLI();
                                int containerHeight = client.getContainerHeight();
                                c21038617En.getClass();
                                Intrinsics.checkNotNullParameter(playerArea, "playerArea");
                                Intrinsics.checkNotNullParameter(grid, "grid");
                                float fWidth = playerArea.width() * grid.left;
                                float fHeight = playerArea.height() * grid.top;
                                float fWidth2 = playerArea.width() * grid.width();
                                float fHeight2 = playerArea.height() * grid.height();
                                float f = playerArea.left + fWidth;
                                float f2 = playerArea.top + fHeight;
                                RectF rectF3 = new RectF(RangesKt___RangesKt.coerceAtLeast(f, 0.0f), RangesKt___RangesKt.coerceAtLeast(f2, 0.0f), RangesKt___RangesKt.coerceAtMost(fWidth2 + f, iLJIJJLI), RangesKt___RangesKt.coerceAtMost(fHeight2 + f2, containerHeight));
                                RectF rectF4 = new RectF(0.0f, 0.0f, 1.0f, 1.0f);
                                Matrix matrix2 = new Matrix();
                                matrix2.postTranslate(playerArea.left - rectF4.left, playerArea.top - rectF4.top);
                                matrix2.postScale(playerArea.width() / rectF4.width(), playerArea.height() / rectF4.height(), playerArea.left, playerArea.top);
                                return new C17C7(matrix2, rectF3, playerArea);
                            }
                        };
                    } else if (c17fvLIZ instanceof C17FF) {
                        interfaceC21036917Dw = new InterfaceC21036917Dw() { // from class: X.17FM
                            public final C17FT LIZ = new C17FT();
                            public final C17FR LIZIZ = new C17FR();

                            /* JADX WARN: Code restructure failed: missing block: B:8:0x0060, code lost:
                            
                                if (r3 == null) goto L9;
                             */
                            /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x012b  */
                            @Override // X.InterfaceC21036917Dw
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C17C7 LIZ(X.InterfaceC21038517Em r13) {
                                /*
                                    Method dump skipped, instructions count: 411
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C17FM.LIZ(X.17Em):X.17C7");
                            }
                        };
                    } else {
                        c17c7LIZ = null;
                        c21034317Cw.LIZIZ = c17c7LIZ;
                    }
                    c17c7LIZ = interfaceC21036917Dw.LIZ(interfaceC21038517Em);
                    c21034317Cw.LIZIZ = c17c7LIZ;
                }
            }
            C17C7 c17c7 = c21029417Az.LIZLLL.LIZIZ;
            if (c17c7 != null) {
                rectF = c17c7.LIZ;
                rectF2 = c17c7.LIZIZ;
                matrix = c17c7.LIZJ;
                if (matrix == null) {
                }
                c21029417Az.LJI = rectF;
                c21029417Az.LJII = rectF2;
                c21029417Az.LJIIIIZZ = matrix;
            } else {
                rectF = null;
                rectF2 = null;
            }
            matrix = new Matrix();
            c21029417Az.LJI = rectF;
            c21029417Az.LJII = rectF2;
            c21029417Az.LJIIIIZZ = matrix;
        }
        C21028517Aq c21028517Aq = this.j;
        if (c21028517Aq != null) {
            c21028517Aq.LJ = seiFrame;
            C17B3 c17b3 = c21028517Aq.LIZJ;
            c17b3.getClass();
            c17b3.LJ = seiFrame;
            c21028517Aq.LIZLLL();
        }
        FeedPkWidget feedPkWidget2 = this.d;
        if (feedPkWidget2 != null) {
            ViewTreeObserverOnGlobalLayoutListenerC21029217Ax viewTreeObserverOnGlobalLayoutListenerC21029217Ax = feedPkWidget2.f.LJIIJ;
            viewTreeObserverOnGlobalLayoutListenerC21029217Ax.getClass();
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3;
            }
            try {
                RevSeiFrame revSeiFrameLIZ = C284150AyA.LIZ(str2, false, 6);
                if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "app_data", false, 2, (Object) null) && viewTreeObserverOnGlobalLayoutListenerC21029217Ax.e == null && (c0zn8LJFF = revSeiFrameLIZ.LJFF()) != null && c0zn8LJFF.LJI()) {
                    viewTreeObserverOnGlobalLayoutListenerC21029217Ax.e = c0zn8LJFF;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.fee36.sei.SeiHandler", "osei", "java/lang/Exception", ProfileManager.VERSION);
                C21223317um.LIZIZ("pk_preview", "", e);
            }
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget2.l;
            feedPkLynxWidget.getClass();
            if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "app_data", false, 2, (Object) null)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "sei_data");
                jSONObject.put("data", str3);
                if (feedPkLynxWidget.LJIJI(feedPkLynxWidget.v, "sei_data")) {
                    C17MI c17mi = feedPkLynxWidget.u;
                    String strLJIILLIIL = FeedPkLynxWidget.LJIILLIIL();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    feedPkLynxWidget.LJJI(c17mi, strLJIILLIIL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                for (String str4 : feedPkLynxWidget.j.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(str4, "next(...)");
                    if (feedPkLynxWidget.LJIJI(feedPkLynxWidget.j.get(str4), "sei_data")) {
                        C17MI c17mi2 = feedPkLynxWidget.i.get(str4);
                        String strLJIILLIIL2 = FeedPkLynxWidget.LJIILLIIL();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        feedPkLynxWidget.LJJI(c17mi2, strLJIILLIIL2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        if (feedPkLynxWidget.n.contains(str4)) {
                            ArrayList<JSONObject> arrayList = feedPkLynxWidget.f6108m.get(str4);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                                feedPkLynxWidget.f6108m.put(str4, arrayList);
                            }
                            arrayList.add(jSONObject);
                        }
                    }
                }
            }
        }
        JSONObject jSONObjectLIZJ = seiFrame.LIZJ();
        if (jSONObjectLIZJ != null && (c21042017FvLIZ = C21041817Ft.LIZ(jSONObjectLIZJ)) != null && (feedPkWidget = this.d) != null) {
            feedPkWidget.LJ(c21042017FvLIZ);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<RectF, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevPkFullFeedView.class, "onPkStreamDiff", "onPkStreamDiff(Landroid/graphics/RectF;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RectF rectF) throws JSONException, Resources.NotFoundException {
            invoke2(rectF);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(RectF rectF) throws JSONException, Resources.NotFoundException {
            C17DR c17do;
            RevPkFullFeedView revPkFullFeedView = (RevPkFullFeedView) this.receiver;
            C21029417Az c21029417Az = revPkFullFeedView.i;
            c21029417Az.LJIIL = rectF;
            if (!c21029417Az.LIZIZ) {
                if (rectF == null) {
                    c17do = null;
                } else {
                    c17do = new C17DO(rectF);
                }
            } else {
                c17do = C17DV.LIZ;
            }
            c21029417Az.LJIIJ = c17do;
            revPkFullFeedView.LJI();
        }
    }

    @Override // X.C17M1
    public final void LIZ(C21042117Fw c21042117Fw) throws JSONException {
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            feedPkWidget.LJ(c21042117Fw);
        }
    }

    @Override // X.C17M1
    public final void LJJJJL(Map<String, ? extends InterfaceC21057717Lw> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Float, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, RevPkFullFeedView.class, "onPkScaleUpdate", "onPkScaleUpdate(F)V", 0);
        }

        public final void invoke(float f) throws JSONException, Resources.NotFoundException {
            RevPkFullFeedView revPkFullFeedView = (RevPkFullFeedView) this.receiver;
            revPkFullFeedView.i.LJIIJJI = f;
            revPkFullFeedView.LJI();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) throws JSONException, Resources.NotFoundException {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }
    }

    @Override // X.C17M1
    public final void LIZLLL(C17M3 caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        C21028517Aq c21028517Aq = this.j;
        if (c21028517Aq != null) {
            c21028517Aq.LJII = caller;
        }
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            feedPkWidget.j = caller;
        }
    }

    @Override // X.C17M1
    public final void LJJJJI(List<? extends InterfaceC1638720sdX> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            C17BI c17bi = feedPkWidget.c;
            c17bi.getClass();
            FeedPkMachinePresenter feedPkMachinePresenter = c17bi.LJIIIIZZ;
            feedPkMachinePresenter.getClass();
            if (feedPkMachinePresenter.LJI) {
                feedPkMachinePresenter.LIZLLL();
            } else {
                feedPkMachinePresenter.LJII = msgList;
            }
        }
    }

    @Override // X.C17M1
    public void setJsBridgeMap(Map<String, ? extends BaseStatefulMethod.Provider> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
            feedPkLynxWidget.getClass();
            feedPkLynxWidget.A.putAll(map);
        }
    }

    @Override // X.C17M1
    public final void LJFF(C17M4 hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            C17D9 c17d9 = new C17D9(hub);
            C17BI c17bi = feedPkWidget.c;
            c17bi.getClass();
            FeedPkMachinePresenter feedPkMachinePresenter = c17bi.LJIIIIZZ;
            feedPkMachinePresenter.getClass();
            feedPkMachinePresenter.LIZLLL = c17d9;
            if (feedPkMachinePresenter.LJFF) {
                feedPkMachinePresenter.LIZIZ(c17d9);
            }
            C21028217An c21028217An = feedPkWidget.e;
            c21028217An.getClass();
            FeedPkBridgePresenter feedPkBridgePresenter = c21028217An.LIZJ;
            feedPkBridgePresenter.getClass();
            feedPkBridgePresenter.LIZJ = c17d9;
            if (feedPkBridgePresenter.LIZ) {
                feedPkBridgePresenter.LIZ(c17d9);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.fee36.rev17", "com_bytedance_android_live_revlink_impl_pk_feedview_RevPkFullFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static JSONObject LJII(String str) throws JSONException {
        if (str == null) {
            return null;
        }
        try {
            JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
            if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                Object obj = rawSeiJsonObject.get("info");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                return (JSONObject) obj;
            }
            return rawSeiJsonObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.fee36.rev17", "gjobbsei", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("RevPkFullFeedView", "getJsonObjectBySei exception = " + e);
            return null;
        }
    }

    @Override // X.C17M1
    public final void LIZJ(Room room) throws JSONException, Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(room, "room");
        this.g = room;
        this.c.LIZJ = room;
        C21029417Az c21029417Az = this.i;
        c21029417Az.getClass();
        c21029417Az.LJ = room;
        C21028517Aq c21028517Aq = this.j;
        if (c21028517Aq != null) {
            C17B3 c17b3 = c21028517Aq.LIZJ;
            c17b3.getClass();
            c17b3.LIZJ = room;
        }
        FeedPkWidget feedPkWidget = this.d;
        if (feedPkWidget != null) {
            FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
            feedPkLynxWidget.y = room;
            for (String str : feedPkLynxWidget.q.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String tag = str;
                if (AnonymousClass1700.LIZ.LJI()) {
                    LiveData liveData = (LiveData) ((LinkedHashMap) feedPkLynxWidget.F).get(tag);
                    if (liveData != null) {
                        liveData.observeForever(feedPkLynxWidget.E);
                    }
                } else {
                    LiveData<?> liveData2 = feedPkLynxWidget.q.get(tag);
                    if (liveData2 != null) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        MediatorLiveData mediatorLiveData = new MediatorLiveData();
                        mediatorLiveData.addSource(liveData2, new C170T(tag, mediatorLiveData));
                        mediatorLiveData.observeForever(feedPkLynxWidget.E);
                    }
                }
            }
            feedPkLynxWidget.LJIILIIL("room_update");
            C17BI c17bi = feedPkWidget.c;
            c17bi.getClass();
            FeedPkMachinePresenter feedPkMachinePresenter = c17bi.LJIIIIZZ;
            feedPkMachinePresenter.getClass();
            feedPkMachinePresenter.LIZJ = room;
            if (feedPkMachinePresenter.LJFF) {
                feedPkMachinePresenter.LIZJ(room, new C17B0(feedPkMachinePresenter));
            }
            C17B2 c17b2 = feedPkWidget.f;
            c17b2.getClass();
            c17b2.LIZIZ().getClass();
            ViewTreeObserverOnGlobalLayoutListenerC21029217Ax viewTreeObserverOnGlobalLayoutListenerC21029217Ax = c17b2.LJIIJ;
            viewTreeObserverOnGlobalLayoutListenerC21029217Ax.getClass();
            viewTreeObserverOnGlobalLayoutListenerC21029217Ax.c = room;
            C21028217An c21028217An = feedPkWidget.e;
            c21028217An.getClass();
            c21028217An.LIZLLL = room;
            FeedPkBridgePresenter feedPkBridgePresenter = c21028217An.LIZJ;
            feedPkBridgePresenter.getClass();
            feedPkBridgePresenter.LJFF = room;
            C17AW c17aw = feedPkWidget.h;
            if (c17aw != null) {
                c17aw.LJI = room;
                c17aw.LIZLLL();
            }
        }
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.n;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.updateRoom(room);
        }
        if (this.l != null) {
            LJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    @Override // X.C17M1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r13) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            r12 = this;
            if (r13 != 0) goto L3
            return
        L3:
            java.lang.String r0 = "TTLiveSDK_Android"
            r2 = 0
            r6 = 2
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r13, r0, r2, r6, r1)
            if (r0 != 0) goto L27
            java.lang.String r0 = "TTLiveSDK_IOS"
            boolean r0 = kotlin.text.StringsKt.contains$default(r13, r0, r2, r6, r1)
            if (r0 != 0) goto L27
            java.lang.String r0 = "TTLiveSDK_Windows"
            boolean r0 = kotlin.text.StringsKt.contains$default(r13, r0, r2, r6, r1)
            if (r0 != 0) goto L27
            java.lang.String r0 = "\\\"ver\\\":2"
            boolean r0 = kotlin.text.StringsKt.contains$default(r13, r0, r2, r6, r1)
            if (r0 != 0) goto L27
            return
        L27:
            org.json.JSONObject r11 = LJII(r13)
            org.json.JSONObject r1 = LJII(r13)
            java.lang.String r9 = ""
            java.lang.String r8 = "\\\\"
            java.lang.String r10 = "getString(...)"
            java.lang.String r7 = "app_data"
            if (r1 == 0) goto Lb6
            boolean r0 = r1.has(r7)
            if (r0 == 0) goto Lb6
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r1, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r10)
            kotlin.text.Regex r0 = new kotlin.text.Regex
            r0.<init>(r8)
            java.lang.String r0 = r0.replace(r1, r9)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>(r0)
            java.lang.String r0 = "timestamp"
            long r1 = r5.optLong(r0)
            long r3 = r12.e
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            java.lang.String r4 = "ver"
            if (r0 != 0) goto Lba
            if (r11 == 0) goto Lb6
            boolean r0 = r11.has(r7)     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto Lb6
            java.lang.String r3 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r11, r7)     // Catch: org.json.JSONException -> L8c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r10)     // Catch: org.json.JSONException -> L8c
            kotlin.text.Regex r0 = new kotlin.text.Regex     // Catch: org.json.JSONException -> L8c
            r0.<init>(r8)     // Catch: org.json.JSONException -> L8c
            java.lang.String r0 = r0.replace(r3, r9)     // Catch: org.json.JSONException -> L8c
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c
            r3.<init>(r0)     // Catch: org.json.JSONException -> L8c
            boolean r0 = r3.has(r4)     // Catch: org.json.JSONException -> L8c
            if (r0 == 0) goto Lb6
            int r0 = r3.optInt(r4)     // Catch: org.json.JSONException -> L8c
            if (r0 != r6) goto Lb6
            goto Lac
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.rev.im.pk.fee36.rev17"
            java.lang.String r2 = "isinpkmod1"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "isInPkMode exception = "
            r1.<init>(r0)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "RevPkFullFeedView"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            goto Lb6
        Lac:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r3 = r12.g
            boolean r0 = r12.k
            boolean r0 = X.C921590Zys.LIZ(r3, r0)
            if (r0 != 0) goto Lba
        Lb6:
            r12.LJI()
            return
        Lba:
            boolean r0 = r5.has(r4)
            if (r0 == 0) goto Lb6
            r12.e = r1
            r12.l = r13
            goto Lb6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView.LJIILJJIL(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    @Override // X.C17M1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setLivePlayerView(java.lang.Object r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.bytedance.android.livesdkapi.view.IRenderView
            r3 = 0
            if (r0 == 0) goto L85
            com.bytedance.android.livesdkapi.view.IRenderView r7 = (com.bytedance.android.livesdkapi.view.IRenderView) r7
        L7:
            X.17BO r5 = r6.h
            if (r5 == 0) goto L42
            r5.LJI = r7
            X.17CS r4 = r5.LJ
            if (r7 == 0) goto L83
            android.view.View r2 = r7.getSelfView()
        L15:
            boolean r0 = r4.LIZJ
            if (r0 == 0) goto L3f
            android.view.View r0 = r4.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L3f
            android.view.View r0 = r4.LIZLLL
            if (r0 == 0) goto L30
            android.view.ViewTreeObserver r1 = r0.getViewTreeObserver()
            if (r1 == 0) goto L30
            X.17CR r0 = r4.LJFF
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(r1, r0)
        L30:
            if (r2 == 0) goto L3d
            android.view.ViewTreeObserver r1 = r2.getViewTreeObserver()
            if (r1 == 0) goto L3d
            X.17CR r0 = r4.LJFF
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(r1, r0)
        L3d:
            r4.LIZLLL = r2
        L3f:
            r5.LIZ()
        L42:
            X.17Aq r1 = r6.j
            if (r1 == 0) goto L4f
            r1.LIZLLL = r7
            X.17B3 r0 = r1.LIZJ
            r0.LJFF = r7
            r1.LIZLLL()
        L4f:
            com.bytedance.android.live.revlink.impl.pk.feedview.FeedPkWidget r0 = r6.d
            if (r0 == 0) goto L80
            X.17B2 r0 = r0.f
            X.17Ax r2 = r0.LJIIJ
            r2.d = r7
            if (r7 == 0) goto L81
            r7.LJ(r2)
            android.view.ViewParent r0 = r7.getParent()
            if (r0 == 0) goto L81
            android.view.ViewParent r1 = r0.getParent()
        L68:
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L6f
            r3 = r1
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L6f:
            r2.g = r3
            android.view.ViewGroup r0 = r2.LIZIZ()
            if (r0 == 0) goto L80
            android.view.ViewTreeObserver r0 = r0.getViewTreeObserver()
            if (r0 == 0) goto L80
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(r0, r2)
        L80:
            return
        L81:
            r1 = r3
            goto L68
        L83:
            r2 = r3
            goto L15
        L85:
            r7 = r3
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView.setLivePlayerView(java.lang.Object):void");
    }

    public final void LJIIIIZZ(Function1<? super RevPkFullFeedView, Unit> function1) {
        IMProgressBarLayout iMProgressBarLayout;
        boolean z = this.f;
        function1.invoke(this);
        boolean z2 = this.f;
        if (z == z2) {
            return;
        }
        boolean z3 = true;
        if (z2) {
            FeedPkWidget feedPkWidget = this.d;
            if (feedPkWidget != null) {
                FeedPkLynxWidget feedPkLynxWidget = feedPkWidget.l;
                if (feedPkLynxWidget != null) {
                    feedPkLynxWidget.B = true;
                    AnonymousClass1721 anonymousClass1721 = feedPkLynxWidget.l;
                    if (!anonymousClass1721.LJIIL) {
                        anonymousClass1721.LJIIL = true;
                        anonymousClass1721.LIZIZ.LIZJ.LJIIJJI.observeForever(anonymousClass1721.LJIIJ);
                        anonymousClass1721.LIZIZ.LIZJ.LJIIL.observeForever(anonymousClass1721.LJIIJJI);
                    }
                    feedPkLynxWidget.LJIILJJIL();
                    feedPkLynxWidget.LJIILIIL("select");
                }
                FeedPkMachinePresenter feedPkMachinePresenter = feedPkWidget.c.LJIIIIZZ;
                feedPkMachinePresenter.LJFF = true;
                C17D9 c17d9 = feedPkMachinePresenter.LIZLLL;
                if (c17d9 != null) {
                    feedPkMachinePresenter.LIZIZ(c17d9);
                }
                IRoom iRoom = feedPkMachinePresenter.LIZJ;
                if (iRoom != null) {
                    feedPkMachinePresenter.LIZJ(iRoom, new C17B0(feedPkMachinePresenter));
                }
                C17AW c17aw = feedPkWidget.h;
                if (c17aw != null) {
                    c17aw.LJII = true;
                    if (!c17aw.LJ()) {
                        c17aw.LIZLLL();
                    }
                }
                C17B2 c17b2 = feedPkWidget.f;
                if (c17b2 != null) {
                    c17b2.LJII = true;
                    C21029117Aw c21029117AwLIZIZ = c17b2.LIZIZ();
                    if (!c17b2.LJII || !c17b2.LJIIIIZZ) {
                        z3 = false;
                    }
                    if (c21029117AwLIZIZ.LIZLLL != z3) {
                        if (!c21029117AwLIZIZ.LIZJ()) {
                            c21029117AwLIZIZ.LIZ.setVisibility(4);
                        }
                        c21029117AwLIZIZ.LIZLLL = z3;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        FeedPkWidget feedPkWidget2 = this.d;
        if (feedPkWidget2 == null) {
            return;
        }
        FeedPkLynxWidget feedPkLynxWidget2 = feedPkWidget2.l;
        if (feedPkLynxWidget2 != null) {
            feedPkLynxWidget2.B = false;
            AnonymousClass1721 anonymousClass17212 = feedPkLynxWidget2.l;
            if (anonymousClass17212.LJIIL) {
                anonymousClass17212.LJIIL = false;
                anonymousClass17212.LIZIZ.LIZJ.LJIIL.removeObserver(anonymousClass17212.LJIIJ);
                anonymousClass17212.LIZIZ.LIZJ.LJIIJJI.removeObserver(anonymousClass17212.LJIIJJI);
            }
            feedPkLynxWidget2.o.clear();
        }
        C17BI c17bi = feedPkWidget2.c;
        c17bi.LJ.LIZ();
        c17bi.LJFF.LIZ();
        c17bi.LJII.LIZ();
        c17bi.LJI.LIZ();
        FeedPkMachinePresenter feedPkMachinePresenter2 = c17bi.LJIIIIZZ;
        feedPkMachinePresenter2.LJFF = false;
        feedPkMachinePresenter2.LJI = false;
        feedPkMachinePresenter2.LJII = null;
        feedPkMachinePresenter2.LIZIZ.clear();
        if (feedPkMachinePresenter2.LIZLLL != null && feedPkMachinePresenter2.LJ) {
            feedPkMachinePresenter2.LJ = false;
        }
        C17B2 c17b22 = feedPkWidget2.f;
        if (c17b22 != null) {
            c17b22.LJII = false;
            C21029117Aw c21029117AwLIZIZ2 = c17b22.LIZIZ();
            if (!c17b22.LJII || !c17b22.LJIIIIZZ) {
                z3 = false;
            }
            if (c21029117AwLIZIZ2.LIZLLL != z3) {
                if (!c21029117AwLIZIZ2.LIZJ()) {
                    c21029117AwLIZIZ2.LIZ.setVisibility(4);
                }
                c21029117AwLIZIZ2.LIZLLL = z3;
            }
            C17E2 c17e2 = (C17E2) c17b22.LJI.getValue();
            if (c17e2 != null && (iMProgressBarLayout = c17e2.LIZ) != null) {
                iMProgressBarLayout.setVisibility(8);
            }
        }
        C17AW c17aw2 = feedPkWidget2.h;
        if (c17aw2 == null) {
            return;
        }
        c17aw2.LJII = false;
        if (c17aw2.LJ()) {
            return;
        }
        c17aw2.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x022a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RevPkFullFeedView(android.content.Context r18, int r19, X.InterfaceC21036817Dv r20) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.feedview.RevPkFullFeedView.<init>(android.content.Context, int, X.17Dv):void");
    }
}
