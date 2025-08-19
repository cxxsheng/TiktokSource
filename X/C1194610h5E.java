package X;

import Y.ACListenerS39S0200000_26;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0h5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194610h5E extends AbstractCachalotCard<AiCardClientDataHolder> {
    public final InterfaceC1194620h5F e;
    public C1200530hEm f;
    public C1201570hGS g;
    public final View h;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1194610h5E(CachalotContext context) {
        Object next;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Object objLIZLLL = getContext().LIZLLL(C874120YAt.class);
        Intrinsics.checkNotNull(objLIZLLL);
        Iterator<T> it = ((C874120YAt) objLIZLLL).LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC1194620h5F)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.e = (InterfaceC1194620h5F) (next instanceof InterfaceC1194620h5F ? next : null);
        View viewInflate = LayoutInflater.from(context.LIZJ).inflate(R.layout.__res_0x7f0d2f18, (ViewGroup) null);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xcs)).setText(context.LIZJ.getResources().getText(R.string.__res_0x7f117928));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xcu).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_2_res_0x7f0a9ec6).setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams.rightMargin = (int) C938603ev.LIZ(8);
        marginLayoutParams.leftMargin = (int) C938603ev.LIZ(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, marginLayoutParams);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "apply(...)");
        this.h = viewInflate;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        AiCardClientDataHolder aiCardClientDataHolder = (AiCardClientDataHolder) obj;
        if (aiCardClientDataHolder != null) {
            Context context = getContext().LIZJ;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.g = C0KIM.LIZ((FragmentActivity) context);
            Context context2 = getContext().LIZJ;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.f = C895680YyB.LIZ((FragmentActivity) context2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS39S0200000_26(this, aiCardClientDataHolder, 20));
        }
    }
}
