package com.bytedance.android.live.broadcast.dialog;

import X.C2359291HGy;
import X.C293200BUl;
import X.C293220BUn;
import X.C302980BnR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveResolutionChooseDialog;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveResolutionChooseDialog extends LiveDialogFragment {
    public static final C293220BUn Companion = new C293220BUn();
    public static final String URL_RATIO_16_9;
    public static final String URL_RATIO_4_3;
    public static final String URL_RATIO_ORIGIN;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Pair<Integer, Integer> currentRatio;
    public int lastPosition;
    public final Handler mainHandler;
    public Pair<Integer, Integer> oldRatio;
    public View rootView;

    @JvmStatic
    public static final void open(Context context) {
        Companion.getClass();
        C293220BUn.LIZ(context);
    }

    public final Pair<Integer, Integer> getCurrentRatio() {
        return this.currentRatio;
    }

    public final int getLastPosition() {
        return this.lastPosition;
    }

    public final Pair<Integer, Integer> getOldRatio() {
        return this.oldRatio;
    }

    public final View getRootView() {
        return this.rootView;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public LiveResolutionChooseDialog() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveResolutionChooseDialog_<init>_mainHandler");
        this.mainHandler = transmitHandler;
    }

    public final boolean canUseLandscape() {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGm1;
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (startLiveViewModel != null && (interfaceC1162204ZtGm1 = startLiveViewModel.gm1()) != null && interfaceC1162204ZtGm1.getValue().intValue() == 0) {
            return true;
        }
        return false;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("p6-webcast.douyinpic.com");
        sb.append("/obj/live-android/broadcast_ratio_full.png");
        URL_RATIO_ORIGIN = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("p6-webcast.douyinpic.com");
        sb2.append("/obj/live-android/broadcast_ratio16-9.png");
        URL_RATIO_16_9 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("p6-webcast.douyinpic.com");
        sb3.append("/obj/live-android/broadcast_ratio_4-3.png");
        URL_RATIO_4_3 = StringBuilderCache.release(sb3);
    }

    private final void initView() throws Resources.NotFoundException {
        Pair<Integer, Integer> pair;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        final Context context = getContext();
        if (context == null) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new C293200BUl("原始", URL_RATIO_ORIGIN, "当前画面为原始纵向展示，观众不可切换至横屏观看", "开播画面已切换为原始比例", new Pair(0, 0)));
        arrayList.add(new C293200BUl("4:3", URL_RATIO_4_3, "当前画面为横向展示，观众可切换至横屏观看", "开播画面已切换为横屏4:3", new Pair(4, 3)));
        arrayList.add(new C293200BUl("16:9", URL_RATIO_16_9, "当前画面为横向展示，观众可切换至横屏观看", "开播画面已切换为横屏16:9", new Pair(16, 9)));
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (startLiveViewModel != null && (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) != null && (pair = interfaceC1162704ZyRl1.getValue()) != null) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(pair, ((C293200BUl) it.next()).LJ)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
        } else {
            pair = new Pair<>(9, 16);
        }
        this.oldRatio = pair;
        this.currentRatio = pair;
        this.lastPosition = i;
        ((ViewPager) _$_findCachedViewById(R.id.cav)).setAdapter(new PagerAdapter(arrayList, context) { // from class: X.0BUk
            public final List<C293200BUl> a;
            public final Context b;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i2) {
                return this.a.get(i2).LIZ;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object object) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(object, "object");
                return Intrinsics.areEqual(view, object);
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "data");
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = arrayList;
                this.b = context;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i2) throws Throwable {
                Intrinsics.checkNotNullParameter(container, "container");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.b), R.layout.__res_0x7f0d3862, container, false);
                HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cas);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cat);
                LiveImageUtils.LJIILJJIL(hSImageView, Uri.parse(this.a.get(i2).LIZIZ));
                textView.setText(this.a.get(i2).LIZJ);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i2, Object object) {
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(object, "object");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
            }
        });
        ((ViewPager) _$_findCachedViewById(R.id.cav)).setCurrentItem(this.lastPosition);
        ((ViewPager) _$_findCachedViewById(R.id.cav)).addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0BUm
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i2, float f, int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i2) {
                InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl12;
                if (!this.a.canUseLandscape()) {
                    final LiveResolutionChooseDialog liveResolutionChooseDialog = this.a;
                    liveResolutionChooseDialog.mainHandler.post(new Runnable() { // from class: X.0BUo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            ((ViewPager) liveResolutionChooseDialog._$_findCachedViewById(R.id.cav)).setCurrentItem(liveResolutionChooseDialog.getLastPosition());
                        }
                    });
                    ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ab6b));
                    return;
                }
                ToastUtil.centerToast(arrayList.get(i2).LIZLLL);
                PreviewDataContext.c.getClass();
                StartLiveViewModel startLiveViewModel2 = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                if (startLiveViewModel2 != null && (interfaceC1162704ZyRl12 = startLiveViewModel2.rl1()) != null) {
                    interfaceC1162704ZyRl12.setValue(arrayList.get(i2).LJ);
                }
                PluginProperty<Pair<Integer, Integer>> pluginProperty = LivePluginProperties.LIVE_BROADCAST_PREVIEW_LANDSCAPE_RATIO;
                Pair<Integer, Integer> pair2 = arrayList.get(i2).LJ;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, pair2);
                this.a.setCurrentRatio(arrayList.get(i2).LJ);
            }
        });
        ((TabLayout) _$_findCachedViewById(R.id.cau)).setupWithViewPager((ViewPager) _$_findCachedViewById(R.id.cav));
    }

    public final void setCurrentRatio(Pair<Integer, Integer> pair) {
        this.currentRatio = pair;
    }

    public final void setLastPosition(int i) {
        this.lastPosition = i;
    }

    public final void setOldRatio(Pair<Integer, Integer> pair) {
        this.oldRatio = pair;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7b);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            attributes = window.getAttributes();
        } else {
            attributes = null;
        }
        Window window2 = dialogOnCreateDialog.getWindow();
        if (window2 != null) {
            window2.setAttributes(attributes);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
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
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0079 A[PHI: r6
      0x0079: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v2 java.lang.String) binds: [B:10:0x003e, B:12:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a2  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDismiss(android.content.DialogInterface r8) {
        /*
            r7 = this;
            java.lang.String r0 = "dialog"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            super.onDismiss(r8)
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r1 = "event_page"
            java.lang.String r0 = "live_take_page"
            r3.put(r1, r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r4 = r7.oldRatio
            java.lang.String r6 = "9:16"
            r5 = 58
            java.lang.String r2 = ""
            if (r4 == 0) goto La2
            java.lang.Object r0 = r4.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 != 0) goto L7b
            r1 = r6
        L2b:
            java.lang.String r0 = "screen_size_before"
            r3.put(r0, r1)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r4 = r7.currentRatio
            if (r4 == 0) goto L67
            java.lang.Object r0 = r4.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto L79
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r4.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.append(r0)
            r1.append(r5)
            java.lang.Object r0 = r4.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.append(r0)
            java.lang.String r6 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r6 != 0) goto L79
        L67:
            java.lang.String r0 = "screen_size_after"
            r3.put(r0, r2)
            com.bytedance.android.livesdk.log.ILiveLogger r2 = X.C2359291HGy.LIZLLL()
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r0 = "livesdk_horizontal_screen_setting_submit"
            r2.sendLog(r0, r3, r1)
            return
        L79:
            r2 = r6
            goto L67
        L7b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.Object r0 = r4.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.append(r0)
            r1.append(r5)
            java.lang.Object r0 = r4.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r1 != 0) goto L2b
        La2:
            r1 = r2
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.dialog.LiveResolutionChooseDialog.onDismiss(android.content.DialogInterface):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        initView();
        HashMap map = new HashMap();
        map.put("event_page", "live_take_page");
        C2359291HGy.LIZLLL().sendLog("livesdk_horizontal_screen_setting_show", map, new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3861, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
