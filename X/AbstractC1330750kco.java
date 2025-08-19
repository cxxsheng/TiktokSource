package X;

import Y.ARunnableS364S0100000_28;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* renamed from: X.0kco, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1330750kco extends AmeBaseFragment implements ViewPager.OnPageChangeListener, InterfaceC1323930kRo {
    public static final String FRAGMENT_TAG;
    public C1321610kO4 detailViewModel;
    public InterfaceC1330820kcv mAnimator;
    public ImageView mBackBtn;
    public int mCurPos;
    public int mCurrentPosition;
    public List<AmeBaseFragment> mFragmentList;
    public FragmentPagerAdapter mFragmentPagerAdapter;
    public List<InterfaceC1330760kcp> mFragments;
    public ScrollableLayout mScrollableLayout;
    public ImageView mShareButton;
    public List<InterfaceC1330760kcp> mSingleLineFragments;
    public String mStickerIds;
    public DmtTabLayout mTabLayout;
    public TextView mTitle;
    public View mTitleColorCtrl;
    public ViewPager mViewPager;
    public boolean mHasRecordHideAnim = true;
    public long mStartTime = -1;

    public abstract String getCurId();

    public abstract FragmentPagerAdapter getFragmentPagerAdapter();

    public abstract String getLabelName(int i);

    public abstract int getResId();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/detail/AbstractDetailFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbstractDetailFragment";
    }

    public abstract String getShootWayLabel();

    public abstract void initArguments(Bundle bundle);

    public void initView(View view) {
    }

    public boolean isHaveLatestTab() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    public boolean mobStayTimeOnPause() {
        return true;
    }

    public boolean needMobStayTimeWhenPageSelected() {
        return true;
    }

    public void onPageChange(int i, int i2) {
    }

    public void onPageChange(int i, boolean z) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1323930kRo
    public boolean onScrollEnd() {
        return false;
    }

    public void onTextClick(int i) {
    }

    public boolean showTabLayout() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    private void stopAnimator() {
        InterfaceC1330820kcv interfaceC1330820kcv = this.mAnimator;
        if (interfaceC1330820kcv != null) {
            interfaceC1330820kcv.stop();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAnimator$0() {
        if (isViewValid()) {
            this.mAnimator.start();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (mobStayTimeOnPause()) {
            mobStayTime();
        }
        stopAnimator();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.mStartTime = System.currentTimeMillis();
        startAnimator();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("android:switcher:");
        sb.append(R.id.viewpager);
        sb.append(Constants.COLON_SEPARATOR);
        FRAGMENT_TAG = StringBuilderCache.release(sb);
    }

    private void startAnimator() {
        if (this.mAnimator != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "AbstractDetailFragment_startAnimator");
            transmitHandler.postDelayed(new ARunnableS364S0100000_28(this, 7), 500L);
        }
    }

    private void initTabLayout() {
        DmtTabLayout dmtTabLayout = this.mTabLayout;
        if (dmtTabLayout == null) {
            return;
        }
        dmtTabLayout.setVisibility(0);
        configTabLayout(this.mTabLayout);
        this.mTabLayout.setupWithViewPager(this.mViewPager);
        this.mTabLayout.setOnTabClickListener(new InterfaceC1214170ham() { // from class: X.0kcw
            @Override // X.InterfaceC1214170ham
            public final void LIZ(DmtTabLayout.Tab tab) {
                this.a.lambda$initTabLayout$1(tab);
            }
        });
        if (!showTabLayout()) {
            this.mTabLayout.setVisibility(8);
        }
    }

    public void initData() throws Resources.NotFoundException {
        ScrollableLayout scrollableLayout = this.mScrollableLayout;
        if (scrollableLayout != null) {
            scrollableLayout.setOnScrollListener(this);
        }
        FragmentPagerAdapter fragmentPagerAdapter = getFragmentPagerAdapter();
        this.mFragmentPagerAdapter = fragmentPagerAdapter;
        this.mViewPager.setAdapter(fragmentPagerAdapter);
        initTabLayout();
        this.mViewPager.addOnPageChangeListener(this);
        if (this.mFragmentPagerAdapter.getCount() > 0) {
            this.mViewPager.setCurrentItem(this.mCurPos);
            onPageSelected(this.mCurPos);
        }
    }

    public void mobStayTime() {
        if (this.mStartTime != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
            Context context = getContext();
            String labelName = getLabelName(this.mCurPos);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(jCurrentTimeMillis);
            MobClickHelper.onEvent(context, "stay_time", labelName, StringBuilderCache.release(sb), getCurId());
            this.mStartTime = -1L;
        }
    }

    public void controlScroll() {
        List<InterfaceC1330760kcp> list;
        RecyclerView recyclerView;
        if (isViewValid() && (list = this.mFragments) != null) {
            int size = list.size();
            int i = this.mCurPos;
            if (size > i && this.mFragments.get(i) != null && (recyclerView = (RecyclerView) this.mFragments.get(this.mCurPos).LJJI()) != null) {
                int childCount = recyclerView.getChildCount();
                if (this.mScrollableLayout == null) {
                    return;
                }
                if (childCount == 0) {
                    if (this.mFragments.get(this.mCurPos) != null && this.mFragments.get(this.mCurPos).Ul()) {
                        ScrollableLayout scrollableLayout = this.mScrollableLayout;
                        if (scrollableLayout.z != 0) {
                            scrollableLayout.scrollTo(0, 0);
                        }
                    }
                    List<InterfaceC1330760kcp> list2 = this.mFragments;
                    list2.get((this.mCurPos + 1) % list2.size()).K8();
                    this.mScrollableLayout.setMaxScrollHeight(0);
                    return;
                }
                View childAt = recyclerView.getLayoutManager().getChildAt(childCount - 1);
                int childCount2 = this.mScrollableLayout.getChildCount();
                if (childCount2 < 2 || childAt == null) {
                    return;
                }
                this.mScrollableLayout.setMaxScrollHeight(((((childAt.getBottom() + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.mScrollableLayout, childCount2 - 1).getTop()) - this.mScrollableLayout.getCurScrollY()) + this.mScrollableLayout.getCurScrollY()) + UIUtils.getStatusBarHeight(getContext())) - UIUtils.getScreenHeight(getContext()));
            }
        }
    }

    public void setAnimator(InterfaceC1330820kcv interfaceC1330820kcv) {
        this.mAnimator = interfaceC1330820kcv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initTabLayout$1(DmtTabLayout.Tab tab) {
        onTextClick(tab.getPosition());
        tab.LIZIZ();
    }

    public InterfaceC1330820kcv createAnimator(ViewGroup viewGroup) {
        return new C2295761Emp(getContext(), viewGroup);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("cur_pos", this.mCurPos);
        super.onSaveInstanceState(bundle);
    }

    public void configTabLayout(DmtTabLayout dmtTabLayout) {
        dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d0b01);
        dmtTabLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0601d5));
        dmtTabLayout.LJIJJ(UnitUtils.dp2px(16.0d), UnitUtils.dp2px(16.0d));
    }

    private void findView(View view) {
        this.mScrollableLayout = (ScrollableLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.scroll_layout);
        this.mTitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.mTitleColorCtrl = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0n2_res_0x7f0aad9a);
        this.mViewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.viewpager);
        this.mTabLayout = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn6);
        this.mShareButton = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x1q);
        this.mBackBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) throws Resources.NotFoundException {
        boolean z;
        ViewPager viewPager;
        if (i < 0 || ((viewPager = this.mViewPager) != null && viewPager.getAdapter() != null && i >= this.mViewPager.getAdapter().getCount())) {
            i = 0;
        }
        if (this.mStartTime != -1 && this.mCurPos != i && needMobStayTimeWhenPageSelected()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.mStartTime;
            Context context = getContext();
            String labelName = getLabelName(this.mCurPos);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(jCurrentTimeMillis);
            MobClickHelper.onEvent(context, "stay_time", labelName, StringBuilderCache.release(sb), getCurId());
            this.mStartTime = System.currentTimeMillis();
        }
        if (i != this.mCurrentPosition) {
            z = true;
        } else {
            z = false;
        }
        onPageChange(i, z);
        this.mCurrentPosition = i;
        this.mCurPos = i;
        int currentItem = this.mViewPager.getCurrentItem();
        int i2 = this.mCurPos;
        if (currentItem != i2) {
            this.mViewPager.setCurrentItem(i2);
        }
        ScrollableLayout scrollableLayout = this.mScrollableLayout;
        if (scrollableLayout != null && scrollableLayout.getHelper() != null && this.mFragments != null) {
            this.mScrollableLayout.getHelper().LIZIZ = this.mFragments.get(this.mCurPos);
        }
        InterfaceC1330820kcv interfaceC1330820kcv = this.mAnimator;
        if (interfaceC1330820kcv != null) {
            interfaceC1330820kcv.onPageSelected();
        }
        FragmentPagerAdapter fragmentPagerAdapter = this.mFragmentPagerAdapter;
        if (fragmentPagerAdapter != null && this.mViewPager != null) {
            int count = fragmentPagerAdapter.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                Fragment item = this.mFragmentPagerAdapter.getItem(i3);
                if (item != 0 && item.getFragmentManager() != null) {
                    if (i3 == i) {
                        item.setUserVisibleHint(true);
                        onPageChange(i, item.hashCode());
                    } else {
                        item.setUserVisibleHint(false);
                    }
                    ((InterfaceC1330760kcp) item).LLLLZLL();
                }
            }
        }
        controlScroll();
    }

    @Override // X.InterfaceC1323930kRo
    public void onScroll(int i, int i2) {
        this.detailViewModel.a.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1323930kRo
    public void onScrolled(float f, float f2) {
        InterfaceC1330820kcv interfaceC1330820kcv;
        controlScroll();
        if (Math.abs(f) < Math.abs(f2) && this.mHasRecordHideAnim) {
            if (f2 > 30.0f) {
                InterfaceC1330820kcv interfaceC1330820kcv2 = this.mAnimator;
                if (interfaceC1330820kcv2 != null) {
                    interfaceC1330820kcv2.LIZ();
                    return;
                }
                return;
            }
            if (f2 >= -30.0f || (interfaceC1330820kcv = this.mAnimator) == null) {
                return;
            }
            interfaceC1330820kcv.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        super.onViewCreated(view, bundle);
        findView(view);
        if (this.mAnimator == null) {
            this.mAnimator = createAnimator((ViewGroup) view);
        }
        if (bundle != null) {
            this.mCurPos = bundle.getInt("cur_pos", 0);
        }
        this.detailViewModel = (C1321610kO4) ViewModelProviders.of(getActivity()).get(C1321610kO4.class);
        initData();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        initArguments(getArguments());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, getResId(), viewGroup, false);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
