package X;

import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0n8F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427120n8F implements IJavaMethod {
    public final WeakReference<Context> a;
    public TokenCert b = TokenCert.with("bpea-clipboardmethod_clipboard");

    public C1427120n8F(WeakReference<Context> weakReference) {
        this.a = weakReference;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws Throwable {
        final String strOptString;
        String strOptString2;
        String strOptString3;
        final boolean zOptBoolean;
        JSONObject jSONObject2 = jsMsg.params;
        JSONObject jSONObjectOptJSONObject = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString(MiPushMessage.KEY_CONTENT);
        } else {
            strOptString = null;
        }
        JSONObject jSONObject3 = jsMsg.params;
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString("type");
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObject4 = jsMsg.params;
        if (jSONObject4 != null) {
            strOptString3 = jSONObject4.optString("token");
        } else {
            strOptString3 = null;
        }
        JSONObject jSONObject5 = jsMsg.params;
        int i = 0;
        if (jSONObject5 != null) {
            zOptBoolean = jSONObject5.optBoolean("markLocalCommand");
        } else {
            zOptBoolean = false;
        }
        if (strOptString3 != null && !strOptString3.isEmpty()) {
            this.b = TokenCert.with(strOptString3);
        }
        if ("live_room".equals(strOptString2)) {
            JSONObject jSONObject6 = jsMsg.params;
            if (jSONObject6 != null) {
                jSONObjectOptJSONObject = jSONObject6.optJSONObject("url_extra");
            }
            HashMap map = new HashMap();
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObjectOptJSONObject.get(next);
                    if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
                        map.put(next, String.valueOf(obj));
                    }
                }
            }
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null && currentRoom.getShareUrl() != null) {
                Uri.Builder builderBuildUpon = Uri.parse(currentRoom.getShareUrl()).buildUpon();
                for (Map.Entry entry : map.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                builderBuildUpon.appendQueryParameter("share_ht_uid", ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
                ((ILiveMiddlewareShareService) ServiceManager.getService(ILiveMiddlewareShareService.class)).getShortUrl(builderBuildUpon.toString()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1427140n8H>() { // from class: X.0n8G
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        ALogger.e("ClipboardMethod", th);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x001a A[Catch: Exception -> 0x0043, TryCatch #0 {Exception -> 0x0043, blocks: (B:4:0x0014, B:7:0x0021, B:9:0x0031, B:10:0x003c, B:6:0x001a), top: B:15:0x0014 }] */
                    @Override // io.reactivex.SingleObserver
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(X.C1427140n8H r7) {
                        /*
                            r6 = this;
                            X.0n8H r7 = (X.C1427140n8H) r7
                            X.0n8F r5 = r6.c
                            java.lang.ref.WeakReference<android.content.Context> r0 = r5.a
                            java.lang.Object r4 = r0.get()
                            android.content.Context r4 = (android.content.Context) r4
                            java.lang.String r3 = r7.LIZIZ
                            java.lang.String r1 = r2
                            boolean r2 = r3
                            if (r1 == 0) goto L1a
                            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> L43
                            if (r0 == 0) goto L21
                        L1a:
                            r0 = 2131858491(0x7f11943b, float:1.9350772E38)
                            java.lang.String r1 = r4.getString(r0)     // Catch: java.lang.Exception -> L43
                        L21:
                            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L43
                            r0.<init>()     // Catch: java.lang.Exception -> L43
                            java.lang.String r1 = O.O.C(r1, r3)     // Catch: java.lang.Exception -> L43
                            com.bytedance.bpea.cert.token.TokenCert r0 = r5.b     // Catch: java.lang.Exception -> L43
                            com.bytedance.android.live.core.utils.ClipPrimaryUtil.setPrimaryText(r1, r0)     // Catch: java.lang.Exception -> L43
                            if (r2 == 0) goto L3c
                            java.lang.Class<com.bytedance.android.livehostapi.platform.IMiddlewareHostAction> r0 = com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.class
                            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)     // Catch: java.lang.Exception -> L43
                            com.bytedance.android.livehostapi.platform.IMiddlewareHostAction r0 = (com.bytedance.android.livehostapi.platform.IMiddlewareHostAction) r0     // Catch: java.lang.Exception -> L43
                            r0.markLocalCommand(r4, r1)     // Catch: java.lang.Exception -> L43
                        L3c:
                            r0 = 2131857005(0x7f118e6d, float:1.9347758E38)
                            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)     // Catch: java.lang.Exception -> L43
                            return
                        L43:
                            r4 = move-exception
                            java.lang.String r3 = "c.b.a.li.j.met1.ClipboardMethod"
                            java.lang.String r2 = "doCopyLink"
                            java.lang.String r1 = "java/lang/Exception"
                            java.lang.String r0 = "1"
                            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1427130n8G.onSuccess(java.lang.Object):void");
                    }
                });
                return;
            }
            return;
        }
        Context context = this.a.get();
        if (context != null) {
            try {
                TokenCert tokenCert = this.b;
                if (strOptString != null) {
                    try {
                        C0W7F.LIZIZ(ClipData.newPlainText("", strOptString), tokenCert);
                    } catch (BPEAException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.bp.cli11", "sete", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                        throw e;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.bp.cli11", "sete", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("ClipboardCompat", th);
                    }
                }
                if (zOptBoolean) {
                    ((IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class)).markLocalCommand(context, strOptString);
                }
                i = 1;
            } catch (BPEAException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.j.met1.ClipboardMethod", "cal", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                ALogger.e("ClipboardMethod", e2);
            }
        }
        jSONObject.put("code", i);
    }
}
