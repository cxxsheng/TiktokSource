package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform.api.model.ThirdShareParams;
import com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0LHS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LHS {
    public static final /* synthetic */ int LJFF = 0;
    public final C0LHN LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public IMShareHandler LJ;

    @Subscribe
    public final void getResponseFromIm(C0LHU event) throws JSONException {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        Context validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            validTopActivity = AppContextManager.INSTANCE.getApplicationContext();
        }
        int i2 = event.LIZ;
        if (i2 == 1) {
            i = 20000;
        } else {
            i = 20013;
        }
        if (i2 != 1) {
            str = "Sharing canceled";
        } else {
            str = "Success";
        }
        C0LI7 c0li7 = this.LIZ.openExtraData;
        if (c0li7 != null) {
            c0li7.LIZ("douyin_call_other_back");
        }
        ArrayList<C0LI8> arrayList = C0LI6.LIZ;
        C0LI6.LIZ(this.LIZ.openExtraData, i, str);
        int i3 = event.LIZ;
        if (i3 != -1) {
            if (i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    return;
                }
                IMShareHandler iMShareHandler = this.LJ;
                if (iMShareHandler != null) {
                    iMShareHandler.LJII(20000, "Success");
                }
                new ShareCallbackMob(this.LIZ, this.LIZJ, this.LIZIZ, this.LIZLLL).LIZ(ShareCallbackMob.ShareResult.PUBLISH_SUCCESS, 20000, null, null, false, 1);
                return;
            }
            ALog.i("OpenPlatform_SHARE_IMRespHelper", "cancel im share");
            IMShareHandler iMShareHandler2 = this.LJ;
            if (iMShareHandler2 != null) {
                iMShareHandler2.LJII(20000, "Success");
            }
            Intrinsics.checkNotNull(validTopActivity);
            LIZ(validTopActivity, 20000, "Success", 1, event.LIZIZ);
            return;
        }
        ALog.i("OpenPlatform_SHARE_IMRespHelper", "cancel im share");
        IMShareHandler iMShareHandler3 = this.LJ;
        if (iMShareHandler3 != null) {
            iMShareHandler3.LJII(20013, "Sharing canceled");
        }
        Intrinsics.checkNotNull(validTopActivity);
        LIZ(validTopActivity, 20013, "Sharing canceled", 1, event.LIZIZ);
    }

    public C0LHS(C0LHN request, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.content.Context r23, X.C0LHN r24, X.C0LHP r25, int r26) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0LHS.LIZIZ(android.content.Context, X.0LHN, X.0LHP, int):void");
    }

    public final void LIZ(Context cxt, int i, String errorMsg, int i2, ThirdShareParams thirdShareParams) {
        String extraMsg;
        Intrinsics.checkNotNullParameter(cxt, "cxt");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        if (thirdShareParams != null) {
            extraMsg = thirdShareParams.getExtraMsg();
        } else {
            extraMsg = null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(errorMsg);
        if (!TextUtils.isEmpty(extraMsg)) {
            sb.append(" extra_msg=");
            sb.append(extraMsg);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0LHP c0lhp = new C0LHP();
        c0lhp.errorCode = i;
        c0lhp.errorMsg = string;
        C0LHN c0lhn = this.LIZ;
        c0lhp.LIZ = c0lhn.LJFF;
        LIZIZ(cxt, c0lhn, c0lhp, i2);
    }
}
