package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0LUW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUW extends C0LOX implements InterfaceC550250LbI, InterfaceC551290Lcy {
    public final List<List<AbstractC547890LUa>> c;
    public final int d;
    public C547910LUc e;
    public VideoItemParams f;
    public List<? extends C0LUY> g;
    public final Set<C0LUY> h;
    public boolean i;

    @Override // X.InterfaceC550250LbI
    public final void Nu(boolean z) {
    }

    @Override // X.InterfaceC550250LbI
    public final void Of(boolean z) {
    }

    @Override // X.InterfaceC550250LbI
    public final void QQ(boolean z) {
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC550250LbI
    public void onReplyInternalEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // X.InterfaceC550250LbI
    public final C0LMC r2() {
        return null;
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.InterfaceC550250LbI
    public final void x6(boolean z) {
    }

    @Override // X.C0LOV
    public final int LJIJJ() {
        return this.d;
    }

    @Override // X.InterfaceC550250LbI
    public final BaseListFragmentPanel D8() {
        return LJIILL().R90();
    }

    @Override // X.InterfaceC550250LbI
    public final FeedParam LJJIL() {
        return LJIILL().LJJIL();
    }

    @Override // X.InterfaceC550250LbI
    public final Fragment getFragment() {
        return LJIILL().getFragment();
    }

    @Override // X.InterfaceC550250LbI
    public final InterfaceC2238708j8<C21629419e5> nL() {
        return LJIILL().R90();
    }

    @Override // X.InterfaceC550250LbI
    public final LifecycleOwner Ha() {
        try {
            Fragment fragment = LJIILL().getFragment();
            if (fragment != null) {
                return fragment.getViewLifecycleOwner();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ul.tmp.BottomNavigationWrapper", "getLifecycleOwnerInContext", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC550250LbI
    public final C547910LUc getViewModel() {
        C547910LUc c547910LUc = this.e;
        if (c547910LUc == null) {
            Fragment fragment = LJIILL().getFragment();
            Intrinsics.checkNotNull(fragment);
            return C554170Lhc.LIZ(fragment);
        }
        return c547910LUc;
    }

    @Override // X.InterfaceC550250LbI
    public final Aweme b2() {
        VerticalViewPager verticalViewPager;
        C546190LNm c546190LNmR90 = LJIILL().R90();
        IFeedViewHolder curFeedViewHolderExcludeLive = c546190LNmR90.getCurFeedViewHolderExcludeLive();
        if (curFeedViewHolderExcludeLive != null) {
            return curFeedViewHolderExcludeLive.getOriginalAweme();
        }
        AbstractFeedAdapter abstractFeedAdapter = c546190LNmR90.mAdapter;
        if (abstractFeedAdapter != null && (verticalViewPager = c546190LNmR90.mViewPager) != null) {
            return abstractFeedAdapter.LJJJJZI(verticalViewPager.getCurrentItem());
        }
        return null;
    }

    @Override // X.C0LOT
    public final void update() {
        MutableLiveData<Aweme> mutableLiveData;
        Aweme awemeLJIJJ = LJIILL().Iw().LJIJJ();
        if (awemeLJIJJ != null) {
            C547910LUc c547910LUc = this.e;
            if (c547910LUc != null && (mutableLiveData = c547910LUc.f) != null) {
                mutableLiveData.setValue(awemeLJIJJ);
            }
            if (this.i) {
                View view = this.b;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new C0LUX(this, awemeLJIJJ));
                }
                this.i = false;
                return;
            }
            LJJ(awemeLJIJJ);
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC550250LbI
    public final void W6(int i) {
        MutableLiveData<Integer> mutableLiveData;
        C547910LUc c547910LUc = this.e;
        if (c547910LUc != null && (mutableLiveData = c547910LUc.k) != null) {
            mutableLiveData.postValue(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LUW(List<? extends List<? extends AbstractC547890LUa>> opList) {
        Intrinsics.checkNotNullParameter(opList, "opList");
        this.c = opList;
        this.d = R.layout.__res_0x7f0d440b;
        this.h = new LinkedHashSet();
        this.i = true;
    }

    @Override // X.InterfaceC550250LbI
    public final String getEnterFrom(boolean z) {
        String enterFrom = LJIILL().R90().getEnterFrom(true);
        Intrinsics.checkNotNullExpressionValue(enterFrom, "getEnterFrom(...)");
        return enterFrom;
    }

    @Override // X.InterfaceC550250LbI
    public void onInternalEvent(C21629419e5 event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILL().R90().onInternalEvent(event);
    }

    @Override // X.InterfaceC550250LbI
    public final ViewGroup Az(boolean z) {
        View view;
        ViewGroup viewGroup;
        Fragment fragment = LJIILL().getFragment();
        if (fragment == null || (view = fragment.getView()) == null || (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fyo)) == null) {
            return new FrameLayout(LJIILL().getActivity());
        }
        return viewGroup;
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<C0LUY> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.h.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    @Override // X.C0LOB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            r6 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            java.lang.String r5 = "mVideoItemParams"
            r4 = 0
            if (r0 != 0) goto L10
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r4
        L10:
            r0.LJJLIIIJJI(r7)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            if (r0 != 0) goto L1b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r0 = r4
        L1b:
            r0.LLII(r7)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r3 = r6.f
            if (r3 != 0) goto L26
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            r3 = r4
        L26:
            X.0LaC r0 = r6.LJIILL()
            X.0LNm r2 = r0.R90()
            com.ss.android.ugc.aweme.common.widget.VerticalViewPager r1 = r2.mViewPager
            if (r1 == 0) goto L7c
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r2.mAdapter
            if (r0 == 0) goto L7c
            int r1 = r1.getCurrentItem()
            com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter r0 = r2.mAdapter
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LJJL(r1)
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r1)
            if (r0 == 0) goto L7c
        L46:
            r3.LLIFFJFJJ(r1)
            X.0LUc r0 = r6.e
            if (r0 == 0) goto L5b
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r1 = r0.c
            if (r1 == 0) goto L5b
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.f
            if (r0 != 0) goto L7a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
        L58:
            r1.setValue(r4)
        L5b:
            X.0LUc r0 = r6.e
            if (r0 == 0) goto L66
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.f
            if (r0 == 0) goto L66
            r0.setValue(r7)
        L66:
            boolean r0 = r6.i
            if (r0 == 0) goto L7e
            android.view.View r1 = r6.b
            if (r1 == 0) goto L76
            X.0LUX r0 = new X.0LUX
            r0.<init>(r6, r7)
            t.TimonTransmit.android_view_View_post(r1, r0)
        L76:
            r0 = 0
            r6.i = r0
            return
        L7a:
            r4 = r0
            goto L58
        L7c:
            r1 = r4
            goto L46
        L7e:
            r6.LJJ(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LUW.LJIILLIIL(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.C0LOV
    public final void LJIJJLI(View view) {
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<FeedParam> mutableLiveData2;
        MutableLiveData<VideoItemParams> mutableLiveData3;
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        this.f = new VideoItemParams();
        FeedParam feedParamLJJIL = LJIILL().LJJIL();
        VideoItemParams videoItemParams = this.f;
        VideoItemParams videoItemParams2 = null;
        if (videoItemParams == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams = null;
        }
        videoItemParams.LJLIIIL(feedParamLJJIL.getEventType());
        VideoItemParams videoItemParams3 = this.f;
        if (videoItemParams3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams3 = null;
        }
        videoItemParams3.LJLL(feedParamLJJIL.getPageType());
        VideoItemParams videoItemParams4 = this.f;
        if (videoItemParams4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams4 = null;
        }
        videoItemParams4.fragment = LJIILL().getFragment();
        VideoItemParams videoItemParams5 = this.f;
        if (videoItemParams5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams5 = null;
        }
        videoItemParams5.LJLILLLLZI(feedParamLJJIL);
        VideoItemParams videoItemParams6 = this.f;
        if (videoItemParams6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
            videoItemParams6 = null;
        }
        videoItemParams6.isFromPostList = feedParamLJJIL.isFromPostList();
        Fragment fragment = LJIILL().getFragment();
        if (fragment != null) {
            C547910LUc c547910LUcLIZ = C554170Lhc.LIZ(fragment);
            this.e = c547910LUcLIZ;
            if (c547910LUcLIZ != null && (mutableLiveData3 = c547910LUcLIZ.c) != null) {
                VideoItemParams videoItemParams7 = this.f;
                if (videoItemParams7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoItemParams");
                } else {
                    videoItemParams2 = videoItemParams7;
                }
                mutableLiveData3.setValue(videoItemParams2);
            }
            C547910LUc c547910LUc = this.e;
            if (c547910LUc != null && (mutableLiveData2 = c547910LUc.d) != null) {
                mutableLiveData2.setValue(LJIILL().LJJIL());
            }
            C547910LUc c547910LUc2 = this.e;
            if (c547910LUc2 != null && (mutableLiveData = c547910LUc2.e) != null) {
                mutableLiveData.setValue(0);
            }
        }
    }

    public final void LJJ(Aweme aweme) {
        ArrayList arrayList;
        Object next;
        int size;
        Iterator<T> it = this.c.iterator();
        loop0: while (true) {
            arrayList = null;
            if (it.hasNext()) {
                next = it.next();
                List list = (List) next;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (!((AbstractC547890LUa) it2.next()).LIZ(aweme, LJIILL().LJJIL())) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
            next = null;
            break;
        }
        List list2 = (List) next;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                arrayList.add(((AbstractC547890LUa) it3.next()).LIZIZ(this));
            }
            int size2 = arrayList.size();
            List<? extends C0LUY> list3 = this.g;
            if (list3 != null) {
                size = list3.size();
            } else {
                size = 0;
            }
            if (size2 == size) {
                List<? extends C0LUY> listEmptyList = this.g;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<Pair> listZip = CollectionsKt___CollectionsKt.zip(arrayList, listEmptyList);
                if (listZip != null) {
                    if ((listZip instanceof Collection) && listZip.isEmpty()) {
                        return;
                    }
                    for (Pair pair : listZip) {
                        if (pair.getFirst() == pair.getSecond()) {
                        }
                    }
                    return;
                }
            }
        }
        List<? extends C0LUY> list4 = this.g;
        if (list4 != null) {
            Iterator<T> it4 = list4.iterator();
            while (it4.hasNext()) {
                ((C0LUY) it4.next()).hide();
            }
        }
        this.g = arrayList;
        if (arrayList != null) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                C0LUY c0luy = (C0LUY) it5.next();
                this.h.add(c0luy);
                c0luy.LIZ(false);
            }
        }
    }

    @Override // X.InterfaceC550250LbI
    public final void HH(Aweme aweme, boolean z) {
        update();
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
