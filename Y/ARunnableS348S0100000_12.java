package Y;

import X.C1723450uqC;
import X.C1754270vdu;
import X.C533500KpN;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class ARunnableS348S0100000_12 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$2(ARunnableS348S0100000_12 aRunnableS348S0100000_12) {
        ((AvatarPresenter) aRunnableS348S0100000_12.l0).lambda$uploadAvatar$1();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS348S0100000_12 aRunnableS348S0100000_12) {
        C533500KpN.LIZIZ.observeForever((Observer) aRunnableS348S0100000_12.l0);
    }

    public static final void run$1(ARunnableS348S0100000_12 aRunnableS348S0100000_12) {
        C533500KpN.LIZIZ.removeObserver((Observer) aRunnableS348S0100000_12.l0);
    }

    public static final void run$3(ARunnableS348S0100000_12 aRunnableS348S0100000_12) {
        DmtToast.makeNeutralToast(((PublishVideoJumpActivity) aRunnableS348S0100000_12.l0).getApplicationContext(), R.string.__res_0x7f1188ca).show();
    }

    public static final void run$4(ARunnableS348S0100000_12 aRunnableS348S0100000_12) {
        BaseContent baseContentLJLIL;
        for (final Message message : (List) aRunnableS348S0100000_12.l0) {
            if (message != null && !message.isSelf() && message.getMsgType() == 7 && (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && baseContentLJLIL.getType() == 770) {
                C1723450uqC.LIZ().LJIIIIZZ(message.getConversationId(), new IRequestListener<Conversation>() { // from class: X.0KnJ
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Map<String, String> map;
                        Conversation conversation2 = conversation;
                        if (conversation2 == null || (map = conversation2.getLocalExt()) == null) {
                            map = new HashMap<>();
                        }
                        map.put("commercialize.personal_info_count", "3");
                        String conversationId = message.getConversationId();
                        if (!TextUtils.isEmpty(conversationId)) {
                            C1754620veT.LIZ(conversationId).LJJ(map, null);
                        }
                    }
                });
            }
        }
    }

    public ARunnableS348S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
