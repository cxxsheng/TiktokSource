package X;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class HandlerC1221880hnD extends TransmitHandler {
    public Integer r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJI(message);
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC1221880hnD(Looper looper) {
        super(looper);
        Intrinsics.checkNotNullParameter(looper, "looper");
    }

    public final void LJI(Message msg) {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        if (i != 1) {
            if (i != 2) {
                CrashlyticsWrapper.log(6, "WindowConfigHandler", "handleMessage: unknown msg:" + msg.what);
                return;
            }
            IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
            int foldStatusV2 = iFoldCommonServiceDelegate.getFoldStatusV2();
            if (foldStatusV2 == 1) {
                iFoldCommonServiceDelegate.LIZJ();
            }
            Integer num = this.r;
            if (num != null && foldStatusV2 != num.intValue()) {
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("fold_screen_mode", new JSONObject(), "com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask", "com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask$WindowConfigHandler", "com_ss_android_ugc_aweme_pad_impl_init_FoldInitTask$WindowConfigHandler_fork_by_async_handleMessage", "(Landroid/os/Message;)V", "0");
            }
            this.r = Integer.valueOf(foldStatusV2);
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null || (window = validTopActivity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        Rect rect = new Rect(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getLeft(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getTop(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRight(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getBottom());
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LJIJJLI(validTopActivity, rect, rect);
    }
}
