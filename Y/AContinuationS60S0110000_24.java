package Y;

import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.share.socialpanel.adapter.AdFeedbackViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;

/* loaded from: classes18.dex */
public class AContinuationS60S0110000_24 implements Continuation {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS60S0110000_24 aContinuationS60S0110000_24, Task task) {
        if (task != null && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            OptionsDialogV2 optionsDialogV2 = (OptionsDialogV2) aContinuationS60S0110000_24.l0;
            Aweme aweme = optionsDialogV2.aweme;
            if (aweme != null) {
                aweme.hasSubmitAdFeedback = true;
            }
            if (!aContinuationS60S0110000_24.z1) {
                EventBusWrapper.post(new DeleteAwemeEvent(aweme, optionsDialogV2.enterFrom, "OptionsDialogV2.submit"));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS60S0110000_24 aContinuationS60S0110000_24, Task task) {
        String str;
        if (task != null && !TextUtils.isEmpty((CharSequence) task.getResult())) {
            AdFeedbackViewHolder adFeedbackViewHolder = (AdFeedbackViewHolder) aContinuationS60S0110000_24.l0;
            Aweme aweme = adFeedbackViewHolder.a;
            if (aweme != null) {
                aweme.hasSubmitAdFeedback = true;
            }
            if (!aContinuationS60S0110000_24.z1) {
                ActionsManager actionsManager = adFeedbackViewHolder.b;
                if (actionsManager == null || (str = actionsManager.c) == null) {
                    str = "";
                }
                EventBusWrapper.post(new DeleteAwemeEvent(aweme, str, "SocialActionsPanelContentAdapter.submit"));
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS60S0110000_24(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
