package X;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.locallife.ILiveLocalLifeService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342981Ggn {
    public final InterfaceC2344361Gj1 LIZ;
    public final C2343171Gh6 LIZIZ;
    public C2343331GhM LIZJ;
    public C2342951Ggk LIZLLL;
    public final TransmitHandler LJ;
    public C1907580zdB LJFF;
    public final RunnableC2343501Ghd LJI;
    public final RunnableC2343551Ghi LJII;

    public final void LIZIZ() {
        C1GM4 c1gm4;
        C2343331GhM c2343331GhM = this.LIZJ;
        if (c2343331GhM != null) {
            c1gm4 = c2343331GhM.LIZ;
        } else {
            c1gm4 = null;
        }
        if (c1gm4 instanceof C1GM2) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            this.LIZ.requestDismiss(this.LIZIZ);
            LJIIIIZZ("anchor_change");
        }
    }

    public final void LIZ() {
        C1GM4 c1gm4;
        int iIntValue;
        C2341321Ge7 c2341321Ge7;
        C2343441GhX c2343441GhXLIZIZ;
        Integer numLIZ;
        C2343331GhM c2343331GhM = this.LIZJ;
        if (c2343331GhM != null) {
            c1gm4 = c2343331GhM.LIZ;
        } else {
            c1gm4 = null;
        }
        if (c1gm4 instanceof C1GM2) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            TransmitHandler transmitHandler = this.LJ;
            RunnableC2343551Ghi runnableC2343551Ghi = this.LJII;
            C2343331GhM c2343331GhM2 = this.LIZJ;
            if (c2343331GhM2 != null && (c2341321Ge7 = c2343331GhM2.LIZIZ) != null && (c2343441GhXLIZIZ = c2341321Ge7.LIZIZ()) != null && (numLIZ = c2343441GhXLIZIZ.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 3;
            }
            transmitHandler.postDelayed(runnableC2343551Ghi, iIntValue * 1000);
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJI);
        LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("204");
    }

    public final void LIZJ() {
        LinearLayout linearLayoutLJII;
        Activity activity;
        Window window;
        final C2343331GhM c2343331GhM;
        C1907580zdB c1907580zdB;
        C2342951Ggk c2342951Ggk = this.LIZLLL;
        if (c2342951Ggk != null && (linearLayoutLJII = c2342951Ggk.LJII()) != null) {
            C2343171Gh6 c2343171Gh6 = this.LIZIZ;
            Context context = null;
            if (c2343171Gh6 != null) {
                context = c2343171Gh6.a;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (c2343331GhM = this.LIZJ) != null) {
                this.LJFF = new C1907580zdB("live_card", linearLayoutLJII, window, c2343331GhM.LIZLLL, 0.0f, false, null, false, 2032);
                if (((Boolean) LiveLifeSaaSUtil.LIZLLL.getValue()).booleanValue() && ((Boolean) LiveLifeSaaSUtil.LJ.getValue()).booleanValue() && (c1907580zdB = this.LJFF) != null) {
                    c1907580zdB.LIZ();
                }
                C1907580zdB c1907580zdB2 = this.LJFF;
                if (c1907580zdB2 != null) {
                    c1907580zdB2.LIZIZ(new FmpCallback() { // from class: X.1GfP
                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean canStartCalculate() {
                            C1GM4 c1gm4;
                            C2343331GhM c2343331GhM2 = this.LIZ.LIZJ;
                            if (c2343331GhM2 != null) {
                                c1gm4 = c2343331GhM2.LIZ;
                            } else {
                                c1gm4 = null;
                            }
                            return c1gm4 instanceof C1GM2;
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final String getViewGroupName(View view) {
                            return FmpCallback.DefaultImpls.getViewGroupName(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                        public final boolean isViewValid(View view) {
                            return FmpCallback.DefaultImpls.isViewValid(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final boolean needCalculateCardFmp(View view) {
                            return FmpCallback.DefaultImpls.needCalculateCardFmp(this, view);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                            long j3;
                            ILiveLocalLifeService iLiveLocalLifeService;
                            Intrinsics.checkNotNullParameter(type, "type");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            long jElapsedRealtime = 0;
                            if (!Intrinsics.areEqual(c2343331GhM.LJII, "cood_boot") && !Intrinsics.areEqual(c2343331GhM.LJII, "enter")) {
                                j3 = 0;
                            } else {
                                j3 = c2343331GhM.LJIIIZ;
                            }
                            C2343331GhM c2343331GhM2 = c2343331GhM;
                            long j4 = (j2 - c2343331GhM2.LJIIIIZZ) - j3;
                            if (Intrinsics.areEqual(c2343331GhM2.LJII, "enter")) {
                                ILiveService liveService = TTLiveService.getLiveService();
                                if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                                    jElapsedRealtime = iLiveLocalLifeService.getTimeStamp("enter_room", "start");
                                }
                                jElapsedRealtime = j2 - (jElapsedRealtime + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                            }
                            C2340811GdI.LIZLLL(j, this.LIZ.LIZIZ.d, j4, String.valueOf(type.ordinal()), j3, c2343331GhM.LJII, jElapsedRealtime);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCardStateChange(View view, boolean z, boolean z2, long j, long j2) {
                            FmpCallback.DefaultImpls.onCardStateChange(this, view, z, z2, j, j2);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                        }

                        @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                        public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                            FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                        }
                    });
                }
                C1907580zdB c1907580zdB3 = this.LJFF;
                if (c1907580zdB3 != null) {
                    c1907580zdB3.LIZJ();
                }
            }
        }
    }

    public final boolean LJ(C2343331GhM newCardData) {
        C1GM4 c1gm4;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343331GhM c2343331GhM = this.LIZJ;
        if (c2343331GhM != null) {
            c1gm4 = c2343331GhM.LIZ;
        } else {
            c1gm4 = null;
        }
        if ((c1gm4 instanceof C1GM2) && (newCardData.LIZ instanceof C1GM5)) {
            return true;
        }
        return false;
    }

    public final boolean LJFF(C2343331GhM newCardData) {
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343331GhM c2343331GhM = this.LIZJ;
        if ((c2343331GhM == null || !(c2343331GhM.LIZ instanceof C1GM2)) && (newCardData.LIZ instanceof C1GM2)) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL(C2343331GhM newCardData) {
        C1GM4 c1gm4;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (newCardData.LIZ instanceof C1GM2) {
            C2343331GhM c2343331GhM = this.LIZJ;
            if (c2343331GhM != null) {
                c1gm4 = c2343331GhM.LIZ;
            } else {
                c1gm4 = null;
            }
            if ((c1gm4 instanceof C1GM2) && !LJII(c2343331GhM, newCardData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI(C2343331GhM newCardData) {
        C1GM4 c1gm4;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (newCardData.LIZ instanceof C1GM2) {
            C2343331GhM c2343331GhM = this.LIZJ;
            if (c2343331GhM != null) {
                c1gm4 = c2343331GhM.LIZ;
            } else {
                c1gm4 = null;
            }
            if ((c1gm4 instanceof C1GM2) && LJII(c2343331GhM, newCardData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(String str) {
        String strLJI;
        C2341321Ge7 c2341321Ge7;
        C2343141Gh3 c2343141Gh3LIZ;
        C2341021Gdd c2341021GddFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.LIZIZ.d);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            c2341021GddFl1.LIZJ = false;
        }
        C2342951Ggk c2342951Ggk = this.LIZLLL;
        if (c2342951Ggk != null) {
            c2342951Ggk.LJ("user_close");
        }
        this.LIZJ = null;
        C1907580zdB c1907580zdB = this.LJFF;
        if (c1907580zdB != null) {
            c1907580zdB.LIZLLL();
        }
        this.LJFF = null;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZIZ.d);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.gl1() != null) {
            IRoomState value = this.LIZIZ.c.getValue();
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            LiveLifeSaaSUtil.LJI().LIZIZ("close", null, value);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        C2343331GhM c2343331GhM = this.LIZJ;
        if (c2343331GhM == null || (c2341321Ge7 = c2343331GhM.LIZIZ) == null || (c2343141Gh3LIZ = c2341321Ge7.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322351Foc.LIZ("card_dismiss", linkedHashMap);
    }

    public final void LJIIJ(C2343331GhM newCardData) {
        C1GM4 c1gm4;
        long j;
        C1GM2 c1gm2;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343331GhM c2343331GhM = this.LIZJ;
        C1GM4 c1gm42 = null;
        if (c2343331GhM != null) {
            c1gm4 = c2343331GhM.LIZ;
        } else {
            c1gm4 = null;
        }
        if (c1gm4 instanceof C1GM2) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            this.LIZJ = newCardData;
            LIZJ();
            C2342951Ggk c2342951Ggk = this.LIZLLL;
            if (c2342951Ggk != null) {
                c2342951Ggk.LIZ(newCardData.LIZIZ, 2);
            }
            TransmitHandler transmitHandler = this.LJ;
            RunnableC2343501Ghd runnableC2343501Ghd = this.LJI;
            C2343331GhM c2343331GhM2 = this.LIZJ;
            if (c2343331GhM2 != null) {
                c1gm42 = c2343331GhM2.LIZ;
            }
            if ((c1gm42 instanceof C1GM2) && (c1gm2 = (C1GM2) c1gm42) != null) {
                j = c1gm2.LIZIZ;
            } else {
                j = 0;
            }
            transmitHandler.postDelayed(runnableC2343501Ghd, j);
        }
    }

    public final void LJIIIZ(C2343331GhM newCardData) {
        String strLJI;
        C2342951Ggk c2343081Ggx;
        C2343141Gh3 c2343141Gh3LIZ;
        long j;
        String str;
        C2343141Gh3 c2343141Gh3LIZ2;
        String strLJI2;
        C1GM2 c1gm2;
        C2341021Gdd c2341021GddFl1;
        String strLJI3;
        C2343141Gh3 c2343141Gh3LIZ3;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAP> mutableLiveData;
        C1FAP value;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (!(newCardData.LIZ instanceof C1GM5)) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            if (newCardData.LIZIZ != null) {
                this.LIZJ = newCardData;
                C2343171Gh6 c2343171Gh6 = this.LIZIZ;
                String uniqueKey = c2343171Gh6.d;
                IRoomState value2 = c2343171Gh6.c.getValue();
                Context context = this.LIZIZ.a;
                InterfaceC2238211CcC interfaceC2238211CcC = new InterfaceC2238211CcC() { // from class: X.1GhZ
                    @Override // X.InterfaceC2238211CcC
                    public final void LIZ() {
                        C2342981Ggn c2342981Ggn = this.LIZ;
                        c2342981Ggn.LIZ.requestDismiss(c2342981Ggn.LIZIZ);
                        this.LIZ.LJIIIIZZ("user_dismiss");
                        C2342981Ggn c2342981Ggn2 = this.LIZ;
                        QmiHandler.removeCallbacks2(c2342981Ggn2.LJ, c2342981Ggn2.LJII);
                    }
                };
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z = false;
                C1GM4 c1gm4 = null;
                if (C5830028z.LIZ() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(uniqueKey)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null && value.LIZLLL != null && LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null)) {
                    z = true;
                }
                String str2 = "";
                if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type", "dsl");
                    C2341321Ge7 c2341321Ge7 = newCardData.LIZIZ;
                    if (c2341321Ge7 == null || (c2343141Gh3LIZ3 = c2341321Ge7.LIZ()) == null || (strLJI3 = c2343141Gh3LIZ3.LJI()) == null) {
                        strLJI3 = "";
                    }
                    linkedHashMap.put("card_id", strLJI3);
                    C2322351Foc.LIZ("card_create", linkedHashMap);
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    c2343081Ggx = new C2342941Ggj(uniqueKey, (Activity) context, newCardData, value2, interfaceC2238211CcC, null);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", "native");
                    C2341321Ge7 c2341321Ge72 = newCardData.LIZIZ;
                    if (c2341321Ge72 == null || (c2343141Gh3LIZ = c2341321Ge72.LIZ()) == null || (strLJI = c2343141Gh3LIZ.LJI()) == null) {
                        strLJI = "";
                    }
                    linkedHashMap2.put("card_id", strLJI);
                    C2322351Foc.LIZ("card_create", linkedHashMap2);
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    c2343081Ggx = new C2343081Ggx(uniqueKey, (Activity) context, newCardData, value2, interfaceC2238211CcC, null);
                }
                this.LIZLLL = c2343081Ggx;
                LIZJ();
                C2343171Gh6 c2343171Gh62 = this.LIZIZ;
                if (!c2343171Gh62.e) {
                    this.LIZ.LIZIZ(c2343171Gh62, C1614906Dw.LIZ);
                }
                this.LIZ.requestShow(this.LIZIZ);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.LIZIZ.d);
                if (liveLocalLifeViewModelLIZ2 != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null) {
                    c2341021GddFl1.LIZJ = true;
                }
                TransmitHandler transmitHandler = this.LJ;
                RunnableC2343501Ghd runnableC2343501Ghd = this.LJI;
                C2343331GhM c2343331GhM = this.LIZJ;
                if (c2343331GhM != null) {
                    c1gm4 = c2343331GhM.LIZ;
                }
                if ((c1gm4 instanceof C1GM2) && (c1gm2 = (C1GM2) c1gm4) != null) {
                    j = c1gm2.LIZIZ;
                } else {
                    j = 0;
                }
                transmitHandler.postDelayed(runnableC2343501Ghd, j);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (newCardData.LJIIJ == 1) {
                    str = "change";
                } else {
                    str = "newcard";
                }
                linkedHashMap3.put("type", str);
                C2341321Ge7 c2341321Ge73 = newCardData.LIZIZ;
                if (c2341321Ge73 != null && (c2343141Gh3LIZ2 = c2341321Ge73.LIZ()) != null && (strLJI2 = c2343141Gh3LIZ2.LJI()) != null) {
                    str2 = strLJI2;
                }
                linkedHashMap3.put("card_id", str2);
                C2322351Foc.LIZ("card_show", linkedHashMap3);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Ghd] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Ghi] */
    public C2342981Ggn(InterfaceC2344361Gj1 handler, C2343171Gh6 widget) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = handler;
        this.LIZIZ = widget;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LSExpoundCard_<init>_uiHandler");
        this.LJ = transmitHandler;
        this.LJI = new Runnable() { // from class: X.1Ghd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GM4 c1gm4;
                C2342981Ggn c2342981Ggn = this.a;
                C2343331GhM c2343331GhM = c2342981Ggn.LIZJ;
                if (c2343331GhM != null) {
                    c1gm4 = c2343331GhM.LIZ;
                } else {
                    c1gm4 = null;
                }
                if (c1gm4 instanceof C1GM2) {
                    c2342981Ggn.LIZ.requestDismiss(c2342981Ggn.LIZIZ);
                    this.a.LJIIIIZZ("auto_dismiss");
                }
            }
        };
        this.LJII = new Runnable() { // from class: X.1Ghi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2342981Ggn c2342981Ggn = this.a;
                c2342981Ggn.LIZ.requestDismiss(c2342981Ggn.LIZIZ);
                this.a.LJIIIIZZ("anchor_dismiss");
            }
        };
    }

    public static boolean LJII(C2343331GhM c2343331GhM, C2343331GhM c2343331GhM2) {
        C2341321Ge7 c2341321Ge7;
        C2343141Gh3 c2343141Gh3LIZ;
        String strLJI;
        String strLJI2;
        C2343141Gh3 c2343141Gh3LIZ2;
        if (c2343331GhM != null && (c2341321Ge7 = c2343331GhM.LIZIZ) != null && (c2343141Gh3LIZ = c2341321Ge7.LIZ()) != null && (strLJI = c2343141Gh3LIZ.LJI()) != null && C2340471Gck.LIZJ(strLJI)) {
            String strLJI3 = c2343331GhM.LIZIZ.LIZ().LJI();
            C2341321Ge7 c2341321Ge72 = c2343331GhM2.LIZIZ;
            if (c2341321Ge72 != null && (c2343141Gh3LIZ2 = c2341321Ge72.LIZ()) != null) {
                strLJI2 = c2343141Gh3LIZ2.LJI();
            } else {
                strLJI2 = null;
            }
            if (Intrinsics.areEqual(strLJI3, strLJI2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
