package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeClickParamsGroup;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20667515nK extends C1094140eTB {
    public final JSONObject b;
    public final InterfaceC537170KvI c;

    public C20667515nK(JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI) {
        super((String) null, 3);
        this.b = jSONObject;
        this.c = interfaceC537170KvI;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SheetAction
    public final void execute(Context context, SharePackage sharePackage) {
        WebSharePackage webSharePackage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!TextUtils.isEmpty(sharePackage.getUrl()) && !TextUtils.isEmpty(sharePackage.getExtras().getString("thumb_url")) && !TextUtils.isEmpty(sharePackage.getDescription())) {
            ShareQrCodeClickParamsGroup shareQrCodeClickParamsGroup = null;
            if ((sharePackage instanceof WebSharePackage) && (webSharePackage = (WebSharePackage) sharePackage) != null) {
                if (StringsKt__StringsKt.isBlank(webSharePackage.getDescription())) {
                    SharePackage.Builder builder = webSharePackage.toBuilder();
                    builder.LIZ(webSharePackage.getTitle());
                    webSharePackage = new WebSharePackage(builder);
                }
                C20662215mT c20662215mT = new C20662215mT(null);
                c20662215mT.LIZJ = new C1090390eN8() { // from class: X.15nL
                    @Override // X.C1090390eN8
                    public final void LIZ() throws JSONException {
                        C20667515nK c20667515nK = this.LIZ;
                        JSONObject jSONObject = c20667515nK.b;
                        if (jSONObject != null) {
                            c20667515nK.getClass();
                            jSONObject.put("code", 0);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("msg", "cancel");
                            jSONObject.put("data", jSONObject2);
                            jSONObject.put("button", "qr_code");
                        }
                        C20667515nK c20667515nK2 = this.LIZ;
                        InterfaceC537170KvI interfaceC537170KvI = c20667515nK2.c;
                        if (interfaceC537170KvI != null) {
                            interfaceC537170KvI.onRawSuccess(c20667515nK2.b);
                        }
                    }

                    @Override // X.C1090390eN8
                    public final void LIZIZ(String key) throws JSONException {
                        Intrinsics.checkNotNullParameter(key, "key");
                        C20667515nK c20667515nK = this.LIZ;
                        JSONObject jSONObject = c20667515nK.b;
                        if (jSONObject != null) {
                            c20667515nK.getClass();
                            jSONObject.put("code", 1);
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("qrcode_alert_platform", key);
                            jSONObject2.put("button", "qr_code");
                            jSONObject2.put("code", 1);
                            jSONObject.put("data", jSONObject2);
                        }
                        C20667515nK c20667515nK2 = this.LIZ;
                        InterfaceC537170KvI interfaceC537170KvI = c20667515nK2.c;
                        if (interfaceC537170KvI != null) {
                            interfaceC537170KvI.onRawSuccess(c20667515nK2.b);
                        }
                    }
                };
                new QrCodeSharePlatformAction(11, webSharePackage, c20662215mT, shareQrCodeClickParamsGroup, 8).execute(context, webSharePackage);
            }
        }
    }
}
