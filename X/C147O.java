package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.FeedShareExtRequestParams;
import com.ss.android.ugc.aweme.feedliveshare.operators.GuestFeedOperator;
import com.ss.android.ugc.aweme.feedliveshare.operators.HostRecommendFeedOperator;
import com.ss.android.ugc.aweme.feedliveshare.operators.LiveFeedOperator;
import com.ss.android.ugc.aweme.feedliveshare.operators.LongVideoOperator;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsAwemeModel;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsChallengeAwemeListModel;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsMediaDetailListModel;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedShareFragmentPanel;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147O, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147O {
    public final Stack<AbstractC202569147w<?, ?>> LIZ = new Stack<>();

    public final AbstractC202569147w<?, ?> LIZIZ() {
        if (!this.LIZ.isEmpty()) {
            return this.LIZ.peek();
        }
        return null;
    }

    public final InterfaceC202542146v<?> LIZ(int i, final C10LS c10ls) {
        C10LS c10ls2;
        C147H c147h = C147H.LIZ;
        if (c147h.LLLIIIIL(i)) {
            if (c10ls != null) {
                AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
                if (anonymousClass1478 != null) {
                    anonymousClass1478.LIZLLL();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createHostOperator startShareParam: ");
                sb.append(c10ls.LIZ);
                C147P.LIZ("FeedShareOperatorManager", StringBuilderCache.release(sb));
                if (!this.LIZ.isEmpty() && ((c10ls2 = this.LIZ.peek().LIZ) == c10ls || (TextUtils.equals(c10ls2.LIZ(), c10ls.LIZ()) && c10ls.LIZ == AwemeListPanelParams.ShareFeedStreamType.RECOMMEND))) {
                    AbstractC202569147w<?, ?> abstractC202569147wPop = this.LIZ.pop();
                    C0G64 c0g64LJIIL = abstractC202569147wPop.LJIIL();
                    c0g64LJIIL.getClass();
                    c0g64LJIIL.a = new CompositeDisposable();
                    return abstractC202569147wPop;
                }
                AwemeListPanelParams.ShareFeedStreamType shareFeedStreamType = c10ls.LIZ;
                if (shareFeedStreamType != null) {
                    switch (C10LP.LIZ[shareFeedStreamType.ordinal()]) {
                        case 1:
                            return new HostRecommendFeedOperator(c10ls);
                        case 2:
                        case 3:
                            return new AbstractC202569147w<FlsAwemeModel, C148M>(c10ls) { // from class: X.147x
                                public final C148M LJ;
                                public final FlsAwemeModel LJFF;

                                @Override // X.InterfaceC202542146v
                                public final String getTag() {
                                    return "Private";
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final BaseListPresenter LIZ() {
                                    return this.LJ;
                                }

                                @Override // X.AbstractC202569147w
                                public final C0G64 LJIIL() {
                                    return this.LJFF;
                                }

                                @Override // X.AbstractC202569147w
                                public final AnonymousClass1486 LJIILIIL() {
                                    return this.LJ;
                                }

                                @Override // X.AbstractC202569147w
                                /* renamed from: LJIILJJIL */
                                public final AnonymousClass1486 LIZ() {
                                    return this.LJ;
                                }

                                @Override // X.InterfaceC202542146v
                                public final List<Aweme> getItems() {
                                    return this.LJFF.getItems();
                                }

                                @Override // X.AbstractC202569147w
                                public final int LJIIJJI() {
                                    Iterator<Aweme> it = this.LJFF.getItems().iterator();
                                    int i2 = 0;
                                    while (true) {
                                        String aid = null;
                                        if (it.hasNext()) {
                                            String aid2 = it.next().getAid();
                                            Aweme aweme = this.LIZ.LIZIZ;
                                            if (aweme != null) {
                                                aid = aweme.getAid();
                                            }
                                            if (TextUtils.equals(aid2, aid)) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    Integer numValueOf = Integer.valueOf(i2);
                                    if (numValueOf.intValue() == -1) {
                                        return 0;
                                    }
                                    return numValueOf.intValue();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c10ls);
                                    Intrinsics.checkNotNullParameter(c10ls, "startShareParam");
                                    this.LJ = new C148M();
                                    Object obj = c10ls.LJ;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsAwemeModel");
                                    this.LJFF = (FlsAwemeModel) obj;
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIILLIIL(int i2, C202556147j c202556147j) {
                                    return this.LJ.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIIZILJ(int i2, C202556147j c202556147j) {
                                    return this.LJ.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final void LJI(InterfaceC202568147v view, boolean z) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.LJI(view, z);
                                    if (this.LJFF.isDataEmpty()) {
                                        LJIIIZ(1, null, false);
                                        return;
                                    }
                                    this.LJ.onSuccess();
                                    if (!z) {
                                        return;
                                    }
                                    LJIIIZ(4, null, false);
                                }
                            };
                        case 4:
                            return new LiveFeedOperator(c10ls);
                        case 5:
                            return new AbstractC202569147w<FlsChallengeAwemeListModel, C148N>(c10ls) { // from class: X.147z
                                public final FlsChallengeAwemeListModel LJ;
                                public final C148N LJFF;

                                @Override // X.InterfaceC202542146v
                                public final String getTag() {
                                    return "ChallengeList";
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final BaseListPresenter LIZ() {
                                    return this.LJFF;
                                }

                                @Override // X.AbstractC202569147w
                                public final C0G64 LJIIL() {
                                    return this.LJ;
                                }

                                @Override // X.AbstractC202569147w
                                public final AnonymousClass1486 LJIILIIL() {
                                    return this.LJFF;
                                }

                                @Override // X.AbstractC202569147w
                                /* renamed from: LJIILJJIL */
                                public final AnonymousClass1486 LIZ() {
                                    return this.LJFF;
                                }

                                @Override // X.InterfaceC202542146v
                                public final List<Aweme> getItems() {
                                    return this.LJ.getItems();
                                }

                                @Override // X.AbstractC202569147w
                                public final int LJIIJJI() {
                                    Iterator<Aweme> it = this.LJ.getItems().iterator();
                                    int i2 = 0;
                                    while (true) {
                                        String aid = null;
                                        if (it.hasNext()) {
                                            String aid2 = it.next().getAid();
                                            Aweme aweme = this.LIZ.LIZIZ;
                                            if (aweme != null) {
                                                aid = aweme.getAid();
                                            }
                                            if (TextUtils.equals(aid2, aid)) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    Integer numValueOf = Integer.valueOf(i2);
                                    if (numValueOf.intValue() == -1) {
                                        return 0;
                                    }
                                    return numValueOf.intValue();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c10ls);
                                    Intrinsics.checkNotNullParameter(c10ls, "startShareParam");
                                    Object obj = c10ls.LJ;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsChallengeAwemeListModel");
                                    this.LJ = (FlsChallengeAwemeListModel) obj;
                                    this.LJFF = new C148N();
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIILLIIL(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2), c202556147j);
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIIZILJ(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final void LJI(InterfaceC202568147v view, boolean z) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.LJI(view, z);
                                    if (this.LJ.isDataEmpty()) {
                                        LJIIIZ(1, null, false);
                                        return;
                                    }
                                    this.LJFF.onSuccess();
                                    if (!z) {
                                        return;
                                    }
                                    LJIIIZ(4, null, false);
                                }
                            };
                        case 6:
                            return new AbstractC202569147w<FlsMediaDetailListModel, C148O>(c10ls) { // from class: X.1480
                                public final FlsMediaDetailListModel LJ;
                                public final C148O LJFF;

                                @Override // X.InterfaceC202542146v
                                public final String getTag() {
                                    return "MediaMixList";
                                }

                                @Override // X.AbstractC202569147w
                                public final C0G64 LJIIL() {
                                    return this.LJ;
                                }

                                @Override // X.AbstractC202569147w
                                public final AnonymousClass1486 LJIILIIL() {
                                    return this.LJFF;
                                }

                                @Override // X.InterfaceC202542146v
                                public final List<Aweme> getItems() {
                                    return this.LJ.getItems();
                                }

                                @Override // X.AbstractC202569147w
                                public final int LJIIJJI() {
                                    Iterator<Aweme> it = this.LJ.getItems().iterator();
                                    int i2 = 0;
                                    while (true) {
                                        String aid = null;
                                        if (it.hasNext()) {
                                            String aid2 = it.next().getAid();
                                            Aweme aweme = this.LIZ.LIZIZ;
                                            if (aweme != null) {
                                                aid = aweme.getAid();
                                            }
                                            if (TextUtils.equals(aid2, aid)) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    Integer numValueOf = Integer.valueOf(i2);
                                    if (numValueOf.intValue() == -1) {
                                        return 0;
                                    }
                                    return numValueOf.intValue();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c10ls);
                                    Intrinsics.checkNotNullParameter(c10ls, "startShareParam");
                                    Object obj = c10ls.LJ;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsMediaDetailListModel");
                                    this.LJ = (FlsMediaDetailListModel) obj;
                                    this.LJFF = new C148O();
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIILLIIL(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIIZILJ(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final void LJI(InterfaceC202568147v view, boolean z) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.LJI(view, z);
                                    if (this.LJ.isDataEmpty()) {
                                        LJIIIZ(1, null, false);
                                        return;
                                    }
                                    this.LJFF.onSuccess();
                                    if (!z) {
                                        return;
                                    }
                                    LJIIIZ(4, null, false);
                                }
                            };
                        case 7:
                            return new AbstractC202569147w<C414190G5u, C148P>(c10ls) { // from class: X.147y
                                public final C414190G5u LJ;
                                public final C148P LJFF;

                                @Override // X.InterfaceC202542146v
                                public final String getTag() {
                                    return "SearchVideoList";
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final BaseListPresenter LIZ() {
                                    return this.LJFF;
                                }

                                @Override // X.AbstractC202569147w
                                public final C0G64 LJIIL() {
                                    return this.LJ;
                                }

                                @Override // X.AbstractC202569147w
                                public final AnonymousClass1486 LJIILIIL() {
                                    return this.LJFF;
                                }

                                @Override // X.AbstractC202569147w
                                /* renamed from: LJIILJJIL */
                                public final AnonymousClass1486 LIZ() {
                                    return this.LJFF;
                                }

                                @Override // X.InterfaceC202542146v
                                public final List<Aweme> getItems() {
                                    return this.LJ.h;
                                }

                                @Override // X.AbstractC202569147w
                                public final int LJIIJJI() {
                                    String aid;
                                    C414190G5u c414190G5u = this.LJ;
                                    Aweme aweme = this.LIZ.LIZIZ;
                                    if (aweme == null || (aid = aweme.getAid()) == null) {
                                        aid = "";
                                    }
                                    c414190G5u.getClass();
                                    if (aid.length() == 0) {
                                        return 0;
                                    }
                                    Iterator<Aweme> it = c414190G5u.h.iterator();
                                    int i2 = 0;
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (TextUtils.equals(it.next().getAid(), aid)) {
                                                break;
                                            }
                                            i2++;
                                        } else {
                                            i2 = -1;
                                            break;
                                        }
                                    }
                                    Integer numValueOf = Integer.valueOf(i2);
                                    if (numValueOf.intValue() == -1) {
                                        return 0;
                                    }
                                    return numValueOf.intValue();
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(c10ls);
                                    Intrinsics.checkNotNullParameter(c10ls, "startShareParam");
                                    Object obj = c10ls.LJ;
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsSearchVideoModel");
                                    this.LJ = (C414190G5u) obj;
                                    this.LJFF = new C148P();
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIILLIIL(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w
                                public final boolean LJIIZILJ(int i2, C202556147j c202556147j) {
                                    return this.LJFF.sendRequest(Integer.valueOf(i2));
                                }

                                @Override // X.AbstractC202569147w, X.InterfaceC202542146v
                                public final void LJI(InterfaceC202568147v view, boolean z) {
                                    Intrinsics.checkNotNullParameter(view, "view");
                                    super.LJI(view, z);
                                    if (this.LJ.isDataEmpty()) {
                                        LJIIIZ(1, null, false);
                                        return;
                                    }
                                    this.LJFF.onSuccess();
                                    if (!z) {
                                        return;
                                    }
                                    LJIIIZ(4, null, false);
                                }
                            };
                        case 8:
                            return new LongVideoOperator(c10ls);
                    }
                }
                return new HostRecommendFeedOperator(c10ls);
            }
        } else if (c147h.LLLF(i)) {
            return new GuestFeedOperator(c10ls);
        }
        return new InterfaceC202542146v<BaseListPresenter<?>>() { // from class: X.146z
            @Override // X.InterfaceC202542146v
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC202542146v
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.InterfaceC202542146v
            public final void LIZLLL(FeedShareFragmentPanel panel, boolean z) {
                Intrinsics.checkNotNullParameter(panel, "panel");
            }

            @Override // X.InterfaceC202542146v
            public final void LJ() {
            }

            @Override // X.InterfaceC202542146v
            public final void LJFF(int i2, FeedShareExtRequestParams feedShareExtRequestParams) {
            }

            @Override // X.InterfaceC202542146v
            public final void LJI(InterfaceC202568147v view, boolean z) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            @Override // X.InterfaceC202542146v
            public final boolean LJIIIIZZ() {
                return true;
            }

            @Override // X.InterfaceC202542146v
            public final void LJIIIZ(int i2, C202556147j c202556147j, boolean z) {
            }

            @Override // X.InterfaceC202542146v
            public final void LJIIJ(int i2, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
            }

            @Override // X.InterfaceC202542146v
            public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
            }

            @Override // X.InterfaceC202542146v
            public final void apply() {
            }

            @Override // X.InterfaceC202542146v
            public final List<Aweme> getItems() {
                return null;
            }

            @Override // X.InterfaceC202542146v
            public final String getTag() {
                return "";
            }

            @Override // X.InterfaceC202542146v
            public final void onDestroyView() {
            }

            @Override // X.InterfaceC202542146v
            public final BaseListPresenter<?> LIZ() {
                return new BaseListPresenter<>();
            }
        };
    }
}
