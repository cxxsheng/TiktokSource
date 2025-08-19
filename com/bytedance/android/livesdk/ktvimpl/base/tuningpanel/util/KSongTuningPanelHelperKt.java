package com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util;

import X.C0PWP;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C270760AcZ;
import X.C309490Bxw;
import X.C650550PWw;
import X.C650560PWx;
import X.C651350PZy;
import X.InterfaceC639450Ovs;
import X.InterfaceC649050PRc;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import X.InterfaceC651360PZz;
import X.InterfaceC655010Pfs;
import android.content.Context;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningCore;
import com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.ability.KSongTuningMusicControl;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KSongTuningPanelHelperKt {
    public static final InterfaceC650530PWu LIZLLL() {
        C650550PWw c650550PWw;
        C650560PWx c650560PWx;
        KtvContext.L1.getClass();
        if (!C0PWP.LJIIIZ() && !C0PWP.LJIIIIZZ()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C650560PWx.class);
            if (!(c1627510sLSLJFF instanceof C650560PWx) || (c650560PWx = (C650560PWx) c1627510sLSLJFF) == null) {
                return null;
            }
            return c650560PWx.b;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C650550PWw.class);
        if (!(c1627510sLSLJFF2 instanceof C650550PWw) || (c650550PWw = (C650550PWw) c1627510sLSLJFF2) == null) {
            return null;
        }
        return c650550PWw.b;
    }

    public static final InterfaceC651310PZu LJ() {
        C650550PWw c650550PWw;
        C650560PWx c650560PWx;
        KtvContext.L1.getClass();
        if (!C0PWP.LJIIIZ() && !C0PWP.LJIIIIZZ()) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C650560PWx.class);
            if (!(c1627510sLSLJFF instanceof C650560PWx) || (c650560PWx = (C650560PWx) c1627510sLSLJFF) == null) {
                return null;
            }
            return c650560PWx.c;
        }
        C1627510sLS c1627510sLSLJFF2 = C183P.LJFF(C650550PWw.class);
        if (!(c1627510sLSLJFF2 instanceof C650550PWw) || (c650550PWw = (C650550PWw) c1627510sLSLJFF2) == null) {
            return null;
        }
        return c650550PWw.c;
    }

    public static final void LIZJ(String buttonType) {
        MusicPanel musicPanelLJIIJ;
        boolean z;
        HashMap<String, String> mapHashMapOf;
        String enterFrom;
        String str;
        String str2;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        InterfaceC651310PZu interfaceC651310PZuLJ = LJ();
        if (interfaceC651310PZuLJ != null && (musicPanelLJIIJ = interfaceC651310PZuLJ.LJIIJ()) != null) {
            String strLJIJJ = musicPanelLJIIJ.getMusic().LJIJJ();
            String str3 = "";
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            long jLJIILIIL = musicPanelLJIIJ.getMusic().LJIILIIL();
            String fromRequestType = musicPanelLJIIJ.getMusic().LIZIZ();
            if (fromRequestType == null) {
                fromRequestType = "";
            }
            boolean z2 = false;
            if (musicPanelLJIIJ.getFromRequestType().length() > 0) {
                fromRequestType = musicPanelLJIIJ.getFromRequestType();
            }
            String strLIZIZ = C309490Bxw.LIZIZ(musicPanelLJIIJ.getMusic());
            if (strLIZIZ.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                mapHashMapOf = null;
            } else {
                mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("song_type", strLIZIZ));
            }
            KtvContext.L1.getClass();
            InterfaceC649050PRc value = C0PWP.LJI().tl1().getValue();
            if (value == null || (enterFrom = value.getEnterFrom()) == null) {
                enterFrom = "";
            }
            if (C270760AcZ.LJIIIIZZ()) {
                str = enterFrom;
            } else {
                str = null;
            }
            if (C270760AcZ.LJIIIIZZ()) {
                str2 = "ktv_room_open";
            } else {
                str2 = null;
            }
            String strLJIJJLI = musicPanelLJIIJ.getMusic().LJIJJLI();
            if (strLJIJJLI != null) {
                if (strLJIJJLI.length() > 0) {
                    z2 = true;
                }
                boolValueOf = Boolean.valueOf(z2);
            } else {
                boolValueOf = null;
            }
            String liveType = C270760AcZ.LIZLLL();
            String roomType = C270760AcZ.LIZ(null);
            String functionType = C270760AcZ.LIZJ();
            String userType = C270760AcZ.LJI();
            String artistId = musicPanelLJIIJ.getArtistIdsString();
            String strLJIIJ = musicPanelLJIIJ.getMusic().LJIIJ();
            if (strLJIIJ != null) {
                str3 = strLJIIJ;
            }
            Intrinsics.checkNotNullParameter(liveType, "liveType");
            Intrinsics.checkNotNullParameter(roomType, "roomType");
            Intrinsics.checkNotNullParameter(functionType, "functionType");
            Intrinsics.checkNotNullParameter(userType, "userType");
            Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
            Intrinsics.checkNotNullParameter(artistId, "artistId");
            InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
            if (interfaceC651360PZz != null) {
                interfaceC651360PZz.LJIJ(buttonType, liveType, roomType, functionType, "tone_tuning", strLJIJJ, jLJIILIIL, userType, fromRequestType, artistId, str3, mapHashMapOf, enterFrom, str, str2, boolValueOf, null, musicPanelLJIIJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.content.Context r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt.LIZ(android.content.Context, java.lang.String):void");
    }

    public static final Pair<C1627510sLS, Disposable> LIZIZ(boolean z, InterfaceC639450Ovs interfaceC639450Ovs, WeakReference<Context> context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            if (interfaceC639450Ovs != null) {
                Pair pairLIZ = C183P.LIZ(KSongTuningPanelHelperKt$initKSongTuningDataContextIfNeed$1.INSTANCE);
                C650550PWw c650550PWw = (C650550PWw) pairLIZ.getFirst();
                Object second = pairLIZ.getSecond();
                KtvModeOrderSongDataContext.f.getClass();
                KSongTuningMusicControl kSongTuningMusicControl = new KSongTuningMusicControl(KtvModeOrderSongDataContext.Companion.LIZ());
                KSongTuningCore kSongTuningCore = new KSongTuningCore(interfaceC639450Ovs, kSongTuningMusicControl, context);
                kSongTuningCore.LJJLIIIJJIZ();
                c650550PWw.b = kSongTuningCore;
                c650550PWw.c = kSongTuningMusicControl;
                C183Q.LIZ(C650550PWw.class, c650550PWw);
                InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvModeOrderSongDataContext.Companion.LIZ();
                if (interfaceC655010PfsLIZ != null) {
                    interfaceC655010PfsLIZ.if0(false);
                }
                kSongTuningCore.LJJLIIJ();
                return new Pair<>(c650550PWw, second);
            }
        } else if (interfaceC639450Ovs != null) {
            Pair pairLIZ2 = C183P.LIZ(KSongTuningPanelHelperKt$initKSongTuningDataContextIfNeed$2.INSTANCE);
            C650560PWx c650560PWx = (C650560PWx) pairLIZ2.getFirst();
            Object second2 = pairLIZ2.getSecond();
            KtvComponentOrderSongDataContext.f.getClass();
            KSongTuningMusicControl kSongTuningMusicControl2 = new KSongTuningMusicControl(KtvComponentOrderSongDataContext.Companion.LIZ());
            KSongTuningCore kSongTuningCore2 = new KSongTuningCore(interfaceC639450Ovs, kSongTuningMusicControl2, context);
            kSongTuningCore2.LJJLIIIJJIZ();
            c650560PWx.b = kSongTuningCore2;
            c650560PWx.c = kSongTuningMusicControl2;
            C183Q.LIZ(C650560PWx.class, c650560PWx);
            InterfaceC655010Pfs interfaceC655010PfsLIZ2 = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ2 != null) {
                interfaceC655010PfsLIZ2.if0(false);
            }
            kSongTuningCore2.LJJLIIJ();
            return new Pair<>(c650560PWx, second2);
        }
        return new Pair<>(null, null);
    }
}
