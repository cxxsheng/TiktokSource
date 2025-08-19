package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback;

import X.C0PS0;
import X.C0PWP;
import X.C268680AYd;
import X.C269790Ab0;
import X.C269920AbD;
import X.C270180Abd;
import X.C270760AcZ;
import X.C291400BNn;
import X.C309360Bxj;
import X.C403620FlN;
import X.C648360POl;
import X.C648950PQs;
import X.C649390PSk;
import X.C650330PWa;
import X.C650570PWy;
import X.C651350PZy;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC649050PRc;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import X.InterfaceC651360PZz;
import X.InterfaceC652080Pb9;
import Y.AConsumerS102S0100000_15;
import Y.AConsumerS97S0100000_9;
import Y.AObjectS153S0100000_15;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningButtonType;
import com.bytedance.android.live.ktv.common.tuningpanel.model.TuningVolumeType;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes8.dex */
public final class KSongTuningPanelOuterCallback implements InterfaceC652080Pb9 {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(169));
    public final Map<String, C650570PWy> LIZIZ;

    @Override // X.InterfaceC652080Pb9
    public final void clearData() {
        ((CompositeDisposable) this.LIZ.getValue()).clear();
    }

    public KSongTuningPanelOuterCallback() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuningVolumeType tuningVolumeType = TuningVolumeType.EAR_BACK_VOLUME;
        linkedHashMap.put(tuningVolumeType.getValue(), new C650570PWy(tuningVolumeType.getValue()));
        TuningVolumeType tuningVolumeType2 = TuningVolumeType.VOCAL_VOLUME;
        linkedHashMap.put(tuningVolumeType2.getValue(), new C650570PWy(tuningVolumeType2.getValue()));
        TuningVolumeType tuningVolumeType3 = TuningVolumeType.CHORUS_SINGER_VOLUME;
        linkedHashMap.put(tuningVolumeType3.getValue(), new C650570PWy(tuningVolumeType3.getValue()));
        TuningVolumeType tuningVolumeType4 = TuningVolumeType.ACCOMPANIMENT_VOLUME;
        linkedHashMap.put(tuningVolumeType4.getValue(), new C650570PWy(tuningVolumeType4.getValue()));
        TuningVolumeType tuningVolumeType5 = TuningVolumeType.TONE_VOLUME;
        linkedHashMap.put(tuningVolumeType5.getValue(), new C650570PWy(tuningVolumeType5.getValue()));
        this.LIZIZ = linkedHashMap;
    }

    public final void LJFF() {
        int iRoundToInt;
        int iRoundToInt2;
        int iRoundToInt3;
        int iRoundToInt4;
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        C650570PWy c650570PWy = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.EAR_BACK_VOLUME.getValue());
        int iLJJJ = 0;
        if (c650570PWy != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt4 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJ());
            } else {
                iRoundToInt4 = 0;
            }
            c650570PWy.LIZIZ = iRoundToInt4;
            c650570PWy.LIZJ = iRoundToInt4;
        }
        C650570PWy c650570PWy2 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.VOCAL_VOLUME.getValue());
        if (c650570PWy2 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LIZJ());
            } else {
                iRoundToInt3 = 0;
            }
            c650570PWy2.LIZIZ = iRoundToInt3;
            c650570PWy2.LIZJ = iRoundToInt3;
        }
        C650570PWy c650570PWy3 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.CHORUS_SINGER_VOLUME.getValue());
        if (c650570PWy3 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJJL());
            } else {
                iRoundToInt2 = 0;
            }
            c650570PWy3.LIZIZ = iRoundToInt2;
            c650570PWy3.LIZJ = iRoundToInt2;
        }
        C650570PWy c650570PWy4 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.ACCOMPANIMENT_VOLUME.getValue());
        if (c650570PWy4 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJJJJ());
            } else {
                iRoundToInt = 0;
            }
            c650570PWy4.LIZIZ = iRoundToInt;
            c650570PWy4.LIZJ = iRoundToInt;
        }
        C650570PWy c650570PWy5 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.TONE_VOLUME.getValue());
        if (c650570PWy5 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iLJJJ = interfaceC650530PWuLIZLLL.LJJJ();
            }
            c650570PWy5.LIZIZ = iLJJJ;
            c650570PWy5.LIZJ = iLJJJ;
        }
    }

    @Override // X.InterfaceC652080Pb9
    public final void LIZJ() {
        int iIntValue;
        IRoom value;
        String ownerUserIdString;
        long id;
        MusicPanel musicPanelLJIIJ;
        Boolean boolValueOf;
        KtvMusic music;
        String strLJIJJLI;
        String enterFrom;
        KtvMusic music2;
        InterfaceC1162204Zt<IRoom> room;
        int iLJJJ;
        int iRoundToInt;
        int iRoundToInt2;
        int iRoundToInt3;
        int iRoundToInt4;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtHl12;
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        boolean z = false;
        if (c650330PWaLIZ != null && (interfaceC1162204ZtHl12 = c650330PWaLIZ.hl1()) != null) {
            iIntValue = interfaceC1162204ZtHl12.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        int iLIZIZ = C270180Abd.LIZIZ(iIntValue, 4);
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162204ZtHl1 = c650330PWaLIZ2.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(Integer.valueOf(iLIZIZ));
        }
        InterfaceC650530PWu interfaceC650530PWuLIZLLL = KSongTuningPanelHelperKt.LIZLLL();
        C650570PWy c650570PWy = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.EAR_BACK_VOLUME.getValue());
        if (c650570PWy != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt4 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJ());
            } else {
                iRoundToInt4 = 0;
            }
            c650570PWy.LIZJ = iRoundToInt4;
        }
        C650570PWy c650570PWy2 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.VOCAL_VOLUME.getValue());
        if (c650570PWy2 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt3 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LIZJ());
            } else {
                iRoundToInt3 = 0;
            }
            c650570PWy2.LIZJ = iRoundToInt3;
        }
        C650570PWy c650570PWy3 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.CHORUS_SINGER_VOLUME.getValue());
        if (c650570PWy3 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt2 = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJJL());
            } else {
                iRoundToInt2 = 0;
            }
            c650570PWy3.LIZJ = iRoundToInt2;
        }
        C650570PWy c650570PWy4 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.ACCOMPANIMENT_VOLUME.getValue());
        if (c650570PWy4 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(interfaceC650530PWuLIZLLL.LJJJJ());
            } else {
                iRoundToInt = 0;
            }
            c650570PWy4.LIZJ = iRoundToInt;
        }
        C650570PWy c650570PWy5 = (C650570PWy) ((LinkedHashMap) this.LIZIZ).get(TuningVolumeType.TONE_VOLUME.getValue());
        if (c650570PWy5 != null) {
            if (interfaceC650530PWuLIZLLL != null) {
                iLJJJ = interfaceC650530PWuLIZLLL.LJJJ();
            } else {
                iLJJJ = 0;
            }
            c650570PWy5.LIZJ = iLJJJ;
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        String str = "";
        if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        long jLJIILIIL = 0;
        if (value != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        InterfaceC651310PZu interfaceC651310PZuLJ = KSongTuningPanelHelperKt.LJ();
        if (interfaceC651310PZuLJ != null) {
            musicPanelLJIIJ = interfaceC651310PZuLJ.LJIIJ();
            if (musicPanelLJIIJ != null && (music2 = musicPanelLJIIJ.getMusic()) != null) {
                jLJIILIIL = music2.LJIILIIL();
            }
        } else {
            musicPanelLJIIJ = null;
        }
        Lazy lazy = KtvCommonConfigParams.LIZ;
        boolean enableAutoTune = C668970Q5s.LJIILLIIL().getEnableAutoTune();
        KtvContext.L1.getClass();
        DataCenterMiddlewareExKt.isMiddlewareAnchor(C0PWP.LJI().d, false);
        InterfaceC649050PRc value2 = C0PWP.LJI().tl1().getValue();
        if (value2 != null && (enterFrom = value2.getEnterFrom()) != null) {
            str = enterFrom;
        }
        if (musicPanelLJIIJ != null && (music = musicPanelLJIIJ.getMusic()) != null && (strLJIJJLI = music.LJIJJLI()) != null) {
            if (strLJIJJLI.length() > 0) {
                z = true;
            }
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        Iterator it = ((LinkedHashMap) this.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            C650570PWy c650570PWy6 = (C650570PWy) ((Map.Entry) it.next()).getValue();
            if (c650570PWy6.LIZIZ != c650570PWy6.LIZJ) {
                String liveType = C270760AcZ.LIZLLL();
                String roomType = C270760AcZ.LIZ(null);
                String functionType = C270760AcZ.LIZJ();
                String tuneType = c650570PWy6.LIZ;
                int i = c650570PWy6.LIZIZ;
                int i2 = c650570PWy6.LIZJ;
                Intrinsics.checkNotNullParameter(liveType, "liveType");
                Intrinsics.checkNotNullParameter(roomType, "roomType");
                Intrinsics.checkNotNullParameter(functionType, "functionType");
                Intrinsics.checkNotNullParameter(tuneType, "tuneType");
                InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
                if (interfaceC651360PZz != null) {
                    interfaceC651360PZz.LJIIJ(ownerUserIdString, id, liveType, roomType, functionType, jLJIILIIL, enableAutoTune, tuneType, i, i2, str, boolValueOf);
                }
            }
        }
        LJFF();
    }

    @Override // X.InterfaceC652080Pb9
    public final void LIZIZ(long j) {
        C649390PSk.LJFF(System.currentTimeMillis() - j, "adjust_music");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0108 A[PHI: r8 r10
      0x0108: PHI (r8v5 boolean) = (r8v0 boolean), (r8v6 boolean) binds: [B:57:0x012e, B:50:0x0107] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r10v7 java.lang.Boolean) = (r10v2 java.lang.Boolean), (r10v8 java.lang.Boolean) binds: [B:57:0x012e, B:50:0x0107] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131 A[PHI: r8 r10
      0x0131: PHI (r8v1 boolean) = (r8v0 boolean), (r8v5 boolean) binds: [B:57:0x012e, B:52:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0131: PHI (r10v3 java.lang.Boolean) = (r10v2 java.lang.Boolean), (r10v7 java.lang.Boolean) binds: [B:57:0x012e, B:52:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0148 A[PHI: r3
      0x0148: PHI (r3v2 boolean) = (r3v1 boolean), (r3v20 boolean) binds: [B:66:0x0144, B:29:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015f A[Catch: Exception -> 0x01b2, TryCatch #0 {Exception -> 0x01b2, blocks: (B:70:0x014e, B:72:0x015f, B:74:0x0165, B:75:0x016a), top: B:80:0x014e }] */
    @Override // X.InterfaceC652080Pb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(int[] r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.callback.KSongTuningPanelOuterCallback.LJ(int[]):void");
    }

    @Override // X.InterfaceC652080Pb9
    public final void LIZLLL(C291400BNn tuningButtonData, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(tuningButtonData, "tuningButtonData");
        TuningButtonType tuningButtonType = tuningButtonData.LIZ;
        if (tuningButtonType == TuningButtonType.ECHO_ITEM) {
            if (z) {
                str = "earphone_open";
            } else {
                str = "earphone_close";
            }
        } else if (tuningButtonType == TuningButtonType.SCORE_ITEM) {
            if (z) {
                str = "score_open";
            } else {
                str = "score_close";
            }
        } else if (tuningButtonType == TuningButtonType.ORIGIN_ITEM) {
            if (z) {
                str = "original_vocal_open";
            } else {
                str = "original_vocal_close";
            }
        } else {
            str = "";
        }
        KSongTuningPanelHelperKt.LIZJ(str);
    }

    @Override // X.InterfaceC652080Pb9
    public final void LIZ(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
        C0PS0 c0ps0LIZ;
        Disposable disposableLl1;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C403620FlN.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS893S0100000_9(observer, (Observer<Boolean>) 16), 207));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, (CompositeDisposable) this.LIZ.getValue());
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Gl1()) {
            int i = C648950PQs.g;
            c0ps0LIZ = C269920AbD.LIZ();
        } else {
            int i2 = C648360POl.g;
            c0ps0LIZ = C269790Ab0.LIZ();
        }
        if (c0ps0LIZ != null && (disposableLl1 = c0ps0LIZ.ll1(null, false, new AConsumerS97S0100000_9(observer, 0))) != null) {
            RxUtilKt.LIZIZ(disposableLl1, (CompositeDisposable) this.LIZ.getValue());
        }
        Disposable disposableKl1 = C0PWP.LJI().Kl1(null, false, new AConsumerS97S0100000_9(observer, 1));
        if (disposableKl1 != null) {
            RxUtilKt.LIZIZ(disposableKl1, (CompositeDisposable) this.LIZ.getValue());
        }
    }
}
