package X;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0woS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799250woS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final BdpAppContext bdpAppContext, final C1799160woJ c1799160woJ, final JSONObject shareJson) {
        Intrinsics.checkNotNullParameter(shareJson, "shareJson");
        if (bdpAppContext == null) {
            if (c1799160woJ != null) {
                c1799160woJ.onFail(-1, "context is null");
            }
        } else {
            final JSONObject jSONObjectOptJSONObject = shareJson.optJSONObject(MiPushMessage.KEY_EXTRA);
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0wob
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!jSONObjectOptJSONObject.isNull("withVideoId") && jSONObjectOptJSONObject.optBoolean("withVideoId")) {
                        final BdpAppContext bdpAppContext2 = bdpAppContext;
                        final JSONObject jSONObject = jSONObjectOptJSONObject;
                        final JSONObject jSONObject2 = shareJson;
                        final InterfaceC1805750wyw interfaceC1805750wyw = c1799160woJ;
                        C2228691C4q.LIZ(bdpAppContext2, new InterfaceC494580JKz() { // from class: X.0woc
                            @Override // X.InterfaceC494580JKz
                            public final void LIZ(String videoID) throws JSONException {
                                Intrinsics.checkNotNullParameter(videoID, "videoID");
                                if (!TextUtils.isEmpty(videoID)) {
                                    jSONObject.putOpt("alias_id", videoID);
                                }
                                jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                                BdpThreadUtil.runOnWorkThread(new RunnableC1805730wyu(bdpAppContext2, interfaceC1805750wyw, jSONObject2));
                            }
                        }, jSONObject.optString("videoTag"));
                        return;
                    }
                    BdpThreadUtil.runOnWorkThread(new RunnableC1805730wyu(bdpAppContext, c1799160woJ, shareJson));
                }
            });
        }
    }
}
