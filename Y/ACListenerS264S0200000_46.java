package Y;

import X.C2189341AfZ;
import X.C2189381Afd;
import X.C2189391Afe;
import X.C2189431Afi;
import X.C2190871Ai2;
import X.C2194521Anv;
import X.C2194581Ao1;
import X.InterfaceC2197911AtO;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.SongListOwnerInfo;
import com.ss.android.ugc.aweme.dsp.anchor.FeedMusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playlist.base.MusicLoadingDialog;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewFragment;
import com.ss.android.ugc.aweme.dsp.playlist.detail.preview.MusicPlaylistDetailPreviewViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.BaseUserPlaylistViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.userplaylist.UserPlaylistActivity;
import com.ss.android.ugc.aweme.dsp.playpage.queuedialog.MDPlayQueueDialog;
import com.ss.android.ugc.aweme.miniluna.collection.LunaOtherCollectViewModel;
import com.ss.android.ugc.aweme.miniluna.collection.LunaUserPlaylistActivity;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaCollectFragment;
import com.ss.android.ugc.aweme.miniluna.collection.MDLunaOtherCollectFragment;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ACListenerS264S0200000_46 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public ACListenerS264S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$3(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        ((MusicPlaylistBatchManagementFragment) aCListenerS264S0200000_46.l0).GV((List) aCListenerS264S0200000_46.l1, false);
    }

    public static final void onClick$10(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        SongListInfo songListInfo;
        dialogInterface.dismiss();
        C2189381Afd c2189381Afd = ((LunaUserPlaylistActivity) aCListenerS264S0200000_46.l0).k;
        if (c2189381Afd != null) {
            C2189341AfZ c2189341AfZ = (C2189341AfZ) aCListenerS264S0200000_46.l1;
            if (c2189341AfZ != null) {
                songListInfo = c2189341AfZ.LIZ;
            } else {
                songListInfo = null;
            }
            c2189381Afd.Yk1(songListInfo);
        }
    }

    public static final void onClick$11(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        C2189391Afe c2189391AfeJV = ((MDLunaCollectFragment) aCListenerS264S0200000_46.l0).JV();
        if (c2189391AfeJV != null) {
            c2189391AfeJV.Yk1((SongListInfo) aCListenerS264S0200000_46.l1);
        }
    }

    public static final void onClick$2(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        ((C2190871Ai2) aCListenerS264S0200000_46.l0).setEnabled(false);
        FragmentActivity activity = ((MusicPlaylistBatchManagementFragment) aCListenerS264S0200000_46.l1).getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public static final void onClick$4(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = ((MusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0).JV();
        if (musicPlaylistDetailViewModelJV != null) {
            musicPlaylistDetailViewModelJV.Zk1((C2194581Ao1) aCListenerS264S0200000_46.l1);
        }
    }

    public static final void onClick$5(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        MusicPlaylistDetailViewModel musicPlaylistDetailViewModelJV = ((MusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0).JV();
        if (musicPlaylistDetailViewModelJV != null) {
            musicPlaylistDetailViewModelJV.Zk1((C2194581Ao1) aCListenerS264S0200000_46.l1);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$6(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = ((MusicPlaylistDetailPreviewFragment) aCListenerS264S0200000_46.l0).IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            musicPlaylistDetailPreviewViewModelIV.Zk1((C2194581Ao1) aCListenerS264S0200000_46.l1);
        }
    }

    public static final void onClick$7(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        MusicPlaylistDetailPreviewViewModel musicPlaylistDetailPreviewViewModelIV = ((MusicPlaylistDetailPreviewFragment) aCListenerS264S0200000_46.l0).IV();
        if (musicPlaylistDetailPreviewViewModelIV != null) {
            musicPlaylistDetailPreviewViewModelIV.Zk1((C2194581Ao1) aCListenerS264S0200000_46.l1);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$8(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        SongListInfo songListInfo;
        dialogInterface.dismiss();
        BaseUserPlaylistViewModel baseUserPlaylistViewModel = ((UserPlaylistActivity) aCListenerS264S0200000_46.l0).w;
        if (baseUserPlaylistViewModel != null) {
            C2189341AfZ c2189341AfZ = (C2189341AfZ) aCListenerS264S0200000_46.l1;
            if (c2189341AfZ != null) {
                songListInfo = c2189341AfZ.LIZ;
            } else {
                songListInfo = null;
            }
            baseUserPlaylistViewModel.Yk1(songListInfo);
        }
    }

    public static final void onClick$9(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        MDPlayQueueDialog mDPlayQueueDialog = (MDPlayQueueDialog) aCListenerS264S0200000_46.l0;
        mDPlayQueueDialog.realDeleteTrack((C2194581Ao1) aCListenerS264S0200000_46.l1);
        mDPlayQueueDialog.dismiss();
        InterfaceC2197911AtO interfaceC2197911AtO = mDPlayQueueDialog.mCleanListener;
        if (interfaceC2197911AtO != null) {
            interfaceC2197911AtO.onClean();
        }
    }

    public static final void onClick$0(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        ((FeedMusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0).updateClickedSong((C2194521Anv) aCListenerS264S0200000_46.l1);
        FeedMusicPlaylistDetailFragment.updateClickArea$default((FeedMusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0, FeedMusicPlaylistDetailFragment.ClickArea.SONG, false, 2, null);
        ((FeedMusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0).exportLunaFromSong();
        FeedMusicPlaylistDetailFragment.updateClickArea$default((FeedMusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0, null, false, 2, null);
        ((FeedMusicPlaylistDetailFragment) aCListenerS264S0200000_46.l0).updateClickedSong(null);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        String secUid;
        Observable observableLIZLLL;
        dialogInterface.dismiss();
        MusicLoadingDialog musicLoadingDialog = ((MDCollectFragment) aCListenerS264S0200000_46.l0).r;
        if (musicLoadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(musicLoadingDialog);
        }
        CollectViewModel collectViewModelIV = ((MDCollectFragment) aCListenerS264S0200000_46.l0).IV();
        if (collectViewModelIV != null) {
            SongListInfo data = (SongListInfo) aCListenerS264S0200000_46.l1;
            Intrinsics.checkNotNullParameter(data, "data");
            SongListOwnerInfo ownerInfo = data.getOwnerInfo();
            if (ownerInfo != null) {
                secUid = ownerInfo.getSecUid();
            } else {
                secUid = null;
            }
            String str = "";
            if (Intrinsics.areEqual(secUid, collectViewModelIV.Zk1())) {
                String id = data.getId();
                if (id != null) {
                    str = id;
                }
                observableLIZLLL = DspRepository.LJ(str, false);
            } else {
                String id2 = data.getId();
                if (id2 != null) {
                    str = id2;
                }
                observableLIZLLL = DspRepository.LIZLLL(CollectStatus.UNCOLLECTED.getStatusValue(), str, false);
            }
            Disposable disposableSubscribe = observableLIZLLL.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(collectViewModelIV, data, 41), 38), new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(collectViewModelIV, 230), 38));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, collectViewModelIV);
        }
    }

    public static final void onClick$12(ACListenerS264S0200000_46 aCListenerS264S0200000_46, DialogInterface dialogInterface, int i) {
        String secUid;
        Observable observableLIZLLL;
        dialogInterface.dismiss();
        MusicLoadingDialog musicLoadingDialog = ((MDLunaOtherCollectFragment) aCListenerS264S0200000_46.l0).s;
        if (musicLoadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(musicLoadingDialog);
        }
        LunaOtherCollectViewModel lunaOtherCollectViewModelHV = ((MDLunaOtherCollectFragment) aCListenerS264S0200000_46.l0).HV();
        if (lunaOtherCollectViewModelHV != null) {
            SongListInfo data = (SongListInfo) aCListenerS264S0200000_46.l1;
            Intrinsics.checkNotNullParameter(data, "data");
            SongListOwnerInfo ownerInfo = data.getOwnerInfo();
            if (ownerInfo != null) {
                secUid = ownerInfo.getSecUid();
            } else {
                secUid = null;
            }
            String str = "";
            if (Intrinsics.areEqual(secUid, lunaOtherCollectViewModelHV.j)) {
                String id = data.getId();
                if (id != null) {
                    str = id;
                }
                observableLIZLLL = DspRepository.LJ(str, true);
            } else {
                String id2 = data.getId();
                if (id2 != null) {
                    str = id2;
                }
                observableLIZLLL = DspRepository.LIZLLL(CollectStatus.UNCOLLECTED.getStatusValue(), str, true);
            }
            Disposable disposableSubscribe = observableLIZLLL.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS518S0200000_46(lunaOtherCollectViewModelHV, data, 114), 80), new AConsumerS133S0100000_46((Function1) new ALambdaS911S0100000_27(lunaOtherCollectViewModelHV, 64), 80));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C2189431Afi.LIZ(disposableSubscribe, lunaOtherCollectViewModelHV);
        }
    }
}
