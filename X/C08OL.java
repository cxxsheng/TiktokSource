package X;

import Y.ACListenerS18S0200000_4;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.model.BdpPoiInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.08OL, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08OL extends RecyclerView.ViewHolder {
    public BdpPoiInfo a;
    public final /* synthetic */ C08OM b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08OL(C08OM c08om, ViewGroup parent) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2579, parent, false));
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.b = c08om;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS18S0200000_4(c08om, this, 379));
    }

    public static SpannableStringBuilder h2(String str, String str2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        while (iIndexOf$default >= 0 && !TextUtils.isEmpty(str2)) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-12809985), iIndexOf$default, str2.length() + iIndexOf$default, 18);
            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, str2, iIndexOf$default + 1, false, 4, (Object) null);
        }
        return spannableStringBuilder;
    }
}
