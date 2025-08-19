package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.ShowState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176660gcH extends AbstractC1178090gea implements Observer<ShowState> {
    public CanSetDragLazyRtlViewPager b;
    public SearchPartShowLayout c;
    public View d;
    public final ACListenerS40S0100000_2 e;
    public boolean f;

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStart() {
        ShowState value;
        boolean z;
        C1178010geS searchPartShowGestureHandleManager;
        MutableLiveData<ShowState> mutableLiveData;
        if (!this.f) {
            CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) this.a.findViewById(R.id._4t1_res_0x7f0ac7d0);
            this.b = canSetDragLazyRtlViewPager;
            if (canSetDragLazyRtlViewPager != null) {
                SearchPartShowLayout searchPartShowLayout = this.c;
                if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZIZ) != null) {
                    value = mutableLiveData.getValue();
                } else {
                    value = null;
                }
                if (value != ShowState.STATE_PART) {
                    z = true;
                } else {
                    z = false;
                }
                canSetDragLazyRtlViewPager.setCanDrag(z);
            }
            this.f = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1176660gcH(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.e = new ACListenerS40S0100000_2(activity, 3313);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = this.b;
        if (canSetDragLazyRtlViewPager != null) {
            if (obj != ShowState.STATE_PART) {
                z = true;
            } else {
                z = false;
            }
            canSetDragLazyRtlViewPager.setCanDrag(z);
        }
        if (obj == ShowState.STATE_PART) {
            View view = this.d;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.e);
                return;
            }
            return;
        }
        View view2 = this.d;
        if (view2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0071  */
    @Override // X.InterfaceC1176720gcN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            r8 = this;
            androidx.fragment.app.FragmentActivity r1 = r8.a
            r0 = 2131400963(0x7f0a9903, float:1.8422795E38)
            android.view.View r0 = r1.findViewById(r0)
            com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout r0 = (com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout) r0
            r8.c = r0
            if (r0 == 0) goto L1e
            X.0geS r0 = r0.getSearchPartShowGestureHandleManager()
            if (r0 == 0) goto L1e
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.partshow.widget.ShowState> r1 = r0.LIZIZ
            if (r1 == 0) goto L1e
            androidx.fragment.app.FragmentActivity r0 = r8.a
            r1.observe(r0, r8)
        L1e:
            androidx.fragment.app.FragmentActivity r1 = r8.a
            r0 = 2131400961(0x7f0a9901, float:1.842279E38)
            android.view.View r0 = r1.findViewById(r0)
            r8.d = r0
            androidx.fragment.app.FragmentActivity r0 = r8.a
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r0)
            java.lang.Class<X.0gIs> r0 = X.C1164630gIs.class
            androidx.lifecycle.ViewModel r0 = r1.get(r0)
            X.0gIs r0 = (X.C1164630gIs) r0
            r7 = 0
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r6 = r0.a
        L3c:
            androidx.fragment.app.FragmentActivity r1 = r8.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity r1 = (com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity) r1
            if (r1 == 0) goto L4c
            org.json.JSONObject r1 = r1.S
        L48:
            r5 = 1
            if (r1 == 0) goto L6d
            goto L50
        L4c:
            r1 = r7
            goto L48
        L4e:
            r6 = r7
            goto L3c
        L50:
            java.lang.String r0 = "life_half_enable_part_show_mask_click"
            boolean r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getBoolean(r1, r0)     // Catch: org.json.JSONException -> L59
            if (r0 == 0) goto L65
            goto L6d
        L59:
            r4 = move-exception
            java.lang.String r3 = "org/json/JSONException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.d.abs1.sea23"
            java.lang.String r0 = "enamascl"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L65:
            android.view.View r0 = r8.d
            if (r0 == 0) goto L76
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r7)
            goto L76
        L6d:
            android.view.View r1 = r8.d
            if (r1 == 0) goto L76
            Y.ACListenerS40S0100000_2 r0 = r8.e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L76:
            if (r6 == 0) goto L88
            int r0 = r6.getShouldSetBackgroundWhenPartShow()
            if (r0 != r5) goto L88
            android.view.View r1 = r8.d
            if (r1 == 0) goto L88
            r0 = 2131100050(0x7f060192, float:1.781247E38)
            r1.setBackgroundResource(r0)
        L88:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1176660gcH.onCreate(android.os.Bundle):void");
    }
}
