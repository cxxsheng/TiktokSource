package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0LLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545590LLe implements VideoShareToDailyListener {
    public final /* synthetic */ ShareToDailyChannel LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ Ref.LongRef LIZLLL;

    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
    public final void onStart() {
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
    public final void onAnyFail() {
        ShareToDailyChannel shareToDailyChannel = this.LIZ;
        QmiHandler.removeCallbacks2(shareToDailyChannel.f, shareToDailyChannel.g);
        ShareToDailyChannel shareToDailyChannel2 = this.LIZ;
        DoubleBallLoadingDialog doubleBallLoadingDialog = shareToDailyChannel2.c;
        if (doubleBallLoadingDialog != null) {
            shareToDailyChannel2.LIZ(doubleBallLoadingDialog);
        }
        DmtToast.makeNeutralToast(this.LIZIZ, "出错了，请稍后再试").show();
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
    public final boolean onAllReady() {
        ShareToDailyChannel shareToDailyChannel = this.LIZ;
        QmiHandler.removeCallbacks2(shareToDailyChannel.f, shareToDailyChannel.g);
        ShareToDailyChannel shareToDailyChannel2 = this.LIZ;
        DoubleBallLoadingDialog doubleBallLoadingDialog = shareToDailyChannel2.c;
        if (doubleBallLoadingDialog != null) {
            shareToDailyChannel2.LIZ(doubleBallLoadingDialog);
        }
        Function0<Unit> function0 = this.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        return this.LIZ.e.get();
    }

    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
    public final void onProgress(final int i) {
        final DoubleBallLoadingDialog doubleBallLoadingDialog = this.LIZ.c;
        if (doubleBallLoadingDialog != null) {
            Ref.LongRef longRef = this.LIZLLL;
            Context context = this.LIZIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - longRef.element > 100) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                TimonTransmit.android_app_Activity_runOnUiThread((Activity) context, new Runnable() { // from class: X.0LLf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        doubleBallLoadingDialog.setProgress(i);
                    }
                });
                longRef.element = jCurrentTimeMillis;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBeforeCompose(java.lang.Object r40) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C545590LLe.onBeforeCompose(java.lang.Object):void");
    }

    public C545590LLe(ShareToDailyChannel shareToDailyChannel, Context context, Function0<Unit> function0, Ref.LongRef longRef) {
        this.LIZ = shareToDailyChannel;
        this.LIZIZ = context;
        this.LIZJ = function0;
        this.LIZLLL = longRef;
    }
}
