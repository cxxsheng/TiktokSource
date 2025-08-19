package X;

import android.view.View;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.following.qa.ask.QuestionAskDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WsK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC841090WsK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ QuestionAskDialog a;
    public final /* synthetic */ View b;

    public RunnableC841090WsK(View view, QuestionAskDialog questionAskDialog) {
        this.a = questionAskDialog;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C841060WsH content = this.a.getContent();
        if (content != null) {
            content.getInputArea().getEditText().requestFocus();
            KeyboardUtils.openKeyboardImplicit(content.getInputArea().getEditText());
        }
        if (Keva.getRepo("SHOW_QA_INPUT_GUIDE").getInt("keva_qa_guide_has_shown", 0) != 1) {
            View view = this.b;
            final QuestionAskDialog questionAskDialog = this.a;
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0WsL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BasicPanelHeader panelHeader = questionAskDialog.getPanelHeader();
                    Intrinsics.checkNotNull(panelHeader, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.qa.ask.QuestionAskPanelHeader");
                    ((C841130WsO) panelHeader).LJI();
                    Keva.getRepo("SHOW_QA_INPUT_GUIDE").storeInt("keva_qa_guide_has_shown", 1);
                }
            }, 300L);
        }
    }
}
