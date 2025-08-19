package Y;

import X.AbstractC825440WJn;
import X.C0WA5;
import X.C0WJB;
import X.C0WOV;
import X.C0X27;
import X.C0XDZ;
import X.C0XKB;
import X.C1273370j8G;
import X.C1273390j8I;
import X.C2332371GBk;
import X.C831880WdT;
import X.ViewTreeObserverOnGlobalLayoutListenerC849250XDc;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.uicomponent.loading.CircularProgressView;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.bdturing.EventReport;
import com.bytedance.bdturing.verify.RiskControlService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.widget.CityViewTagLayout;
import com.ss.android.ugc.aweme.shortvideo.ui.PressFadeFrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;

/* loaded from: classes14.dex */
public class ARunnableS157S0200000_20 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$9(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        ((UIProgressDialog) aRunnableS157S0200000_20.l0).lambda$dismiss$1((CircularProgressView) aRunnableS157S0200000_20.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$12(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        C2332371GBk c2332371GBk = (C2332371GBk) aRunnableS157S0200000_20.l0;
        ((HashSet) c2332371GBk.LIZJ).add((C0WA5) aRunnableS157S0200000_20.l1);
    }

    public static final void run$8(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        FragmentActivity fragmentActivity = (FragmentActivity) aRunnableS157S0200000_20.l0;
        C831880WdT.LIZJ(fragmentActivity).removeObserver((Observer) aRunnableS157S0200000_20.l1);
    }

    public static final void run$1(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        C0WOV.LIZIZ().execute(new ARunnableS157S0200000_20((AtomicBoolean) aRunnableS157S0200000_20.l0, (FragmentManager) aRunnableS157S0200000_20.l1, 2));
    }

    public static final void run$11(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        C2332371GBk c2332371GBk = (C2332371GBk) aRunnableS157S0200000_20.l0;
        WebView webView = (WebView) aRunnableS157S0200000_20.l1;
        c2332371GBk.getClass();
        c2332371GBk.LJFF = new WeakReference<>(webView);
    }

    public static final void run$13(ARunnableS157S0200000_20 aRunnableS157S0200000_20) throws JSONException {
        AbstractC825440WJn request = (AbstractC825440WJn) aRunnableS157S0200000_20.l0;
        C0WJB callback = (C0WJB) aRunnableS157S0200000_20.l1;
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        EventReport.LJJJJZ(request);
        RiskControlService.INSTANCE.doVerify(request, callback);
    }

    public static final void run$3(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) aRunnableS157S0200000_20.l0;
        final C0XKB c0xkb = (C0XKB) aRunnableS157S0200000_20.l1;
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0XHN
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                CoroutineScopeKt.cancel$default(((AnonymousClass0910) c0xkb.LJ.getValue()).LIZLLL, null, 1, null);
            }
        });
    }

    public static final void run$5(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        C0XDZ c0xdz = (C0XDZ) aRunnableS157S0200000_20.l0;
        View view = (View) aRunnableS157S0200000_20.l1;
        if (!c0xdz.a.isFinishing()) {
            c0xdz.e = Boolean.TRUE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(c0xdz, view, 0, 0, 0);
        }
    }

    public static final void run$6(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) aRunnableS157S0200000_20.l0;
        ViewTreeObserver.OnDrawListener onDrawListener = (ViewTreeObserver.OnDrawListener) aRunnableS157S0200000_20.l1;
        if (viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnDrawListener(viewTreeObserver, onDrawListener);
        }
    }

    public static final void run$7(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        ViewTreeObserverOnGlobalLayoutListenerC849250XDc viewTreeObserverOnGlobalLayoutListenerC849250XDc = (ViewTreeObserverOnGlobalLayoutListenerC849250XDc) aRunnableS157S0200000_20.l0;
        View view = (View) aRunnableS157S0200000_20.l1;
        if (!viewTreeObserverOnGlobalLayoutListenerC849250XDc.a.isFinishing()) {
            viewTreeObserverOnGlobalLayoutListenerC849250XDc.e = Boolean.TRUE;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC849250XDc, view, 0, 0, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$0(Y.ARunnableS157S0200000_20 r6) throws java.lang.IllegalAccessException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            java.lang.Object r5 = r6.l0
            java.util.concurrent.atomic.AtomicBoolean r5 = (java.util.concurrent.atomic.AtomicBoolean) r5
            java.lang.Object r3 = r6.l1
            androidx.fragment.app.FragmentManager r3 = (androidx.fragment.app.FragmentManager) r3
            java.lang.Class<?> r0 = X.C0WFT.LIZ     // Catch: java.lang.Exception -> L3b
            if (r0 != 0) goto L1e
            java.lang.String r0 = "androidx.fragment.app.FragmentManagerImpl"
            java.lang.Class r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L3b
            X.C0WFT.LIZ = r1     // Catch: java.lang.Exception -> L3b
            if (r1 == 0) goto L1e
            java.lang.String r0 = "mPendingActions"
            java.lang.reflect.Field r0 = r1.getDeclaredField(r0)     // Catch: java.lang.Exception -> L3b
            X.C0WFT.LIZIZ = r0     // Catch: java.lang.Exception -> L3b
        L1e:
            java.lang.reflect.Field r0 = X.C0WFT.LIZIZ     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L4a
            if (r3 == 0) goto L4a
            r2 = 1
            r0.setAccessible(r2)     // Catch: java.lang.Exception -> L3b
            java.lang.Object r1 = r0.get(r3)     // Catch: java.lang.Exception -> L3b
            if (r1 == 0) goto L4a
            boolean r0 = r1 instanceof java.util.List     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L4a
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> L3b
            int r0 = r1.size()     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L4a
            goto L4b
        L3b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.sca8.scenemanager.la.com.FragmentManagerLancet"
            java.lang.String r0 = "hasAction"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L4a:
            r2 = 0
        L4b:
            r5.set(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS157S0200000_20.run$0(Y.ARunnableS157S0200000_20):void");
    }

    public static final void run$2(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        FragmentActivity activity;
        Fragment fragmentLIZ;
        AtomicBoolean atomicBoolean = (AtomicBoolean) aRunnableS157S0200000_20.l0;
        FragmentManager fragmentManager = (FragmentManager) aRunnableS157S0200000_20.l1;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (atomicBoolean.get()) {
            List<Fragment> fragments = fragmentManager.getFragments();
            if (fragments.size() > 0 && fragments.get(0).getActivity() != null && (activity = fragments.get(0).getActivity()) != null && activity.getSupportFragmentManager() != null && (fragmentLIZ = C0WOV.LIZ(activity.getSupportFragmentManager().getFragments())) != null) {
                C1273370j8G.LIZ.getClass();
                C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
                if (c1273390j8ILIZIZ != null) {
                    c1273390j8ILIZIZ.LIZIZ(fragmentLIZ.getActivity(), fragmentLIZ);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FragmentManagerLancet#execPendingActions find fragment cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public static final void run$10(ARunnableS157S0200000_20 aRunnableS157S0200000_20) {
        CityViewTagLayout cityViewTagLayout = (CityViewTagLayout) aRunnableS157S0200000_20.l0;
        List list = (List) aRunnableS157S0200000_20.l1;
        if (list == null) {
            if (cityViewTagLayout.getParent() != null) {
                ((View) cityViewTagLayout.getParent()).setVisibility(8);
                return;
            }
            return;
        }
        cityViewTagLayout.getClass();
        ArrayList arrayList = new ArrayList(list);
        int i = 0;
        while (!arrayList.isEmpty()) {
            LinearLayout linearLayout = new LinearLayout(cityViewTagLayout.getContext());
            linearLayout.setOrientation(0);
            for (int i2 = 0; i2 < 3 && !arrayList.isEmpty(); i2++) {
                NearbyCities.CityBean cityBean = (NearbyCities.CityBean) arrayList.get(0);
                if (TextUtils.isEmpty(cityBean.getName())) {
                    arrayList.remove(cityBean);
                } else {
                    if (C0X27.LIZ && !TextUtils.isEmpty(cityBean.cityName) && !cityBean.getName().equals(cityBean.cityName)) {
                        cityBean.setName(cityBean.cityName);
                    }
                    PressFadeFrameLayout pressFadeFrameLayout = new PressFadeFrameLayout(cityViewTagLayout.getContext(), null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(pressFadeFrameLayout, new LinearLayoutCompat.LayoutParams(-2, -2));
                    DmtTextView dmtTextView = new DmtTextView(cityViewTagLayout.getContext());
                    dmtTextView.setText(cityBean.getName());
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(cityViewTagLayout.getResources(), R.color.TextSecondary));
                    dmtTextView.setTextSize(13.0f);
                    dmtTextView.setGravity(17);
                    dmtTextView.setBackgroundResource(R.drawable.__res_0x7f084996);
                    dmtTextView.setMaxLines(1);
                    dmtTextView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                    pressFadeFrameLayout.setTag(cityBean);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pressFadeFrameLayout, new ACListenerS57S0100000_20(cityViewTagLayout, 202));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((cityViewTagLayout.getMeasuredWidth() - ((int) UIUtils.dip2Px(cityViewTagLayout.getContext(), 10.0f))) / 3, (int) UIUtils.dip2Px(cityViewTagLayout.getContext(), 40.0f));
                    if (i2 == 0 || i2 == 1) {
                        layoutParams.setMargins(0, 0, (int) UIUtils.dip2Px(cityViewTagLayout.getContext(), 5.0f), 0);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, layoutParams);
                    pressFadeFrameLayout.addView(dmtTextView);
                    linearLayout.addView(pressFadeFrameLayout);
                    arrayList.remove(cityBean);
                    i++;
                }
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams2.setMargins(0, 0, 0, (int) UIUtils.dip2Px(cityViewTagLayout.getContext(), 4.5f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
            cityViewTagLayout.addView(linearLayout);
        }
        if (i != 0 || cityViewTagLayout.getParent() == null) {
            return;
        }
        ((View) cityViewTagLayout.getParent()).setVisibility(8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:96:0x01cd, code lost:
    
        if (r0 != null) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$4(Y.ARunnableS157S0200000_20 r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS157S0200000_20.run$4(Y.ARunnableS157S0200000_20):void");
    }

    public ARunnableS157S0200000_20(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
