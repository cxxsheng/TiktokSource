package X;

import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ED, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ED extends ExViewStub {
    public LinearLayout a;
    public final DuxTextView[] b;
    public Function1<? super CharSequence, Unit> c;
    public C05I3 d;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1ba1;
    }

    public C05ED(ViewStub viewStub) {
        super(viewStub);
        this.b = new DuxTextView[5];
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.bjf);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        C05I3 c05i3 = this.d;
        if (c05i3 != null) {
            List<String> list = c05i3.LIZ;
            if (list != null) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            C1866710yZG.LJFF("b2c_quick_button_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("button_name", strJoinToString$default)));
        }
    }
}
