package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l79, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349560l79 extends BaseCommonJavaMethod {
    public static final String a = C1349560l79.class.getSimpleName();

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1349560l79() {
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1349560l79(DMTJsBridge dMTJsBridge) {
        IESJsBridge iesJsBridge;
        if (dMTJsBridge != null) {
            iesJsBridge = dMTJsBridge.getIesJsBridge();
        } else {
            iesJsBridge = null;
        }
        super(iesJsBridge);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onFollowStatusChanged(FollowStatus event) throws JSONException {
        String userId;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getFollowFrom() == hashCode() || (userId = event.getUserId()) == null) {
            return;
        }
        int i = 1;
        if (event.getFollowStatus() != 1) {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", userId);
        jSONObject.put("follow_stat", i);
        sendEvent("H5_userFollowStatusChange", jSONObject, 3);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        int i;
        if (jSONObject == null) {
            if (iReturn != null) {
                iReturn.onFailed(-1, "get param fail");
                return;
            }
            return;
        }
        String strOptString = jSONObject.optString("user_id", "");
        int iOptInt = jSONObject.optInt("follow_stat", -1);
        Intrinsics.checkNotNull(strOptString);
        int i2 = 0;
        if (strOptString.length() != 0 && iOptInt != -1) {
            IUserService iUserService = C556160Lkp.LIZ;
            if (iOptInt == 1) {
                i = 1;
            } else {
                i = 0;
            }
            FollowStatus followStatus = new FollowStatus(strOptString, i);
            followStatus.setFollowFrom(followStatus.hashCode());
            iUserService.LJJII(followStatus);
            if (iOptInt == 1) {
                i2 = 1;
            }
            User user = new User();
            user.setUid(strOptString);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(a);
            sb.append('_');
            sb.append(hashCode());
            StringBuilderCache.release(sb);
            iUserService.LJJJLZIJ(i2, user);
            if (iReturn != null) {
                iReturn.onSuccess(null);
                return;
            }
            return;
        }
        if (iReturn != null) {
            iReturn.onFailed(-1, "param illegal");
        }
    }
}
