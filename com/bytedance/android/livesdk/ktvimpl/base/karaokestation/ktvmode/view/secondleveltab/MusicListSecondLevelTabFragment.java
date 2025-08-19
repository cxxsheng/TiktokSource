package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab;

import X.C0XF0;
import X.C270650AcO;
import X.C270860Acj;
import X.C271010Acy;
import X.C307640Bux;
import X.C315160CGx;
import X.C315170CGy;
import X.C655100Pg1;
import X.C655290PgK;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C655720Ph1;
import X.C655730Ph2;
import X.C655950PhO;
import X.C849740XEz;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import X.InterfaceC655990PhS;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonSongListView;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.TriggerType;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.SongListItemViewHolder;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MusicListSecondLevelTabFragment extends CommonDefaultSecondLevelTabFragment {
    public static final C655100Pg1 Companion = new C655100Pg1();
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public final List<String> businessTabNameList;
    public final Lazy delayRunnable$delegate;
    public boolean isFirstLoad;
    public final Lazy itemExposureCheckHelper$delegate;
    public final Lazy itemExposureListener$delegate;
    public C655720Ph1 ktvLabelBannerViewBinder;
    public final Map<Long, Boolean> lastExposureItemMap;
    public final Lazy room$delegate;

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(C270860Acj c270860Acj, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        Companion.getClass();
        return C655100Pg1.LIZ(c270860Acj, interfaceC271390Ada, interfaceC655010Pfs);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvmode/view/secondleveltab/MusicListSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MusicListSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public Function1<C849740XEz, Unit> getCustomItemViewBinderAction() {
        return new ALambdaS899S0100000_15(this, 450);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public Function1<C655670Pgw, Unit> getHandleLoadMoreAction() {
        return new ALambdaS899S0100000_15(this, 451);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void resetData() {
        this.lastExposureItemMap.clear();
    }

    public MusicListSecondLevelTabFragment() {
        this(new C270860Acj(0, 0, 65535), null, null);
    }

    private final Function0<Unit> getDelayRunnable() {
        return (Function0) this.delayRunnable$delegate.getValue();
    }

    private final C655690Pgy getItemExposureCheckHelper() {
        return (C655690Pgy) this.itemExposureCheckHelper$delegate.getValue();
    }

    private final C270650AcO getItemExposureListener() {
        return (C270650AcO) this.itemExposureListener$delegate.getValue();
    }

    public final IRoom getRoom() {
        return (IRoom) this.room$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C655730Ph2 c655730Ph2;
        C655720Ph1 c655720Ph1 = this.ktvLabelBannerViewBinder;
        if (c655720Ph1 != null && (c655730Ph2 = c655720Ph1.c) != null) {
            c655730Ph2.release();
        }
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() {
        super.initData();
        getItemExposureCheckHelper().LIZIZ(getMusicListRecyclerView(), getItemExposureListener());
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null) {
            commonOrderSongViewModel.gv(this, new AObjectS153S0100000_15(this, BuildConfig.VERSION_CODE));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0Adc] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0Adc] */
    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public C0XF0<MusicPanel, RecyclerView.ViewHolder> createCommonSongListItemViewBinder() {
        String str = getSecondLevelTabData().LIZ;
        if (Intrinsics.areEqual(str, "sung")) {
            final InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
            final InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            final ?? r2 = new InterfaceC655990PhS(commonOrderSongViewModel, interfaceC655010Pfs) { // from class: X.0Adc
                public final InterfaceC271390Ada LIZ;
                public final InterfaceC655010Pfs LIZIZ;

                @Override // X.InterfaceC655990PhS
                public final String LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC655990PhS
                public final int LIZ() {
                    return C1621630sBy.LJ(R.color.__res_0x7f06226d);
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LIZLLL() {
                    MutableLiveData<C271010Acy> mutableLiveDataFe1;
                    C271010Acy value;
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
                    if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                        return Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
                    }
                    return false;
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LJII() {
                    ModeType modeTypeN41;
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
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
                    if (zIsFollowing || !zLJIIJJI || C270760AcZ.LJIIIIZZ() || (interfaceC655010Pfs2 = this.LIZIZ) == null || !interfaceC655010Pfs2.kn()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC655990PhS
                public final String LJ() {
                    ModeType modeTypeN41;
                    ModeType modeTypeN412;
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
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
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZIZ;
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
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
                    if (interfaceC655010Pfs2 != null) {
                        interfaceC655010Pfs2.LJJIZ(musicPanel);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LJI(MusicPanel musicPanel) {
                    String str2;
                    String str3;
                    String str4;
                    String string;
                    C651420Pa5 c651420Pa5Yc0;
                    Long lValueOf;
                    String string2;
                    C651420Pa5 c651420Pa5Yc02;
                    Long lValueOf2;
                    C651420Pa5 c651420Pa5Yc03;
                    String strLJIJJLI;
                    PersonalSongInfo personalSongInfoLJJII;
                    String str5;
                    InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
                    Map<String, String> map;
                    Map<String, String> map2;
                    C270770Aca c270770AcaFC;
                    if (musicPanel != null) {
                        C649390PSk.LJI(musicPanel, "start_choose");
                        InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
                        if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str2 = c270770AcaFC.LIZ) == null) {
                            str2 = "";
                        }
                        int i = KSongOrderSongUtilKt.LIZ;
                        String fromRequestType = musicPanel.getFromRequestType();
                        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                        Integer numValueOf = null;
                        if ((filter instanceof IMiddlewarePageFilter) && filter != null && (map2 = filter.getMap()) != null) {
                            str3 = map2.get("enter_from_merge");
                        } else {
                            str3 = null;
                        }
                        if (Intrinsics.areEqual(str3, "single_song")) {
                            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                            if ((filter2 instanceof IMiddlewarePageFilter) && filter2 != null && (map = filter2.getMap()) != null) {
                                str5 = map.get("enter_method");
                            } else {
                                str5 = null;
                            }
                            if (Intrinsics.areEqual(str5, "song")) {
                                C650040PUx.o.getClass();
                                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                                if (c650040PUxLIZ != null && (interfaceC1162204ZtEl1 = c650040PUxLIZ.el1()) != null && musicPanel.getMusic().LJIILIIL() == interfaceC1162204ZtEl1.getValue().longValue()) {
                                    fromRequestType = "from_detail_pop_music";
                                }
                            }
                        }
                        String strLJIJJ = musicPanel.getMusic().LJIJJ();
                        if (strLJIJJ == null) {
                            strLJIJJ = "";
                        }
                        long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                        Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
                        HashMap map3 = new HashMap();
                        map3.put("from_request_type", fromRequestType);
                        if (jLJIILIIL > 0) {
                            map3.put("song_id", String.valueOf(jLJIILIIL));
                        }
                        map3.put("live_type", KtvLoggerHelper.LJJIIZI());
                        KtvLoggerHelper.LJJII(map3);
                        map3.put("enter_from", str2);
                        map3.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
                        map3.put("song_name", strLJIJJ);
                        String str6 = "0";
                        map3.put("is_play_all", "0");
                        if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
                            C270210Abg.LIZ(musicPanel, map3, true);
                        }
                        C269520AaZ.LIZIZ(map3);
                        C271180AdF.LJIIJJI(map3);
                        C271180AdF.LJIIL(map3);
                        map3.put("midi_score", "");
                        KtvMusic music = musicPanel.getMusic();
                        if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
                            double midiScore = personalSongInfoLJJII.getMidiScore();
                            if (midiScore > 0.0d) {
                                map3.put("midi_score", String.valueOf(midiScore));
                            }
                        }
                        KtvMusic music2 = musicPanel.getMusic();
                        if (music2 == null || (strLJIJJLI = music2.LJIJJLI()) == null || strLJIJJLI.length() == 0) {
                            str4 = "0";
                        } else {
                            str4 = ProfileManager.VERSION;
                        }
                        map3.put("is_midi", str4);
                        if (C0PSE.LIZ()) {
                            C0PR1 c0pr1 = C0PR0.d;
                            c0pr1.getClass();
                            C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                            if (c0pscLIZIZ != null && (c651420Pa5Yc03 = c0pscLIZIZ.Yc0()) != null) {
                                numValueOf = Integer.valueOf(c651420Pa5Yc03.LJFF);
                            }
                            map3.put("goal_type", KtvLoggerHelper.LJJIIJ(numValueOf));
                            c0pr1.getClass();
                            C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
                            if (c0pscLIZIZ2 == null || (c651420Pa5Yc02 = c0pscLIZIZ2.Yc0()) == null || (lValueOf2 = Long.valueOf(c651420Pa5Yc02.LIZLLL)) == null || (string = lValueOf2.toString()) == null) {
                                string = "0";
                            }
                            map3.put("play_time", string);
                            c0pr1.getClass();
                            C0PSC c0pscLIZIZ3 = C0PR1.LIZIZ();
                            if (c0pscLIZIZ3 != null && (c651420Pa5Yc0 = c0pscLIZIZ3.Yc0()) != null && (lValueOf = Long.valueOf(c651420Pa5Yc0.LIZJ)) != null && (string2 = lValueOf.toString()) != null) {
                                str6 = string2;
                            }
                            map3.put("goal", str6);
                        }
                        KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, map3);
                        C648850PQi.LIZIZ(map3);
                        map3.put("order_limit", C648850PQi.LJFF(C648850PQi.LIZJ));
                        map3.put("join_limit", C648850PQi.LJFF(C648850PQi.LIZLLL));
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_request_button_click", map3, IRoom.class, new C274780Aj3());
                        InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZIZ;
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

                {
                    this.LIZ = commonOrderSongViewModel;
                    this.LIZIZ = interfaceC655010Pfs;
                }

                @Override // X.InterfaceC655990PhS
                public final void LJJIJIL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                    if (interfaceC271390Ada != null) {
                        interfaceC271390Ada.LJJIJIL(music, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final void LJJJJIZL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                    if (interfaceC271390Ada != null) {
                        interfaceC271390Ada.LJJJJIZL(music, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final void LJFF(Context context, MusicPanel musicPanel, SongListItemViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.LIZIZ;
                    if (interfaceC655010Pfs2 != null) {
                        interfaceC655010Pfs2.jT(context, musicPanel);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final void LJIIIIZZ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                    if (interfaceC271390Ada != null) {
                        interfaceC271390Ada.Di(context, musicPanel, viewHolder);
                    }
                }
            };
            return new C0XF0<MusicPanel, C655950PhO>(r2) { // from class: X.0PgJ
                public final InterfaceC655990PhS b;

                {
                    Intrinsics.checkNotNullParameter(r2, "songListViewCallback");
                    this.b = r2;
                }

                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder viewHolder, MusicPanel musicPanel) {
                    C655950PhO viewHolder2 = (C655950PhO) viewHolder;
                    MusicPanel data = musicPanel;
                    Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
                    Intrinsics.checkNotNullParameter(data, "data");
                    viewHolder2.LLLJ(data, TriggerType.Bind);
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    InterfaceC655990PhS interfaceC655990PhS = this.b;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3da0, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C655950PhO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC655990PhS);
                }
            };
        }
        if (Intrinsics.areEqual(str, "want_listen")) {
            final InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
            final InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            return new C655290PgK(new InterfaceC655990PhS(commonOrderSongViewModel2, interfaceC655010Pfs2) { // from class: X.0PgF
                public final InterfaceC271390Ada LIZ;
                public final InterfaceC655010Pfs LIZIZ;

                @Override // X.InterfaceC655990PhS
                public final String LIZIZ() {
                    return null;
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LIZJ() {
                    return false;
                }

                @Override // X.InterfaceC655990PhS
                public final void LJFF(Context context, MusicPanel musicPanel, SongListItemViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LJII() {
                    return true;
                }

                @Override // X.InterfaceC655990PhS
                public final int LIZ() {
                    return C1621630sBy.LJ(R.color.__res_0x7f06226d);
                }

                @Override // X.InterfaceC655990PhS
                public final String LJ() {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119f37);
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LIZLLL() {
                    MutableLiveData<C271010Acy> mutableLiveDataFe1;
                    C271010Acy value;
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZIZ;
                    if (interfaceC655010Pfs3 != null && (mutableLiveDataFe1 = interfaceC655010Pfs3.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                        return Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
                    }
                    return false;
                }

                @Override // X.InterfaceC655990PhS
                public final void LJJIZ(MusicPanel musicPanel) {
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZIZ;
                    if (interfaceC655010Pfs3 != null) {
                        interfaceC655010Pfs3.LJJIZ(musicPanel);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final boolean LJI(MusicPanel musicPanel) {
                    long jLJIILIIL;
                    boolean zLJFF;
                    KtvMusic music;
                    if (musicPanel != null && (music = musicPanel.getMusic()) != null) {
                        jLJIILIIL = music.LJIILIIL();
                    } else {
                        jLJIILIIL = 0;
                    }
                    InterfaceC269870Ab8 interfaceC269870Ab8 = C269880Ab9.LIZ;
                    if (interfaceC269870Ab8 != null) {
                        zLJFF = interfaceC269870Ab8.LJFF(jLJIILIIL);
                    } else {
                        zLJFF = false;
                    }
                    return !zLJFF;
                }

                {
                    this.LIZ = commonOrderSongViewModel2;
                    this.LIZIZ = interfaceC655010Pfs2;
                }

                @Override // X.InterfaceC655990PhS
                public final void LJJIJIL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                    if (interfaceC271390Ada != null) {
                        interfaceC271390Ada.LJJIJIL(music, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final void LJJJJIZL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(music, "music");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                    if (interfaceC271390Ada != null) {
                        interfaceC271390Ada.LJJJJIZL(music, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC655990PhS
                public final void LJIIIIZZ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    InterfaceC655010Pfs interfaceC655010Pfs3 = this.LIZIZ;
                    if (interfaceC655010Pfs3 != null) {
                        interfaceC655010Pfs3.hl0(context, musicPanel, viewHolder);
                    }
                }
            });
        }
        final InterfaceC271390Ada commonOrderSongViewModel3 = getCommonOrderSongViewModel();
        final InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        final ?? r22 = new InterfaceC655990PhS(commonOrderSongViewModel3, interfaceC655010Pfs3) { // from class: X.0Adc
            public final InterfaceC271390Ada LIZ;
            public final InterfaceC655010Pfs LIZIZ;

            @Override // X.InterfaceC655990PhS
            public final String LIZIZ() {
                return null;
            }

            @Override // X.InterfaceC655990PhS
            public final int LIZ() {
                return C1621630sBy.LJ(R.color.__res_0x7f06226d);
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LIZLLL() {
                MutableLiveData<C271010Acy> mutableLiveDataFe1;
                C271010Acy value;
                InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                if (interfaceC655010Pfs22 != null && (mutableLiveDataFe1 = interfaceC655010Pfs22.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                    return Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJII() {
                ModeType modeTypeN41;
                InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                if (interfaceC655010Pfs22 != null) {
                    modeTypeN41 = interfaceC655010Pfs22.n41();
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
                InterfaceC655010Pfs interfaceC655010Pfs22;
                IBaseUser owner = C309490Bxw.LIZJ().getOwner();
                if (owner != null) {
                    zIsFollowing = owner.isFollowing();
                } else {
                    zIsFollowing = false;
                }
                boolean zLJIIJJI = C0C7H.LJIIJ().LJIIJJI();
                if (zIsFollowing || !zLJIIJJI || C270760AcZ.LJIIIIZZ() || (interfaceC655010Pfs22 = this.LIZIZ) == null || !interfaceC655010Pfs22.kn()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC655990PhS
            public final String LJ() {
                ModeType modeTypeN41;
                ModeType modeTypeN412;
                InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                if (interfaceC655010Pfs22 != null) {
                    modeTypeN41 = interfaceC655010Pfs22.n41();
                } else {
                    modeTypeN41 = null;
                }
                if (modeTypeN41 == ModeType.KTV_COMPONENT) {
                    if (C270760AcZ.LJIIIIZZ()) {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119f39);
                }
                InterfaceC655010Pfs interfaceC655010Pfs32 = this.LIZIZ;
                if (interfaceC655010Pfs32 != null) {
                    modeTypeN412 = interfaceC655010Pfs32.n41();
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
                InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                if (interfaceC655010Pfs22 != null) {
                    interfaceC655010Pfs22.LJJIZ(musicPanel);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final boolean LJI(MusicPanel musicPanel) {
                String str2;
                String str3;
                String str4;
                String string;
                C651420Pa5 c651420Pa5Yc0;
                Long lValueOf;
                String string2;
                C651420Pa5 c651420Pa5Yc02;
                Long lValueOf2;
                C651420Pa5 c651420Pa5Yc03;
                String strLJIJJLI;
                PersonalSongInfo personalSongInfoLJJII;
                String str5;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtEl1;
                Map<String, String> map;
                Map<String, String> map2;
                C270770Aca c270770AcaFC;
                if (musicPanel != null) {
                    C649390PSk.LJI(musicPanel, "start_choose");
                    InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                    if (interfaceC655010Pfs22 == null || (c270770AcaFC = interfaceC655010Pfs22.FC()) == null || (str2 = c270770AcaFC.LIZ) == null) {
                        str2 = "";
                    }
                    int i = KSongOrderSongUtilKt.LIZ;
                    String fromRequestType = musicPanel.getFromRequestType();
                    ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                    Integer numValueOf = null;
                    if ((filter instanceof IMiddlewarePageFilter) && filter != null && (map2 = filter.getMap()) != null) {
                        str3 = map2.get("enter_from_merge");
                    } else {
                        str3 = null;
                    }
                    if (Intrinsics.areEqual(str3, "single_song")) {
                        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                        if ((filter2 instanceof IMiddlewarePageFilter) && filter2 != null && (map = filter2.getMap()) != null) {
                            str5 = map.get("enter_method");
                        } else {
                            str5 = null;
                        }
                        if (Intrinsics.areEqual(str5, "song")) {
                            C650040PUx.o.getClass();
                            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                            if (c650040PUxLIZ != null && (interfaceC1162204ZtEl1 = c650040PUxLIZ.el1()) != null && musicPanel.getMusic().LJIILIIL() == interfaceC1162204ZtEl1.getValue().longValue()) {
                                fromRequestType = "from_detail_pop_music";
                            }
                        }
                    }
                    String strLJIJJ = musicPanel.getMusic().LJIJJ();
                    if (strLJIJJ == null) {
                        strLJIJJ = "";
                    }
                    long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                    Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
                    HashMap map3 = new HashMap();
                    map3.put("from_request_type", fromRequestType);
                    if (jLJIILIIL > 0) {
                        map3.put("song_id", String.valueOf(jLJIILIIL));
                    }
                    map3.put("live_type", KtvLoggerHelper.LJJIIZI());
                    KtvLoggerHelper.LJJII(map3);
                    map3.put("enter_from", str2);
                    map3.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
                    map3.put("song_name", strLJIJJ);
                    String str6 = "0";
                    map3.put("is_play_all", "0");
                    if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
                        C270210Abg.LIZ(musicPanel, map3, true);
                    }
                    C269520AaZ.LIZIZ(map3);
                    C271180AdF.LJIIJJI(map3);
                    C271180AdF.LJIIL(map3);
                    map3.put("midi_score", "");
                    KtvMusic music = musicPanel.getMusic();
                    if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
                        double midiScore = personalSongInfoLJJII.getMidiScore();
                        if (midiScore > 0.0d) {
                            map3.put("midi_score", String.valueOf(midiScore));
                        }
                    }
                    KtvMusic music2 = musicPanel.getMusic();
                    if (music2 == null || (strLJIJJLI = music2.LJIJJLI()) == null || strLJIJJLI.length() == 0) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    map3.put("is_midi", str4);
                    if (C0PSE.LIZ()) {
                        C0PR1 c0pr1 = C0PR0.d;
                        c0pr1.getClass();
                        C0PSC c0pscLIZIZ = C0PR1.LIZIZ();
                        if (c0pscLIZIZ != null && (c651420Pa5Yc03 = c0pscLIZIZ.Yc0()) != null) {
                            numValueOf = Integer.valueOf(c651420Pa5Yc03.LJFF);
                        }
                        map3.put("goal_type", KtvLoggerHelper.LJJIIJ(numValueOf));
                        c0pr1.getClass();
                        C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
                        if (c0pscLIZIZ2 == null || (c651420Pa5Yc02 = c0pscLIZIZ2.Yc0()) == null || (lValueOf2 = Long.valueOf(c651420Pa5Yc02.LIZLLL)) == null || (string = lValueOf2.toString()) == null) {
                            string = "0";
                        }
                        map3.put("play_time", string);
                        c0pr1.getClass();
                        C0PSC c0pscLIZIZ3 = C0PR1.LIZIZ();
                        if (c0pscLIZIZ3 != null && (c651420Pa5Yc0 = c0pscLIZIZ3.Yc0()) != null && (lValueOf = Long.valueOf(c651420Pa5Yc0.LIZJ)) != null && (string2 = lValueOf.toString()) != null) {
                            str6 = string2;
                        }
                        map3.put("goal", str6);
                    }
                    KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, map3);
                    C648850PQi.LIZIZ(map3);
                    map3.put("order_limit", C648850PQi.LJFF(C648850PQi.LIZJ));
                    map3.put("join_limit", C648850PQi.LJFF(C648850PQi.LIZLLL));
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_request_button_click", map3, IRoom.class, new C274780Aj3());
                    InterfaceC655010Pfs interfaceC655010Pfs32 = this.LIZIZ;
                    if (interfaceC655010Pfs32 != null && interfaceC655010Pfs32.hD0()) {
                        return true;
                    }
                    C649390PSk.LJI(musicPanel, "choose_song_limit");
                    ALogger.i("ttlive_ktv", "can't select more");
                    return false;
                }
                ALogger.i("ttlive_ktv", "panel is null");
                return false;
            }

            {
                this.LIZ = commonOrderSongViewModel3;
                this.LIZIZ = interfaceC655010Pfs3;
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJIJIL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.LJJIJIL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJJJJIZL(MusicPanel music, InterfaceC270380Abx favoriteCallback) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.LJJJJIZL(music, favoriteCallback);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJFF(Context context, MusicPanel musicPanel, SongListItemViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC655010Pfs interfaceC655010Pfs22 = this.LIZIZ;
                if (interfaceC655010Pfs22 != null) {
                    interfaceC655010Pfs22.jT(context, musicPanel);
                }
            }

            @Override // X.InterfaceC655990PhS
            public final void LJIIIIZZ(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                InterfaceC271390Ada interfaceC271390Ada = this.LIZ;
                if (interfaceC271390Ada != null) {
                    interfaceC271390Ada.Di(context, musicPanel, viewHolder);
                }
            }
        };
        return new C0XF0<MusicPanel, SongListItemViewHolder>(r22) { // from class: X.0PgI
            public final InterfaceC655990PhS b;

            {
                Intrinsics.checkNotNullParameter(r22, "songListViewCallback");
                this.b = r22;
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

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public void recordInitialLoadTime() {
        ViewTreeObserver viewTreeObserver;
        RecyclerView.Adapter adapter;
        if (Intrinsics.areEqual(getSecondLevelTabData().LIZ, "recommend") && !C315160CGx.LIZ()) {
            C315170CGy c315170CGyLIZIZ = C315160CGx.LIZIZ();
            if (c315170CGyLIZIZ != null && !c315170CGyLIZIZ.LIZIZ) {
                c315170CGyLIZIZ.LIZLLL = System.currentTimeMillis();
            }
            CommonSongListView musicListRecyclerView = getMusicListRecyclerView();
            if (musicListRecyclerView != null && (adapter = musicListRecyclerView.getAdapter()) != null && adapter.getItemCount() == 0) {
                C315160CGx.LIZJ();
                return;
            }
            CommonSongListView musicListRecyclerView2 = getMusicListRecyclerView();
            if (musicListRecyclerView2 == null || (viewTreeObserver = musicListRecyclerView2.getViewTreeObserver()) == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0PgL
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    CommonSongListView musicListRecyclerView3 = this.a.getMusicListRecyclerView();
                    if (musicListRecyclerView3 != null && (viewTreeObserver2 = musicListRecyclerView3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    C315160CGx.LIZJ();
                }
            });
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(final List<? extends Object> list) {
        return new Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment.getFillAdapterDataAction.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(List<MusicPanel> list2, List<Object> list3, C270860Acj c270860Acj) {
                Object labelBannerUrl;
                List<MusicPanel> musicList = list2;
                List<Object> data = list3;
                C270860Acj secondLevelTabData = c270860Acj;
                Intrinsics.checkNotNullParameter(musicList, "musicList");
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
                if (list == null && (labelBannerUrl = this.getLabelBannerUrl(secondLevelTabData)) != null) {
                    data.add(0, labelBannerUrl);
                }
                if (list != null && (!r0.isEmpty()) && (list.get(0) instanceof LabelBannerUrl)) {
                    data.add(0, list.get(0));
                }
                data.addAll(musicList);
                if (!secondLevelTabData.LJIIIZ) {
                    MusicPanel musicPanel = new MusicPanel(new KtvMusic(0L, "0", "", "", 3, "", null, 0L, 0.0f, null, null, "", null, null, "", false, null, null, null, null, null, null, 0, "", 0L, null, 0, null, null, null, null, null, null), 0, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 536870908);
                    musicPanel.setDummyFooter(true);
                    data.add(musicPanel);
                }
                return Unit.INSTANCE;
            }
        };
    }

    public final void resetLoadState(C655670Pgw c655670Pgw) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(178));
        }
        c655670Pgw.LIZ = false;
    }

    public final LabelBannerUrl getLabelBannerUrl(C270860Acj c270860Acj) {
        Map<String, LabelBannerUrl> mapQb0;
        Map<String, String> map;
        String str;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        LabelBannerUrl labelBannerUrl = null;
        if (interfaceC655010Pfs != null && (mapQb0 = interfaceC655010Pfs.Qb0()) != null && c270860Acj != null && (map = c270860Acj.LIZJ) != null && (str = map.get(PlaylistLabel.Companion.getEXTRA_KEY_ACTIVITY_ID())) != null) {
            labelBannerUrl = mapQb0.get(str);
        }
        return labelBannerUrl;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void setDataAndNotify(C270860Acj secondLevelTabData, Function3<? super List<MusicPanel>, ? super List<Object>, ? super C270860Acj, Unit> fillAdapterDataAction) {
        int value;
        String str;
        boolean z;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        C270860Acj c270860AcjTj;
        Pair<Integer, UpdateTabType> pairGX;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        Intrinsics.checkNotNullParameter(fillAdapterDataAction, "fillAdapterDataAction");
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null && (pairGX = commonOrderSongViewModel.GX()) != null) {
            value = pairGX.getFirst().intValue();
        } else {
            value = FirstLevelTab.Unknown.getValue();
        }
        InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel2 == null || (c270860AcjTj = commonOrderSongViewModel2.Tj(value)) == null || (str = c270860AcjTj.LIZ) == null) {
            str = "";
        }
        if (value == secondLevelTabData.LJIIIIZZ) {
            z = true;
        } else {
            z = false;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, secondLevelTabData.LIZ);
        if (this.isFirstLoad && secondLevelTabData.LJFF.isEmpty() && !Intrinsics.areEqual(secondLevelTabData.LIZ, "sung")) {
            if (z && zAreEqual) {
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe12 = interfaceC655010Pfs.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe12, AFLambdaS369S0000000_15.get$arr$(179));
                }
                View view = getView();
                if (view != null) {
                    final Function0<Unit> delayRunnable = getDelayRunnable();
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable(delayRunnable) { // from class: X.0PgM
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(delayRunnable, "function");
                            this.a = delayRunnable;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    }, PageSessionHandleDelay.DEFAULT);
                    return;
                }
                return;
            }
            return;
        }
        if (z && zAreEqual && this.isFirstLoad) {
            this.isFirstLoad = false;
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null) {
                C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(180));
            }
        }
        super.setDataAndNotify(secondLevelTabData, fillAdapterDataAction);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MusicListSecondLevelTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.businessTabNameList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"sung", "want_listen"});
        this.lastExposureItemMap = new LinkedHashMap();
        this.isFirstLoad = true;
        this.room$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(BalanceExecutionNormalLow.ID));
        this.itemExposureCheckHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(159));
        this.delayRunnable$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 334));
        this.itemExposureListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS289S0300000_15(this, secondLevelTabData, interfaceC271390Ada, 13));
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00fa  */
    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSecondLevelTabSelectStateChange(boolean r16, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType r17, X.C270860Acj r18) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment.onSecondLevelTabSelectStateChange(boolean, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType, X.0Acj):void");
    }
}
