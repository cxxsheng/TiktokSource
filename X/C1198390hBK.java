package X;

import Y.ACListenerS42S0100000_4;
import Y.AConsumerS113S0100000_26;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.lego.lazy.LazyViewPager;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.abtest.PhotoSearchUIRefactorAB;
import com.ss.android.ugc.aweme.search.vision.result.content.PhotoSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.result.content.card.CropImagesCard;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchAppbarLayout;
import com.ss.android.ugc.aweme.search.vision.result.panel.widget.PhotoSearchCoordinatorLayout;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS1012S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS941S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0hBK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1198390hBK extends AmeBaseFragment {
    public static final C1198710hBq n = new Object() { // from class: X.0hBq
    };
    public ImageView c;
    public DmtTabLayout d;
    public LazyViewPager e;
    public PhotoSearchCoordinatorLayout f;
    public AppBarLayout g;
    public LinearLayout h;
    public CropImagesCard j;
    public final List<C1198540hBZ> k = new ArrayList();
    public C1189180gwT l;

    /* renamed from: m, reason: collision with root package name */
    public C0YNK f3052m;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/PriceBidMainResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PriceBidMainResultFragment";
    }

    public final AbstractC1198350hBG uV() {
        AbstractC1198350hBG abstractC1198350hBG = null;
        try {
            LazyViewPager lazyViewPager = this.e;
            if (lazyViewPager != null) {
                C1198540hBZ c1198540hBZ = (C1198540hBZ) ((ArrayList) this.k).get(lazyViewPager.getCurrentItem());
                if (c1198540hBZ != null) {
                    abstractC1198350hBG = c1198540hBZ.LIZ;
                    return abstractC1198350hBG;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.pri17", "gcur1fr", "java/lang/Exception", ProfileManager.VERSION);
        }
        return abstractC1198350hBG;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.l = C0YNI.LIZIZ(activity);
            this.f3052m = C0YNJ.LIZ(activity);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String vV(java.lang.Integer r14) {
        /*
            r13 = this;
            java.lang.String r5 = "0"
            r12 = 0
            java.lang.String r8 = ""
            r9 = 0
            r3 = 1
            if (r14 == 0) goto L12
            int r0 = r14.intValue()
            if (r0 != 0) goto L1a
            r7 = r8
        L10:
            if (r7 != 0) goto L13
        L12:
            r7 = r8
        L13:
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            if (r0 == 0) goto L36
            return r8
        L1a:
            android.content.Context r4 = r13.requireContext()
            if (r4 == 0) goto L34
            java.lang.Object[] r2 = new java.lang.Object[r3]
            double r6 = (double) r0
            r0 = 4636737291354636288(0x4059000000000000, double:100.0)
            double r6 = r6 / r0
            java.lang.Double r0 = java.lang.Double.valueOf(r6)
            r2[r9] = r0
            r0 = 2131851390(0x7f11787e, float:1.933637E38)
            java.lang.String r7 = r4.getString(r0, r2)
            goto L10
        L34:
            r7 = r12
            goto L10
        L36:
            java.lang.String r0 = "."
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> L87
            r11 = 6
            r10 = r9
            java.util.List r1 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L87
            int r0 = r1.size()     // Catch: java.lang.Exception -> L87
            if (r0 <= r3) goto L93
            java.lang.Object r4 = r1.get(r9)     // Catch: java.lang.Exception -> L87
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.Exception -> L87
            java.lang.Object r2 = r1.get(r3)     // Catch: java.lang.Exception -> L87
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = "00"
            boolean r0 = android.text.TextUtils.equals(r2, r0)     // Catch: java.lang.Exception -> L87
            if (r0 != 0) goto L86
            boolean r0 = android.text.TextUtils.equals(r2, r5)     // Catch: java.lang.Exception -> L87
            if (r0 != 0) goto L86
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r5, r9, r0, r12)     // Catch: java.lang.Exception -> L87
            if (r0 == 0) goto L93
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Exception -> L87
            r1.append(r4)     // Catch: java.lang.Exception -> L87
            r0 = 46
            r1.append(r0)     // Catch: java.lang.Exception -> L87
            int r0 = r2.length()     // Catch: java.lang.Exception -> L87
            int r0 = r0 - r3
            java.lang.CharSequence r0 = r2.subSequence(r9, r0)     // Catch: java.lang.Exception -> L87
            r1.append(r0)     // Catch: java.lang.Exception -> L87
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Exception -> L87
            return r0
        L86:
            return r4
        L87:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sea.vis.pri17"
            java.lang.String r0 = "gspri1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L93:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1198390hBK.vV(java.lang.Integer):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        String searchImageUrl;
        ViewGroup.LayoutParams layoutParams;
        List<String> tabNameList;
        AbstractC1198350hBG abstractC1198350hBG;
        PhotoEnterModel photoEnterModel;
        DmtTabLayout dmtTabLayout;
        String searchImageUrl2;
        PhotoEnterModel photoEnterModel2;
        Integer productPrice;
        String str;
        PhotoEnterModel photoEnterModel3;
        Context context;
        PhotoSearchAppbarLayout photoSearchAppbarLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        PhotoEnterModel photoEnterModel4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.eux);
        this.f = (PhotoSearchCoordinatorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umg);
        this.g = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umf);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ume);
        this.d = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umi);
        this.e = (LazyViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umj);
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1197920hAZ c1197920hAZLIZ = C1197910hAY.LIZ((FragmentActivity) context2);
        C1189180gwT c1189180gwT = this.l;
        if (c1189180gwT != null && (photoEnterModel4 = c1189180gwT.a) != null) {
            searchImageUrl = photoEnterModel4.getSearchImageUrl();
        } else {
            searchImageUrl = null;
        }
        Context context3 = getContext();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 40.0f);
        c1197920hAZLIZ.getClass();
        Observable observableYk1 = C1197920hAZ.Yk1(20.0f, iDip2Px, context3, searchImageUrl, null);
        if (observableYk1 != null) {
            observableYk1.subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 566), 40), new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(525), 40));
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout = this.f;
        if (photoSearchCoordinatorLayout != null) {
            layoutParams = photoSearchCoordinatorLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C1220130hkO.LIZIZ(getContext());
        }
        AppBarLayout appBarLayout = this.g;
        if (appBarLayout != null) {
            appBarLayout.setBackgroundColor(0);
        }
        PhotoSearchCoordinatorLayout photoSearchCoordinatorLayout2 = this.f;
        if (photoSearchCoordinatorLayout2 != null) {
            photoSearchCoordinatorLayout2.setNeedInterceptScroll(new ALambdaS1012S0100000_26(this, 13));
        }
        AppBarLayout appBarLayout2 = this.g;
        if ((appBarLayout2 instanceof PhotoSearchAppbarLayout) && (photoSearchAppbarLayout = (PhotoSearchAppbarLayout) appBarLayout2) != null) {
            photoSearchAppbarLayout.setNeedInterceptScroll(AFLambdaS324S0000000_26.get$arr$(844));
        }
        if (this.j == null && (context = getContext()) != null) {
            this.j = new CropImagesCard(context);
        }
        if (PhotoSearchUIRefactorAB.LIZ()) {
            CropImagesCard cropImagesCard = this.j;
            if (cropImagesCard != null) {
                cropImagesCard.setCropImageCountChange(new ALambdaS941S0100000_4(this, 86));
            }
        } else {
            CropImagesCard cropImagesCard2 = this.j;
            if (cropImagesCard2 != null) {
                cropImagesCard2.setCropImageCountChange(new ALambdaS941S0100000_4(this, 87));
            }
        }
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setMinimumHeight((int) C938603ev.LIZ(72));
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.addView(frameLayout, new ViewGroup.LayoutParams(-1, -2));
        }
        View view2 = this.j;
        if (view2 != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C938603ev.LIZ(192), -2);
            layoutParams2.gravity = 1;
            layoutParams2.topMargin = (int) C938603ev.LIZ(12);
            frameLayout.addView(view2, layoutParams2);
            C1189180gwT c1189180gwT2 = this.l;
            if (c1189180gwT2 != null && (photoEnterModel3 = c1189180gwT2.a) != null) {
                productPrice = photoEnterModel3.getProductPrice();
            } else {
                productPrice = null;
            }
            String strVV = vV(productPrice);
            TextView textView = new TextView(requireContext());
            if (TextUtils.isEmpty(strVV)) {
                str = "";
            } else {
                str = "¥";
            }
            textView.setText(str);
            textView.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 16;
            layoutParams3.topMargin = (int) C938603ev.LIZ(2);
            layoutParams3.leftMargin = (ScreenUtils.getScreenWidth(getContext()) / 2) + ((int) C938603ev.LIZ(30));
            frameLayout.addView(textView, layoutParams3);
            TextView textView2 = new TextView(requireContext());
            textView2.setText(vV(productPrice));
            textView2.setTextSize(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.gravity = 16;
            layoutParams4.leftMargin = (ScreenUtils.getScreenWidth(getContext()) / 2) + ((int) C938603ev.LIZ(38));
            frameLayout.addView(textView2, layoutParams4);
        }
        ImageView imageView = new ImageView(requireContext());
        imageView.setPadding((int) C938603ev.LIZ(6), (int) C938603ev.LIZ(6), (int) C938603ev.LIZ(6), (int) C938603ev.LIZ(6));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white));
        imageView.setBackground(shapeDrawable);
        imageView.setImageResource(R.drawable.__res_0x7f085606);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 512));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams((int) C938603ev.LIZ(28), (int) C938603ev.LIZ(28));
        layoutParams5.gravity = 16;
        layoutParams5.setMarginStart((int) C938603ev.LIZ(12));
        frameLayout.addView(imageView, layoutParams5);
        CropImagesCard cropImagesCard3 = this.j;
        if (cropImagesCard3 != null) {
            C1189180gwT c1189180gwT3 = this.l;
            if (c1189180gwT3 != null && (photoEnterModel2 = c1189180gwT3.a) != null) {
                searchImageUrl2 = photoEnterModel2.getSearchImageUrl();
            } else {
                searchImageUrl2 = null;
            }
            cropImagesCard3.setPriceBidData(searchImageUrl2);
        }
        DmtTabLayout dmtTabLayout2 = this.d;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.setCustomTabViewResId(R.layout.__res_0x7f0d27ce);
        }
        DmtTabLayout dmtTabLayout3 = this.d;
        if (dmtTabLayout3 != null) {
            dmtTabLayout3.setSelectedTabIndicatorRadius(UnitUtils.dp2px(1.0d));
        }
        DmtTabLayout dmtTabLayout4 = this.d;
        if (dmtTabLayout4 != null) {
            dmtTabLayout4.setSelectedTabIndicatorWidth(UnitUtils.dp2px(18.0d));
        }
        DmtTabLayout dmtTabLayout5 = this.d;
        if (dmtTabLayout5 != null) {
            dmtTabLayout5.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0hBT
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) {
                    View customView;
                    MutableLiveData<Integer> mutableLiveData;
                    int position;
                    if (tab != null) {
                        customView = tab.getCustomView();
                    } else {
                        customView = null;
                    }
                    Context context4 = this.a.getContext();
                    if (context4 != null && (customView instanceof SearchTabTextView)) {
                        ((TextView) customView).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.TextPrimary));
                    }
                    C0YNK c0ynk = this.a.f3052m;
                    if (c0ynk != null && (mutableLiveData = c0ynk.a) != null) {
                        if (tab != null) {
                            position = tab.getPosition();
                        } else {
                            position = 0;
                        }
                        mutableLiveData.setValue(Integer.valueOf(position));
                    }
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    View customView;
                    MutableLiveData<Integer> mutableLiveData;
                    int position;
                    MutableLiveData<Boolean> mutableLiveData2;
                    if (tab != null) {
                        customView = tab.getCustomView();
                    } else {
                        customView = null;
                    }
                    Context context4 = this.a.getContext();
                    if (context4 != null && (customView instanceof SearchTabTextView)) {
                        ((TextView) customView).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060198));
                    }
                    C0YNK c0ynk = this.a.f3052m;
                    if (c0ynk != null && (mutableLiveData2 = c0ynk.c) != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                    C0YNK c0ynk2 = this.a.f3052m;
                    if (c0ynk2 != null && (mutableLiveData = c0ynk2.b) != null) {
                        if (tab != null) {
                            position = tab.getPosition();
                        } else {
                            position = 1;
                        }
                        mutableLiveData.setValue(Integer.valueOf(position));
                    }
                }
            });
        }
        DmtTabLayout dmtTabLayout6 = this.d;
        if (dmtTabLayout6 != null) {
            dmtTabLayout6.setupWithViewPager(this.e);
        }
        DmtTabLayout dmtTabLayout7 = this.d;
        if (dmtTabLayout7 != null) {
            dmtTabLayout7.setTabMode(0);
        }
        Context context4 = getContext();
        if (context4 != null && (dmtTabLayout = this.d) != null) {
            dmtTabLayout.LJIJJLI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.__res_0x7f060198), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context4, R.color.TextPrimary));
        }
        DmtTabLayout dmtTabLayout8 = this.d;
        if (dmtTabLayout8 != null) {
            dmtTabLayout8.setAutoFillWhenScrollable(true);
        }
        DmtTabLayout dmtTabLayout9 = this.d;
        if (dmtTabLayout9 != null) {
            dmtTabLayout9.setTabBackgroundResId(R.color.Transparent);
        }
        C1189180gwT c1189180gwT4 = this.l;
        if (c1189180gwT4 != null && (photoEnterModel = c1189180gwT4.a) != null) {
            tabNameList = photoEnterModel.getTabNameList();
        } else {
            tabNameList = null;
        }
        ArrayList arrayList = (ArrayList) C1171270gTa.LIZ;
        if (arrayList.size() <= 0 && tabNameList != null) {
            if (!tabNameList.isEmpty()) {
                arrayList.add(new C1171280gTb(tabNameList.get(0), "找同款", "ec_same"));
            }
            if (tabNameList.size() > 1) {
                arrayList.add(new C1171280gTb(tabNameList.get(1), "找相似", "ec_similar"));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1171280gTb c1171280gTb = (C1171280gTb) it.next();
            String strLIZ = c1171280gTb.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            if (Intrinsics.areEqual(strLIZ, "find_same")) {
                abstractC1198350hBG = new AbstractC1198350hBG() { // from class: X.0hBS
                    public final C1198380hBJ h;

                    @Override // X.AbstractC1198350hBG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/vision/PriceBidFindSameResultFragment";
                    }

                    @Override // X.AbstractC1198350hBG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "PriceBidFindSameResultFragment";
                    }

                    /* JADX WARN: Type inference failed for: r0v1, types: [X.0hBJ] */
                    {
                        BtmSDK.INSTANCE.registerPageClass(C1198470hBS.class, "a1.b358771", true);
                        this.h = new C900590ZEo() { // from class: X.0hBJ
                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void LIZIZ(int i, int i2) {
                            }

                            @Override // X.C900590ZEo, X.C0ZFA
                            public final void onScrollStateChanged(int i) throws Resources.NotFoundException {
                                boolean z;
                                C0ZF3 c0zf3;
                                C1198390hBK c1198390hBK;
                                C0ZF3 c0zf32;
                                MutableLiveData<Integer> mutableLiveData;
                                MutableLiveData<Boolean> mutableLiveData2;
                                C1197550h9y c1197550h9y;
                                if (i == 2) {
                                    C1198470hBS c1198470hBS = this.b;
                                    PhotoSearchModel photoSearchModel = c1198470hBS.c;
                                    if (photoSearchModel != null && (c1197550h9y = photoSearchModel.g) != null) {
                                        z = c1197550h9y.w;
                                    } else {
                                        z = true;
                                    }
                                    PhotoSearchResultFragment photoSearchResultFragment = c1198470hBS.e;
                                    if (photoSearchResultFragment != null && (c0zf3 = photoSearchResultFragment.k) != null && !c0zf3.canScrollVertically(1) && !z) {
                                        Fragment parentFragment = c1198470hBS.getParentFragment();
                                        if ((parentFragment instanceof C1198390hBK) && (c1198390hBK = (C1198390hBK) parentFragment) != null) {
                                            LazyViewPager lazyViewPager = c1198390hBK.e;
                                            if ((lazyViewPager != null && lazyViewPager.getCurrentItem() == 1) || ((ArrayList) c1198390hBK.k).size() <= 1) {
                                                return;
                                            }
                                            C0YNK c0ynk = c1198390hBK.f3052m;
                                            if (c0ynk != null && (mutableLiveData2 = c0ynk.c) != null) {
                                                mutableLiveData2.setValue(Boolean.TRUE);
                                            }
                                            C0YNK c0ynk2 = c1198390hBK.f3052m;
                                            if (c0ynk2 != null && (mutableLiveData = c0ynk2.b) != null) {
                                                mutableLiveData.setValue(1);
                                            }
                                            LazyViewPager lazyViewPager2 = c1198390hBK.e;
                                            if (lazyViewPager2 != null) {
                                                lazyViewPager2.setCurrentItem(1, false);
                                            }
                                            PhotoSearchResultFragment photoSearchResultFragment2 = ((C1198540hBZ) ((ArrayList) c1198390hBK.k).get(1)).LIZ.e;
                                            if (photoSearchResultFragment2 == null || (c0zf32 = photoSearchResultFragment2.k) == null) {
                                                return;
                                            }
                                            c0zf32.scrollToTop();
                                        }
                                    }
                                }
                            }
                        };
                    }

                    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                    public final void onPause() {
                        super.onPause();
                        PhotoSearchResultFragment photoSearchResultFragment = this.e;
                        if (photoSearchResultFragment != null) {
                            C1198380hBJ listener = this.h;
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            C0ZF3 c0zf3 = photoSearchResultFragment.k;
                            if (c0zf3 != null) {
                                c0zf3.z(listener);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
                    public final void onResume() {
                        super.onResume();
                        PhotoSearchResultFragment photoSearchResultFragment = this.e;
                        if (photoSearchResultFragment != null) {
                            InterfaceC1334190kiM interfaceC1334190kiM = new InterfaceC1334190kiM() { // from class: X.03vR
                                @Override // X.InterfaceC1334190kiM
                                public final Integer LIZJ() {
                                    return null;
                                }

                                @Override // X.InterfaceC1334190kiM
                                public final TextView LIZIZ(View view3) {
                                    if (view3 != null && (view3 instanceof C1040903vQ)) {
                                        return ((C1040903vQ) view3).getEmptyText();
                                    }
                                    return null;
                                }

                                @Override // X.InterfaceC1334190kiM
                                public final View LIZ(ViewGroup parent) {
                                    Intrinsics.checkNotNullParameter(parent, "parent");
                                    Context context5 = parent.getContext();
                                    Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                                    return new C1040903vQ(context5);
                                }
                            };
                            C0ZF3 c0zf3 = photoSearchResultFragment.k;
                            if (c0zf3 != null) {
                                c0zf3.LLZILL(interfaceC1334190kiM);
                            }
                        }
                        PhotoSearchResultFragment photoSearchResultFragment2 = this.e;
                        if (photoSearchResultFragment2 != null) {
                            String string = getString(R.string.__res_0x7f116719);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            C0ZF3 c0zf32 = photoSearchResultFragment2.k;
                            if (c0zf32 != null) {
                                c0zf32.LLZZLLIL(string);
                            }
                        }
                        PhotoSearchResultFragment photoSearchResultFragment3 = this.e;
                        if (photoSearchResultFragment3 != null) {
                            C1198380hBJ listener = this.h;
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            C0ZF3 c0zf33 = photoSearchResultFragment3.k;
                            if (c0zf33 != null) {
                                c0zf33.J(listener);
                            }
                        }
                    }
                };
            } else if (Intrinsics.areEqual(strLIZ, "find_similar")) {
                abstractC1198350hBG = new AbstractC1198350hBG() { // from class: X.0hBk
                    @Override // X.AbstractC1198350hBG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/search/vision/PriceBidFindSimilarResultFragment";
                    }

                    @Override // X.AbstractC1198350hBG, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "PriceBidFindSimilarResultFragment";
                    }

                    {
                        BtmSDK.INSTANCE.registerPageClass(C1198650hBk.class, "a1.b26212", true);
                    }
                };
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("tab_name", c1171280gTb.LIZ());
            abstractC1198350hBG.setArguments(bundle2);
            arrayList2.add(new C1198540hBZ(abstractC1198350hBG, c1171280gTb));
        }
        ((ArrayList) this.k).addAll(arrayList2);
        LazyViewPager lazyViewPager = this.e;
        if (lazyViewPager != null) {
            lazyViewPager.setOffscreenPageLimit(1);
        }
        LazyViewPager lazyViewPager2 = this.e;
        if (lazyViewPager2 != null) {
            final List<C1198540hBZ> list = this.k;
            final FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            lazyViewPager2.setAdapter(new LazyFragmentPagerAdapter(childFragmentManager, list) { // from class: X.0hBU
                public final List<C1198540hBZ> a;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    return -1;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
                public final long getItemId(int i) {
                    return this.a.get(i).hashCode();
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i) {
                    String strLIZLLL = this.a.get(i).LIZIZ.LIZLLL();
                    if (strLIZLLL == null) {
                        return "";
                    }
                    return strLIZLLL;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(childFragmentManager);
                    Intrinsics.checkNotNullParameter(list, "pageModel");
                    Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                    this.a = list;
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
                public final Fragment getItem(ViewGroup viewGroup, int i) {
                    return this.a.get(i).LIZ;
                }
            });
        }
        LazyViewPager lazyViewPager3 = this.e;
        if (lazyViewPager3 != null) {
            lazyViewPager3.setCurrentItem(0, false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d29ec, viewGroup, false);
    }
}
