package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1065, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1065 extends C106T<String, AnonymousClass1065>.a {
    public final DmtTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1065(AnonymousClass1066 anonymousClass1066, View itemView) {
        super(anonymousClass1066, itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_name);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_delete), new ACListenerS16S0200000_2(anonymousClass1066, this, 1257));
    }
}
