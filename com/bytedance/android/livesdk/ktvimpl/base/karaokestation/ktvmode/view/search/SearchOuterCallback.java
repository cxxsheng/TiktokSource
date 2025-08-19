package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search;

import X.C0XF0;
import X.C270690AcS;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C849740XEz;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655600Pgp;
import X.InterfaceC655620Pgr;
import X.InterfaceC655990PhS;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.SongListItemViewHolder;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SearchOuterCallback implements InterfaceC655620Pgr {
    public final InterfaceC655600Pgp LIZ;
    public final InterfaceC271390Ada LIZIZ;
    public final InterfaceC655010Pfs LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Map<Long, Boolean> LJ;
    public final Lazy LJFF;

    @Override // X.InterfaceC655620Pgr
    public final InterfaceC655600Pgp Te() {
        return this.LIZ;
    }

    @Override // X.InterfaceC655620Pgr
    public final void A8() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.A8();
        }
    }

    @Override // X.InterfaceC655620Pgr
    public final void U4() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.U4();
        }
    }

    @Override // X.InterfaceC655620Pgr
    public final Function1<C849740XEz, Unit> Re() {
        return AFLambdaS369S0000000_15.get$arr$(172);
    }

    @Override // X.InterfaceC655620Pgr
    public final void Pe() {
        ((LinkedHashMap) this.LJ).clear();
        this.LIZLLL.invoke();
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Pe();
        }
    }

    @Override // X.InterfaceC655620Pgr
    public final String Qe() {
        ModeType modeTypeN41;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        if (modeTypeN41 != ModeType.MUSIC_EFFECT) {
            return null;
        }
        return "music_effect";
    }

    @Override // X.InterfaceC655620Pgr
    public final boolean Ue() {
        ModeType modeTypeN41;
        InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        if (modeTypeN41 != ModeType.MUSIC_EFFECT) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Adb] */
    @Override // X.InterfaceC655620Pgr
    public final C0XF0<MusicPanel, RecyclerView.ViewHolder> We() {
        final InterfaceC655600Pgp interfaceC655600Pgp = this.LIZ;
        final InterfaceC271390Ada interfaceC271390Ada = this.LIZIZ;
        final InterfaceC655010Pfs interfaceC655010Pfs = this.LIZJ;
        final ?? r3 = new InterfaceC655990PhS(interfaceC655600Pgp, interfaceC271390Ada, interfaceC655010Pfs) { // from class: X.0Adb
            public final InterfaceC655600Pgp LIZ;
            public final InterfaceC271390Ada LIZIZ;
            public final InterfaceC655010Pfs LIZJ;

            @Override // X.InterfaceC655990PhS
            public final int LIZ() {
                return C1621630sBy.LJ(R.color.__res_0x7f06226d);
            }

            @Override // X.InterfaceC655990PhS
            public final String LIZIZ() {
                InterfaceC655600Pgp interfaceC655600Pgp2 = this.LIZ;
                if (interfaceC655600Pgp2 != null) {
                    return interfaceC655600Pgp2.b41();
                }
                return null;
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LIZLLL() {
                MutableLiveData<C271010Acy> mutableLiveDataFe1;
                C271010Acy value;
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                    return Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJII() {
                ModeType modeTypeN41;
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    modeTypeN41 = interfaceC655010Pfs2.n41();
                } else {
                    modeTypeN41 = null;
                }
                if (modeTypeN41 == ModeType.MUSIC_EFFECT) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LIZJ() {
                boolean zIsFollowing;
                InterfaceC655010Pfs interfaceC655010Pfs2;
                IBaseUser owner = C309490Bxw.LIZJ().getOwner();
                if (owner != null) {
                    zIsFollowing = owner.isFollowing();
                } else {
                    zIsFollowing = false;
                }
                boolean zLJIIJJI = C0C7H.LJIIJ().LJIIJJI();
                if (zIsFollowing || !zLJIIJJI || C270760AcZ.LJIIIIZZ() || (interfaceC655010Pfs2 = this.LIZJ) == null || !interfaceC655010Pfs2.kn()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC655990PhS
            public final String LJ() {
                ModeType modeTypeN41;
                ModeType modeTypeN412;
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    modeTypeN41 = interfaceC655010Pfs2.n41();
                } else {
                    modeTypeN41 = null;
                }
                if (modeTypeN41 == ModeType.KTV_COMPONENT) {
                    if (C270760AcZ.LJIIIIZZ()) {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119f39);
                }
                InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZJ;
                if (interfaceC655010Pfs3 != null) {
                    modeTypeN412 = interfaceC655010Pfs3.n41();
                } else {
                    modeTypeN412 = null;
                }
                if (modeTypeN412 != ModeType.MUSIC_EFFECT) {
                    return null;
                }
                return C1621630sBy.LJJIII(R.string.__res_0x7f11960f);
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJIZ(MusicPanel musicPanel) {
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.LJJIZ(musicPanel);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJI(MusicPanel musicPanel) {
                String str;
                String str2;
                String strLIZIZ;
                String strLIZ;
                boolean z;
                C270770Aca c270770AcaFC;
                if (musicPanel != null) {
                    C649390PSk.LJI(musicPanel, "start_choose");
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                    String str3 = "";
                    if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str = c270770AcaFC.LIZ) == null) {
                        str = "";
                    }
                    int i = KSongOrderSongUtilKt.LIZ;
                    HashMap<String, String> map = new HashMap<>();
                    List<String> tags = musicPanel.getMusic().getTags();
                    if (tags != null && tags.contains("原唱")) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    map.put("is_original_flag", str2);
                    String userType = C270760AcZ.LJI();
                    String strLJIJJ = musicPanel.getMusic().LJIJJ();
                    if (strLJIJJ == null) {
                        strLJIJJ = "";
                    }
                    long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                    String fromRequestType = musicPanel.getFromRequestType();
                    String artistId = musicPanel.getArtistIdsString();
                    String strLJIIJ = musicPanel.getMusic().LJIIJ();
                    if (strLJIIJ != null) {
                        str3 = strLJIIJ;
                    }
                    InterfaceC269870Ab8 interfaceC269870Ab8 = C269880Ab9.LIZ;
                    Boolean boolValueOf = null;
                    if (interfaceC269870Ab8 != null) {
                        strLIZIZ = interfaceC269870Ab8.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                    InterfaceC269870Ab8 interfaceC269870Ab82 = C269880Ab9.LIZ;
                    if (interfaceC269870Ab82 != null) {
                        strLIZ = interfaceC269870Ab82.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    Integer searchIndex = musicPanel.getSearchIndex();
                    String searchId = musicPanel.getSearchId();
                    String searchRequestId = musicPanel.getSearchRequestId();
                    String strLJIJJLI = musicPanel.getMusic().LJIJJLI();
                    if (strLJIJJLI != null) {
                        if (strLJIJJLI.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolValueOf = Boolean.valueOf(z);
                    }
                    Intrinsics.checkNotNullParameter(userType, "userType");
                    Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
                    Intrinsics.checkNotNullParameter(artistId, "artistId");
                    InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
                    if (interfaceC651360PZz != null) {
                        interfaceC651360PZz.LJIIJJI(musicPanel, str, userType, strLJIJJ, jLJIILIIL, fromRequestType, false, artistId, str3, map, strLIZIZ, strLIZ, searchIndex, searchId, searchRequestId, boolValueOf);
                    }
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZJ;
                    if (interfaceC655010Pfs3 != null && interfaceC655010Pfs3.hD0()) {
                        return true;
                    }
                    C649390PSk.LJI(musicPanel, "choose_song_limit");
                    ALogger.i("ttlive_ktv", "can't select more");
                    return false;
                }
                ALogger.i("ttlive_ktv", "panel is null");
                return false;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJIJIL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZIZ;
                if (interfaceC271390Ada2 != null) {
                    interfaceC271390Ada2.LJJIJIL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJJJIZL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZIZ;
                if (interfaceC271390Ada2 != null) {
                    interfaceC271390Ada2.LJJJJIZL(music, favoriteCallback);
                }
            }

            {
                this.LIZ = interfaceC655600Pgp;
                this.LIZIZ = interfaceC271390Ada;
                this.LIZJ = interfaceC655010Pfs;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJFF(Context context, MusicPanel musicPanel, SongListItemViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZJ;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.jT(context, musicPanel);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJIIIIZZ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC271390Ada interfaceC271390Ada2 = this.LIZIZ;
                if (interfaceC271390Ada2 != null) {
                    interfaceC271390Ada2.Di(context, musicPanel, viewHolder);
                }
            }
        };
        return new C0XF0<MusicPanel, SongListItemViewHolder>(r3) { // from class: X.0PgH
            public final InterfaceC655990PhS b;

            {
                Intrinsics.checkNotNullParameter(r3, "songListViewCallback");
                this.b = r3;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, MusicPanel musicPanel) {
                SongListItemViewHolder viewHolder2 = (SongListItemViewHolder) viewHolder;
                MusicPanel data = musicPanel;
                Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                Intrinsics.checkNotNullParameter(data, "data");
                viewHolder2.LLLJ(data, TriggerType.Bind);
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d9e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new SongListItemViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }
        };
    }

    @Override // X.InterfaceC655620Pgr
    public final Function1<C655670Pgw, Unit> Ve(DialogLoadingView dialogLoadingView) {
        return new ALambdaS488S0200000_15(this, dialogLoadingView, 79);
    }

    @Override // X.InterfaceC655620Pgr
    public final void Se(CommonSongListView commonSongListView) {
        ((LinkedHashMap) this.LJ).clear();
        ((C655690Pgy) this.LJFF.getValue()).LIZIZ(commonSongListView, new C270690AcS(this.LJ, FirstLevelTab.OrderSongTab, this.LIZ, this.LIZJ));
    }

    public SearchOuterCallback(InterfaceC655600Pgp interfaceC655600Pgp, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, Function0<Unit> exitSearchCallback) {
        Intrinsics.checkNotNullParameter(exitSearchCallback, "exitSearchCallback");
        this.LIZ = interfaceC655600Pgp;
        this.LIZIZ = interfaceC271390Ada;
        this.LIZJ = interfaceC655010Pfs;
        this.LIZLLL = exitSearchCallback;
        this.LJ = new LinkedHashMap();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(157));
    }
}
