package X;

import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2279908pm extends LandscapeFragmentBasePresenter implements InterfaceC2300608t7 {
    public final ICastService u;
    public AnonymousClass1457 v;
    public AObserverS238S0100000_4 w;
    public boolean x;
    public C2300108t2 y;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, X.InterfaceC2300608t7
    public final LandscapeFeedItem LLFZ() {
        return this.l;
    }

    @Override // X.InterfaceC2300608t7
    public final void LJIILLIIL() {
        LLJZIJLIL().A.postValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
        LLJZIJLIL().n.setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
        LLJZIJLIL().n.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC2300608t7
    public final List<String> LJIJJLI() {
        List<String> value = LLJZIJLIL().B.getValue();
        if (value == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }

    @Override // X.InterfaceC2300608t7
    public final String getCurResolution() {
        Pair<String, Boolean> value = LLJLLL().b.getValue();
        if (value != null) {
            return value.getFirst();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Aweme aweme;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        String str = LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme, str)) {
            AObserverS238S0100000_4 aObserverS238S0100000_4 = this.w;
            if (aObserverS238S0100000_4 != null && (anonymousClass1457 = this.v) != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.removeObserver(aObserverS238S0100000_4);
            }
            this.w = null;
            this.v = null;
        }
    }

    public final void LLLIILIL() {
        List listEmptyList;
        Aweme aweme;
        Video video;
        C09DR player;
        C1689470txO videoInfo;
        IResolution[] iResolutionArrLIZ;
        List listSortedWith;
        if (this.x) {
            return;
        }
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (video = aweme.getVideo()) != null && video.hasValidDash()) {
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow == null || (player = interfaceC1684230tow.getPlayer()) == null || (videoInfo = player.getVideoInfo()) == null || (iResolutionArrLIZ = videoInfo.LIZ()) == null || (listSortedWith = ArraysKt___ArraysKt.sortedWith(iResolutionArrLIZ, C20186113rs.LIZLLL)) == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(listSortedWith)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                this.x = true;
            }
        } else {
            this.x = true;
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listEmptyList.iterator();
        while (it.hasNext()) {
            String str = C20186113rs.LIZJ.get(it.next());
            if (str != null) {
                arrayList.add(str);
            }
        }
        LLJZIJLIL().B.setValue(arrayList);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279908pm(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = ICastService.LIZ.getInstance();
    }

    @Override // X.InterfaceC2300608t7
    public final void LIZ(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        LLJLLL().b.postValue(TuplesKt.to(resolution, Boolean.TRUE));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x015d  */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ(android.view.View r6, com.ss.android.ugc.aweme.kiwi.model.QModel r7) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2279908pm.LLLFZ(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
