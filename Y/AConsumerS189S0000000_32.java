package Y;

import X.C1576360r0x;
import X.C1636640saB;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveToolbarWidget;
import com.bytedance.android.livesdk.gift.guide.GiftGuideDialog;
import com.bytedance.android.livesdk.interactivity.api.comment.data.IntercomChangeSyncData;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;

/* loaded from: classes27.dex */
public class AConsumerS189S0000000_32 implements Consumer {
    public final int $t;

    public static final void accept$0(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        ALogger.e("LiveToolbarWidget", "ToolbarAndCommentShowCtrlManager onTotalWidgetReady timeout");
    }

    public static final void accept$1(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        LiveToolbarWidget.lambda$registerButtonDisableEvent$9((Throwable) obj);
    }

    public static final void accept$2(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        LiveToolbarWidget.lambda$registerButtonDisableEvent$11((Throwable) obj);
    }

    public static final void accept$9(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        GiftGuideDialog.lambda$sendGift$7((Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
            case 4:
                ALogger.e("CommentWidget", "send fast emoji failed");
                break;
            case 5:
                ALogger.e("CommentWidget", "ToolbarAndCommentShowCtrlManager onTotalWidgetReady timeout");
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                TextMessageWidget.b1;
                break;
            case 9:
                accept$9(this, obj);
                break;
        }
    }

    public AConsumerS189S0000000_32(int i) {
        this.$t = i;
    }

    public static final void accept$3(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        if (((IntercomChangeSyncData) obj).isInIntercom()) {
            C1576360r0x.LJ();
        } else {
            C1576360r0x.LIZLLL();
        }
    }

    public static final void accept$6(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInteractConfigExist: error：");
        sb.append(((Throwable) obj).getMessage());
        C1636640saB.LIZ(StringBuilderCache.release(sb));
    }

    public static final void accept$7(AConsumerS189S0000000_32 aConsumerS189S0000000_32, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInteractConfigExist: error：");
        sb.append(((Throwable) obj).getMessage());
        C1636640saB.LIZ(StringBuilderCache.release(sb));
    }
}
