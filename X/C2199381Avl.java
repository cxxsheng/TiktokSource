package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.music.MergedOriginMusicListNewStyleFragment;
import com.ss.android.ugc.aweme.music.adapter.OriginMusicAdapter;
import com.ss.android.ugc.aweme.music.luna.LunaOriginalMusicModel;
import com.ss.android.ugc.aweme.musiclist.IMusicListPlayerController;
import com.ss.android.ugc.aweme.musiclist.PlaybackStatus;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Avl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199381Avl implements C0XH9<Track>, InterfaceC2188361Adz, InterfaceC2195991AqI, InterfaceC2195491ApU {
    public final /* synthetic */ MergedOriginMusicListNewStyleFragment a;

    @Override // X.InterfaceC2195491ApU
    public final void onCompletion() {
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Track> list, boolean z) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackState(PlaybackStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChanged(long j, long j2) {
    }

    @Override // X.InterfaceC2195491ApU
    public final void onPlaybackTimeChangedFast(long j) {
    }

    @Override // X.InterfaceC2195991AqI
    public final boolean rq0(int i, String str, WeakReference weakReference) {
        return true;
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        BehaviorSubject<Integer> behaviorSubject = this.a.f11368X;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(2);
        }
    }

    @Override // X.C0XH9
    public final void showLoading() {
        BehaviorSubject<Integer> behaviorSubject = this.a.f11368X;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(1);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        C2199351Avi c2199351Avi;
        OriginMusicAdapter originMusicAdapter = this.a.E;
        if ((originMusicAdapter instanceof C2199351Avi) && (c2199351Avi = (C2199351Avi) originMusicAdapter) != null) {
            c2199351Avi.C = new C1758780vlB(true, false);
            c2199351Avi.LLLZIIL();
        }
    }

    public C2199381Avl(MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment) {
        this.a = mergedOriginMusicListNewStyleFragment;
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        BehaviorSubject<Integer> behaviorSubject = this.a.f11368X;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(4);
        }
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        C2199351Avi c2199351Avi;
        OriginMusicAdapter originMusicAdapter = this.a.E;
        if ((originMusicAdapter instanceof C2199351Avi) && (c2199351Avi = (C2199351Avi) originMusicAdapter) != null) {
            c2199351Avi.C = new C1758780vlB(false, true);
            c2199351Avi.LLLZIIL();
        }
    }

    @Override // X.InterfaceC2188361Adz
    public final void loadMore(Object... args) {
        LunaOriginalMusicModel model;
        ArrayList<Object> arrayList;
        LunaOriginalMusicModel model2;
        Intrinsics.checkNotNullParameter(args, "args");
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.a.Z;
        int i = 0;
        if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null && !model2.isHasMore()) {
            IMusicListPlayerController iMusicListPlayerController = this.a.g1;
            if (iMusicListPlayerController != null) {
                iMusicListPlayerController.LJFF(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            return;
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.a.Z;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null && !model.isLoading()) {
            OriginMusicAdapter originMusicAdapter = this.a.E;
            if (originMusicAdapter != null && (arrayList = originMusicAdapter.y) != null && !arrayList.isEmpty()) {
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    if ((it.next() instanceof Track) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            MergedOriginMusicListNewStyleFragment mergedOriginMusicListNewStyleFragment = this.a;
            if (i >= mergedOriginMusicListNewStyleFragment.v1) {
                mergedOriginMusicListNewStyleFragment.v1 = mergedOriginMusicListNewStyleFragment.u1.next().intValue();
            }
            this.a.kW();
        }
    }

    @Override // X.InterfaceC2195491ApU
    public final void onCurrentPlayItemChanged(String id) {
        int i;
        LunaOriginalMusicModel model;
        int size;
        LunaOriginalMusicModel model2;
        List<Track> items;
        Intrinsics.checkNotNullParameter(id, "id");
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter = this.a.Z;
        if (baseListPresenter != null && (model2 = baseListPresenter.getModel()) != null && (items = model2.getItems()) != null) {
            Iterator<Track> it = items.iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getId(), id)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        BaseListPresenter<LunaOriginalMusicModel> baseListPresenter2 = this.a.Z;
        if (baseListPresenter2 != null && (model = baseListPresenter2.getModel()) != null) {
            List<Track> items2 = model.getItems();
            if (items2 != null) {
                size = items2.size();
            } else {
                size = -i;
            }
            if (size <= 3 && model.isHasMore()) {
                loadMore(new Object[0]);
            }
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Track> list, boolean z) {
        this.a.mW(true);
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Track> list, boolean z) {
        BehaviorSubject<Integer> behaviorSubject = this.a.f11368X;
        if (behaviorSubject != null) {
            behaviorSubject.onNext(3);
        }
    }
}
