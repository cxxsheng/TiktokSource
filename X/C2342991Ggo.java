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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342991Ggo {
    public final InterfaceC2344361Gj1 LIZ;
    public final C2343181Gh7 LIZIZ;
    public C2343341GhN LIZJ;
    public C2342921Ggh LIZLLL;
    public final TransmitHandler LJ;
    public C1907590zdC LJFF;
    public final RunnableC2343511Ghe LJI;
    public final RunnableC2343561Ghj LJII;

    public final void LIZIZ() {
        C1GM8 c1gm8;
        C2343341GhN c2343341GhN = this.LIZJ;
        if (c2343341GhN != null) {
            c1gm8 = c2343341GhN.LIZ;
        } else {
            c1gm8 = null;
        }
        if (c1gm8 instanceof C1GM6) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            this.LIZ.requestDismiss(this.LIZIZ);
            LJIIIIZZ("anchor_change");
        }
    }

    public final void LIZ() {
        C1GM8 c1gm8;
        int iIntValue;
        C2341331Ge8 c2341331Ge8;
        C2343451GhY c2343451GhYLIZIZ;
        Integer numLIZ;
        C2343341GhN c2343341GhN = this.LIZJ;
        if (c2343341GhN != null) {
            c1gm8 = c2343341GhN.LIZ;
        } else {
            c1gm8 = null;
        }
        if (c1gm8 instanceof C1GM6) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            TransmitHandler transmitHandler = this.LJ;
            RunnableC2343561Ghj runnableC2343561Ghj = this.LJII;
            C2343341GhN c2343341GhN2 = this.LIZJ;
            if (c2343341GhN2 != null && (c2341331Ge8 = c2343341GhN2.LIZIZ) != null && (c2343451GhYLIZIZ = c2341331Ge8.LIZIZ()) != null && (numLIZ = c2343451GhYLIZIZ.LIZ()) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = 3;
            }
            transmitHandler.postDelayed(runnableC2343561Ghj, iIntValue * 1000);
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJI);
        C2343131Gh2.LJIIL("204");
    }

    public final void LIZJ() {
        LinearLayout linearLayoutLJII;
        Activity activity;
        Window window;
        final C2343341GhN c2343341GhN;
        C2342921Ggh c2342921Ggh = this.LIZLLL;
        if (c2342921Ggh != null && (linearLayoutLJII = c2342921Ggh.LJII()) != null) {
            C2343181Gh7 c2343181Gh7 = this.LIZIZ;
            Context context = null;
            if (c2343181Gh7 != null) {
                context = c2343181Gh7.a;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (c2343341GhN = this.LIZJ) != null) {
                C1907590zdC c1907590zdC = new C1907590zdC("live_card", linearLayoutLJII, window, c2343341GhN.LIZLLL, 0, 0.0f, false, null, false, 2032);
                this.LJFF = c1907590zdC;
                c1907590zdC.LIZ(new FmpCallback() { // from class: X.1GfS
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        C1GM8 c1gm8;
                        C2343341GhN c2343341GhN2 = this.LIZ.LIZJ;
                        if (c2343341GhN2 != null) {
                            c1gm8 = c2343341GhN2.LIZ;
                        } else {
                            c1gm8 = null;
                        }
                        return c1gm8 instanceof C1GM6;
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
                        if (!Intrinsics.areEqual(c2343341GhN.LJII, "cood_boot") && !Intrinsics.areEqual(c2343341GhN.LJII, "enter")) {
                            j3 = 0;
                        } else {
                            j3 = c2343341GhN.LJIIIZ;
                        }
                        C2343341GhN c2343341GhN2 = c2343341GhN;
                        long j4 = (j2 - c2343341GhN2.LJIIIIZZ) - j3;
                        if (Intrinsics.areEqual(c2343341GhN2.LJII, "enter")) {
                            ILiveService liveService = TTLiveService.getLiveService();
                            if (liveService != null && (iLiveLocalLifeService = (ILiveLocalLifeService) liveService.liveLocalLifeService(ILiveLocalLifeService.class)) != null) {
                                jElapsedRealtime = iLiveLocalLifeService.getTimeStamp("enter_room", "start");
                            }
                            jElapsedRealtime = j2 - (jElapsedRealtime + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis()));
                        }
                        C2340821GdJ.LIZLLL(j, this.LIZ.LIZIZ.d, j4, String.valueOf(type.ordinal()), j3, c2343341GhN.LJII, jElapsedRealtime);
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
                C1907590zdC c1907590zdC2 = this.LJFF;
                if (c1907590zdC2 != null) {
                    c1907590zdC2.LIZIZ();
                }
            }
        }
    }

    public final boolean LJ(C2343341GhN newCardData) {
        C1GM8 c1gm8;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343341GhN c2343341GhN = this.LIZJ;
        if (c2343341GhN != null) {
            c1gm8 = c2343341GhN.LIZ;
        } else {
            c1gm8 = null;
        }
        if ((c1gm8 instanceof C1GM6) && (newCardData.LIZ instanceof C1GM9)) {
            return true;
        }
        return false;
    }

    public final boolean LJFF(C2343341GhN newCardData) {
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343341GhN c2343341GhN = this.LIZJ;
        if ((c2343341GhN == null || !(c2343341GhN.LIZ instanceof C1GM6)) && (newCardData.LIZ instanceof C1GM6)) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL(C2343341GhN newCardData) {
        C1GM8 c1gm8;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (newCardData.LIZ instanceof C1GM6) {
            C2343341GhN c2343341GhN = this.LIZJ;
            if (c2343341GhN != null) {
                c1gm8 = c2343341GhN.LIZ;
            } else {
                c1gm8 = null;
            }
            if ((c1gm8 instanceof C1GM6) && !LJII(c2343341GhN, newCardData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI(C2343341GhN newCardData) {
        C1GM8 c1gm8;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (newCardData.LIZ instanceof C1GM6) {
            C2343341GhN c2343341GhN = this.LIZJ;
            if (c2343341GhN != null) {
                c1gm8 = c2343341GhN.LIZ;
            } else {
                c1gm8 = null;
            }
            if ((c1gm8 instanceof C1GM6) && LJII(c2343341GhN, newCardData)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ(String str) {
        String strLJI;
        C2341331Ge8 c2341331Ge8;
        C2343151Gh4 c2343151Gh4LIZ;
        C2341011Gdc c2341011GdcFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.LIZIZ.d);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            c2341011GdcFl1.LIZJ = false;
        }
        C2342921Ggh c2342921Ggh = this.LIZLLL;
        if (c2342921Ggh != null) {
            c2342921Ggh.LJ("user_close");
        }
        this.LIZJ = null;
        C1907590zdC c1907590zdC = this.LJFF;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
        this.LJFF = null;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.LIZIZ.d);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.gl1() != null) {
            IRoomState value = this.LIZIZ.c.getValue();
            LiveLocalLifeUtil.LJ();
            C19FC.LIZ.LIZIZ("close", value, null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", str);
        C2343341GhN c2343341GhN = this.LIZJ;
        if (c2343341GhN == null || (c2341331Ge8 = c2343341GhN.LIZIZ) == null || (c2343151Gh4LIZ = c2341331Ge8.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322381Fof.LIZ("card_dismiss", linkedHashMap);
    }

    public final void LJIIJ(C2343341GhN newCardData) {
        C1GM8 c1gm8;
        long j;
        C1GM6 c1gm6;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        C2343341GhN c2343341GhN = this.LIZJ;
        C1GM8 c1gm82 = null;
        if (c2343341GhN != null) {
            c1gm8 = c2343341GhN.LIZ;
        } else {
            c1gm8 = null;
        }
        if (c1gm8 instanceof C1GM6) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            this.LIZJ = newCardData;
            LIZJ();
            C2342921Ggh c2342921Ggh = this.LIZLLL;
            if (c2342921Ggh != null) {
                c2342921Ggh.LIZ(newCardData.LIZIZ, 2);
            }
            TransmitHandler transmitHandler = this.LJ;
            RunnableC2343511Ghe runnableC2343511Ghe = this.LJI;
            C2343341GhN c2343341GhN2 = this.LIZJ;
            if (c2343341GhN2 != null) {
                c1gm82 = c2343341GhN2.LIZ;
            }
            if ((c1gm82 instanceof C1GM6) && (c1gm6 = (C1GM6) c1gm82) != null) {
                j = c1gm6.LIZIZ;
            } else {
                j = 0;
            }
            transmitHandler.postDelayed(runnableC2343511Ghe, j);
        }
    }

    public final void LJIIIZ(C2343341GhN newCardData) {
        String strLJI;
        C2342921Ggh c2343091Ggy;
        C2343151Gh4 c2343151Gh4LIZ;
        long j;
        String str;
        C2343151Gh4 c2343151Gh4LIZ2;
        String strLJI2;
        C1GM6 c1gm6;
        C2341011Gdc c2341011GdcFl1;
        String strLJI3;
        C2343151Gh4 c2343151Gh4LIZ3;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        MutableLiveData<C1FAQ> mutableLiveData;
        C1FAQ value;
        Intrinsics.checkNotNullParameter(newCardData, "newCardData");
        if (!(newCardData.LIZ instanceof C1GM9)) {
            QmiHandler.removeCallbacks2(this.LJ, this.LJI);
            QmiHandler.removeCallbacks2(this.LJ, this.LJII);
            if (newCardData.LIZIZ != null) {
                this.LIZJ = newCardData;
                C2343181Gh7 c2343181Gh7 = this.LIZIZ;
                String uniqueKey = c2343181Gh7.d;
                IRoomState value2 = c2343181Gh7.c.getValue();
                Context context = this.LIZIZ.a;
                InterfaceC2238221CcD interfaceC2238221CcD = new InterfaceC2238221CcD() { // from class: X.1Gha
                    @Override // X.InterfaceC2238221CcD
                    public final void LIZ() {
                        C2342991Ggo c2342991Ggo = this.LIZ;
                        c2342991Ggo.LIZ.requestDismiss(c2342991Ggo.LIZIZ);
                        this.LIZ.LJIIIIZZ("user_dismiss");
                        C2342991Ggo c2342991Ggo2 = this.LIZ;
                        QmiHandler.removeCallbacks2(c2342991Ggo2.LJ, c2342991Ggo2.LJII);
                    }
                };
                Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
                Intrinsics.checkNotNullParameter(context, "context");
                boolean z = false;
                C1GM8 c1gm8 = null;
                if (C01JS.LIZ() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(uniqueKey)) != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null && value.LIZLLL != null && LiveLocalLifeDSLEngine.LIZIZ("live_life_expound_card", null)) {
                    z = true;
                }
                String str2 = "";
                if (z) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("type", "dsl");
                    C2341331Ge8 c2341331Ge8 = newCardData.LIZIZ;
                    if (c2341331Ge8 == null || (c2343151Gh4LIZ3 = c2341331Ge8.LIZ()) == null || (strLJI3 = c2343151Gh4LIZ3.LJI()) == null) {
                        strLJI3 = "";
                    }
                    linkedHashMap.put("card_id", strLJI3);
                    C2322381Fof.LIZ("card_create", linkedHashMap);
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    c2343091Ggy = new C2342931Ggi(uniqueKey, (Activity) context, newCardData, value2, interfaceC2238221CcD, null);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("type", "native");
                    C2341331Ge8 c2341331Ge82 = newCardData.LIZIZ;
                    if (c2341331Ge82 == null || (c2343151Gh4LIZ = c2341331Ge82.LIZ()) == null || (strLJI = c2343151Gh4LIZ.LJI()) == null) {
                        strLJI = "";
                    }
                    linkedHashMap2.put("card_id", strLJI);
                    C2322381Fof.LIZ("card_create", linkedHashMap2);
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    c2343091Ggy = new C2343091Ggy(uniqueKey, (Activity) context, newCardData, value2, interfaceC2238221CcD, null);
                }
                this.LIZLLL = c2343091Ggy;
                LIZJ();
                C2343181Gh7 c2343181Gh72 = this.LIZIZ;
                if (!c2343181Gh72.e) {
                    this.LIZ.LIZIZ(c2343181Gh72, C1614906Dw.LIZ);
                }
                this.LIZ.requestShow(this.LIZIZ);
                LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.LIZIZ.d);
                if (liveLocalLifeViewModelLIZ2 != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ2.fl1()) != null) {
                    c2341011GdcFl1.LIZJ = true;
                }
                TransmitHandler transmitHandler = this.LJ;
                RunnableC2343511Ghe runnableC2343511Ghe = this.LJI;
                C2343341GhN c2343341GhN = this.LIZJ;
                if (c2343341GhN != null) {
                    c1gm8 = c2343341GhN.LIZ;
                }
                if ((c1gm8 instanceof C1GM6) && (c1gm6 = (C1GM6) c1gm8) != null) {
                    j = c1gm6.LIZIZ;
                } else {
                    j = 0;
                }
                transmitHandler.postDelayed(runnableC2343511Ghe, j);
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                if (newCardData.LJIIJ == 1) {
                    str = "change";
                } else {
                    str = "newcard";
                }
                linkedHashMap3.put("type", str);
                C2341331Ge8 c2341331Ge83 = newCardData.LIZIZ;
                if (c2341331Ge83 != null && (c2343151Gh4LIZ2 = c2341331Ge83.LIZ()) != null && (strLJI2 = c2343151Gh4LIZ2.LJI()) != null) {
                    str2 = strLJI2;
                }
                linkedHashMap3.put("card_id", str2);
                C2322381Fof.LIZ("card_show", linkedHashMap3);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Ghe] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Ghj] */
    public C2342991Ggo(InterfaceC2344361Gj1 handler, C2343181Gh7 widget) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = handler;
        this.LIZIZ = widget;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LSExpoundCard_<init>_uiHandler");
        this.LJ = transmitHandler;
        this.LJI = new Runnable() { // from class: X.1Ghe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GM8 c1gm8;
                C2342991Ggo c2342991Ggo = this.a;
                C2343341GhN c2343341GhN = c2342991Ggo.LIZJ;
                if (c2343341GhN != null) {
                    c1gm8 = c2343341GhN.LIZ;
                } else {
                    c1gm8 = null;
                }
                if (c1gm8 instanceof C1GM6) {
                    c2342991Ggo.LIZ.requestDismiss(c2342991Ggo.LIZIZ);
                    this.a.LJIIIIZZ("auto_dismiss");
                }
            }
        };
        this.LJII = new Runnable() { // from class: X.1Ghj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2342991Ggo c2342991Ggo = this.a;
                c2342991Ggo.LIZ.requestDismiss(c2342991Ggo.LIZIZ);
                this.a.LJIIIIZZ("anchor_dismiss");
            }
        };
    }

    public static boolean LJII(C2343341GhN c2343341GhN, C2343341GhN c2343341GhN2) {
        C2341331Ge8 c2341331Ge8;
        C2343151Gh4 c2343151Gh4LIZ;
        String strLJI;
        String strLJI2;
        C2343151Gh4 c2343151Gh4LIZ2;
        if (c2343341GhN != null && (c2341331Ge8 = c2343341GhN.LIZIZ) != null && (c2343151Gh4LIZ = c2341331Ge8.LIZ()) != null && (strLJI = c2343151Gh4LIZ.LJI()) != null && C2340461Gcj.LIZJ(strLJI)) {
            String strLJI3 = c2343341GhN.LIZIZ.LIZ().LJI();
            C2341331Ge8 c2341331Ge82 = c2343341GhN2.LIZIZ;
            if (c2341331Ge82 != null && (c2343151Gh4LIZ2 = c2341331Ge82.LIZ()) != null) {
                strLJI2 = c2343151Gh4LIZ2.LJI();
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
