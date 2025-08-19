package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.AbstractC1443570nYm;
import X.AbstractC19783912Ly;
import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0PRG;
import X.C0PS0;
import X.C0PV5;
import X.C0PV8;
import X.C0PVA;
import X.C0PVC;
import X.C0PVD;
import X.C0PVK;
import X.C0PVL;
import X.C0PVZ;
import X.C0PW9;
import X.C0PWA;
import X.C0PWD;
import X.C0PWE;
import X.C0PWP;
import X.C0PWR;
import X.C0PXP;
import X.C12M5;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C269310AaE;
import X.C269530Aaa;
import X.C269790Ab0;
import X.C269880Ab9;
import X.C269920AbD;
import X.C269950AbG;
import X.C307620Buv;
import X.C311420C2n;
import X.C648360POl;
import X.C648770PQa;
import X.C648950PQs;
import X.C649630PTi;
import X.C650070PVa;
import X.C650160PVj;
import X.C650190PVm;
import X.C650260PVt;
import X.C650290PVw;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C936650aNA;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC649050PRc;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS93S0100000_5;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetKtvSingingHotResultResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.KtvSingRankConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.message.model.IInteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS119S0101000_15;
import kotlin.jvm.internal.ALambdaS13S0000100_5;
import kotlin.jvm.internal.ALambdaS34S0100100_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class KtvRoomAnchorController extends C0PVD {
    public static final long LJJI = ((Number) C668970Q5s.C.getValue(null, C668970Q5s.LIZ[261])).intValue() * 1000;
    public final InterfaceC649050PRc LIZ;
    public final C0PV5 LIZIZ;
    public StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> LIZJ;
    public final Function2<Integer, Long, Unit> LIZLLL;
    public C650070PVa LJ;
    public Disposable LJFF;
    public Disposable LJI;
    public final CompositeDisposable LJII;
    public final KtvContext LJIIIIZZ;
    public int LJIIIZ;
    public final String LJIIJ;
    public final List<MusicPanel> LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final C649630PTi LJIILL;
    public final String LJIILLIIL;
    public final long LJIIZILJ;
    public final boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public Disposable LJIJJLI;
    public final boolean LJIL;
    public final C0PVA LJJ;

    @Override // X.C0PVD
    public final void LJFF(C0PV8 seiModel) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
    }

    @Override // X.C0PVD
    public final void LJIIIIZZ() {
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvRoomAnchorController reset");
        sb.append(", invoke class :");
        sb.append(KtvRoomAnchorController.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        this.LJIJI = true;
        this.LJFF.dispose();
        this.LJI.dispose();
        this.LJIJJLI.dispose();
        this.LJIIIZ = -1;
        this.LJIILJJIL = true;
        this.LJIIIIZZ.Cl1().getValue().LJI(this.LJJ);
        ((ArrayList) this.LJIIJJI).clear();
        this.LJII.clear();
    }

    public final void LJIILIIL(MusicPanel musicPanel) {
        if (!this.LJIILIIL && ((KtvSingRankConfig) KtvSettingHelper.LJJLIIIJJIZ.getValue()).getEnable()) {
            this.LJIILIIL = true;
            String strLJJIFFI = musicPanel.getMusic().LJJIFFI();
            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<C12M5<GetKtvSingingHotResultResponse>> ktvSingingHotResult = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getKtvSingingHotResult(this.LJIIZILJ, KtExtFunsKt.parseLong(strLJJIFFI), strLJJIFFI, this.LJIIL / 1000, jLJIILIIL);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = ktvSingingHotResult.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, this, 89), 42), new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(this, jCurrentTimeMillis, 90), 42));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJI = disposableSubscribe;
        }
    }

    @Override // X.C0PVD
    public final void LJII(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) throws JSONException {
        C0PS0 c0ps0LIZ;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value;
        List<MusicPanel> mutableList;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl12;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged;
        Disposable disposableSubscribe;
        Disposable disposableKl1;
        Intrinsics.checkNotNullParameter(valid, "valid");
        SIDE_EFFECT side_effect = valid.LIZLLL;
        if (side_effect instanceof C0PWR) {
            LJIIIIZZ();
            return;
        }
        if (side_effect instanceof C650290PVw) {
            this.LJIILJJIL = false;
            KtvContext.L1.getClass();
            if (C0PWP.LJI().Gl1()) {
                int i = C648950PQs.g;
                c0ps0LIZ = C269920AbD.LIZ();
            } else {
                int i2 = C648360POl.g;
                c0ps0LIZ = C269790Ab0.LIZ();
            }
            if (c0ps0LIZ != null && (disposableKl1 = c0ps0LIZ.kl1(null, false, new AConsumerS102S0100000_15(this, 276))) != null) {
                RxUtilKt.LIZIZ(disposableKl1, this.LJII);
            }
            C307620Buv.f.getClass();
            C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl12 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl12.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, BuildConfig.VERSION_CODE), 42))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJII);
            }
            List<MusicPanel> listLIZJ = C269950AbG.LIZJ(this.LJIIIIZZ);
            if (listLIZJ != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZJ)) != null) {
                LJIIJJI(mutableList);
            }
            C307620Buv c307620BuvLIZIZ2 = C269530Aaa.LIZIZ();
            if (c307620BuvLIZIZ2 == null || (interfaceC1162704ZyAl1 = c307620BuvLIZIZ2.al1()) == null || (value = interfaceC1162704ZyAl1.getValue()) == null) {
                return;
            }
            LJIIJ(value);
            return;
        }
        if (!(side_effect instanceof C650260PVt)) {
            return;
        }
        LJIIIZ(2);
    }

    public final boolean LJIIL(List<MusicPanel> list) {
        Long lValueOf;
        Long lValueOf2;
        String idString;
        String idString2;
        Boolean boolValueOf;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        KtvMusic music2;
        OrderInfo orderInfoLJJ2;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        KtvMusic music3;
        KtvMusic music4;
        MusicPanel musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIJJI);
        Boolean boolValueOf2 = null;
        if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
            lValueOf = Long.valueOf(music4.LJIILIIL());
        } else {
            lValueOf = null;
        }
        MusicPanel musicPanel2 = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        if (musicPanel2 != null && (music3 = musicPanel2.getMusic()) != null) {
            lValueOf2 = Long.valueOf(music3.LJIILIIL());
        } else {
            lValueOf2 = null;
        }
        if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
            MusicPanel musicPanel3 = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIJJI);
            if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null && (orderInfoLJJ2 = music2.LJJ()) != null && (interactiveSongUserInfo2 = orderInfoLJJ2.topUser) != null) {
                idString = interactiveSongUserInfo2.getIdString();
            } else {
                idString = null;
            }
            MusicPanel musicPanel4 = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (musicPanel4 != null && (music = musicPanel4.getMusic()) != null && (orderInfoLJJ = music.LJJ()) != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                idString2 = interactiveSongUserInfo.getIdString();
            } else {
                idString2 = null;
            }
            if (Intrinsics.areEqual(idString, idString2)) {
                MusicPanel musicPanel5 = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIJJI);
                if (musicPanel5 != null) {
                    boolValueOf = Boolean.valueOf(musicPanel5.isSelfSeeing());
                } else {
                    boolValueOf = null;
                }
                MusicPanel musicPanel6 = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                if (musicPanel6 != null) {
                    boolValueOf2 = Boolean.valueOf(musicPanel6.isSelfSeeing());
                }
                if (Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void LJIILJJIL(JSONObject jSONObject) throws JSONException {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        if (this.LJIL && KtvUtilsKt.LJJ()) {
            return;
        }
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL() && !C269530Aaa.LJ()) {
            return;
        }
        if (!jSONObject.has("anchor_id")) {
            jSONObject.put("anchor_id", C0PVC.LJI(this.LJIILLIIL));
        }
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZ.LJIIJ());
        jSONObject.put("mode", this.LIZ.LJFF());
        jSONObject.put("is_in_chorus", C269530Aaa.LIZLLL());
        if (!jSONObject.has("sender_user_id")) {
            jSONObject.put("sender_user_id", C0PVC.LJI(this.LJIILLIIL));
        }
        KtvContext.L1.getClass();
        KtvCoreController value = C0PWP.LJI().nl1().getValue();
        if (value != null) {
            C311420C2n.c.getClass();
            if (!C648770PQa.LJI() && value.LJIIIIZZ != null) {
                if (value.LJFF() != null) {
                    objValueOf = Float.valueOf(r0.longValue() / 1000.0f);
                } else {
                    objValueOf = 0;
                }
                jSONObject.put("duration", objValueOf);
                if (value.LJII() != null) {
                    objValueOf2 = Float.valueOf(r0.longValue() / 1000.0f);
                } else {
                    objValueOf2 = 0;
                }
                jSONObject.put("start", objValueOf2);
                if (value.LJ() != null) {
                    objValueOf3 = Float.valueOf(r0.longValue() / 1000.0f);
                } else {
                    objValueOf3 = 0;
                }
                jSONObject.put("playTime", objValueOf3);
                jSONObject.put("song_type", 1);
            }
        }
        C650070PVa c650070PVa = this.LJ;
        if (c650070PVa != null) {
            c650070PVa.LIZ("ktv_sei", jSONObject);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0PVD
    public final void LIZJ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) {
        String idString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InteractiveSongUserInfo interactiveSongUserInfo;
        Intrinsics.checkNotNullParameter(valid, "valid");
        C0PVZ c0pvz = (C0PVZ) valid.LIZJ;
        if (c0pvz instanceof C0PWE) {
            STATE state = valid.LIZ;
            if (state instanceof C0PWA) {
                Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                MusicPanel panel = ((C0PW9) state).LIZIZ;
                Intrinsics.checkNotNullParameter(panel, "panel");
                LJIILIIL(panel);
                return;
            }
            return;
        }
        if (c0pvz instanceof C650160PVj) {
            STATE state2 = valid.LIZ;
            if (!(state2 instanceof C0PWA)) {
                return;
            }
            Intrinsics.checkNotNull(state2, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
            MusicPanel panel2 = ((C0PW9) state2).LIZIZ;
            Intrinsics.checkNotNullParameter(panel2, "panel");
            LJIILIIL(panel2);
            return;
        }
        if (!(c0pvz instanceof C0PWA)) {
            return;
        }
        C0PWA c0pwa = (C0PWA) c0pvz;
        C0PWD c0pwd = c0pwa.LIZLLL;
        float f = c0pwd.LIZ;
        long jLJIIJJI = c0pwd.LIZIZ.getMusic().LJIIJJI() * 1000;
        if (f > 0.0f && jLJIIJJI > 0 && !this.LJIJJ && f >= LJJI) {
            this.LJIJJ = true;
            MusicPanel musicPanel = c0pwa.LIZIZ;
            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
            String strLJJIFFI = musicPanel.getMusic().LJJIFFI();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Observable<AbstractC19783912Ly> observableAddSongStatusForRebroadcast = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).addSongStatusForRebroadcast(this.LJIIZILJ, KtExtFunsKt.parseLong(strLJJIFFI), strLJJIFFI, jLJIILIIL, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableAddSongStatusForRebroadcast.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 17), 42), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 18), 42));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJIJJLI = disposableSubscribe;
        }
        if (valid.LIZ instanceof C0PWE) {
            this.LJIIL = System.currentTimeMillis();
            this.LJIILIIL = false;
        }
        KtvMusic music = c0pwa.LIZIZ.getMusic();
        String currentUserIdStr = this.LJIIJ;
        Lazy lazy = KtvUtilsKt.LIZ;
        Intrinsics.checkNotNullParameter(music, "<this>");
        OrderInfo orderInfoLJJ = music.LJJ();
        if (orderInfoLJJ != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
            idString = interactiveSongUserInfo.getIdString();
        } else {
            idString = null;
        }
        if (currentUserIdStr == null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
        }
        if (!Intrinsics.areEqual(idString, currentUserIdStr)) {
            C307620Buv.f.getClass();
            if (!C269530Aaa.LIZLLL()) {
                return;
            }
        }
        C0PV8 c0pv8 = c0pwa.LIZJ;
        if (c0pv8 == null) {
            return;
        }
        LJIILL(c0pv8, c0pwa.LIZIZ);
    }

    public final void LJIIIZ(int i) throws JSONException {
        MusicPanel musicPanelLIZ;
        IInteractiveSongUserInfo topUserFlex;
        Long lValueOf;
        Long lValueOf2;
        String idString;
        String idString2;
        KtvMusic music;
        OrderInfo orderInfoLJJ;
        InteractiveSongUserInfo interactiveSongUserInfo;
        KtvMusic music2;
        OrderInfo orderInfoLJJ2;
        InteractiveSongUserInfo interactiveSongUserInfo2;
        KtvMusic music3;
        KtvMusic music4;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        List<MusicPanel> value;
        if ((this.LJFF.isDisposed() || this.LJIIIZ != i) && !this.LJIILJJIL) {
            if (this.LJIJ && this.LJIJI) {
                return;
            }
            MusicPanel musicPanelLIZIZ = this.LIZJ.LIZIZ().LIZIZ();
            C307620Buv.f.getClass();
            String nickNameFlex = null;
            if (C269530Aaa.LIZLLL()) {
                C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                    musicPanelLIZ = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) value);
                } else {
                    musicPanelLIZ = null;
                }
            } else {
                musicPanelLIZ = C269950AbG.LIZ(this.LJIIIIZZ);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anchor beginPing：");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(KtvRoomAnchorController.class.getSimpleName());
            ALogger.i("logKtvMainPath", StringBuilderCache.release(sb2));
            if (this.LJIIIZ == i && i == 1) {
                if (musicPanelLIZIZ != null && (music4 = musicPanelLIZIZ.getMusic()) != null) {
                    lValueOf = Long.valueOf(music4.LJIILIIL());
                } else {
                    lValueOf = null;
                }
                if (musicPanelLIZ != null && (music3 = musicPanelLIZ.getMusic()) != null) {
                    lValueOf2 = Long.valueOf(music3.LJIILIIL());
                } else {
                    lValueOf2 = null;
                }
                if (Intrinsics.areEqual(lValueOf, lValueOf2)) {
                    if (musicPanelLIZIZ != null && (music2 = musicPanelLIZIZ.getMusic()) != null && (orderInfoLJJ2 = music2.LJJ()) != null && (interactiveSongUserInfo2 = orderInfoLJJ2.topUser) != null) {
                        idString = interactiveSongUserInfo2.getIdString();
                    } else {
                        idString = null;
                    }
                    if (musicPanelLIZ != null && (music = musicPanelLIZ.getMusic()) != null && (orderInfoLJJ = music.LJJ()) != null && (interactiveSongUserInfo = orderInfoLJJ.topUser) != null) {
                        idString2 = interactiveSongUserInfo.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString, idString2) && (musicPanelLIZIZ != null || musicPanelLIZ != null)) {
                        return;
                    }
                }
            }
            this.LJFF.dispose();
            this.LJIIIZ = i;
            Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, ((Number) C668970Q5s.LLLLLZIL.getValue(null, C668970Q5s.LIZ[203])).longValue() * 1000, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS119S0101000_15(this, i, 12), 42));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.LJFF = disposableSubscribe;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("beginPing:state:");
            sb3.append(i);
            String strRelease2 = StringBuilderCache.release(sb3);
            if (musicPanelLIZ != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MiPushMessage.KEY_EXTRA, strRelease2);
                jSONObject.put("fullTrackLocalPath", musicPanelLIZ.getFullTrackLocalPath());
                jSONObject.put("accompanimentTrackLocalPath", musicPanelLIZ.getAccompanimentTrackLocalPath());
                jSONObject.put("lrcLocalPath", musicPanelLIZ.getLrcLocalPath());
                jSONObject.put("midiLocalPath", musicPanelLIZ.getMidiLocalPath());
                jSONObject.put("state", musicPanelLIZ.getState());
                jSONObject.put("mId", musicPanelLIZ.getMusic().LJIILIIL());
                jSONObject.put("mTitle", musicPanelLIZ.getMusic().LJIJJ());
                OrderInfo orderInfoLJJ3 = musicPanelLIZ.getMusic().LJJ();
                if (orderInfoLJJ3 != null && (topUserFlex = orderInfoLJJ3.getTopUserFlex()) != null) {
                    nickNameFlex = topUserFlex.getNickNameFlex();
                }
                jSONObject.put("to_nickName", nickNameFlex);
                jSONObject.put("source", musicPanelLIZ.getSource());
                ALogger.i(C269880Ab9.LIZIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
    }

    public final void LJIIJ(List<MusicPanel> list) {
        Integer numValueOf;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        KtvCoreController value;
        Float fValueOf;
        long jLJIILIIL;
        KtvMusic music;
        C307620Buv.f.getClass();
        if (!C269530Aaa.LIZLLL()) {
            return;
        }
        if (!C269530Aaa.LJ()) {
            ((ArrayList) this.LJIIJJI).clear();
            KtvContext.L1.getClass();
            if (C0PWP.LJI().Fl1()) {
                C0PWP.LJI().Ml1(false);
                return;
            }
            return;
        }
        if (list != null) {
            boolean zLJIIL = LJIIL(CollectionsKt___CollectionsKt.toMutableList((Collection) list));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isDiffFirst:");
            sb.append(zLJIIL);
            C269310AaE.LIZ("KtvRoomAnchorController", StringBuilderCache.release(sb));
            if (zLJIIL) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (true ^ ((MusicPanel) obj).isSelfSeeing()) {
                        arrayList.add(obj);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("KtvRoomAnchorController-newList:");
                sb2.append(arrayList.size());
                sb2.append(".currentSelectedList:");
                List<MusicPanel> list2 = this.LJIIJJI;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list2).size());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                C269310AaE.LIZ("KtvRoomAnchorController", StringBuilderCache.release(sb2));
                MusicPanel musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIJJI);
                ((ArrayList) this.LJIIJJI).clear();
                ((ArrayList) this.LJIIJJI).addAll(arrayList);
                if (arrayList.size() <= 0) {
                    LJIIIZ(0);
                    MusicPanel musicPanelLIZIZ = this.LIZJ.LIZIZ().LIZIZ();
                    if (musicPanelLIZIZ != null && (music = musicPanelLIZIZ.getMusic()) != null) {
                        jLJIILIIL = music.LJIILIIL();
                    } else {
                        jLJIILIIL = 0;
                    }
                    this.LIZJ.transition(C0PVL.LIZJ, null);
                    KtvContext.L1.getClass();
                    if (C0PWP.LJI().Fl1()) {
                        this.LIZLLL.invoke(2, Long.valueOf(jLJIILIIL));
                        C0PWP.LJI().Ml1(false);
                    }
                } else {
                    MusicPanel musicPanel2 = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    if (musicPanel2 != null) {
                        this.LIZLLL.invoke(1, Long.valueOf(musicPanel2.getMusic().LJIILIIL()));
                        KtvContext.L1.getClass();
                        if (C0PWP.LJI().Fl1()) {
                            this.LIZJ.transition(new C0PVK(musicPanel2), null);
                        } else {
                            C0PWP.LJI().Ml1(true);
                        }
                    }
                }
                KtvContext.L1.getClass();
                KtvContext ktvContextLJI = C0PWP.LJI();
                if (ktvContextLJI != null && (interfaceC1162704ZyNl1 = ktvContextLJI.nl1()) != null && (value = interfaceC1162704ZyNl1.getValue()) != null && (fValueOf = Float.valueOf(value.LIZJ())) != null && !Intrinsics.areEqual(fValueOf, 0.0f) && musicPanel != null) {
                    C0PRG c0prg = C0PRG.LIZIZ;
                    float fFloatValue = fValueOf.floatValue();
                    c0prg.getClass();
                    C0PRG.LJJIJIIJIL(musicPanel, fFloatValue);
                }
            }
        }
    }

    public final void LJIIJJI(List<MusicPanel> list) {
        Integer numValueOf;
        Long lValueOf;
        KtvMusic music;
        InterfaceC1162704Zy<KtvCoreController> interfaceC1162704ZyNl1;
        KtvCoreController value;
        Float fValueOf;
        KtvMusic music2;
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL()) {
            return;
        }
        boolean zLJIIL = LJIIL(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDiffFirst:");
        sb.append(zLJIIL);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(Boolean.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        if (zLJIIL && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (true ^ ((MusicPanel) obj).isSelfSeeing()) {
                    arrayList.add(obj);
                }
            }
            StringBuilder sb3 = new StringBuilder("KtvRoomAnchorController-newList:");
            sb3.append(arrayList.size());
            sb3.append(".currentSelectedList:");
            List<MusicPanel> list2 = this.LJIIJJI;
            if (list2 != null) {
                numValueOf = Integer.valueOf(((ArrayList) list2).size());
            } else {
                numValueOf = null;
            }
            sb3.append(numValueOf);
            String string = sb3.toString();
            ALogger.i(C269880Ab9.LIZIZ(), string + ", invoke class :" + KtvRoomAnchorController.class.getSimpleName());
            MusicPanel musicPanel = (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIIJJI);
            if (((Boolean) KtvSettingHelper.LJJJI.getValue()).booleanValue()) {
                LJIIIZ(0);
                this.LIZJ.transition(C0PVL.LIZJ, null);
            }
            ((ArrayList) this.LJIIJJI).clear();
            ((ArrayList) this.LJIIJJI).addAll(arrayList);
            long jLJIILIIL = 0;
            if (arrayList.size() <= 0) {
                LJIIIZ(0);
                MusicPanel musicPanelLIZIZ = this.LIZJ.LIZIZ().LIZIZ();
                if (musicPanelLIZIZ != null && (music2 = musicPanelLIZIZ.getMusic()) != null) {
                    jLJIILIIL = music2.LJIILIIL();
                }
                this.LIZJ.transition(C0PVL.LIZJ, null);
                KtvContext.L1.getClass();
                if (C0PWP.LJI().Fl1()) {
                    this.LIZLLL.invoke(2, Long.valueOf(jLJIILIIL));
                    C0PWP.LJI().Ml1(false);
                }
            } else {
                MusicPanel musicPanel2 = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (musicPanel2 != null) {
                    lValueOf = Long.valueOf(musicPanel2.getMusicId());
                } else {
                    lValueOf = null;
                }
                JSONObject jSONObject = new JSONObject();
                if (lValueOf != null) {
                    lValueOf.longValue();
                    jSONObject.put("songId", lValueOf.longValue());
                }
                MultiTraceData$TraceBusiness multiTraceData$TraceBusiness = MultiTraceData$TraceBusiness.KTV;
                MultiTraceData$TraceEvent multiTraceData$TraceEvent = MultiTraceData$TraceEvent.MusicPlayFlow;
                C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "anchorSendWaitingStateSei", 0, null, jSONObject, 88);
                LJIIIZ(1);
                MusicPanel musicPanel3 = (MusicPanel) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (musicPanel3 != null) {
                    if (C0PVD.LIZLLL(musicPanel3.getMusic())) {
                        this.LIZLLL.invoke(1, Long.valueOf(musicPanel3.getMusic().LJIILIIL()));
                        C0PRG c0prg = C0PRG.LIZIZ;
                        C0PRG.LJJJJJ(c0prg, musicPanel3, "be_singer");
                        C0PRG.LJJJJJ(c0prg, musicPanel3, "singer_comfirm");
                        Long lValueOf2 = Long.valueOf(musicPanel3.getMusicId());
                        String title = musicPanel3.getTitle();
                        KtvContext.L1.getClass();
                        boolean zFl1 = C0PWP.LJI().Fl1();
                        JSONObject jSONObject2 = new JSONObject();
                        if (lValueOf2 != null) {
                            lValueOf2.longValue();
                            jSONObject2.put("songId", lValueOf2.longValue());
                        }
                        if (title != null && title.length() != 0) {
                            jSONObject2.put("musicName", title);
                        }
                        jSONObject2.put("isSinger", zFl1);
                        C936650aNA.LIZIZ(multiTraceData$TraceBusiness, multiTraceData$TraceEvent, "anchorBeSinger", 0, null, jSONObject2, 88);
                        if (C0PWP.LJI().Fl1()) {
                            this.LIZJ.transition(new C0PVK(musicPanel3), null);
                        } else {
                            C0PWP.LJI().Ml1(true);
                        }
                    } else {
                        KtvContext.L1.getClass();
                        if (C0PWP.LJI().Fl1()) {
                            C0PWP.LJI().Ml1(false);
                            Function2<Integer, Long, Unit> function2 = this.LIZLLL;
                            MusicPanel musicPanelLIZIZ2 = this.LIZJ.LIZIZ().LIZIZ();
                            if (musicPanelLIZIZ2 != null && (music = musicPanelLIZIZ2.getMusic()) != null) {
                                jLJIILIIL = music.LJIILIIL();
                            }
                            function2.invoke(2, Long.valueOf(jLJIILIIL));
                        } else {
                            this.LIZJ.transition(new C650190PVm(musicPanel3), null);
                        }
                    }
                }
            }
            KtvContext.L1.getClass();
            KtvContext ktvContextLJI = C0PWP.LJI();
            if (ktvContextLJI != null && (interfaceC1162704ZyNl1 = ktvContextLJI.nl1()) != null && (value = interfaceC1162704ZyNl1.getValue()) != null && (fValueOf = Float.valueOf(value.LIZJ())) != null && !Intrinsics.areEqual(fValueOf, 0.0f) && musicPanel != null) {
                C0PRG c0prg2 = C0PRG.LIZIZ;
                float fFloatValue = fValueOf.floatValue();
                c0prg2.getClass();
                C0PRG.LJJIJIIJIL(musicPanel, fFloatValue);
            }
        }
    }

    public final void LJIILL(C0PV8 seiModel, MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(seiModel, "seiModel");
        if (seiModel.LJII() - (seiModel.LJJI() - seiModel.LJJIII()) <= 5.0f && musicPanel != null) {
            LJIILIIL(musicPanel);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // X.C0PVD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.C0PV8 r5, org.json.JSONObject r6) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "seiModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "sourceSei"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int r1 = r5.LIZLLL()
            if (r1 == 0) goto L1d
            r0 = 3
            if (r1 == r0) goto L1d
            r0 = 4
            if (r1 == r0) goto L1d
            r0 = 5
            if (r1 == r0) goto L1d
            r0 = 6
            if (r1 == r0) goto L1d
        L1c:
            return
        L1d:
            X.0Aaa r0 = X.C307620Buv.f
            r0.getClass()
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L2f
            boolean r0 = X.C269530Aaa.LJ()
            if (r0 != 0) goto L2f
            return
        L2f:
            boolean r0 = X.C269530Aaa.LIZLLL()
            if (r0 == 0) goto L8e
            X.0Buv r0 = X.C269530Aaa.LIZIZ()
            if (r0 == 0) goto L6a
            X.04Zy r0 = r0.al1()
            if (r0 == 0) goto L6a
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L6a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
        L4f:
            if (r0 == 0) goto L6a
            com.bytedance.android.livesdk.message.model.KtvMusic r3 = r0.getMusic()
            if (r3 == 0) goto L6a
            long r1 = r5.LJIIIZ()
            java.lang.String r0 = r5.LJJII()
            boolean r1 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIJJ(r1, r3, r0)
            r0 = 1
            if (r1 != r0) goto L6a
            r0 = 2
            r4.LJIIIZ(r0)
        L6a:
            X.0PQa r0 = X.C311420C2n.c
            r0.getClass()
            boolean r0 = X.C648770PQa.LJI()
            if (r0 != 0) goto L78
            r4.LJIILJJIL(r6)
        L78:
            int r0 = r5.LIZLLL()
            if (r0 != 0) goto L1c
            com.bytedance.android.live.core.utils.StateMachine<X.0PVZ, X.0PVc, X.0PVs> r0 = r4.LIZJ
            java.lang.Object r0 = r0.LIZIZ()
            X.0PVZ r0 = (X.C0PVZ) r0
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = r0.LIZIZ()
            r4.LJIILL(r5, r0)
            return
        L8e:
            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
            r0.getClass()
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = X.C269950AbG.LIZ(r0)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController.LJI(X.0PV8, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0PVA, X.0PXP] */
    public KtvRoomAnchorController(InterfaceC649050PRc ktvRoomProvider, C0PV5 dataEntity, StateMachine<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> stateMachine, Function2<? super Integer, ? super Long, Unit> singerUpdateAction) throws JSONException {
        Intrinsics.checkNotNullParameter(ktvRoomProvider, "ktvRoomProvider");
        Intrinsics.checkNotNullParameter(dataEntity, "dataEntity");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(singerUpdateAction, "singerUpdateAction");
        this.LIZ = ktvRoomProvider;
        this.LIZIZ = dataEntity;
        this.LIZJ = stateMachine;
        this.LIZLLL = singerUpdateAction;
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.LJFF = emptyDisposable;
        this.LJI = emptyDisposable;
        this.LJII = new CompositeDisposable();
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        this.LJIIIIZZ = ktvContextLJI;
        this.LJIIIZ = -1;
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        currentUserIdStr.toString();
        this.LJIIJ = currentUserIdStr;
        this.LJIIJJI = new ArrayList();
        this.LJIILL = new C649630PTi();
        this.LJIILLIIL = dataEntity.getRoomEntity().LIZ();
        this.LJIIZILJ = dataEntity.getRoomEntity().getRoomId();
        ReadOnlyProperty readOnlyProperty = C668970Q5s.A;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.LJIJ = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[259])).booleanValue();
        this.LJIJJLI = emptyDisposable;
        this.LJIL = ((Boolean) C668970Q5s.B.getValue(null, kPropertyArr[260])).booleanValue();
        ?? r2 = new C0PXP() { // from class: X.0PVA
            @Override // X.C0PXP
            public final boolean je1(C650240PVr result) {
                Intrinsics.checkNotNullParameter(result, "result");
                AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
                if (abstractC650230PVq instanceof C649780PTx) {
                    if (!Intrinsics.areEqual(abstractC650230PVq.LIZ(), this.a.LIZIZ.currentUidString())) {
                        C649780PTx c649780PTx = (C649780PTx) result.LIZIZ;
                        if (Intrinsics.areEqual(c649780PTx.LIZIZ(), this.a.LIZIZ.getRoomEntity().LIZ())) {
                            return true;
                        }
                    }
                    if (this.a.LJIIIIZZ.il1().getValue().intValue() == 8) {
                        return true;
                    }
                }
                AbstractC650230PVq abstractC650230PVq2 = result.LIZIZ;
                if (abstractC650230PVq2 instanceof C0AEI) {
                    if (Intrinsics.areEqual(((C0AEI) abstractC650230PVq2).LIZIZ(), this.a.LIZIZ.getRoomEntity().LIZ())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
            @Override // X.C0PXP
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void ad(X.C650240PVr r14) throws org.json.JSONException {
                /*
                    r13 = this;
                    java.lang.String r0 = "result"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    X.0PVq r3 = r14.LIZIZ
                    boolean r0 = r3 instanceof X.C649780PTx
                    r9 = 0
                    if (r0 == 0) goto Lae
                    X.0PTx r3 = (X.C649780PTx) r3
                Le:
                    if (r3 == 0) goto L8b
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController r1 = r13.a
                    org.json.JSONObject r2 = new org.json.JSONObject
                    java.lang.String r0 = r14.LIZ
                    r2.<init>(r0)
                    r1.getClass()
                    int r2 = r3.LIZJ()
                    r0 = -1
                    if (r2 != r0) goto La9
                    X.0PSQ r0 = X.C0PSP.e
                    r0.getClass()
                    boolean r0 = X.C0PSQ.LJFF(r9)
                    if (r0 == 0) goto La9
                    X.0PTi r8 = r1.LJIILL
                    float r7 = r3.LJII()
                    int r6 = r3.LJFF()
                    X.0PSP r5 = X.C0PSQ.LIZIZ()
                    if (r5 == 0) goto L59
                    X.0alE r4 = r5.c
                    kotlin.reflect.KProperty<java.lang.Object>[] r2 = X.C0PSP.f
                    r0 = 0
                    r0 = r2[r0]
                    java.lang.Object r0 = r4.LIZ(r5, r0)
                    X.06eq r0 = (X.InterfaceC1702506eq) r0
                    if (r0 == 0) goto L59
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.live.ktv.common.model.api.MidiConfig r0 = (com.bytedance.android.live.ktv.common.model.api.MidiConfig) r0
                    if (r0 == 0) goto L59
                    java.util.Map r9 = r0.getRange()
                L59:
                    int r10 = r8.LIZIZ(r7, r6, r9)
                L5d:
                    float r4 = r3.LJIIJ()
                    float r5 = r3.LJIIIZ()
                    float r6 = r3.LJII()
                    int r7 = r3.LJFF()
                    int r8 = r3.LJ()
                    java.lang.String r9 = r3.LIZIZ()
                    java.lang.String r11 = r3.LJIIIIZZ()
                    r0 = 1
                    java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
                    org.json.JSONObject r2 = X.C0PVC.LIZ(r4, r5, r6, r7, r8, r9, r10, r11, r12)
                    X.0PVa r1 = r1.LJ
                    if (r1 == 0) goto L8b
                    java.lang.String r0 = "ktv_midi_sei"
                    r1.LIZ(r0, r2)
                L8b:
                    X.0PVq r1 = r14.LIZIZ
                    boolean r0 = r1 instanceof X.C0AEI
                    if (r0 == 0) goto La8
                    if (r1 == 0) goto La8
                    com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomAnchorController r1 = r13.a
                    org.json.JSONObject r2 = new org.json.JSONObject
                    java.lang.String r0 = r14.LIZ
                    r2.<init>(r0)
                    r1.getClass()
                    X.0PVa r1 = r1.LJ
                    if (r1 == 0) goto La8
                    java.lang.String r0 = "ktv_score_sei"
                    r1.LIZ(r0, r2)
                La8:
                    return
                La9:
                    int r10 = r3.LIZJ()
                    goto L5d
                Lae:
                    r3 = r9
                    goto Le
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0PVA.ad(X.0PVr):void");
            }
        };
        this.LJJ = r2;
        LJIIIZ(0);
        ktvContextLJI.Cl1().getValue().LIZJ(r2, 5.0f);
    }
}
