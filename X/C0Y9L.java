package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveCore;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.media.normal.SearchMediaItemPlayHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y9L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y9L implements InterfaceC872110Y3a {
    public SearchLiveCore a;
    public SearchMediaItemPlayHelper b;

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.LJIIIZ();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.LJJLI();
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.onDestroy();
        }
    }

    public final void LJFF(InterfaceC873380Y7x interfaceC873380Y7x) {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.e = interfaceC873380Y7x;
        }
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        SearchMediaItemPlayHelper searchMediaItemPlayHelper = this.b;
        if (searchMediaItemPlayHelper != null) {
            searchMediaItemPlayHelper.LJLJLLL(j);
        }
    }

    public final void LIZIZ(Function0<? extends C0Y11> provider) {
        C0Y9M dataProvider;
        Intrinsics.checkNotNullParameter(provider, "provider");
        SearchLiveCore searchLiveCore = this.a;
        if (searchLiveCore != null && (dataProvider = searchLiveCore.getDataProvider()) != null) {
            dataProvider.a = provider.invoke();
        }
    }

    public final void LIZJ(Function0<? extends SearchLiveCore> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        SearchLiveCore searchLiveCoreInvoke = provider.invoke();
        this.a = searchLiveCoreInvoke;
        this.b = new SearchMediaItemPlayHelper(this.a, searchLiveCoreInvoke.getDataProvider());
    }

    public final void LIZLLL(Function0<? extends a0> provider) {
        C0Y9M dataProvider;
        Intrinsics.checkNotNullParameter(provider, "provider");
        SearchLiveCore searchLiveCore = this.a;
        if (searchLiveCore != null && (dataProvider = searchLiveCore.getDataProvider()) != null) {
            dataProvider.b = provider.invoke();
        }
    }

    public final void LJ(Function0<? extends ScrollStateObserver> provider) {
        C0Y9M dataProvider;
        Intrinsics.checkNotNullParameter(provider, "provider");
        SearchLiveCore searchLiveCore = this.a;
        if (searchLiveCore != null && (dataProvider = searchLiveCore.getDataProvider()) != null) {
            dataProvider.c = provider.invoke();
        }
    }

    public final void LIZ(Function0<? extends InterfaceC872300Y3t> provider) {
        C0Y9M dataProvider;
        Fragment containerFragment;
        Intrinsics.checkNotNullParameter(provider, "provider");
        SearchLiveCore searchLiveCore = this.a;
        if (searchLiveCore != null && (dataProvider = searchLiveCore.getDataProvider()) != null) {
            InterfaceC872300Y3t interfaceC872300Y3tInvoke = provider.invoke();
            dataProvider.q = interfaceC872300Y3tInvoke;
            C0Y4L c0y4l = dataProvider.s;
            if (c0y4l != null) {
                if (interfaceC872300Y3tInvoke != null) {
                    containerFragment = interfaceC872300Y3tInvoke.getContainerFragment();
                } else {
                    containerFragment = null;
                }
                c0y4l.LIZIZ = containerFragment;
            }
        }
    }
}
