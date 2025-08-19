package X;

import Y.ACListenerS7S0300000_6;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.FitModelItem;
import com.ss.android.ugc.exview.ExTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290420BJt extends RecyclerView.ViewHolder {
    public final ExTextView a;
    public FitModelItem b;
    public int c;
    public int d;

    public final void h2(boolean z) {
        String str;
        ExTextView exTextView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        if (z) {
            str = "已选中, ";
        } else {
            str = "未选中, ";
        }
        sb.append(str);
        sb.append((Object) this.a.getText());
        C1435805cv.LIZJ(exTextView, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C290420BJt(View itemView, Function2<? super Integer, ? super FitModelItem, Unit> callback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d_0_res_0x7f0a2066);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.c = -1;
        this.d = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS7S0300000_6(this, itemView, callback, 36));
    }
}
