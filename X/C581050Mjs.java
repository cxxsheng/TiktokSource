package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581050Mjs extends ExViewStub {
    public final Context a;
    public DuxTextView b;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1a74;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.k_x_res_0x7f0a4ca6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C581050Mjs(ViewStub viewStub, Context context) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
