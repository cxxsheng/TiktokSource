package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS26S0200000_13;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M0E, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0E extends QPresenter {
    public final IDetailFeedContext<FeedParam> a;

    public C0M0E(IDetailFeedContext<FeedParam> iDetailFeedContext) {
        this.a = iDetailFeedContext;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        FeedParam feedParamLJJIL;
        HashMap<String, String> map;
        View viewViewNullable = getQuery().find(R.id.h9y).viewNullable();
        if (viewViewNullable != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable, new ACListenerS16S0200000_2(viewViewNullable, this, 305));
        }
        if (!C19362310iI.LIZIZ.LJIIIIZZ()) {
            getQuery().find(R.id.h9y).visibility(8);
        }
        View viewViewNullable2 = getQuery().find(R.id.h_e).viewNullable();
        if (viewViewNullable2 != null) {
            IDetailFeedContext<FeedParam> iDetailFeedContext = this.a;
            String str = null;
            if (iDetailFeedContext != null && (feedParamLJJIL = iDetailFeedContext.LJJIL()) != null && (map = feedParamLJJIL.extra) != null) {
                str = map.get("show_camera");
            }
            if (!Intrinsics.areEqual(str, "0") && ABManager.getInstance().getIntValue(true, "merged_story_detail_use_camera", 31744, 1) == 1) {
                viewViewNullable2.setVisibility(0);
                ViewExtensionFunctionsKt.onDebounceClick(500L, viewViewNullable2, new ALambdaS913S0100000_29(this, 82));
            } else {
                viewViewNullable2.setVisibility(8);
            }
        }
        View viewViewNullable3 = getQuery().find(R.id.asb).viewNullable();
        if (viewViewNullable3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewViewNullable3, new ACListenerS26S0200000_13(viewViewNullable3, this, 8));
        }
    }
}
