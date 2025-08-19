package com.bytedance.android.livesdk.chatroom.ui.livesticker;

import X.C1480460oWH;
import X.C1921507Xu;
import X.C944660aa5;
import X.InterfaceC1461790o2A;
import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.StickerDecorationPageFragment;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.StickerDecorationType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class StickerDecorationDialogFragment extends LiveDialogFragment {
    public static final C1921507Xu Companion = new Object() { // from class: X.07Xu
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final CompositeDisposable compositeDisposable;
    public DataCenter mDataCenter;
    public C1480460oWH mRoomDecorationList;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/livesticker/StickerDecorationDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StickerDecorationDialogFragment";
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.compositeDisposable.clear();
    }

    public StickerDecorationDialogFragment() {
        setNoTitleAndCancelOutside(true);
        this.compositeDisposable = new CompositeDisposable();
    }

    private final void initViewPager() throws Resources.NotFoundException {
        if (getHost() != null) {
            ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.y3m);
            if (viewPager != null) {
                final FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                final DataCenter dataCenter = this.mDataCenter;
                final C1480460oWH c1480460oWH = this.mRoomDecorationList;
                viewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager, dataCenter, c1480460oWH) { // from class: X.0BdR
                    public final DataCenter a;
                    public final C1480460oWH b;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        return 2;
                    }

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final CharSequence getPageTitle(int i) {
                        return i != 0 ? i != 1 ? "" : "图片贴纸" : "文字贴纸";
                    }

                    @Override // androidx.fragment.app.FragmentPagerAdapter
                    public final Fragment getItem(int i) {
                        StickerDecorationType pageType;
                        if (i == 0) {
                            pageType = StickerDecorationType.TEXT_STICKER;
                        } else {
                            pageType = StickerDecorationType.IMAGE_STICKER;
                        }
                        String pageTitle = String.valueOf(getPageTitle(i));
                        DataCenter dataCenter2 = this.a;
                        C1480460oWH c1480460oWH2 = this.b;
                        Intrinsics.checkNotNullParameter(pageType, "pageType");
                        Intrinsics.checkNotNullParameter(pageTitle, "pageTitle");
                        StickerDecorationPageFragment stickerDecorationPageFragment = new StickerDecorationPageFragment();
                        stickerDecorationPageFragment.d = dataCenter2;
                        stickerDecorationPageFragment.e = pageType;
                        stickerDecorationPageFragment.f = pageTitle;
                        stickerDecorationPageFragment.g = c1480460oWH2;
                        return stickerDecorationPageFragment;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childFragmentManager);
                        Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                        this.a = dataCenter;
                        this.b = c1480460oWH;
                    }
                });
            }
            TabLayout tabLayout = (TabLayout) _$_findCachedViewById(R.id.y3l);
            if (tabLayout != null) {
                tabLayout.setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.y3m));
            }
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        Window window;
        int i;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            if (isVertical()) {
                i = 80;
            } else {
                i = 8388613;
            }
            window.setGravity(i);
            window.setSoftInputMode(32);
            window.setLayout(-1, -1);
        }
        initViewPager();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zIsPortrait;
        int i;
        super.onCreate(bundle);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        } else {
            zIsPortrait = true;
        }
        setVertical(zIsPortrait);
        if (isVertical()) {
            i = R.style.__res_0x7f120c6e;
        } else {
            i = R.style.__res_0x7f120c6f;
        }
        setStyle(1, i);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07Xv
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        this.compositeDisposable.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 533), 325)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d417c, viewGroup, false);
    }

    public final void show(FragmentManager manager, String str, C1480460oWH c1480460oWH) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        if (c1480460oWH != null) {
            this.mRoomDecorationList = c1480460oWH;
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_STICKER_PANEL_EVENT, null, null, null);
        c944660aa5LIZJ.LJIILIIL(1);
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
