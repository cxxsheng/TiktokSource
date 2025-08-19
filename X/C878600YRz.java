package X;

import Y.ACListenerS58S0100000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.mob.helpers.MusicAladdinMobHelper;
import com.ss.android.ugc.aweme.discover.model.MusicList;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878600YRz extends AmeBaseFragment {
    public static final /* synthetic */ int h = 0;
    public MusicAladdinMobHelper c;
    public boolean d;
    public MusicList e;
    public ItemMobParam f;
    public SearchMusicAladdin g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/mixfeed/ui/SearchMusicListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchMusicListFragment";
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        MusicAladdinMobHelper musicAladdinMobHelper;
        super.setUserVisibleHint(z);
        if (z) {
            if (!this.d) {
                MusicList musicList = this.e;
                if (musicList != null && (musicAladdinMobHelper = this.c) != null) {
                    ItemMobParam itemMobParam = this.f;
                    if (itemMobParam == null) {
                        ItemMobParam.LJLIL.getClass();
                        itemMobParam = new ItemMobParam();
                    }
                    musicAladdinMobHelper.Zk1(musicList, itemMobParam);
                }
                this.d = true;
            }
            MusicAladdinMobHelper musicAladdinMobHelper2 = this.c;
            if (musicAladdinMobHelper2 != null) {
                musicAladdinMobHelper2.c = this.e;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.c = (MusicAladdinMobHelper) ViewModelProviders.of(activity).get(MusicAladdinMobHelper.class);
        }
        Bundle arguments = getArguments();
        MusicList musicList = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("search_music_list");
        } else {
            serializable = null;
        }
        if (serializable instanceof MusicList) {
            musicList = (MusicList) serializable;
        }
        this.e = musicList;
        if (musicList != null) {
            List<Music> music = musicList.getMusic();
            if (music != null) {
                ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq6)).setLayoutManager(new LinearLayoutManager(view.getContext()));
                RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq6);
                FragmentActivity activity2 = getActivity();
                Intrinsics.checkNotNull(activity2);
                recyclerView.setAdapter(new C878470YRm(music, activity2));
                SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(getActivity()).a;
                RecyclerView.Adapter adapter = ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wq6)).getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.adapter.SearchMusicListAdapter");
                C878470YRm c878470YRm = (C878470YRm) adapter;
                c878470YRm.y = this.f;
                c878470YRm.z = this.g;
                c878470YRm.A = searchEnterParam;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pls), new ACListenerS58S0100000_21(this, 33));
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3089, viewGroup, false);
    }
}
