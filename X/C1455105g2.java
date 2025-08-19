package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05g2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1455105g2 extends AmeBaseFragment {
    public C1454705fy c;
    public DuxButton d;
    public int e = -1;
    public boolean f = true;
    public final List<String> g = new ArrayList();
    public List<WheelView> h;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/teenintropage/guide/ageselect/TeenNewUserAgeSelectFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNewUserAgeSelectFragment";
    }

    public final void uV() {
        ((ArrayList) this.g).clear();
        int i = 1;
        do {
            List<String> list = this.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append((char) 23681);
            ((ArrayList) list).add(StringBuilderCache.release(sb));
            if (i == 9 && this.f) {
                ((ArrayList) this.g).add("请选择");
            }
            i++;
        } while (i < 19);
        ((ArrayList) this.g).add("18岁以上");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.setPadding(0, StatusBarUtil.getStatusBarHeight(), 0, 0);
        C1454705fy c1454705fyLIZ = C1454305fu.LIZ(getActivity());
        if (c1454705fyLIZ == null) {
            return;
        }
        this.c = c1454705fyLIZ;
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIL()) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2c);
            if (textView != null) {
                textView.setText("2");
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y2d);
            if (textView2 != null) {
                textView2.setText("/2");
            }
        }
        final DuxPicker duxPicker = (DuxPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9d_res_0x7f0a05dc);
        if (duxPicker != null) {
            uV();
            List<WheelView> entries = duxPicker.setEntries(CollectionsKt___CollectionsKt.toList(this.g));
            this.h = entries;
            List<WheelView> list = null;
            if (entries == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
                entries = null;
            }
            entries.get(0).setCurrentIndex(9);
            List<WheelView> list2 = this.h;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
                list2 = null;
            }
            WheelView wheelView = list2.get(0);
            wheelView.setSelectedTextSizePx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            wheelView.setHighlightConorRadiusPx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            wheelView.setItemHeightPx(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            List<WheelView> list3 = this.h;
            if (list3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
            } else {
                list = list3;
            }
            list.get(0).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.05g3
                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onStopped(int i) {
                    this.LIZ.e = i + 1;
                }

                @Override // com.bytedance.dux.picker.OnWheelChangedListener
                public final void onChanged(int i, int i2) {
                    C1455105g2 c1455105g2 = this.LIZ;
                    if (c1455105g2.f) {
                        c1455105g2.f = false;
                        c1455105g2.uV();
                        duxPicker.setEntries(this.LIZ.g);
                        DuxButton duxButton = this.LIZ.d;
                        if (duxButton != null) {
                            duxButton.setEnabled(true);
                            duxButton.setText("选好了");
                        }
                        List<WheelView> list4 = this.LIZ.h;
                        if (list4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("wheelViews");
                            list4 = null;
                        }
                        list4.get(0).setCurrentIndex(i);
                    }
                    this.LIZ.e = i2 + 1;
                }
            });
        }
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        if (duxButton != null) {
            this.d = duxButton;
            duxButton.setEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS40S0100000_2(this, 1746));
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_back);
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081677);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS40S0100000_2(this, 1747));
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_age_selection_page_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserAgeSelectFragment", "com.ss.android.ugc.aweme.compliance.protection.teenintropage.guide.ageselect.TeenNewUserAgeSelectFragment", "mobPageShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a2e, viewGroup, false);
    }
}
