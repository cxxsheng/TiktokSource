package com.bytedance.android.livesdk.chatroom.ui.decoration;

import X.C0BK1;
import X.C1480460oWH;
import X.C1634230sWI;
import X.C1920507Xk;
import X.InterfaceC1461790o2A;
import X.InterfaceC918970Zue;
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
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterCommonFields;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.decoration.StickerPickerDialogFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class StickerPickerDialogFragment extends LiveDialogFragment {
    public static final C1920507Xk Companion = new Object() { // from class: X.07Xk
    };
    public DataCenter dataCenter;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C1480460oWH mRoomDecorationList = new C1480460oWH();
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/ui/decoration/StickerPickerDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StickerPickerDialogFragment";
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

    public StickerPickerDialogFragment() {
        setNoTitleAndCancelOutside(true);
    }

    private final void setupViewPager() throws Resources.NotFoundException {
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.y2u);
        final FragmentManager childFragmentManager = getChildFragmentManager();
        viewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager) { // from class: X.07Xm
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 2;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i) {
                if (i != 0) {
                    if (i != 1) {
                        return "";
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119505);
                }
                return C1621630sBy.LJJIII(R.string.__res_0x7f119504);
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                int i2;
                if (i == 0) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                StickerPickerDialogFragment stickerPickerDialogFragment = this.a;
                C1480460oWH decorations = stickerPickerDialogFragment.mRoomDecorationList;
                DataCenter dataCenter = stickerPickerDialogFragment.dataCenter;
                Intrinsics.checkNotNullParameter(decorations, "decorations");
                Bundle bundle = new Bundle();
                bundle.putInt("extra.page_type", i2);
                C1929907aQ c1929907aQ = new C1929907aQ();
                c1929907aQ.setArguments(bundle);
                c1929907aQ.d = decorations;
                c1929907aQ.g = dataCenter;
                if (c1929907aQ.getArguments() == null) {
                    c1929907aQ.setArguments(new Bundle());
                }
                Bundle arguments = c1929907aQ.getArguments();
                if (arguments != null) {
                    arguments.putAll(this.a.getArguments());
                }
                return c1929907aQ;
            }
        });
        ((ViewPager) _$_findCachedViewById(R.id.y2u)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.07Lm
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                CharSequence pageTitle;
                IRoom room;
                String str;
                String idStr;
                DataCenterCommonFields dataCenterCommonFieldsCommon;
                PagerAdapter adapter = ((ViewPager) this.a._$_findCachedViewById(R.id.y2u)).getAdapter();
                String str2 = "";
                if (adapter == null || (pageTitle = adapter.getPageTitle(i)) == null) {
                    pageTitle = "";
                }
                DataCenter dataCenter = this.a.dataCenter;
                if (dataCenter != null && (dataCenterCommonFieldsCommon = DataCenterExtensionsKt.common(dataCenter)) != null) {
                    room = dataCenterCommonFieldsCommon.getRoom();
                } else {
                    room = null;
                }
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StickerPickerDialogFragment stickerPickerDialogFragment = this.a;
                linkedHashMap.put("event_page", "live_take_detail");
                if (room != null && (idStr = room.getIdStr()) != null) {
                    str2 = idStr;
                }
                linkedHashMap.put("room_id", str2);
                String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                linkedHashMap.put("anchor_id", currentUserIdStr);
                linkedHashMap.put("tab", pageTitle.toString());
                if (DataCenterExtensionsKt.isBroadcastAudio(stickerPickerDialogFragment.dataCenter)) {
                    str = "voice_live";
                } else {
                    str = "video_live";
                }
                linkedHashMap.put("live_type", str);
                iLiveLoggerLIZLLL.sendLog("livesdk_pm_live_prop_tab_change", linkedHashMap, new Object[0]);
            }
        });
        ((TabLayout) _$_findCachedViewById(R.id.y2t)).setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.y2u));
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
            window.setLayout(-1, -2);
        }
        setupViewPager();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean z;
        int i;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("data_is_portrait", true);
        } else {
            z = true;
        }
        setVertical(z);
        if (isVertical()) {
            i = R.style.__res_0x7f120bc2;
        } else {
            i = R.style.__res_0x7f120bc3;
        }
        setStyle(1, i);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.07Xl
            @Override // X.InterfaceC1461790o2A
            public final boolean LIZ(int i2) {
                return false;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C0BK1.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 462), 254));
        this.compositeDisposable.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 463), 254)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a9c, viewGroup, false);
    }
}
