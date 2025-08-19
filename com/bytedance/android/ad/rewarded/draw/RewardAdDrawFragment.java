package com.bytedance.android.ad.rewarded.draw;

import X.C21455518r8;
import X.C21458518rc;
import X.C21458718re;
import X.C21458818rf;
import X.C21459618rn;
import X.C21462818sJ;
import X.C21474818uF;
import X.InterfaceC21459018rh;
import X.InterfaceC21459818rp;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.api.IFallbackCallBack;
import com.bytedance.android.ad.rewarded.api.ILynxComponentContainerDelegate;
import com.bytedance.android.ad.rewarded.context.AdSdkContextProvider;
import com.bytedance.android.ad.rewarded.draw.IInnerDrawCompleteListener;
import com.bytedance.android.ad.rewarded.draw.InnerDrawCompleteListenerImpl;
import com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment;
import com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment$onSingleAdFallback$1;
import com.bytedance.android.ad.rewarded.lynx.AdLynxContainerType;
import com.bytedance.android.ad.rewarded.lynx.AdLynxRenderMode;
import com.bytedance.android.ad.rewarded.lynx.IDynamicAdditionComponentDelegate;
import com.bytedance.android.ad.rewarded.lynx.LynxTemplateLoadData;
import com.bytedance.android.ad.rewarded.model.DrawExtraComponentFakeVideoAd;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.model.data.ComponentLayoutParams;
import com.ss.android.excitingvideo.sdk.IFragmentBack;
import com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner;
import com.ss.android.excitingvideo.toplynx.DynamicAdditionComponentDelegate;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.view.RewardVideoLoadingView;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class RewardAdDrawFragment extends Fragment implements IFragmentBack, IFragmentCloseListenerInner, IFallbackCallBack, SceneInterface {
    public static final /* synthetic */ int r = 0;
    public final VideoCacheModel c;
    public final IFallbackCallBack d;
    public final IFragmentCloseListenerInner e;
    public DrawAdLoadMoreDispatcher f;
    public DynamicAdditionComponentDelegate g;
    public final InnerDrawCompleteListenerImpl h;
    public final InterfaceC21459018rh j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Map<VideoAd, WeakReference<C21462818sJ>> f5256m;
    public final List<WeakReference<C21462818sJ>> n;
    public volatile boolean o;
    public volatile boolean p;
    public final Map<Integer, View> q;

    public final View _$_findCachedViewById(int i) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.q;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) linkedHashMap.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) == null) {
                return null;
            }
            linkedHashMap.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/ad/rewarded/draw/RewardAdDrawFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RewardAdDrawFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.q.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onPause();
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onPause");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onResume();
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onResume");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onStop();
        }
    }

    public final ViewPager2 xV() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mViewPager>(...)");
        return (ViewPager2) value;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        IRewardCompleteListener rewardCompleteListener;
        super.onDestroy();
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onDestroy();
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onDestroy");
        VideoCacheModel videoCacheModel = this.c;
        if (videoCacheModel != null && (rewardCompleteListener = videoCacheModel.getRewardCompleteListener()) != null) {
            rewardCompleteListener.onClose();
        }
    }

    @Override // com.bytedance.android.ad.rewarded.api.IFallbackCallBack
    public final void onFallback() {
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onFallback");
        if (!this.o) {
            this.o = true;
            IFallbackCallBack iFallbackCallBack = this.d;
            if (iFallbackCallBack == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFallbackCallback");
                iFallbackCallBack = null;
            }
            iFallbackCallBack.onFallback();
        }
    }

    public final int uV() {
        int inspireTime;
        VideoCacheModel videoCacheModel = this.c;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        Iterator<VideoAd> it = videoCacheModel.getVideoAdList().iterator();
        int i = 0;
        while (it.hasNext()) {
            VideoAd next = it.next();
            if (next != null) {
                inspireTime = next.getInspireTime();
            } else {
                inspireTime = 0;
            }
            i += inspireTime;
        }
        return i;
    }

    public final void vV() {
        RewardLogUtils.aLogInfo("RewardAdDrawFragment createAdFragments start");
        xV().setAdapter(new FragmentStateAdapter() { // from class: X.18ra
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                VideoCacheModel videoCacheModel = this.a.c;
                if (videoCacheModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel = null;
                }
                return videoCacheModel.getVideoAdList().size();
            }

            {
                super(this.a);
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public final boolean containsItem(long j) {
                VideoCacheModel videoCacheModel = this.a.c;
                if (videoCacheModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel = null;
                }
                return videoCacheModel.getVideoAdHashCodeMap().contains(Integer.valueOf((int) j));
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public final long getItemId(int i) {
                VideoCacheModel videoCacheModel = this.a.c;
                if (videoCacheModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel = null;
                }
                if (CollectionsKt___CollectionsKt.getOrNull(videoCacheModel.getVideoAdList(), i) != null) {
                    return r0.hashCode();
                }
                throw new IllegalArgumentException("videoAd == null");
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public final Fragment createFragment(int i) {
                IFallbackCallBack iFallbackCallBack;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Draw createFragment, position = ");
                sb.append(i);
                RewardLogUtils.debug(StringBuilderCache.release(sb));
                VideoCacheModel videoCacheModel = this.a.c;
                InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl = null;
                if (videoCacheModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel = null;
                }
                VideoAd videoAd = (VideoAd) CollectionsKt___CollectionsKt.getOrNull(videoCacheModel.getVideoAdList(), i);
                if (videoAd != null) {
                    VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
                    builder.videoAd(videoAd);
                    VideoCacheModel videoCacheModel2 = this.a.c;
                    if (videoCacheModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel2 = null;
                    }
                    builder.videoAgent(videoCacheModel2.getVideoAgentCacheMap().get(videoAd));
                    VideoCacheModel videoCacheModel3 = this.a.c;
                    if (videoCacheModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel3 = null;
                    }
                    builder.showTimes(videoCacheModel3.getShowTimes());
                    VideoCacheModel videoCacheModel4 = this.a.c;
                    if (videoCacheModel4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel4 = null;
                    }
                    builder.showTimesWithoutChangeAd(videoCacheModel4.getShowTimesWithoutChangeAd());
                    VideoCacheModel videoCacheModel5 = this.a.c;
                    if (videoCacheModel5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel5 = null;
                    }
                    videoCacheModel5.getCurrentRewardInfoListener();
                    builder.currentRewardInfoListener(null);
                    VideoCacheModel videoCacheModel6 = this.a.c;
                    if (videoCacheModel6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel6 = null;
                    }
                    builder.sendRewardInTime(videoCacheModel6.getSendRewardInTime());
                    VideoCacheModel videoCacheModelBuild = builder.build();
                    C21462818sJ c21462818sJ = new C21462818sJ();
                    RewardAdDrawFragment rewardAdDrawFragment = this.a;
                    c21462818sJ.setParamsModel(videoAd.getAdParamsModel(), videoCacheModelBuild);
                    VideoCacheModel videoCacheModel7 = rewardAdDrawFragment.c;
                    if (videoCacheModel7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                        videoCacheModel7 = null;
                    }
                    if (videoCacheModel7.isLoadMoreDraw()) {
                        iFallbackCallBack = new IFallbackCallBack(i, rewardAdDrawFragment) { // from class: X.18qw
                            public final int a;
                            public final /* synthetic */ RewardAdDrawFragment b;

                            @Override // com.bytedance.android.ad.rewarded.api.IFallbackCallBack
                            public final void onFallback() {
                                int i2 = this.a;
                                if (i2 == 0) {
                                    this.b.onFallback();
                                    return;
                                }
                                RewardAdDrawFragment rewardAdDrawFragment2 = this.b;
                                rewardAdDrawFragment2.getClass();
                                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(rewardAdDrawFragment2), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RewardAdDrawFragment$onSingleAdFallback$1(rewardAdDrawFragment2, i2, null), 2, null);
                            }

                            {
                                this.b = rewardAdDrawFragment;
                                this.a = i;
                            }
                        };
                    } else {
                        iFallbackCallBack = rewardAdDrawFragment;
                    }
                    c21462818sJ.c = iFallbackCallBack;
                    c21462818sJ.f4481t = rewardAdDrawFragment;
                    c21462818sJ.M = new LynxTemplateLoadData(AdLynxContainerType.AD_ITEM_CONTAINER, String.valueOf(videoAd.getAdIndex()), AdLynxRenderMode.MULTI, rewardAdDrawFragment.uV());
                    c21462818sJ.f4479O.registerService(ViewPager2.class, rewardAdDrawFragment.xV());
                    AdSdkContextProvider adSdkContextProvider = c21462818sJ.f4479O;
                    DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = rewardAdDrawFragment.g;
                    if (dynamicAdditionComponentDelegate == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mExtraComponentDelegate");
                        dynamicAdditionComponentDelegate = null;
                    }
                    adSdkContextProvider.registerService(IDynamicAdditionComponentDelegate.class, dynamicAdditionComponentDelegate);
                    AdSdkContextProvider adSdkContextProvider2 = c21462818sJ.f4479O;
                    InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl2 = rewardAdDrawFragment.h;
                    if (innerDrawCompleteListenerImpl2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mInnerDrawCompleteListener");
                    } else {
                        innerDrawCompleteListenerImpl = innerDrawCompleteListenerImpl2;
                    }
                    adSdkContextProvider2.registerService(IInnerDrawCompleteListener.class, innerDrawCompleteListenerImpl);
                    this.a.f5256m.put(videoAd, new WeakReference<>(c21462818sJ));
                    return c21462818sJ;
                }
                throw new IllegalArgumentException("videoAd == null");
            }
        });
        VideoCacheModel videoCacheModel = this.c;
        DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher = null;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        if (videoCacheModel.isLoadMoreDraw()) {
            ViewPager2 viewPager2XV = xV();
            DrawAdLoadMoreDispatcher drawAdLoadMoreDispatcher2 = this.f;
            if (drawAdLoadMoreDispatcher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreDispatcher");
            } else {
                drawAdLoadMoreDispatcher = drawAdLoadMoreDispatcher2;
            }
            viewPager2XV.registerOnPageChangeCallback(drawAdLoadMoreDispatcher);
        }
        ViewPager2 viewPager2XV2 = xV();
        final ViewPager2 viewPager2XV3 = xV();
        viewPager2XV2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback(viewPager2XV3) { // from class: X.18rt
            public final ViewPager2 a;
            public int b;
            public int c;

            {
                Intrinsics.checkNotNullParameter(viewPager2XV3, "mViewPager");
                this.a = viewPager2XV3;
                this.b = -1;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(final int i) {
                final int itemCount;
                C21458518rc c21458518rc = C21458518rc.LIZ;
                final int i2 = this.b;
                RecyclerView.Adapter adapter = this.a.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                c21458518rc.onReceiveEvent(new AbstractC21460418rv(i, i2, itemCount) { // from class: X.18ru
                    {
                        Integer numValueOf = Integer.valueOf(i2);
                    }
                });
                this.b = i;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrollStateChanged(int i) {
                final int itemCount = 0;
                if (this.c == 0) {
                    if (i != 0) {
                        C21458518rc c21458518rc = C21458518rc.LIZ;
                        final int currentItem = this.a.getCurrentItem();
                        RecyclerView.Adapter adapter = this.a.getAdapter();
                        if (adapter != null) {
                            itemCount = adapter.getItemCount();
                        }
                        c21458518rc.onReceiveEvent(new AbstractC21460418rv(currentItem, itemCount) { // from class: X.18rx
                        });
                    }
                } else if (i == 0) {
                    C21458518rc c21458518rc2 = C21458518rc.LIZ;
                    final int currentItem2 = this.a.getCurrentItem();
                    RecyclerView.Adapter adapter2 = this.a.getAdapter();
                    if (adapter2 != null) {
                        itemCount = adapter2.getItemCount();
                    }
                    c21458518rc2.onReceiveEvent(new AbstractC21460418rv(currentItem2, itemCount) { // from class: X.18rw
                    });
                }
                this.c = i;
            }
        });
        RewardLogUtils.aLogInfo("RewardAdDrawFragment createAdFragments success");
    }

    public RewardAdDrawFragment() {
        this.q = new LinkedHashMap();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 2));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 1));
        this.f5256m = new LinkedHashMap();
        this.n = new ArrayList();
        RewardLogUtils.aLogError("RewardAdDrawFragment called constructor without params", new IllegalStateException("RewardAdDrawFragment called constructor without params"));
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            RewardLogUtils.aLogInfo("RewardAdDrawFragment waiting activity to be finished");
            return;
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment start finish activity");
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentBack
    public final boolean onBackPressed() {
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onBackPressed");
        if (!isResumed()) {
            return false;
        }
        Iterator it = ((LinkedHashMap) this.f5256m).values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            C21462818sJ c21462818sJ = (C21462818sJ) ((Reference) it.next()).get();
            if (c21462818sJ != null && c21462818sJ.onBackPressed()) {
                z = true;
            }
        }
        Iterator<WeakReference<C21462818sJ>> it2 = this.n.iterator();
        while (it2.hasNext()) {
            C21462818sJ c21462818sJ2 = it2.next().get();
            if (c21462818sJ2 != null && c21462818sJ2.onBackPressed()) {
                z = true;
            }
        }
        DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = this.g;
        if (dynamicAdditionComponentDelegate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mExtraComponentDelegate");
            dynamicAdditionComponentDelegate = null;
        }
        Iterator it3 = ((LinkedHashMap) dynamicAdditionComponentDelegate.LJI).entrySet().iterator();
        while (it3.hasNext()) {
            C21462818sJ c21462818sJ3 = (C21462818sJ) ((Reference) ((Map.Entry) it3.next()).getValue()).get();
            if (c21462818sJ3 != null && c21462818sJ3.onBackPressed()) {
                z = true;
            }
        }
        return z;
    }

    public final void wV() {
        Map<String, ComponentData> componentDataMap;
        long id;
        String logExtra;
        ExcitingAdParamsModel adParamsModel;
        String requestId;
        RewardLogUtils.aLogInfo("RewardAdDrawFragment createDrawExtraComponents start");
        VideoCacheModel videoCacheModel = this.c;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        int i = videoCacheModel.getPreSendCount().get();
        VideoCacheModel videoCacheModel2 = this.c;
        if (videoCacheModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel2 = null;
        }
        StyleTemplate drawExtraStyleTemplate = videoCacheModel2.getDrawExtraStyleTemplate();
        if (drawExtraStyleTemplate != null && (componentDataMap = drawExtraStyleTemplate.getComponentDataMap()) != null) {
            for (Map.Entry<String, ComponentData> entry : componentDataMap.entrySet()) {
                DrawExtraComponentFakeVideoAd drawExtraComponentFakeVideoAd = new DrawExtraComponentFakeVideoAd(entry.getValue());
                VideoCacheModel videoCacheModel3 = this.c;
                if (videoCacheModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel3 = null;
                }
                VideoAd videoAd = videoCacheModel3.getVideoAd();
                if (videoAd != null) {
                    id = videoAd.getId();
                } else {
                    id = 0;
                }
                drawExtraComponentFakeVideoAd.setId(id);
                VideoCacheModel videoCacheModel4 = this.c;
                if (videoCacheModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel4 = null;
                }
                VideoAd videoAd2 = videoCacheModel4.getVideoAd();
                if (videoAd2 != null) {
                    logExtra = videoAd2.getLogExtra();
                } else {
                    logExtra = null;
                }
                drawExtraComponentFakeVideoAd.setLogExtra(logExtra);
                VideoCacheModel videoCacheModel5 = this.c;
                if (videoCacheModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel5 = null;
                }
                VideoAd videoAd3 = videoCacheModel5.getVideoAd();
                if (videoAd3 != null) {
                    adParamsModel = videoAd3.getAdParamsModel();
                } else {
                    adParamsModel = null;
                }
                drawExtraComponentFakeVideoAd.setAdParamsModel(adParamsModel);
                VideoCacheModel videoCacheModel6 = this.c;
                if (videoCacheModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel6 = null;
                }
                VideoAd videoAd4 = videoCacheModel6.getVideoAd();
                if (videoAd4 != null) {
                    requestId = videoAd4.getRequestId();
                } else {
                    requestId = null;
                }
                drawExtraComponentFakeVideoAd.setRequestId(requestId);
                drawExtraComponentFakeVideoAd.setAdCount(i);
                VideoCacheModel.Builder builder = new VideoCacheModel.Builder();
                builder.videoAd(drawExtraComponentFakeVideoAd);
                VideoCacheModel videoCacheModel7 = this.c;
                if (videoCacheModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel7 = null;
                }
                builder.showTimes(videoCacheModel7.getShowTimes());
                VideoCacheModel videoCacheModel8 = this.c;
                if (videoCacheModel8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel8 = null;
                }
                builder.showTimesWithoutChangeAd(videoCacheModel8.getShowTimesWithoutChangeAd());
                builder.rewardCompleteListener(new IRewardCompleteListener() { // from class: X.18rb
                    @Override // com.ss.android.excitingvideo.IRewardCompleteListener
                    public final void onRewardComplete(int i2, IRewardCompleteListener.RewardCompleteParams completeParams) throws JSONException {
                        Intrinsics.checkNotNullParameter(completeParams, "completeParams");
                        if (!this.LIZ.p) {
                            this.LIZ.p = true;
                            VideoCacheModel videoCacheModel9 = this.LIZ.c;
                            if (videoCacheModel9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                                videoCacheModel9 = null;
                            }
                            IRewardCompleteListener rewardCompleteListener = videoCacheModel9.getRewardCompleteListener();
                            if (rewardCompleteListener != null) {
                                rewardCompleteListener.onRewardComplete(i2, completeParams);
                            }
                            if (completeParams.getWatchTime() >= completeParams.getInspireTime()) {
                                Iterator it = ((LinkedHashMap) this.LIZ.f5256m).values().iterator();
                                while (it.hasNext()) {
                                    C21462818sJ c21462818sJ = (C21462818sJ) ((Reference) it.next()).get();
                                    if (c21462818sJ != null) {
                                        c21462818sJ.FV(completeParams.getWatchTime(), completeParams.getInspireTime());
                                    }
                                }
                            }
                        }
                    }
                });
                builder.sendRewardInTime(true);
                VideoCacheModel videoCacheModelBuild = builder.build();
                FrameLayout frameLayout = new FrameLayout(requireContext());
                frameLayout.setId(View.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.bytedance.android.ad.rewarded.draw.RewardAdDrawFragment.createDrawExtraComponents()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-2, -2));
                ((ViewGroup) this.l.getValue()).addView(frameLayout);
                C21462818sJ c21462818sJ = new C21462818sJ();
                c21462818sJ.setParamsModel(drawExtraComponentFakeVideoAd.getAdParamsModel(), videoCacheModelBuild);
                c21462818sJ.c = this;
                c21462818sJ.f4481t = this;
                c21462818sJ.M = new LynxTemplateLoadData(AdLynxContainerType.DRAW_EXTRA_CONTAINER, entry.getKey(), AdLynxRenderMode.MULTI, uV());
                c21462818sJ.f4479O.registerService(ViewPager2.class, xV());
                AdSdkContextProvider adSdkContextProvider = c21462818sJ.f4479O;
                DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = this.g;
                if (dynamicAdditionComponentDelegate == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mExtraComponentDelegate");
                    dynamicAdditionComponentDelegate = null;
                }
                adSdkContextProvider.registerService(IDynamicAdditionComponentDelegate.class, dynamicAdditionComponentDelegate);
                AdSdkContextProvider adSdkContextProvider2 = c21462818sJ.f4479O;
                C21474818uF c21474818uF = new C21474818uF(frameLayout);
                ComponentLayoutParams componentLayoutParams = drawExtraComponentFakeVideoAd.getComponentLayoutParams();
                if (componentLayoutParams != null) {
                    c21474818uF.setLayout(componentLayoutParams);
                }
                adSdkContextProvider2.registerService(ILynxComponentContainerDelegate.class, c21474818uF);
                AdSdkContextProvider adSdkContextProvider3 = c21462818sJ.f4479O;
                InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl = this.h;
                if (innerDrawCompleteListenerImpl == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInnerDrawCompleteListener");
                    innerDrawCompleteListenerImpl = null;
                }
                adSdkContextProvider3.registerService(IInnerDrawCompleteListener.class, innerDrawCompleteListenerImpl);
                ((ArrayList) this.n).add(new WeakReference(c21462818sJ));
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(frameLayout.getId(), c21462818sJ);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment createDrawExtraComponents success");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        InterfaceC21459018rh interfaceC21459018rh = this.j;
        if (interfaceC21459018rh != null) {
            interfaceC21459018rh.onCreate();
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment onCreate");
    }

    @Override // com.ss.android.excitingvideo.sdk.IFragmentCloseListenerInner
    public final void closeFragment(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardAdDrawFragment closeFragment ");
        sb.append(z);
        RewardLogUtils.aLogInfo(StringBuilderCache.release(sb));
        IFragmentCloseListenerInner iFragmentCloseListenerInner = this.e;
        if (iFragmentCloseListenerInner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFragmentCloseListener");
            iFragmentCloseListenerInner = null;
        }
        iFragmentCloseListenerInner.closeFragment(z);
        InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl = this.h;
        if (innerDrawCompleteListenerImpl == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) innerDrawCompleteListenerImpl.LIZJ.getValue(), null, null, new InnerDrawCompleteListenerImpl$onClose$1(innerDrawCompleteListenerImpl, null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iLJ;
        C21455518r8 c21455518r8LIZJ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        ViewGroup mDrawExtraComponentContainer = (ViewGroup) this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(mDrawExtraComponentContainer, "mDrawExtraComponentContainer");
        VideoCacheModel videoCacheModel = this.c;
        VideoCacheModel videoCacheModel2 = null;
        if (videoCacheModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel = null;
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "childFragmentManager");
        InnerDrawCompleteListenerImpl innerDrawCompleteListenerImpl = this.h;
        if (innerDrawCompleteListenerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInnerDrawCompleteListener");
            innerDrawCompleteListenerImpl = null;
        }
        this.g = new DynamicAdditionComponentDelegate(contextRequireContext, this, mDrawExtraComponentContainer, videoCacheModel, childFragmentManager, innerDrawCompleteListenerImpl);
        ViewPager2 viewPager2XV = xV();
        View draw_loading_container = _$_findCachedViewById(R.id.gjl);
        Intrinsics.checkNotNullExpressionValue(draw_loading_container, "draw_loading_container");
        VideoCacheModel videoCacheModel3 = this.c;
        if (videoCacheModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel3 = null;
        }
        this.f = new DrawAdLoadMoreDispatcher(viewPager2XV, draw_loading_container, videoCacheModel3, this);
        VideoCacheModel videoCacheModel4 = this.c;
        if (videoCacheModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
            videoCacheModel4 = null;
        }
        if (!C21458818rf.LIZ(videoCacheModel4)) {
            RewardLogUtils.aLogInfo("RewardAdDrawFragment params invalid");
            onFallback();
            return;
        }
        RewardLogUtils.aLogInfo("RewardAdDrawFragment createSubFragments start");
        try {
            vV();
            wV();
            BDARSettingsModel bDARSettingsModel = BDARSettingsManager.INSTANCE.get();
            if (bDARSettingsModel != null && (c21455518r8LIZJ = bDARSettingsModel.LIZJ()) != null) {
                iLJ = c21455518r8LIZJ.LJ();
            } else {
                iLJ = 2;
            }
            RewardVideoLoadingView.Companion companion = RewardVideoLoadingView.Companion;
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
            View viewCreateLoadingView = companion.createLoadingView(contextRequireContext2, iLJ);
            if (viewCreateLoadingView != null) {
                ((FrameLayout) _$_findCachedViewById(R.id.gjl)).addView(viewCreateLoadingView);
            }
            C21458518rc c21458518rc = C21458518rc.LIZ;
            C21458518rc.LIZ(new InterfaceC21459818rp() { // from class: X.18rd
                @Override // X.InterfaceC21459818rp
                public final void LIZ(AbstractC21459318rk event) throws JSONException {
                    Intrinsics.checkNotNullParameter(event, "event");
                    if (event instanceof C21454118qu) {
                        C21454118qu c21454118qu = (C21454118qu) event;
                        if (c21454118qu.LJ) {
                            Iterator it = ((LinkedHashMap) this.LIZ.f5256m).values().iterator();
                            while (it.hasNext()) {
                                C21462818sJ c21462818sJ = (C21462818sJ) ((Reference) it.next()).get();
                                if (c21462818sJ != null) {
                                    c21462818sJ.EV(c21454118qu);
                                }
                            }
                            Iterator it2 = ((ArrayList) this.LIZ.n).iterator();
                            while (it2.hasNext()) {
                                C21462818sJ c21462818sJ2 = (C21462818sJ) ((Reference) it2.next()).get();
                                if (c21462818sJ2 != null) {
                                    c21462818sJ2.EV(c21454118qu);
                                }
                            }
                            DynamicAdditionComponentDelegate dynamicAdditionComponentDelegate = this.LIZ.g;
                            if (dynamicAdditionComponentDelegate == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mExtraComponentDelegate");
                                dynamicAdditionComponentDelegate = null;
                            }
                            Iterator it3 = ((LinkedHashMap) dynamicAdditionComponentDelegate.LJI).entrySet().iterator();
                            while (it3.hasNext()) {
                                C21462818sJ c21462818sJ3 = (C21462818sJ) ((Reference) ((Map.Entry) it3.next()).getValue()).get();
                                if (c21462818sJ3 != null) {
                                    c21462818sJ3.EV(c21454118qu);
                                }
                            }
                        }
                    }
                }
            });
            VideoCacheModel videoCacheModel5 = this.c;
            if (videoCacheModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                videoCacheModel5 = null;
            }
            IRewardCompleteListener rewardCompleteListener = videoCacheModel5.getRewardCompleteListener();
            if (rewardCompleteListener != null) {
                VideoCacheModel videoCacheModel6 = this.c;
                if (videoCacheModel6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                    videoCacheModel6 = null;
                }
                int showTimes = videoCacheModel6.getShowTimes();
                VideoCacheModel videoCacheModel7 = this.c;
                if (videoCacheModel7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mVideoCacheModel");
                } else {
                    videoCacheModel2 = videoCacheModel7;
                }
                rewardCompleteListener.onShow(showTimes, videoCacheModel2.getShowTimesWithoutChangeAd());
            }
            RewardLogUtils.aLogInfo("RewardAdDrawFragment createSubFragments success");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.rewarded.dra3.RewardAdDrawFragment", "createSubFragments", "java/lang/Exception", ProfileManager.VERSION);
            RewardLogUtils.aLogError("RewardAdDrawFragment createSubFragments error", e);
            onFallback();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d20c2, (ViewGroup) null);
    }

    public RewardAdDrawFragment(VideoCacheModel videoCacheModel, IFragmentCloseListenerInner fragmentCloseListener, C21459618rn fallbackCallback, C21458718re c21458718re) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        Intrinsics.checkNotNullParameter(fragmentCloseListener, "fragmentCloseListener");
        Intrinsics.checkNotNullParameter(fallbackCallback, "fallbackCallback");
        this.q = new LinkedHashMap();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 2));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 1));
        this.f5256m = new LinkedHashMap();
        this.n = new ArrayList();
        this.c = videoCacheModel;
        this.d = fallbackCallback;
        this.e = fragmentCloseListener;
        this.h = new InnerDrawCompleteListenerImpl(videoCacheModel);
        this.j = c21458718re;
    }
}
