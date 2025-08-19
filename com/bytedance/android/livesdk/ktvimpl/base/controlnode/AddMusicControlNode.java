package com.bytedance.android.livesdk.ktvimpl.base.controlnode;

import X.C0AYV;
import X.C0C62;
import X.C0C7H;
import X.C0PDC;
import X.C0PRG;
import X.C0PRM;
import X.C0PRQ;
import X.C0PRX;
import X.C0PWP;
import X.C0PZY;
import X.C1621630sBy;
import X.C268710AYg;
import X.C269880Ab9;
import X.C270540AcD;
import X.C270760AcZ;
import X.C271050Ad2;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C652340PbZ;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC270250Abk;
import X.InterfaceC271070Ad4;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.KtvCommonModel;
import com.bytedance.android.live.ktv.common.model.bean.DownloadResourceType;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.efffectselect.EffectMusicSelectDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.model.KtvComponentModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.KtvModeOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.WantListenInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class AddMusicControlNode extends C652340PbZ {
    public final RecyclerView.ViewHolder LJIIJJI;
    public final Map<String, Long> LJIIL;
    public final Map<String, Long> LJIILIIL;
    public final C0PRM LJIILJJIL;

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode
    public final void LIZLLL() throws JSONException {
        super.LIZLLL();
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel = this.LIZ;
        c0prg.getClass();
        C0PRG.LJJIII(musicPanel, C0PRG.LJIIIZ);
    }

    @Override // com.bytedance.android.live.ktv.common.music.control.BaseMusicControlNode, com.bytedance.android.live.ktv.common.music.control.IMusicControlNode
    public final void LIZ() {
        super.LIZ();
        KtvContext.L1.getClass();
        C0PWP.LJI().yl1().setValue(new LinkedHashMap());
    }

    public final long LJIIJJI(MusicPanel musicPanel) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) this.LJIIL).get(String.valueOf(musicPanel.getMusic().getId()));
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return jCurrentTimeMillis - jLongValue;
    }

    @Override // X.C652340PbZ
    public final void LJFF(MusicPanel panel) throws JSONException {
        Intrinsics.checkNotNullParameter(panel, "panel");
        panel.setState(2);
        LJIIIZ(1, panel);
        this.LJIIL.put(String.valueOf(panel.getMusic().getId()), Long.valueOf(System.currentTimeMillis()));
        boolean zLIZ = KtvUtilsKt.LIZ(panel, true);
        LJIIL(panel, new C0PDC(DownloadResourceType.MAIN_RESOURCE, true));
        if (this.LIZIZ == ModeType.MUSIC_EFFECT) {
            KtvMusicManager.LJ(KtvMusicManager.LIZ, panel, this.LJIILJJIL, false, null, false, 28);
        } else {
            KtvMusicManager.LJ(KtvMusicManager.LIZ, panel, this.LJIILJJIL, false, new C271050Ad2(zLIZ, !zLIZ, 25), false, 20);
        }
        if (C668970Q5s.LJIILIIL()) {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJIIL.LJFF("download", new C0PRQ(panel, null));
        } else {
            C0PRG.LIZIZ.getClass();
            C0PRG.LJJIIJ(panel, "download", null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C652340PbZ
    public final void LJIIIIZZ(MusicPanel panel) throws JSONException {
        Integer num;
        InterfaceC1162204Zt<InterfaceC270250Abk> interfaceC1162204ZtUl1;
        InterfaceC270250Abk value;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (this.LJI != null && this.LJIIJ != null) {
            if (!C270760AcZ.LJIIIIZZ() && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 0) {
                IRoom iRoom = this.LJIIJ;
                if (iRoom == null) {
                    return;
                }
                KtvContext.L1.getClass();
                KtvContext ktvContextLJI = C0PWP.LJI();
                if (ktvContextLJI != null && (interfaceC1162204ZtUl1 = ktvContextLJI.ul1()) != null && (value = interfaceC1162204ZtUl1.getValue()) != null) {
                    Context context = this.LJI;
                    Intrinsics.checkNotNull(context);
                    value.rQ0(context, iRoom, new C270540AcD(this, panel));
                    return;
                }
                return;
            }
            LJIIJ(panel);
            return;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectMultiKtvMusicPanel fail, context or room is null");
        sb.append(", invoke class :");
        sb.append(AddMusicControlNode.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        LJI(panel);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel = this.LIZ;
        c0prg.getClass();
        C0PRG.LJJIII(musicPanel, C0PRG.LJIIJ);
    }

    public final void LJIIJ(MusicPanel panel) throws JSONException {
        String str;
        String strLJIIIZ;
        long id;
        String str2;
        WantListenInfo wantListenInfoLJJIIZ;
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (this.LJIIJ != null && (str = this.LJIIIIZZ) != null && str.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addMusic, panel=");
            sb.append(panel);
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(AddMusicControlNode.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            long id2 = -1;
            if (this.LIZIZ == ModeType.MUSIC_EFFECT) {
                KtvComponentModel ktvComponentModel = C0AYV.LIZ;
                IRoom iRoom = this.LJIIJ;
                if (iRoom != null) {
                    id2 = iRoom.getId();
                }
                Disposable disposableLIZIZ = ktvComponentModel.LIZIZ(jCurrentTimeMillis, id2, panel.getMusicId(), new ALambdaS478S0200000_5(this, panel, 16), new ALambdaS488S0200000_15(this, panel, 66));
                if (disposableLIZIZ != null) {
                    RxUtilKt.LIZIZ(disposableLIZIZ, this.LIZJ);
                    return;
                }
                return;
            }
            String strLIZIZ2 = C309490Bxw.LIZIZ(panel.getMusic());
            C0C62 c0c62LJFF = C309360Bxj.LJFF();
            if (c0c62LJFF != null) {
                strLJIIIZ = c0c62LJFF.LJIIIZ();
            } else {
                strLJIIIZ = null;
            }
            panel.setOrderFrom(strLJIIIZ);
            KtvCommonModel ktvCommonModel = C268710AYg.LIZ;
            IRoom iRoom2 = this.LJIIJ;
            if (iRoom2 != null) {
                id = iRoom2.getId();
            } else {
                id = -1;
            }
            IRoom iRoom3 = this.LJIIJ;
            if (iRoom3 != null) {
                id2 = iRoom3.getId();
            }
            long jLJIILIIL = panel.getMusic().LJIILIIL();
            int iLJJIIJZLJL = panel.getMusic().LJJIIJZLJL();
            if (C270760AcZ.LJIIIIZZ() && (wantListenInfoLJJIIZ = panel.getMusic().LJJIIZ()) != null && wantListenInfoLJJIIZ.getWantListenCount() > 0) {
                str2 = "permit_want_to_listen";
            } else if (IsNotNullOrEmptyKt.isNotNullOrEmpty(panel.getSearchId()) && IsNotNullOrEmptyKt.isNotNullOrEmpty(panel.getSearchRequestId())) {
                str2 = "search";
            } else {
                str2 = "冷启推荐";
                if (!Intrinsics.areEqual(panel.getFromRequestType(), "冷启推荐") && (str2 = this.LJIIIIZZ) == null) {
                    str2 = "";
                }
            }
            Disposable disposableLIZIZ2 = ktvCommonModel.LIZIZ(jCurrentTimeMillis, id, id2, jLJIILIIL, iLJJIIJZLJL, str2, panel.getArtistIdsString(), strLIZIZ2, null, new ALambdaS478S0200000_5(panel, this, 17), new ALambdaS488S0200000_15(panel, this, 67));
            if (disposableLIZIZ2 != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ2, this.LIZJ);
                return;
            }
            return;
        }
        String strLIZIZ3 = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("selectMultiKtvMusicPanel fail, songSource or room is null");
        sb3.append(", invoke class :");
        sb3.append(AddMusicControlNode.class.getSimpleName());
        ALogger.i(strLIZIZ3, StringBuilderCache.release(sb3));
        LJI(panel);
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel = this.LIZ;
        c0prg.getClass();
        C0PRG.LJJIII(musicPanel, C0PRG.LJIIJ);
    }

    public static void LJIIL(MusicPanel musicPanel, C0PDC c0pdc) {
        KtvContext.L1.getClass();
        Map<String, C0PDC> value = C0PWP.LJI().yl1().getValue();
        value.put(KtvUtilsKt.LIZLLL(musicPanel), c0pdc);
        ALogger.i("ktv_music_resource_download_opt_tag", c0pdc.toString());
        C0PWP.LJI().yl1().setValue(value);
    }

    @Override // X.C652340PbZ
    public final void LJIIIZ(int i, MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Object obj = this.LJIIJJI;
        if (obj instanceof C0PZY) {
            if (((C0PZY) obj).d != panel.getMusic().LJIILIIL()) {
                return;
            }
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ((C0PZY) this.LJIIJJI).h2();
                        return;
                    }
                    return;
                } else {
                    C0PZY c0pzy = (C0PZY) this.LJIIJJI;
                    c0pzy.c.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e28, Integer.valueOf(panel.getProgress())));
                    c0pzy.c.setClickable(false);
                    return;
                }
            }
            C0PZY c0pzy2 = (C0PZY) this.LJIIJJI;
            c0pzy2.c.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f27));
            c0pzy2.c.setClickable(false);
            return;
        }
        if (obj instanceof C0PRX) {
            if (i == 0) {
                panel.setRectForVisible(((C0PRX) obj).b2());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("toggleSelected true:");
                sb.append(panel.getMusic().LJIJJ());
                sb.append(", state = ");
                sb.append(panel.getState());
                sb.append(", progress = ");
                sb.append(panel.getProgress());
                String strRelease = StringBuilderCache.release(sb);
                String strLIZIZ = C269880Ab9.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(", invoke class :");
                sb2.append(AddMusicControlNode.class.getSimpleName());
                ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            }
            ((C0PRX) this.LJIIJJI).S(panel);
        }
    }

    public /* synthetic */ AddMusicControlNode(MusicPanel musicPanel, C0PZY c0pzy, int i) {
        this(musicPanel, (i & 2) != 0 ? null : c0pzy, (i & 4) != 0 ? ModeType.KTV_MODE : null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0PRM] */
    public AddMusicControlNode(final MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder, ModeType modeType) {
        super(musicPanel, modeType);
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(modeType, "modeType");
        this.LJIIJJI = viewHolder;
        this.LJIIL = new LinkedHashMap();
        this.LJIILIIL = new LinkedHashMap();
        this.LJIILJJIL = new InterfaceC271070Ad4() { // from class: X.0PRM
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                panel.setState(2);
                panel.setProgress(i);
                this.LIZ.LJIIIZ(1, panel);
                C655070Pfy.LIZ(i, panel.getMusic().LJIILIIL());
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel2, int i, String errorMsg) throws JSONException {
                long jLongValue;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (musicPanel2 == null) {
                    return;
                }
                musicPanel2.setProgress(0);
                C0PRG c0prg = C0PRG.LIZIZ;
                HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("err_code", String.valueOf(i)));
                c0prg.getClass();
                C0PRG.LJJIJIL(musicPanel2, "choose_download_fail", mapHashMapOf);
                C0PQD.LJII(musicPanel, i, errorMsg);
                if (KtvMusicManager.LJIIJ.invoke(errorMsg).booleanValue()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119e93);
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f119e27);
                }
                this.LIZ.LJI(musicPanel2);
                C655070Pfy.LIZ(-1, musicPanel2.getMusic().LJIILIIL());
                KtvLoggerHelper.LJJJ(musicPanel2, "0", this.LIZ.LJIIJJI(musicPanel2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("main_resource download fail duration == ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = (Long) ((LinkedHashMap) this.LIZ.LJIIL).get(String.valueOf(musicPanel2.getMusic().getId()));
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                sb.append(jCurrentTimeMillis - jLongValue);
                sb.append(" ;; songName == ");
                sb.append(musicPanel2.getMusic().LJIJJ());
                ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                AddMusicControlNode addMusicControlNode = this.LIZ;
                C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                addMusicControlNode.getClass();
                AddMusicControlNode.LJIIL(musicPanel2, c0pdc);
                this.LIZ.LJIIL.remove(String.valueOf(musicPanel2.getMusic().getId()));
                this.LIZ.LJIILIIL.remove(String.valueOf(musicPanel2.getMusic().getId()));
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel2, String str, String str2) throws JSONException {
                long jLongValue;
                long jLongValue2;
                InterfaceC655010Pfs value;
                InterfaceC655010Pfs value2;
                List<SongUniqueInfo> listHl1;
                List<SongUniqueInfo> listHl12;
                List<SongUniqueInfo> listHl13;
                InterfaceC1702506eq interfaceC1702506eq;
                InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk1;
                InterfaceC1702406ep<InterfaceC655010Pfs> interfaceC1702406epZk12;
                if (musicPanel2 == null) {
                    return;
                }
                Long l = (Long) ((LinkedHashMap) this.LIZ.LJIIL).get(String.valueOf(musicPanel2.getMusic().getId()));
                long jLongValue3 = 0;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                InterfaceC655010Pfs interfaceC655010Pfs = null;
                if (jLongValue == 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("repeat main_resource success callback ;; songName == ");
                    sb.append(musicPanel2.getMusic().LJIJJ());
                    sb.append(' ');
                    ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb));
                    KtvComponentOrderSongDataContext.f.getClass();
                    KtvComponentOrderSongDataContext ktvComponentOrderSongDataContextLIZLLL = KtvComponentOrderSongDataContext.Companion.LIZLLL();
                    if (ktvComponentOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk12 = ktvComponentOrderSongDataContextLIZLLL.Zk1()) != null) {
                        value = interfaceC1702406epZk12.getValue();
                    } else {
                        value = null;
                    }
                    KtvModeOrderSongDataContext.f.getClass();
                    KtvModeOrderSongDataContext ktvModeOrderSongDataContextLIZLLL = KtvModeOrderSongDataContext.Companion.LIZLLL();
                    if (ktvModeOrderSongDataContextLIZLLL != null && (interfaceC1702406epZk1 = ktvModeOrderSongDataContextLIZLLL.Zk1()) != null) {
                        value2 = interfaceC1702406epZk1.getValue();
                    } else {
                        value2 = null;
                    }
                    EffectMusicSelectDataContext.f.getClass();
                    EffectMusicSelectDataContext effectMusicSelectDataContextLIZJ = EffectMusicSelectDataContext.Companion.LIZJ();
                    if (effectMusicSelectDataContextLIZJ != null && (interfaceC1702506eq = (InterfaceC1702506eq) effectMusicSelectDataContextLIZJ.c.LIZ(effectMusicSelectDataContextLIZJ, EffectMusicSelectDataContext.g[1])) != null) {
                        interfaceC655010Pfs = (InterfaceC655010Pfs) interfaceC1702506eq.getValue();
                    }
                    if (value != null) {
                        C0PS0 c0ps0Ij1 = value.ij1();
                        if (c0ps0Ij1 != null && (listHl13 = c0ps0Ij1.hl1()) != null) {
                            Iterator<T> it = listHl13.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                SongUniqueInfo songUniqueInfo = (SongUniqueInfo) next;
                                if (songUniqueInfo.getSongId() == musicPanel2.getMusicId() && Intrinsics.areEqual(songUniqueInfo.getUserId(), musicPanel2.getMusic().LJJIFFI())) {
                                    if (next != null) {
                                        return;
                                    }
                                }
                            }
                        }
                        if (com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIL(musicPanel2) && value.ds0(musicPanel2.getMusic().LJIILJJIL())) {
                            AddMusicControlNode addMusicControlNode = this.LIZ;
                            addMusicControlNode.getClass();
                            addMusicControlNode.LJIIIIZZ(musicPanel2);
                            value.HJ(musicPanel2.getMusic().LJIILJJIL());
                            return;
                        }
                        return;
                    }
                    if (value2 != null) {
                        C0PS0 c0ps0Ij12 = value2.ij1();
                        if (c0ps0Ij12 != null && (listHl12 = c0ps0Ij12.hl1()) != null) {
                            Iterator<T> it2 = listHl12.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Object next2 = it2.next();
                                SongUniqueInfo songUniqueInfo2 = (SongUniqueInfo) next2;
                                if (songUniqueInfo2.getSongId() == musicPanel2.getMusicId() && Intrinsics.areEqual(songUniqueInfo2.getUserId(), musicPanel2.getMusic().LJJIFFI())) {
                                    if (next2 != null) {
                                        return;
                                    }
                                }
                            }
                        }
                        if (!com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIL(musicPanel2) || !value2.ds0(musicPanel2.getMusic().LJIILJJIL())) {
                            return;
                        }
                        AddMusicControlNode addMusicControlNode2 = this.LIZ;
                        addMusicControlNode2.getClass();
                        addMusicControlNode2.LJIIIIZZ(musicPanel2);
                        value2.HJ(musicPanel2.getMusic().LJIILJJIL());
                        return;
                    }
                    if (interfaceC655010Pfs == null) {
                        return;
                    }
                    C0PS0 c0ps0Ij13 = interfaceC655010Pfs.ij1();
                    if (c0ps0Ij13 != null && (listHl1 = c0ps0Ij13.hl1()) != null) {
                        Iterator<T> it3 = listHl1.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next3 = it3.next();
                            SongUniqueInfo songUniqueInfo3 = (SongUniqueInfo) next3;
                            if (songUniqueInfo3.getSongId() == musicPanel2.getMusicId() && Intrinsics.areEqual(songUniqueInfo3.getUserId(), musicPanel2.getMusic().LJJIFFI())) {
                                if (next3 != null) {
                                    return;
                                }
                            }
                        }
                    }
                    if (!com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJIIL(musicPanel2) || !interfaceC655010Pfs.ds0(musicPanel2.getMusic().LJIILJJIL())) {
                        return;
                    }
                    AddMusicControlNode addMusicControlNode3 = this.LIZ;
                    addMusicControlNode3.getClass();
                    addMusicControlNode3.LJIIIIZZ(musicPanel2);
                    interfaceC655010Pfs.HJ(musicPanel2.getMusic().LJIILJJIL());
                    return;
                }
                C0PRG.LIZIZ.getClass();
                C0PRG.LJJIJIL(musicPanel2, "choose_download_success", null);
                C0PQD.LJIIIIZZ(musicPanel);
                AddMusicControlNode addMusicControlNode4 = this.LIZ;
                addMusicControlNode4.getClass();
                addMusicControlNode4.LJIIIIZZ(musicPanel2);
                C655070Pfy.LIZ(100, musicPanel2.getMusic().LJIILIIL());
                KtvLoggerHelper.LJJJ(musicPanel2, ProfileManager.VERSION, this.LIZ.LJIIJJI(musicPanel2));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("main_resource download success duration == ");
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l2 = (Long) ((LinkedHashMap) this.LIZ.LJIIL).get(String.valueOf(musicPanel2.getMusic().getId()));
                if (l2 != null) {
                    jLongValue2 = l2.longValue();
                } else {
                    jLongValue2 = 0;
                }
                sb2.append(jCurrentTimeMillis - jLongValue2);
                sb2.append(" ;; songName == ");
                sb2.append(musicPanel2.getMusic().LJIJJ());
                ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb2));
                this.LIZ.LJIIL.remove(String.valueOf(musicPanel2.getMusic().getId()));
                this.LIZ.LJIILIIL.put(String.valueOf(musicPanel2.getMusic().getId()), Long.valueOf(System.currentTimeMillis()));
                if (!com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIJ(musicPanel2)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("other_resource not need download duration == ");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Long l3 = (Long) ((LinkedHashMap) this.LIZ.LJIILIIL).get(String.valueOf(musicPanel2.getMusic().getId()));
                    if (l3 != null) {
                        jLongValue3 = l3.longValue();
                    }
                    sb3.append(jCurrentTimeMillis2 - jLongValue3);
                    sb3.append(" ;; songName == ");
                    sb3.append(musicPanel2.getMusic().LJIJJ());
                    ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb3));
                    AddMusicControlNode addMusicControlNode5 = this.LIZ;
                    C0PDC c0pdc = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                    addMusicControlNode5.getClass();
                    AddMusicControlNode.LJIIL(musicPanel2, c0pdc);
                    this.LIZ.LJIILIIL.remove(String.valueOf(musicPanel2.getMusic().getId()));
                    return;
                }
                AddMusicControlNode addMusicControlNode6 = this.LIZ;
                C0PDC c0pdc2 = new C0PDC(DownloadResourceType.OTHER_RESOURCE, true);
                addMusicControlNode6.getClass();
                AddMusicControlNode.LJIIL(musicPanel2, c0pdc2);
                final AddMusicControlNode addMusicControlNode7 = this.LIZ;
                addMusicControlNode7.getClass();
                KtvMusicManager.LJ(KtvMusicManager.LIZ, musicPanel2, new InterfaceC271070Ad4() { // from class: X.0PRO
                    @Override // X.InterfaceC271070Ad4
                    public final void LIZJ(int i, MusicPanel musicPanel3) {
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZ(MusicPanel musicPanel3, int i, String str3) {
                        Long lValueOf;
                        long jLongValue4;
                        String strLJIJJ;
                        KtvMusic music;
                        KtvMusic music2;
                        KtvMusic music3;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("other_resource download fail duration == ");
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Map<String, Long> map = addMusicControlNode7.LJIILIIL;
                        Long lValueOf2 = null;
                        if (musicPanel3 != null && (music3 = musicPanel3.getMusic()) != null) {
                            lValueOf = Long.valueOf(music3.getId());
                        } else {
                            lValueOf = null;
                        }
                        Long l4 = (Long) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
                        if (l4 != null) {
                            jLongValue4 = l4.longValue();
                        } else {
                            jLongValue4 = 0;
                        }
                        sb4.append(jCurrentTimeMillis3 - jLongValue4);
                        sb4.append(" ;; songName == ");
                        if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                            strLJIJJ = music2.LJIJJ();
                        } else {
                            strLJIJJ = null;
                        }
                        sb4.append(strLJIJJ);
                        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb4));
                        AddMusicControlNode addMusicControlNode8 = addMusicControlNode7;
                        C0PDC c0pdc3 = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                        addMusicControlNode8.getClass();
                        AddMusicControlNode.LJIIL(musicPanel3, c0pdc3);
                        Map<String, Long> map2 = addMusicControlNode7.LJIILIIL;
                        if (musicPanel3 != null && (music = musicPanel3.getMusic()) != null) {
                            lValueOf2 = Long.valueOf(music.getId());
                        }
                        map2.remove(String.valueOf(lValueOf2));
                    }

                    @Override // X.InterfaceC271070Ad4
                    public final void LIZIZ(MusicPanel musicPanel3, String str3, String str4) {
                        Long lValueOf;
                        long jLongValue4;
                        Long lValueOf2;
                        String strLJIJJ;
                        KtvMusic music;
                        KtvMusic music2;
                        KtvMusic music3;
                        KtvMusic music4;
                        KtvMusic music5;
                        Map<String, Long> map = addMusicControlNode7.LJIILIIL;
                        Long lValueOf3 = null;
                        strLJIJJ = null;
                        String strLJIJJ2 = null;
                        lValueOf3 = null;
                        if (musicPanel3 != null && (music5 = musicPanel3.getMusic()) != null) {
                            lValueOf = Long.valueOf(music5.getId());
                        } else {
                            lValueOf = null;
                        }
                        Long l4 = (Long) ((LinkedHashMap) map).get(String.valueOf(lValueOf));
                        long jLongValue5 = 0;
                        if (l4 != null) {
                            jLongValue4 = l4.longValue();
                        } else {
                            jLongValue4 = 0;
                        }
                        if (jLongValue4 == 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("repeat other_resource success callback ;; songName == ");
                            if (musicPanel3 != null && (music4 = musicPanel3.getMusic()) != null) {
                                strLJIJJ2 = music4.LJIJJ();
                            }
                            sb4.append(strLJIJJ2);
                            sb4.append(' ');
                            ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb4));
                            return;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("other_resource download success duration == ");
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        Map<String, Long> map2 = addMusicControlNode7.LJIILIIL;
                        if (musicPanel3 != null && (music3 = musicPanel3.getMusic()) != null) {
                            lValueOf2 = Long.valueOf(music3.getId());
                        } else {
                            lValueOf2 = null;
                        }
                        Long l5 = (Long) ((LinkedHashMap) map2).get(String.valueOf(lValueOf2));
                        if (l5 != null) {
                            jLongValue5 = l5.longValue();
                        }
                        sb5.append(jCurrentTimeMillis3 - jLongValue5);
                        sb5.append(" ;; songName == ");
                        if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                            strLJIJJ = music2.LJIJJ();
                        } else {
                            strLJIJJ = null;
                        }
                        sb5.append(strLJIJJ);
                        ALogger.i("ktv_music_resource_download_opt_tag", StringBuilderCache.release(sb5));
                        AddMusicControlNode addMusicControlNode8 = addMusicControlNode7;
                        C0PDC c0pdc3 = new C0PDC(DownloadResourceType.OTHER_RESOURCE, false);
                        addMusicControlNode8.getClass();
                        AddMusicControlNode.LJIIL(musicPanel3, c0pdc3);
                        Map<String, Long> map3 = addMusicControlNode7.LJIILIIL;
                        if (musicPanel3 != null && (music = musicPanel3.getMusic()) != null) {
                            lValueOf3 = Long.valueOf(music.getId());
                        }
                        map3.remove(String.valueOf(lValueOf3));
                    }
                }, false, null, false, 28);
            }
        };
    }
}
