package X;

import Y.ACListenerS33S0200000_20;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.dux.filter.DuxFilter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.model.FollowingListFilter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WEY, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WEY extends RecyclerView.ViewHolder implements InterfaceC824010WEa {
    public final C0WEV a;
    public final LiveData<Integer> b;
    public final LifecycleOwner c;
    public final DuxFilter d;
    public FollowingListFilter e;

    public final void h2(boolean z) {
        int i;
        this.d.setSelected(z);
        DuxFilter duxFilter = this.d;
        Context context = this.itemView.getContext();
        if (z) {
            i = R.color.TextPrimary;
        } else {
            i = R.color.__res_0x7f060198;
        }
        duxFilter.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i));
        ViewExtensionFunctionsKt.setBold(this.d, z, false);
    }

    @Override // X.InterfaceC824010WEa
    public final void i1(int i, FollowingListFilter data) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind() called with: position = ");
        sb.append(i);
        Log.d("FollowingListFilterVH", StringBuilderCache.release(sb));
        this.e = data;
        String name = data.getName();
        if (name == null) {
            name = "";
        }
        this.d.setText(name);
        Integer value = this.b.getValue();
        FollowingListFilter followingListFilter = this.e;
        if (followingListFilter != null) {
            numValueOf = Integer.valueOf(followingListFilter.getFilterType());
        } else {
            numValueOf = null;
        }
        h2(Intrinsics.areEqual(value, numValueOf));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS33S0200000_20(data, this, 57));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WEY(View view, C0WEV listener, MutableLiveData curFilterType, LifecycleOwner lifecycleOwner) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(curFilterType, "curFilterType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = listener;
        this.b = curFilterType;
        this.c = lifecycleOwner;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (DuxFilter) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        curFilterType.observe(lifecycleOwner, new C03LN(new ALambdaS904S0100000_20(this, 212)));
    }
}
