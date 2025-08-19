package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationAdapter;
import com.ss.android.ugc.aweme.profile.model.SelectedLocationViewModel;
import com.ss.android.ugc.aweme.profile.util.RegionLevel;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0kBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314060kBt extends LinearLayout implements InterfaceC1323730kRU {
    public final RecyclerView a;
    public final ImageView b;
    public final Lazy c;
    public C05HF d;
    public String e;
    public final Lazy f;

    @Override // X.InterfaceC1323730kRU
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC1323730kRU
    public final void onDismiss() {
    }

    @Override // X.InterfaceC1323730kRU
    public final void onLoading() {
    }

    private final ProfileGuideFillFlowLocationAdapter getMAdapter() {
        return (ProfileGuideFillFlowLocationAdapter) this.c.getValue();
    }

    private final SelectedLocationViewModel getMSelectedLocationViewModel() {
        return (SelectedLocationViewModel) this.f.getValue();
    }

    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, new ACListenerS40S0100000_2(this, 3487));
        RecyclerView recyclerView = this.a;
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(getMAdapter());
    }

    public void setCallback(C05HF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = callback;
    }

    public final void setTrace(String trace) {
        Intrinsics.checkNotNullParameter(trace, "trace");
        this.e = trace;
        ProfileGuideFillFlowLocationAdapter mAdapter = getMAdapter();
        if (mAdapter != null) {
            mAdapter.b = trace;
            mAdapter.e = mAdapter.LLLLIL();
            mAdapter.notifyDataSetChanged();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.loc2.v.ProfileGuideFillFlowLocationSubView", "com_ss_android_ugc_aweme_profile_guide_flow_location_view_ProfileGuideFillFlowLocationSubView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1314060kBt(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ad5, this, true);
        setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f084ee3));
        setOrientation(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.f3e);
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.anp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS553S0200000_28(context, this, 70));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS859S0100000_28(context, 591));
    }

    public final void LIZJ(int i, int i2, String str, String str2, boolean z) {
        SelectedLocationViewModel mSelectedLocationViewModel;
        MutableLiveData<ArrayList<RegionLevel>> mutableLiveDataYk1;
        ArrayList<RegionLevel> value;
        RegionLevel regionLevel;
        MutableLiveData<ArrayList<RegionLevel>> mutableLiveDataYk12;
        ArrayList<RegionLevel> value2;
        RegionLevel regionLevel2;
        SelectedLocationViewModel mSelectedLocationViewModel2 = getMSelectedLocationViewModel();
        if (mSelectedLocationViewModel2 != null && (mutableLiveDataYk12 = mSelectedLocationViewModel2.Yk1()) != null && (value2 = mutableLiveDataYk12.getValue()) != null && (regionLevel2 = value2.get(i2)) != null) {
            regionLevel2.setValue(str, str2);
        }
        String str3 = this.e;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str3);
        if (!StringsKt__StringsKt.isBlank(str3)) {
            str4 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        sb.append(str4);
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (!z && (mSelectedLocationViewModel = getMSelectedLocationViewModel()) != null && (mutableLiveDataYk1 = mSelectedLocationViewModel.Yk1()) != null && (value = mutableLiveDataYk1.getValue()) != null && (regionLevel = value.get(i2 + 1)) != null) {
            regionLevel.setValue("$", "$");
        }
        C05HF c05hf = this.d;
        if (c05hf != null) {
            c05hf.onClickRegion(strRelease, z);
        }
    }
}
