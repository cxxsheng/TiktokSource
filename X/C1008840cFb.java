package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullFeedExtensionsFactory;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008840cFb extends C1004270c8E {
    public FullFeedExtensionsFactory h;
    public boolean i;

    public static void LJJJLZIJ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, applicationContext, applicationContext.getText(R.string.__res_0x7f113a0a), null, null, 0, false, null, false, 252, null);
        if (iDuxToastOperationMakeShowSystemToast$default != null) {
            iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
        }
    }

    @Override // X.C1004270c8E, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        String str;
        Objects.toString(this.mModel.getData());
        this.mModel.getData();
        Objects.toString(((C1008750cFS) this.mModel).c);
        FeedItemList feedItemList = ((C1008750cFS) this.mModel).c;
        if (feedItemList != null && (str = feedItemList.extraInfo) != null) {
            try {
                String strOptString = new JSONObject(str).optString("push_load_failed", "");
                if (Intrinsics.areEqual(strOptString, "cold")) {
                    LJJJLL(str);
                    LJJJLZIJ();
                    return;
                } else if (Intrinsics.areEqual(strOptString, "hot")) {
                    LJJJLZIJ();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.xt.com.HotSpotChannelPresenter", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        super.onSuccess();
    }

    public final void LJJJLL(String str) throws JSONException {
        FeedDataPresenterProvider feedDataPresenterProviderLJIIL;
        C1008830cFa c1008830cFa = new C1008830cFa(1, 0, "", new LinkedHashMap(), -1, new Bundle());
        FullFeedExtensionsFactory fullFeedExtensionsFactory = this.h;
        if (fullFeedExtensionsFactory != null && (feedDataPresenterProviderLJIIL = fullFeedExtensionsFactory.LJIIL()) != null) {
            feedDataPresenterProviderLJIIL.LJJIII(c1008830cFa);
        }
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), c1008830cFa.LIZLLL);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "operation_push_failed");
        jSONObject.put("extra_info", str);
        jSONObject.put("request_params", json);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_tab_auto_load", jSONObject, "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelPresenter", "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelPresenter", "mobRetry", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
        Map<String, String> map = c1008830cFa.LIZLLL;
        map.remove("seed_gid_list");
        map.remove("req_type");
        map.remove("place_flag");
        sendRequest(1, c1008830cFa);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    @Override // X.C1004270c8E, X.C2244551CmQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendRequest(java.lang.Object... r14) throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r2 = 1
            r4 = r14[r2]
            boolean r0 = r4 instanceof X.C1008830cFa
            if (r0 == 0) goto L9b
            X.0cFa r4 = (X.C1008830cFa) r4
            if (r4 == 0) goto L14
            java.util.Map<java.lang.String, java.lang.String> r1 = r4.LIZLLL
            if (r1 != 0) goto L19
        L14:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
        L19:
            boolean r0 = r13.i
            if (r0 == 0) goto L67
            if (r4 == 0) goto L99
            int r3 = r4.LIZIZ()
            r0 = 2
            if (r3 != r0) goto L69
            T extends X.0G80 r0 = r13.mModel
            X.0cFS r0 = (X.C1008750cFS) r0
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = r0.c
            if (r0 == 0) goto L67
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto L67
            int r0 = r0.size()
            if (r0 != r2) goto L67
            com.google.gson.Gson r0 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.String r5 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r1)
            java.lang.String r0 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            java.lang.String r6 = "hotspot_tab_auto_load"
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            java.lang.String r3 = "scene"
            java.lang.String r0 = "one_video_load_more"
            r7.put(r3, r0)
            java.lang.String r0 = "request_params"
            r7.put(r0, r5)
            java.lang.String r8 = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelPresenter"
            java.lang.String r9 = "com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelPresenter"
            java.lang.String r10 = "mobAutoLoad"
            java.lang.String r11 = "(Ljava/lang/String;)V"
            java.lang.String r12 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r6, r7, r8, r9, r10, r11, r12)
        L67:
            if (r4 == 0) goto L99
        L69:
            int r0 = r4.LIZIZ()
            if (r0 != 0) goto L99
            java.lang.String r0 = "seed_gid_list"
            java.lang.Object r0 = r1.get(r0)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto L99
            int r0 = r0.length()
            if (r0 == 0) goto L99
            java.lang.String r0 = "req_type"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r0 = "1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L99
        L8d:
            r13.i = r2
            int r0 = r14.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r14, r0)
            boolean r0 = super.sendRequest(r0)
            return r0
        L99:
            r2 = 0
            goto L8d
        L9b:
            r4 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1008840cFb.sendRequest(java.lang.Object[]):boolean");
    }
}
