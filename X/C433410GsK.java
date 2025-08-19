package X;

import Y.ACallableS11S0102000_28;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.google.common.base.Predicate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.shortvideo.LikeCollectionType;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0GsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public class C433410GsK extends C10HT {
    public boolean z;

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
    }

    @Override // X.C10HT, X.C10OS
    public final Drawable getBackgroundDrawable(Context context) {
        return null;
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tools/external/profile/ui/StickersCollectListFragment";
    }

    @Override // X.C10HT, X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "StickersCollectListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C10HT
    public final BaseAdapter IV() {
        return new BaseAdapter<NewFaceStickerBean>() { // from class: X.0kr0
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
                return new C1339560kr1(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1dc6, viewGroup, false));
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                int i2;
                String string;
                final NewFaceStickerBean newFaceStickerBean = (NewFaceStickerBean) this.mItems.get(i);
                final C1339560kr1 c1339560kr1 = (C1339560kr1) viewHolder;
                c1339560kr1.l = newFaceStickerBean;
                c1339560kr1.b.setText(newFaceStickerBean.name);
                ViewUtils.LJIILJJIL(ToolsDetailServiceImpl.LJJIJIIJI().LIZLLL().LIZ(newFaceStickerBean), c1339560kr1.g);
                ViewUtils.LJIILJJIL(false, c1339560kr1.d);
                if (ToolsDetailServiceImpl.LJJIJIIJI().LIZLLL().LIZ(newFaceStickerBean)) {
                    i2 = R.string.__res_0x7f116474;
                } else {
                    i2 = R.string.__res_0x7f1165cb;
                }
                c1339560kr1.c.setText(i2);
                DmtTextView dmtTextView = c1339560kr1.e;
                dmtTextView.setText(dmtTextView.getContext().getString(R.string.__res_0x7f1160da, C1HGI.LIZIZ(newFaceStickerBean.userCount)));
                UrlModel urlModel = newFaceStickerBean.iconUrl;
                if (urlModel != null && urlModel.getUrlList() != null && !newFaceStickerBean.iconUrl.getUrlList().isEmpty()) {
                    FrescoHelper.LIZLLL(c1339560kr1.a, newFaceStickerBean.iconUrl, -1, -1, new BasePostprocessor() { // from class: X.0wDV
                        @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                        public final CloseableReference<Bitmap> process(Bitmap bitmap, PlatformBitmapFactory platformBitmapFactory) {
                            boolean z;
                            int width;
                            int width2;
                            if (bitmap != null) {
                                if (bitmap.getWidth() >= bitmap.getHeight()) {
                                    z = true;
                                    width = bitmap.getHeight();
                                } else {
                                    z = false;
                                    width = bitmap.getWidth();
                                }
                                int i3 = (int) (width / 1.2d);
                                int height = (width - i3) / 2;
                                if (z) {
                                    width2 = (bitmap.getWidth() - i3) / 2;
                                } else {
                                    width2 = height;
                                    height = (bitmap.getHeight() - i3) / 2;
                                }
                                CloseableReference<Bitmap> closeableReferenceCreateBitmap = platformBitmapFactory.createBitmap(bitmap, width2, height, i3, i3);
                                try {
                                    return CloseableReference.cloneOrNull(closeableReferenceCreateBitmap);
                                } finally {
                                    CloseableReference.closeSafely(closeableReferenceCreateBitmap);
                                }
                            }
                            return null;
                        }
                    });
                } else {
                    FrescoHelper.bindDrawableResource(c1339560kr1.a, R.drawable.__res_0x7f0840c2);
                }
                c1339560kr1.k.getLayoutParams().height = -2;
                if (c1339560kr1.k.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) c1339560kr1.k.getLayoutParams()).topMargin = (int) UIUtils.dip2Px(4.0f);
                    ((ViewGroup.MarginLayoutParams) c1339560kr1.k.getLayoutParams()).bottomMargin = (int) UIUtils.dip2Px(16.0f);
                }
                c1339560kr1.k.setBackground(null);
                c1339560kr1.a.getLayoutParams().width = (int) UIUtils.dip2Px(56.0f);
                c1339560kr1.a.getLayoutParams().height = (int) UIUtils.dip2Px(56.0f);
                RoundingParams roundingParams = c1339560kr1.a.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setCornersRadius((int) UIUtils.dip2Px(8.0f));
                }
                c1339560kr1.a.getHierarchy().setRoundingParams(roundingParams);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                layoutParams.setMarginStart((int) UIUtils.dip2Px(12.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1339560kr1.h, layoutParams);
                c1339560kr1.h.setPadding(0, 0, 0, 0);
                c1339560kr1.c.setVisibility(8);
                c1339560kr1.e.setVisibility(8);
                c1339560kr1.i.setVisibility(0);
                DmtTextView dmtTextView2 = c1339560kr1.i;
                long j = newFaceStickerBean.userCount;
                if (j < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    string = c1339560kr1.e.getContext().getString(R.string.__res_0x7f117d77, Long.valueOf(j));
                } else {
                    string = c1339560kr1.e.getContext().getString(R.string.__res_0x7f117d79, Float.valueOf(j / 10000.0f));
                }
                dmtTextView2.setText(string);
                c1339560kr1.f.setVisibility(8);
                c1339560kr1.j.setVisibility(0);
                ProfileLargeFontModeUtil.LIZ.LIZLLL(56, c1339560kr1.a);
                c1339560kr1.b.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                c1339560kr1.i.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                c1339560kr1.j.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(68);
                c1339560kr1.j.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(28);
                c1339560kr1.f.getLayoutParams().width = ProfileLargeFontModeUtil.LJIIZILJ(12) + ((int) UIUtils.dip2Px(16.0f));
                c1339560kr1.f.getLayoutParams().height = ProfileLargeFontModeUtil.LJIIZILJ(12) + ((int) UIUtils.dip2Px(16.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1339560kr1.k, new DebounceOnClickListener() { // from class: X.0kqy
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        C1339000kq7.LIZIZ(c1339560kr1.k.getContext(), newFaceStickerBean, "click_collection_prop");
                        C1289670jYY.LJ = Integer.valueOf(LikeCollectionType.COLLECTION_PROP.getType());
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1339560kr1.f, new DebounceOnClickListener() { // from class: X.0kqz
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        C1339000kq7.LIZIZ(c1339560kr1.k.getContext(), newFaceStickerBean, "click_collection_prop_arrow");
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1339560kr1.j, new DebounceOnClickListener() { // from class: X.0kr2
                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        C433360GsF.LIZ(c1339560kr1.k.getContext(), newFaceStickerBean, "collection_prop");
                    }
                });
                c1339560kr1.K1();
            }
        };
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.z = true;
    }

    @Override // X.C10HT
    public final View createEmptyView() {
        if (getActivity() == null) {
            return null;
        }
        return super.createEmptyView();
    }

    @Override // X.C10HT
    public final void HV() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            String str = this.p;
            String str2 = this.q;
            AbstractC1023460cdB<NewFaceStickerBean, C1341780kub> abstractC1023460cdB = new AbstractC1023460cdB<NewFaceStickerBean, C1341780kub>() { // from class: X.0kua
                @Override // X.C0G80
                public final boolean checkParams(Object... objArr) {
                    return true;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final List<NewFaceStickerBean> getItems() {
                    T t2 = this.mData;
                    if (t2 == 0) {
                        return null;
                    }
                    return ((C1341780kub) t2).LIZIZ();
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final boolean isHasMore() {
                    T t2 = this.mData;
                    if (t2 != 0 && ((C1341780kub) t2).LIZJ()) {
                        return true;
                    }
                    return false;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0kub] */
                {
                    ?? c1341780kub = new C1341780kub();
                    c1341780kub.LJFF(new ArrayList());
                    c1341780kub.LJ(false);
                    this.mData = c1341780kub;
                }

                @Override // X.AbstractC1023460cdB
                public final void refreshList(Object... objArr) {
                    if (!C10W6.LJIIIZ()) {
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS11S0102000_28(this, 0, 12, 1), 0);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.AbstractC1023460cdB
                public final void loadMoreList(Object... objArr) {
                    int iLIZ = ((C1341780kub) this.mData).LIZ();
                    if (!C10W6.LJIIIZ()) {
                        C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS11S0102000_28(this, iLIZ, 10, 1), 0);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v1, types: [T, X.0kub] */
                @Override // X.C0G80
                public final void handleData(Object obj) {
                    boolean z;
                    final boolean z2;
                    ?? r7 = (C1341780kub) obj;
                    boolean z3 = false;
                    if (r7 != 0 && !CollectionUtils.isEmpty(r7.LIZIZ())) {
                        z = false;
                    } else {
                        z = true;
                    }
                    this.mIsNewDataEmpty = z;
                    if (!z) {
                        int i = this.mListQueryType;
                        if (i != 1) {
                            if (i == 4) {
                                T t2 = this.mData;
                                if (t2 == 0) {
                                    this.mData = r7;
                                    return;
                                }
                                List<NewFaceStickerBean> listLIZIZ = ((C1341780kub) t2).LIZIZ();
                                List<NewFaceStickerBean> listLIZIZ2 = r7.LIZIZ();
                                final List<NewFaceStickerBean> listLIZIZ3 = ((C1341780kub) this.mData).LIZIZ();
                                if (listLIZIZ3 != null && !listLIZIZ3.isEmpty()) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                listLIZIZ.addAll(C212690185d.LIZ(listLIZIZ2, new Predicate() { // from class: X.0kuc
                                    @Override // com.google.common.base.Predicate
                                    public final boolean apply(Object obj2) {
                                        boolean z4 = z2;
                                        List list = listLIZIZ3;
                                        if (!z4 && list.contains(obj2)) {
                                            return false;
                                        }
                                        return true;
                                    }
                                }));
                                ((C1341780kub) this.mData).LIZLLL(r7.LIZ());
                                C1341780kub c1341780kub = (C1341780kub) this.mData;
                                if (r7.LIZJ() && ((C1341780kub) this.mData).LIZJ()) {
                                    z3 = true;
                                }
                                c1341780kub.LJ(z3);
                                return;
                            }
                            return;
                        }
                        this.mData = r7;
                        return;
                    }
                    T t3 = this.mData;
                    if (t3 == 0) {
                        return;
                    }
                    if (this.mListQueryType == 1) {
                        ((C1341780kub) t3).LIZIZ().clear();
                    }
                    ((C1341780kub) this.mData).LJ(false);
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

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.w) {
            this.z = true;
        }
        if (this.z) {
            this.z = false;
            refreshData();
        }
    }

    @Override // X.C10HT
    public final void refreshData() {
        BaseListPresenter<AbstractC1023460cdB> baseListPresenter = this.v;
        if (baseListPresenter != null) {
            baseListPresenter.sendRequest(1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z && this.w && this.z) {
            this.z = false;
            refreshData();
        }
    }

    @Subscribe
    public void onStickerCollectEvent(C1332060kev c1332060kev) {
        if (!isViewValid()) {
            return;
        }
        List items = this.v.getModel().getItems();
        NewFaceStickerBean newFaceStickerBean = c1332060kev.LIZ;
        if (items != null && !items.isEmpty() && newFaceStickerBean != null) {
            if (!newFaceStickerBean.isFavorite) {
                int size = items.size();
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    NewFaceStickerBean newFaceStickerBean2 = (NewFaceStickerBean) it.next();
                    if (newFaceStickerBean2 != null && TextUtils.equals(newFaceStickerBean2.id, newFaceStickerBean.id)) {
                        this.z = false;
                        it.remove();
                    }
                }
                if (size != items.size()) {
                    this.n.notifyDataSetChanged();
                } else {
                    this.z = true;
                }
                if (items.isEmpty()) {
                    showLoadEmpty();
                    return;
                }
                return;
            }
            this.z = true;
        }
    }

    @Override // X.C10HT, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }
}
