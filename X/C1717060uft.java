package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717060uft extends AbstractC1722200uoB {
    public AbstractC1707310uQA LIZIZ;
    public final C1708860uSf LIZJ;
    public Message LIZLLL;

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 59;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJ() {
        return 0;
    }

    @Override // X.AbstractC1722200uoB
    public final int LJFF() {
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1717060uft(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = new C1708860uSf();
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Message message;
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC1707310uQA abstractC1707310uQA = this.LIZIZ;
        if (abstractC1707310uQA == null || (message = this.LIZLLL) == null) {
            return false;
        }
        C1708860uSf c1708860uSf = this.LIZJ;
        SessionInfo sessionInfo = this.LIZ.LIZ;
        c1708860uSf.getClass();
        C1708860uSf.LIZIZ(abstractC1707310uQA, sessionInfo, "click_action_bar", message);
        return true;
    }
}
