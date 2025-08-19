package Y;

import X.C1363370lTQ;
import X.C1AM3;
import X.C2182511ANa;
import X.C2188471AeA;
import X.C2189431Afi;
import X.C2190601Ahb;
import X.C2190621Ahd;
import X.C2190641Ahf;
import X.C2190651Ahg;
import X.C2194091AnE;
import X.C2194521Anv;
import X.C2194531Anw;
import X.C701690RXo;
import X.InterfaceC411250Fxg;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaActionType;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.action.PlayListMusicActionEnum;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.DspMusicItemStruct;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoPresenter;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoMultiBottomScene;
import com.ss.android.ugc.aweme.shortvideo.cut.scene.CutVideoRootScene;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMobEventHelper;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoeditv2.VEVideoEditViewV2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS10S0400100_46;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes42.dex */
public class ACListenerS565S0100000_46 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS565S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$7(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((MusicPlaylistEditActivity) aCListenerS565S0100000_46.l0).h4();
    }

    public static final void onClick$8(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        super/*X.1Ajy*/.finish();
    }

    public static final void onClick$0(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = (FeedMusicPlaylistDetailFragment) aCListenerS565S0100000_46.l0;
        MusicLoggerUtil.LJJIJIIJIL(feedMusicPlaylistDetailFragment.mGroupId, feedMusicPlaylistDetailFragment.mPlaylistId, DirectToLunaActionType.CANCEL, feedMusicPlaylistDetailFragment.isFromShootGuide, 1, "");
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        FeedMusicPlaylistDetailFragment feedMusicPlaylistDetailFragment = (FeedMusicPlaylistDetailFragment) aCListenerS565S0100000_46.l0;
        MusicLoggerUtil.LJJIJIIJIL(feedMusicPlaylistDetailFragment.mGroupId, feedMusicPlaylistDetailFragment.mPlaylistId, DirectToLunaActionType.CANCEL, feedMusicPlaylistDetailFragment.isFromShootGuide, null, null);
    }

    public static final void onClick$10(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        VideoEditViewModel videoEditViewModel = ((CutVideoMultiBottomScene) aCListenerS565S0100000_46.l0).e;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        StickPointMobEventHelper.LJIIIIZZ("exit_clip_popup_cancel", videoEditViewModel.bl1(), ((CutVideoMultiBottomScene) aCListenerS565S0100000_46.l0).LLJLIL());
    }

    public static final void onClick$3(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        C2190621Ahd c2190621Ahd;
        MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment = (MusicPlaylistBatchManagementFragment) aCListenerS565S0100000_46.l0;
        C1363370lTQ c1363370lTQ = musicPlaylistBatchManagementFragment.f;
        List<C2190651Ahg> list = null;
        if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd = (C2190621Ahd) c1363370lTQ) != null) {
            list = c2190621Ahd.r;
        }
        musicPlaylistBatchManagementFragment.GV(list, true);
    }

    public static final void onClick$5(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        String previousPage;
        MobParam mobParam;
        dialogInterface.dismiss();
        MusicPlaylistDetailPreviewFragment musicPlaylistDetailPreviewFragment = (MusicPlaylistDetailPreviewFragment) aCListenerS565S0100000_46.l0;
        PageContext pageContext = musicPlaylistDetailPreviewFragment.e;
        if (pageContext == null || (mobParam = pageContext.c) == null || (previousPage = mobParam.getPreviousPage()) == null) {
            previousPage = "";
        }
        musicPlaylistDetailPreviewFragment.JV("modify", previousPage);
    }

    public static final void onClick$6(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        String previousPage;
        MobParam mobParam;
        dialogInterface.dismiss();
        MusicPlaylistDetailFragment musicPlaylistDetailFragment = (MusicPlaylistDetailFragment) aCListenerS565S0100000_46.l0;
        PageContext pageContext = musicPlaylistDetailFragment.e;
        if (pageContext == null || (mobParam = pageContext.c) == null || (previousPage = mobParam.getPreviousPage()) == null) {
            previousPage = "";
        }
        musicPlaylistDetailFragment.MV("modify", previousPage);
    }

    public static final void onClick$9(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        C2182511ANa c2182511ANa = (C2182511ANa) aCListenerS565S0100000_46.l0;
        c2182511ANa.getClass();
        dialogInterface.dismiss();
        c2182511ANa.LJJJJIZL = 1;
        c2182511ANa.LJIILJJIL();
        c2182511ANa.LJIJJLI();
    }

    public static final void onClick$11(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        CutVideoMultiBottomScene cutVideoMultiBottomScene = (CutVideoMultiBottomScene) aCListenerS565S0100000_46.l0;
        Activity activity = cutVideoMultiBottomScene.getActivity();
        if (activity != null) {
            activity.finish();
        }
        C1AM3 c1am3 = cutVideoMultiBottomScene.a;
        if (c1am3 != null) {
            C701690RXo.LJ().LJI(c1am3.LJII, false);
        }
        VideoEditViewModel videoEditViewModel = ((CutVideoMultiBottomScene) aCListenerS565S0100000_46.l0).e;
        if (videoEditViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoEditViewModel");
            videoEditViewModel = null;
        }
        StickPointMobEventHelper.LJIIIIZZ("exit_clip_popup_confirm", videoEditViewModel.bl1(), ((CutVideoMultiBottomScene) aCListenerS565S0100000_46.l0).LLJLIL());
    }

    public static final void onClick$12(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        if (((CutVideoRootScene) aCListenerS565S0100000_46.l0).LLIFFJFJJ() instanceof VEVideoEditViewV2) {
            VECutVideoPresenter vECutVideoPresenterLLJLLL = ((CutVideoRootScene) aCListenerS565S0100000_46.l0).LLJLLL();
            Pair<Long, Long> playBoundary = ((CutVideoRootScene) aCListenerS565S0100000_46.l0).LLIFFJFJJ().getPlayBoundary();
            Intrinsics.checkNotNullExpressionValue(playBoundary, "getPlayBoundary(...)");
            vECutVideoPresenterLLJLLL.LJIIL(playBoundary);
        }
        ((CutVideoRootScene) aCListenerS565S0100000_46.l0).LLJJJ(false);
    }

    public static final void onClick$4(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = ((MusicPlaylistDetailFragment) aCListenerS565S0100000_46.l0).JV();
        if (musicPlaylistDetailViewModelJV != null) {
            musicPlaylistDetailViewModelJV.f9615t.postValue(Boolean.TRUE);
            Disposable disposableSubscribe = DspRepository.LJ(musicPlaylistDetailViewModelJV.e, musicPlaylistDetailViewModelJV.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(musicPlaylistDetailViewModelJV, 320), 54), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(musicPlaylistDetailViewModelJV, 34), 54));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, musicPlaylistDetailViewModelJV);
        }
    }

    public static final void onClick$2(ACListenerS565S0100000_46 aCListenerS565S0100000_46, DialogInterface dialogInterface, int i) {
        ArrayList arrayList;
        String songId;
        MDMusic music;
        String songId2;
        MDMusic music2;
        ArrayList arrayList2;
        MDLunaDataSource mDLunaDataSource;
        IPlayable lunaOriginData;
        Observable<List<InterfaceC411250Fxg>> observableOnErrorReturn;
        Observable<List<InterfaceC411250Fxg>> observableLJIIJJI;
        Observable<List<InterfaceC411250Fxg>> observableSubscribeOn;
        MDLunaDataSource mDLunaDataSource2;
        IPlayable lunaOriginData2;
        ArrayList<C2194521Anv> arrayList3;
        C2190621Ahd c2190621AhdHV = ((MusicPlaylistBatchManagementFragment) aCListenerS565S0100000_46.l0).HV();
        if (c2190621AhdHV != null) {
            if (Intrinsics.areEqual(c2190621AhdHV.c, "kTempMusicPlaylistID")) {
                if (c2190621AhdHV.al1()) {
                    arrayList3 = c2190621AhdHV.f4585t;
                } else {
                    List<C2190641Ahf> listZk1 = c2190621AhdHV.Zk1();
                    arrayList3 = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZk1, 10));
                    Iterator it = ((ArrayList) listZk1).iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((C2190641Ahf) it.next()).LIZIZ);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                Iterator<C2194521Anv> it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    C2194521Anv next = it2.next();
                    String id = next.getId();
                    if (!arrayList5.contains(id)) {
                        arrayList4.add(next);
                        arrayList5.add(id);
                    }
                }
                MutableLiveData<Boolean> mutableLiveData = c2190621AhdHV.i;
                Boolean bool = Boolean.TRUE;
                mutableLiveData.postValue(bool);
                c2190621AhdHV.o.postValue(bool);
                MusicLoggerUtil.LJJJJZ(arrayList4.size(), arrayList4.size(), 0L, 0L, c2190621AhdHV.c, c2190621AhdHV.al1());
                c2190621AhdHV.i.postValue(Boolean.FALSE);
                return;
            }
            Integer num = c2190621AhdHV.d;
            boolean z = true;
            if (num == null || num.intValue() != 1 || !c2190621AhdHV.e) {
                z = false;
            }
            int i2 = 100;
            if (z) {
                if (c2190621AhdHV.al1()) {
                    ArrayList<C2194521Anv> arrayList6 = c2190621AhdHV.f4585t;
                    arrayList2 = new ArrayList();
                    Iterator<C2194521Anv> it3 = arrayList6.iterator();
                    while (it3.hasNext()) {
                        C2194521Anv next2 = it3.next();
                        if ((next2 instanceof MDLunaDataSource) && (mDLunaDataSource2 = (MDLunaDataSource) next2) != null && (lunaOriginData2 = mDLunaDataSource2.getLunaOriginData()) != null) {
                            arrayList2.add(new C2190601Ahb(new NetMedia(lunaOriginData2.getOriginalID(), C2194531Anw.LJII(lunaOriginData2)), lunaOriginData2));
                        }
                    }
                } else {
                    List<C2190641Ahf> listZk12 = c2190621AhdHV.Zk1();
                    arrayList2 = new ArrayList();
                    Iterator it4 = ((ArrayList) listZk12).iterator();
                    while (it4.hasNext()) {
                        C2194521Anv c2194521Anv = ((C2190641Ahf) it4.next()).LIZIZ;
                        if ((c2194521Anv instanceof MDLunaDataSource) && (mDLunaDataSource = (MDLunaDataSource) c2194521Anv) != null && (lunaOriginData = mDLunaDataSource.getLunaOriginData()) != null) {
                            arrayList2.add(new C2190601Ahb(new NetMedia(lunaOriginData.getOriginalID(), C2194531Anw.LJII(lunaOriginData)), lunaOriginData));
                        }
                    }
                }
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Object next3 = it5.next();
                    String id2 = ((C2190601Ahb) next3).LIZIZ.getId();
                    if (!arrayList8.contains(id2)) {
                        arrayList7.add(next3);
                        arrayList8.add(id2);
                    }
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ref.LongRef longRef = new Ref.LongRef();
                Ref.LongRef longRef2 = new Ref.LongRef();
                List listFl1 = c2190621AhdHV.fl1(100, arrayList7);
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFl1, 10));
                Iterator it6 = ((ArrayList) listFl1).iterator();
                while (it6.hasNext()) {
                    List<? extends InterfaceC411250Fxg> list = (List) it6.next();
                    longRef.element++;
                    MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
                    if (mediaCollectServiceLIZ != null && (observableLJIIJJI = mediaCollectServiceLIZ.LJIIJJI(list)) != null && (observableSubscribeOn = observableLJIIJJI.subscribeOn(Schedulers.io())) != null) {
                        observableOnErrorReturn = observableSubscribeOn.onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS362S0000000_9.get$arr$(114), 16));
                    } else {
                        observableOnErrorReturn = null;
                    }
                    arrayList9.add(observableOnErrorReturn);
                }
                Disposable disposableSubscribe = Observable.zip(arrayList9, new AFunctionS477S0100000_46(new ALambdaS489S0200000_16(longRef2, (Ref.LongRef) arrayList7, (List<C2190601Ahb>) 48), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190621AhdHV, 287), 52)).doFinally(new AActionS604S0100000_46(c2190621AhdHV, 8)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(c2190621AhdHV, (C2190621Ahd) arrayList7, (List<C2190601Ahb>) 72), 52), new AConsumerS133S0100000_46((Function1) new ALambdaS10S0400100_46(c2190621AhdHV, (C2190621Ahd) arrayList7, (List<C2190601Ahb>) longRef, longRef2, (Ref.LongRef) jCurrentTimeMillis, 2L), 52));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                C2189431Afi.LIZ(disposableSubscribe, c2190621AhdHV);
                return;
            }
            if (c2190621AhdHV.al1()) {
                ArrayList<C2194521Anv> arrayList10 = c2190621AhdHV.f4585t;
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList10, 10));
                Iterator<C2194521Anv> it7 = arrayList10.iterator();
                while (it7.hasNext()) {
                    C2194521Anv next4 = it7.next();
                    DspMusicItemStruct dspMusicItemStruct = new DspMusicItemStruct();
                    dspMusicItemStruct.setMusicId(next4.getOriginMusicId());
                    dspMusicItemStruct.setVideoId(next4.LJI);
                    MDMediaStruct mDMediaStruct = next4.LIZ;
                    if (mDMediaStruct != null && (music2 = mDMediaStruct.getMusic()) != null) {
                        songId2 = music2.getSongId();
                    } else {
                        songId2 = null;
                    }
                    dspMusicItemStruct.setSongId(songId2);
                    C2188471AeA c2188471AeA = NetMediaType.Companion;
                    String str = next4.LIZLLL;
                    c2188471AeA.getClass();
                    NetMediaType netMediaTypeLIZ = C2188471AeA.LIZ(str);
                    if (netMediaTypeLIZ == null) {
                        netMediaTypeLIZ = NetMediaType.UGC_CLIP;
                    }
                    dspMusicItemStruct.setMediaType(netMediaTypeLIZ);
                    arrayList.add(dspMusicItemStruct);
                }
            } else {
                List<C2190641Ahf> listZk13 = c2190621AhdHV.Zk1();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZk13, 10));
                Iterator it8 = ((ArrayList) listZk13).iterator();
                while (it8.hasNext()) {
                    C2190641Ahf c2190641Ahf = (C2190641Ahf) it8.next();
                    DspMusicItemStruct dspMusicItemStruct2 = new DspMusicItemStruct();
                    dspMusicItemStruct2.setMusicId(c2190641Ahf.LIZIZ.getOriginMusicId());
                    dspMusicItemStruct2.setVideoId(c2190641Ahf.LIZIZ.LJI);
                    MDMediaStruct mDMediaStruct2 = c2190641Ahf.LIZIZ.LIZ;
                    if (mDMediaStruct2 != null && (music = mDMediaStruct2.getMusic()) != null) {
                        songId = music.getSongId();
                    } else {
                        songId = null;
                    }
                    dspMusicItemStruct2.setSongId(songId);
                    C2188471AeA c2188471AeA2 = NetMediaType.Companion;
                    String str2 = c2190641Ahf.LIZIZ.LIZLLL;
                    c2188471AeA2.getClass();
                    NetMediaType netMediaTypeLIZ2 = C2188471AeA.LIZ(str2);
                    if (netMediaTypeLIZ2 == null) {
                        netMediaTypeLIZ2 = NetMediaType.UGC_CLIP;
                    }
                    dspMusicItemStruct2.setMediaType(netMediaTypeLIZ2);
                    arrayList.add(dspMusicItemStruct2);
                }
            }
            ArrayList arrayList11 = new ArrayList();
            ArrayList arrayList12 = new ArrayList();
            Iterator it9 = arrayList.iterator();
            while (it9.hasNext()) {
                Object next5 = it9.next();
                String musicId = ((DspMusicItemStruct) next5).getMusicId();
                if (!arrayList12.contains(musicId)) {
                    arrayList11.add(next5);
                    arrayList12.add(musicId);
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Ref.LongRef longRef3 = new Ref.LongRef();
            Ref.LongRef longRef4 = new Ref.LongRef();
            if (!c2190621AhdHV.e) {
                i2 = 1000;
            }
            List listFl12 = c2190621AhdHV.fl1(i2, arrayList11);
            ArrayList arrayList13 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFl12, 10));
            Iterator it10 = ((ArrayList) listFl12).iterator();
            while (it10.hasNext()) {
                List list2 = (List) it10.next();
                longRef3.element++;
                arrayList13.add(DspRepository.LIZIZ(c2190621AhdHV.c, PlayListMusicActionEnum.Del, list2, 0, c2190621AhdHV.e).subscribeOn(Schedulers.io()).onErrorReturn(new AFunctionS477S0100000_46(AFLambdaS405S0000000_46.get$arr$(128), 16)));
            }
            Disposable disposableSubscribe2 = Observable.zip(arrayList13, new AFunctionS477S0100000_46(new ALambdaS930S0100000_46(longRef4, 285), 16)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(c2190621AhdHV, 286), 52)).doFinally(new AActionS604S0100000_46(c2190621AhdHV, 7)).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS10S0400100_46(c2190621AhdHV, (C2190621Ahd) longRef3, (Ref.LongRef) arrayList11, (List<DspMusicItemStruct>) longRef4, (Ref.LongRef) jCurrentTimeMillis2, 0L), 52), new AConsumerS133S0100000_46((Function1) new ALambdaS10S0400100_46(c2190621AhdHV, (C2190621Ahd) longRef3, (Ref.LongRef) arrayList11, (List<DspMusicItemStruct>) longRef4, (Ref.LongRef) jCurrentTimeMillis2, 1L), 52));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe2, c2190621AhdHV);
        }
    }
}
