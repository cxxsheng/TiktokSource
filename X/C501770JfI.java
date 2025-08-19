package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.services.comment.IProgressLoading;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.0JfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501770JfI implements IProgressLoading {
    public InterfaceC679930Qey LIZ;

    @Override // com.ss.android.ugc.aweme.services.comment.IProgressLoading
    public final void hide() {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(topActivity, new Runnable() { // from class: X.0JfJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC679930Qey interfaceC679930Qey = this.a.LIZ;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.services.comment.IProgressLoading
    public final void show() {
        final Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(topActivity, new Runnable() { // from class: X.0JfH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C501770JfI c501770JfI = this.a;
                    Activity activity = topActivity;
                    CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
                    creativeStyleProgressBuilder.LIZ.LIZJ = "正在处理中";
                    InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activity, 1302, creativeStyleProgressBuilder);
                    interfaceC679930QeyLIZ.show();
                    c501770JfI.LIZ = interfaceC679930QeyLIZ;
                }
            });
        }
    }
}
