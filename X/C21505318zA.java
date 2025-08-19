package X;

import Y.ACListenerS41S0300000_44;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.mannor_data.model.styletemplatemodel.KVModel;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18zA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21505318zA implements InterfaceC877700YOn {
    public final C21505818zF LIZ;
    public final List<KVModel> LIZIZ;
    public final String LIZJ;
    public final Context LIZLLL;
    public LinearLayout LJ;

    @Override // X.InterfaceC877700YOn
    public final View realView() {
        if (this.LIZLLL == null) {
            return null;
        }
        LinearLayout linearLayout = this.LJ;
        if (linearLayout != null) {
            return linearLayout;
        }
        LinearLayout linearLayout2 = new LinearLayout(this.LIZLLL);
        this.LJ = linearLayout2;
        linearLayout2.setOrientation(1);
        LinearLayout linearLayout3 = this.LJ;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
            List<KVModel> list = this.LIZIZ;
            if (list != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    KVModel kVModel = (KVModel) obj;
                    TextView textView = new TextView(this.LIZLLL);
                    Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0844db);
                    if (drawable != null) {
                        drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                    }
                    textView.setCompoundDrawables(drawable, null, null, null);
                    textView.setCompoundDrawablePadding((int) UIUtils.dip2Px(textView.getContext(), 5.0f));
                    textView.setPadding(0, (int) UIUtils.dip2Px(textView.getContext(), 6.0f), 0, 0);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f06020b));
                    textView.setTextSize(13.0f);
                    textView.setText(kVModel.getValue());
                    textView.setSingleLine(true);
                    textView.setEllipsize(TextUtils.TruncateAt.END);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0300000_44(textView, this, textView, 5));
                    linearLayout3.addView(textView);
                    i = i2;
                }
            }
        }
        return this.LJ;
    }

    @Override // X.InterfaceC877700YOn
    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual(eventName, "mannor.onViewShow")) {
            C21503518ys c21503518ys = C21503518ys.LIZ;
            C21505818zF c21505818zF = this.LIZ;
            View viewRealView = realView();
            String str = this.LIZJ;
            JSONObject jSONObject = new JSONObject();
            c21503518ys.getClass();
            C21503518ys.LIZJ(c21505818zF, viewRealView, str, "card", "show", jSONObject);
        }
    }

    public C21505318zA(C21505818zF mannorContextHolder, List<KVModel> list, String type) {
        Intrinsics.checkNotNullParameter(mannorContextHolder, "mannorContextHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = mannorContextHolder;
        this.LIZIZ = list;
        this.LIZJ = type;
        this.LIZLLL = mannorContextHolder.LIZ;
    }
}
