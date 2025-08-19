package X;

import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import java.util.HashMap;

/* renamed from: X.0W4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821650W4y implements C0W5M {
    public final CommonItemView a;

    @Override // X.C0W5M
    public final void onFailed(Exception exc) {
    }

    @Override // X.C0W5M
    public final void onSuccess(PushSettings pushSettings) {
        if (this.a != null && pushSettings.LJLJLJ() == 3) {
            this.a.setChecked(false);
            this.a.setAlpha(0.66f);
        }
    }

    public C821650W4y(CommonItemView commonItemView, boolean z, HashMap<String, String> map) {
        new C0W5K();
        this.a = commonItemView;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().LLILZLL();
        commonItemView.setVisibility(8);
    }
}
