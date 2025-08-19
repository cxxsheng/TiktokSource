package X;

import android.content.Context;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1566440qkx implements InterfaceC1555210qSq {
    public static CardStruct d;
    public static CardStruct e;
    public static CardStruct f;
    public static CardStruct g;
    public static int h;
    public static Aweme i;
    public static final Map<String, String> j = new LinkedHashMap();
    public final WeakReference<Context> a;
    public final C1558430qY2 b;
    public int c;

    public /* synthetic */ C1566440qkx() {
        throw null;
    }

    @Override // X.InterfaceC1555210qSq
    public final void LIZJ(IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        this.c = iesJsBridge.getWebView().hashCode();
    }

    @Override // X.InterfaceC1555210qSq
    public final void LJII(C2078507yO hashCodeWrapper) {
        Intrinsics.checkNotNullParameter(hashCodeWrapper, "hashCodeWrapper");
        this.c = hashCodeWrapper.LIZ;
    }

    @Override // X.InterfaceC1555210qSq
    public final void LJI(DMTJsBridge dmtJsBridge) {
        Intrinsics.checkNotNullParameter(dmtJsBridge, "dmtJsBridge");
        C21426618mT.LIZ("卡片", "注册jsb能力");
        dmtJsBridge.registerJavaMethod("getPageData", this);
        dmtJsBridge.registerJavaMethod("cardClick", this);
        dmtJsBridge.registerJavaMethod("cardStatus", this);
        dmtJsBridge.registerJavaMethod("closeCardDialog", this);
        dmtJsBridge.registerJavaMethod("openHalfScreenForm", this);
        dmtJsBridge.registerJavaMethod("callNativePhone", this);
        dmtJsBridge.registerJavaMethod("download_click", this);
        dmtJsBridge.registerJavaMethod("setCard", this);
        dmtJsBridge.registerJavaMethod("closeAdModal", this);
        dmtJsBridge.registerJavaMethod("modalInteractionURL", this);
        dmtJsBridge.registerJavaMethod("showModalPage", this);
        dmtJsBridge.registerJavaMethod("setModalSize", this);
        dmtJsBridge.registerJavaMethod("cardInteriorShow", this);
        dmtJsBridge.registerJavaMethod("getLiveRoomInfo", this);
        dmtJsBridge.registerJavaMethod("dontCloseMaskOnResume", this);
        dmtJsBridge.registerJavaMethod("getFeedRoomInfo", this);
        this.c = dmtJsBridge.getWebView().hashCode();
    }

    public C1566440qkx(WeakReference<Context> contextRef, C1558430qY2 c1558430qY2) {
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        this.a = contextRef;
        this.b = c1558430qY2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0190  */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(com.bytedance.ies.web.jsbridge.JsMsg r18, org.json.JSONObject r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1566440qkx.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
    }
}
