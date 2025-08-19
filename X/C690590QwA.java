package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.national_task_impl.monitor.CommerceMaterialService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QwA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690590QwA extends Scene {
    public static final C690650QwG c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public TextView a;
    public View b;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0QwG] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C690590QwA.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new Object() { // from class: X.0QwG
        };
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.wcp), "requireViewById(...)");
        requireViewById(R.id.yqo);
        Intrinsics.checkNotNullExpressionValue(requireViewById(R.id.mqo), "requireViewById(...)");
        View viewRequireViewById = requireViewById(R.id._1xi_res_0x7f0ab575);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById, "requireViewById(...)");
        this.a = (TextView) viewRequireViewById;
        View viewRequireViewById2 = requireViewById(R.id.mqp);
        Intrinsics.checkNotNullExpressionValue(viewRequireViewById2, "requireViewById(...)");
        this.b = viewRequireViewById2;
        CommerceMaterialService.createICommerceMaterialServicebyMonsterPlugin(false);
        View view2 = this.b;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("blackBgView");
            view2 = null;
        }
        view2.setVisibility(8);
        TextView textView = this.a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvChooseMusic");
            textView = null;
        }
        textView.setEllipsize(TextUtils.TruncateAt.END);
        throw null;
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d443c, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
