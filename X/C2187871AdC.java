package X;

import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment;
import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistSongChangeDispatcher;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187871AdC extends PlaylistAddSongFragment implements InterfaceC2190901Ai5 {
    public View K;
    public boolean L;
    public final C2187721Acx M;

    @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/dsp/playlist/addsong/PublisherPlaylistAddSongFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PublisherPlaylistAddSongFragment";
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final int layoutId() {
        return R.layout.__res_0x7f0d2416;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Acx] */
    public C2187871AdC() {
        super(0);
        this.M = new DebounceOnClickListener() { // from class: X.1Acx
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                Context context = this.a.getContext();
                if (context != null) {
                    DmtToast.makeNeutralToast(context, R.string.__res_0x7f1171bc).show();
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C2194421Anl c2194421Anl;
        super.onResume();
        this.L = false;
        C2191221Aib c2191221Aib = this.p;
        if (c2191221Aib != null && (c2194421Anl = c2191221Aib.LIZLLL) != null) {
            c2194421Anl.stop(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        MobParam mobParam;
        String str;
        String enterFrom;
        int iIntValue;
        MutableLiveData mutableLiveData;
        Integer num;
        super.onDestroy();
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LJI().LIZ.remove(this);
        if (!this.L) {
            PageContext pageContext = this.e;
            String enterMethod = null;
            if (pageContext != null) {
                mobParam = pageContext.c;
            } else {
                mobParam = null;
            }
            MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
            if (musicPlaylistAddSongViewModelGV == null || (str = musicPlaylistAddSongViewModelGV.c) == null) {
                str = "";
            }
            if (mobParam != null) {
                enterFrom = mobParam.getEnterFrom();
                enterMethod = mobParam.getEnterMethod();
            } else {
                enterFrom = null;
            }
            MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
            if (musicPlaylistAddSongViewModelGV2 != null && (mutableLiveData = musicPlaylistAddSongViewModelGV2.u) != null && (num = (Integer) mutableLiveData.getValue()) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            MusicLoggerUtil.LJJJLIIL(str, enterFrom, enterMethod, "add_song", iIntValue, this.q);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void HV() {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2187871AdC.HV():void");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void H90(List<C2187861AdB> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Io(List<? extends C2194521Anv> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void Wi0(String playlistId) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
    }

    @Override // X.InterfaceC2190901Ai5
    public final void qn(List<String> sortedData) {
        Intrinsics.checkNotNullParameter(sortedData, "sortedData");
    }

    @Override // com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        List<? extends C2194581Ao1> list = MusicPlaylistSongChangeDispatcher.LIZ;
        MusicPlaylistSongChangeDispatcher.LJI().LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.dsp.playlist.addsong.PlaylistAddSongFragment, com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment
    public final void initView(View view) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nbq);
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new DebounceOnClickListener() { // from class: X.1Acw
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view2) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            });
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null && (mutableLiveData = musicPlaylistAddSongViewModelGV.u) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS182S0100000_46(this, 85));
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void R71(String playlistId, List<? extends C2194581Ao1> dataList) {
        String str;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null) {
            str = musicPlaylistAddSongViewModelGV.c;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, playlistId)) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2194581Ao1) it.next()).getId());
        }
        C2187801Ad5 c2187801Ad5 = this.o;
        if (c2187801Ad5 != null) {
            c2187801Ad5.LLLLZLL(arrayList, false);
        }
        C2187811Ad6 c2187811Ad6 = this.A;
        if (c2187811Ad6 != null) {
            c2187811Ad6.LLLLZLL(arrayList, false);
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if (musicPlaylistAddSongViewModelGV2 != null) {
            musicPlaylistAddSongViewModelGV2.jl1(dataList.size(), false);
        }
    }

    @Override // X.InterfaceC2190901Ai5
    public final void yK0(String playlistId, List<? extends C2194581Ao1> dataList) {
        String str;
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV = GV();
        if (musicPlaylistAddSongViewModelGV != null) {
            str = musicPlaylistAddSongViewModelGV.c;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, playlistId)) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        Iterator<T> it = dataList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C2194581Ao1) it.next()).getId());
        }
        C2187801Ad5 c2187801Ad5 = this.o;
        if (c2187801Ad5 != null) {
            c2187801Ad5.LLLLZLL(arrayList, true);
        }
        C2187811Ad6 c2187811Ad6 = this.A;
        if (c2187811Ad6 != null) {
            c2187811Ad6.LLLLZLL(arrayList, true);
        }
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModelGV2 = GV();
        if (musicPlaylistAddSongViewModelGV2 != null) {
            musicPlaylistAddSongViewModelGV2.jl1(dataList.size(), true);
        }
    }
}
