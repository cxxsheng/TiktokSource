package X;

import Y.ACListenerS6S0300000_4;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.smartassistant.SmartAssistantCombinedLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713220uZh extends AbstractC1713240uZj {
    public final InputApi d;
    public final SessionInfo e;
    public RecommendQuickReply f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1713220uZh(View itemView, SmartAssistantCombinedLogic logic, InputApi inputApi, SessionInfo sessionInfo) {
        super(itemView, logic);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(logic, "logic");
        Intrinsics.checkNotNullParameter(inputApi, "inputApi");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.d = inputApi;
        this.e = sessionInfo;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS6S0300000_4(itemView, this, logic, 38));
        C1720800ulv.LIZIZ(itemView);
    }
}
