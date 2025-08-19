package Y;

import X.C0VMG;
import X.C1054680dRX;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* loaded from: classes18.dex */
public class ACListenerS74S1100000_24 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS74S1100000_24(Context context, int i) {
        this.$t = i;
        this.l1 = context;
        this.s0 = UGCMonitor.EVENT_COMMENT;
    }

    public ACListenerS74S1100000_24(CommentRoot commentRoot, String str, int i) {
        this.$t = i;
        this.l1 = commentRoot;
        this.s0 = str;
    }

    public static final void onClick$1(ACListenerS74S1100000_24 aCListenerS74S1100000_24, DialogInterface dialogInterface, int i) {
        C1054680dRX.LIZLLL((CommentRoot) aCListenerS74S1100000_24.l1, aCListenerS74S1100000_24.s0, "risk_comment_user", FetchV3Method.METHOD_GET);
    }

    public static final void onClick$0(ACListenerS74S1100000_24 aCListenerS74S1100000_24, DialogInterface dialogInterface, int i) {
        Context context = (Context) aCListenerS74S1100000_24.l1;
        String str = aCListenerS74S1100000_24.s0;
        if (context != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_bundling_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.bindmobile.legacy.BindUtils", "com.ss.android.ugc.aweme.account.business.bindmobile.legacy.BindUtils", "toBindActivity", "(Landroid/content/Context;Ljava/lang/String;)V", ProfileManager.VERSION);
            ((C0VMG) AccountProxyService.bindService()).LIZIZ((Activity) context, str, null, null);
        }
    }
}
