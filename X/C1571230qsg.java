package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qsg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571230qsg implements IJavaMethod {
    public final IESJsBridge a;

    public C1571230qsg(IESJsBridge iESJsBridge) {
        this.a = iESJsBridge;
    }

    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) {
        if (jsMsg != null && jsMsg.params != null) {
            jsMsg.needCallback = false;
            float scale = this.a.getWebView().getScale();
            final int i = (int) (JSONObjectProtectorUtils.getInt(jsMsg.params, "width") * scale);
            final int i2 = (int) (JSONObjectProtectorUtils.getInt(jsMsg.params, "height") * scale);
            final int i3 = (int) (JSONObjectProtectorUtils.getInt(jsMsg.params, "left") * scale);
            final int i4 = (int) (JSONObjectProtectorUtils.getInt(jsMsg.params, "top") * scale);
            final int iOptInt = jsMsg.params.optInt("format", 0);
            final String str = jsMsg.callback_id;
            IESJsBridge iESJsBridge = this.a;
            if (iESJsBridge != null && iESJsBridge.getWebView() != null) {
                Callable callable = new Callable() { // from class: X.0qsh
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1571230qsg c1571230qsg = this.a;
                        int i5 = i;
                        int i6 = i2;
                        int i7 = i3;
                        int i8 = i4;
                        c1571230qsg.getClass();
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i5, i6, Bitmap.Config.RGB_565);
                        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        canvas.translate(-i7, -i8);
                        c1571230qsg.a.getWebView().draw(canvas);
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    }
                };
                Executor executor = Task.UI_THREAD_EXECUTOR;
                Task.call(callable, executor).continueWith(new Continuation() { // from class: X.0L6L
                    @Override // bolts.Continuation
                    public final Object then(Task task) throws JSONException {
                        String str2;
                        int i5 = iOptInt;
                        String str3 = "";
                        if (task.getResult() == null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("code", 0);
                            jSONObject2.put("file_path", "");
                            return jSONObject2;
                        }
                        if (i5 != 1) {
                            if (i5 != 2) {
                                str2 = ".jpg";
                            } else {
                                str2 = ".webp";
                            }
                        } else {
                            str2 = ".png";
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(UGFileUtilsKt.getExternalStorageDirectory("/Camera/", true));
                        sb.append("share_");
                        sb.append(System.currentTimeMillis());
                        sb.append(str2);
                        String strRelease = StringBuilderCache.release(sb);
                        Bitmap bitmap = (Bitmap) task.getResult();
                        UGPermissionsCert.LIZ.getClass();
                        boolean zSaveBitmap = UGFileUtilsKt.saveBitmap(bitmap, strRelease, UGPermissionsCert.LJIJJLI);
                        ((Bitmap) task.getResult()).recycle();
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("code", zSaveBitmap ? 1 : 0);
                        if (zSaveBitmap) {
                            str3 = strRelease;
                        }
                        jSONObject3.put("file_path", str3);
                        return jSONObject3;
                    }
                }, Task.BACKGROUND_EXECUTOR).continueWith(new Continuation<JSONObject, Void>() { // from class: X.0qsi
                    @Override // bolts.Continuation
                    public final Void then(Task<JSONObject> task) throws JSONException {
                        if (task.getResult() != null) {
                            this.b.a.invokeJsCallback(str, task.getResult());
                            return null;
                        }
                        return null;
                    }
                }, executor);
            }
        }
    }
}
