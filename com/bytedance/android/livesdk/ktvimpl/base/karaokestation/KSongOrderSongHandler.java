package com.bytedance.android.livesdk.ktvimpl.base.karaokestation;

import X.C0BZ7;
import X.C270860Acj;
import X.C270900Acn;
import X.C271280AdP;
import X.C271340AdV;
import X.C315160CGx;
import X.C315170CGy;
import X.C671030QDq;
import X.InterfaceC270380Abx;
import X.InterfaceC271260AdN;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes51.dex */
public final class KSongOrderSongHandler implements InterfaceC271260AdN {
    public InterfaceC655010Pfs LIZ;
    public InterfaceC271390Ada LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(1140));

    @Override // X.InterfaceC271260AdN
    public final C0BZ7 LJI() {
        return C671030QDq.LIZ();
    }

    @Override // X.InterfaceC271260AdN
    public final int LJII() {
        ModeType modeTypeN41;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        return KSongOrderSongUtilKt.LJFF(modeTypeN41);
    }

    @Override // X.InterfaceC271260AdN
    public final String ej() {
        String strEj;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs == null || (strEj = interfaceC655010Pfs.ej()) == null) {
            return "";
        }
        return strEj;
    }

    @Override // X.InterfaceC271260AdN
    public final C270900Acn getRoomInfo() {
        return (C270900Acn) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC271260AdN
    public final String LIZLLL() {
        ModeType modeTypeN41;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        ModeType modeType = ModeType.MUSIC_EFFECT;
        if (modeTypeN41 != modeType) {
            return null;
        }
        return modeType.getValue();
    }

    @Override // X.InterfaceC271260AdN
    public final String LJ() {
        ModeType modeTypeN41;
        int value;
        Pair<Integer, UpdateTabType> pairGX;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        ModeType modeType = ModeType.MUSIC_EFFECT;
        if (modeTypeN41 == modeType) {
            return modeType.getValue();
        }
        InterfaceC271390Ada interfaceC271390Ada = this.LIZIZ;
        if (interfaceC271390Ada != null && (pairGX = interfaceC271390Ada.GX()) != null) {
            value = pairGX.getFirst().intValue();
        } else {
            value = FirstLevelTab.OrderSongTab.getValue();
        }
        return C271340AdV.LIZIZ(C271340AdV.LIZ(value));
    }

    @Override // X.InterfaceC271260AdN
    public final Map<String, C270860Acj> LIZJ(C271280AdP firstLevelTabData) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        return null;
    }

    @Override // X.InterfaceC271260AdN
    public final void Q3(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Q3(secondLevelTabData);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void Vc(MusicPanel musicPanel) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Vc(musicPanel);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void g4(C271280AdP firstLevelTabData) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.g4(firstLevelTabData);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void LIZ(C271280AdP firstLevelTabData, List<PlaylistLabel> list) {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
    }

    @Override // X.InterfaceC271260AdN
    public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.LJJIJIL(musicPanel, favoriteCallback);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.LJJJJIZL(musicPanel, favoriteCallback);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Oa0(context, musicPanel, viewHolder, null);
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void LJFF(boolean z, Throwable th, C271280AdP firstLevelTabData, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(firstLevelTabData, "firstLevelTabData");
        if (j > 0 && firstLevelTabData.LIZLLL == FirstLevelTab.OrderSongTab.getValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real fetch tab list success ;; duration == ");
            sb.append(System.currentTimeMillis() - j);
            ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
            if (!z) {
                C315160CGx.LIZLLL(th);
            }
        }
    }

    @Override // X.InterfaceC271260AdN
    public final void LIZIZ(boolean z, Throwable th, C270860Acj secondLevelTabData, long j) throws JSONException {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (j > 0 && Intrinsics.areEqual(secondLevelTabData.LIZ, "recommend")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real fetch song list success ;; duration == ");
            sb.append(System.currentTimeMillis() - j);
            ALogger.i("panel_first_frame_opt_tag", StringBuilderCache.release(sb));
            C315170CGy c315170CGyLIZIZ = C315160CGx.LIZIZ();
            if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
                c315170CGyLIZIZ.LJII = System.currentTimeMillis() - j;
                c315170CGyLIZIZ.LJ = System.currentTimeMillis();
            }
            if (!z) {
                C315160CGx.LIZLLL(th);
            }
        }
    }
}
