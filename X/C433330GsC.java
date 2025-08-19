package X;

import Y.ACallableS11S0102000_28;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0GsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433330GsC extends C10HT {
    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/favorites/ui/ChallengeCollectListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeCollectListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C10HT
    public final BaseAdapter<?> IV() {
        final FragmentActivity activity = getActivity();
        getArguments();
        return new BaseAdapter<Challenge>(activity) { // from class: X.0dmg
            public final Activity x;

            {
                this.x = activity;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Context context;
                if (viewGroup != null) {
                    context = viewGroup.getContext();
                } else {
                    context = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d32f9, viewGroup, false);
                ProfileDarkBgExp.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1067780dmf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
                C1067780dmf c1067780dmf;
                int i2;
                List<T> list = this.mItems;
                Challenge challenge = null;
                if (list != 0) {
                    challenge = (Challenge) CollectionsKt___CollectionsKt.getOrNull(list, i);
                }
                if ((viewHolder instanceof C1067780dmf) && (c1067780dmf = (C1067780dmf) viewHolder) != null) {
                    Activity activity2 = this.x;
                    if (challenge != null) {
                        Lazy lazy = ProfileDarkBgExp.LIZ;
                        ProfileDarkBgExp.LIZJ(c1067780dmf.c);
                        c1067780dmf.f = activity2;
                        c1067780dmf.e = challenge;
                        UrlModel coverItem = challenge.getCoverItem();
                        if (coverItem != null) {
                            FrescoHelper.LJIIJJI(coverItem, c1067780dmf.b);
                        } else {
                            FrescoHelper.bindDrawableResource(c1067780dmf.b, R.drawable.__res_0x7f085852);
                        }
                        TextView textView = c1067780dmf.a;
                        String string = c1067780dmf.itemView.getResources().getString(R.string.__res_0x7f117fbe, challenge.getChallengeName());
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        textView.setText(string);
                        if (challenge.getViewCount() >= 0) {
                            i2 = R.string.__res_0x7f111124;
                        } else {
                            i2 = R.string.__res_0x7f114f84;
                        }
                        c1067780dmf.d.setText(c1067780dmf.itemView.getResources().getString(i2, C1HGI.LIZ(challenge.getDisplayCount())));
                        c1067780dmf.K1();
                    }
                }
            }
        };
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (getActivity() == null) {
            return null;
        }
        getContext();
        return super.createEmptyView();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.w) {
            refreshData();
        }
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            String str = this.p;
            String str2 = this.q;
            AbstractC1023460cdB<Challenge, C410140Fvt> abstractC1023460cdB = new AbstractC1023460cdB<Challenge, C410140Fvt>() { // from class: X.0Fvs
                @Override // X.C0G80
                public final boolean checkParams(Object... objArr) {
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final List<Challenge> getItems() {
                    T t2 = this.mData;
                    if (t2 == 0) {
                        return null;
                    }
                    return ((C410140Fvt) t2).LIZ;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final boolean isHasMore() {
                    T t2 = this.mData;
                    if (t2 == 0 || ((C410140Fvt) t2).LIZJ != 1) {
                        return false;
                    }
                    return true;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0Fvt] */
                {
                    ?? c410140Fvt = new C410140Fvt();
                    c410140Fvt.LIZ = new ArrayList();
                    c410140Fvt.LIZJ = 1;
                    this.mData = c410140Fvt;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final void loadMoreList(Object... objArr) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS11S0102000_28(this, ((C410140Fvt) this.mData).LIZIZ, 10, 0), 0);
                }

                @Override // X.AbstractC1023460cdB
                public final void refreshList(Object... objArr) {
                    C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS11S0102000_28(this, 0, 12, 0), 0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C0G80
                /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
                public final void handleData(C410140Fvt c410140Fvt) {
                    boolean z;
                    int i = 0;
                    if (c410140Fvt != 0 && !CollectionUtils.isEmpty(c410140Fvt.LIZ)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.mIsNewDataEmpty = z;
                    if (!z) {
                        int i2 = this.mListQueryType;
                        if (i2 != 1) {
                            if (i2 == 4) {
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    this.mData = c410140Fvt;
                                    return;
                                }
                                List<Challenge> list = ((C410140Fvt) t2).LIZ;
                                List<Challenge> list2 = c410140Fvt.LIZ;
                                ArrayList arrayList = new ArrayList();
                                for (Challenge challenge : list2) {
                                    arrayList.add(challenge);
                                    Iterator<Challenge> it = list.iterator();
                                    while (it.hasNext()) {
                                        if (challenge.getCid().equals(it.next().getCid())) {
                                            arrayList.remove(challenge);
                                        }
                                    }
                                }
                                list.addAll(arrayList);
                                T t3 = this.mData;
                                C410140Fvt c410140Fvt2 = (C410140Fvt) t3;
                                c410140Fvt2.LIZIZ = c410140Fvt.LIZIZ;
                                if (c410140Fvt.LIZJ == 1 && ((C410140Fvt) t3).LIZJ == 1) {
                                    i = 1;
                                }
                                c410140Fvt2.LIZJ = i;
                                return;
                            }
                            return;
                        }
                        this.mData = c410140Fvt;
                        return;
                    }
                    T t4 = this.mData;
                    if (t4 == 0) {
                        return;
                    }
                    if (this.mListQueryType == 1) {
                        ((C410140Fvt) t4).LIZ.clear();
                    }
                    ((C410140Fvt) this.mData).LIZJ = 0;
                }
            };
            abstractC1023460cdB.setUid(str);
            abstractC1023460cdB.setSecUid(str2);
            baseListPresenter.bindModel(abstractC1023460cdB);
        }
    }

    @Override // X.C10HT
    public final void loadMore() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(4);
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 c2263631Dc6) {
        String str;
        if (c2263631Dc6 != null && (str = c2263631Dc6.LIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/challenge/listcollection/?", false, 2, (Object) null)) {
            EventBusWrapper.cancelEventDelivery(c2263631Dc6);
            refreshData();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w) {
            refreshData();
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc6), "getString(...)");
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.w) {
            Intrinsics.checkNotNullExpressionValue(getString(R.string.__res_0x7f116dc6), "getString(...)");
        }
    }
}
