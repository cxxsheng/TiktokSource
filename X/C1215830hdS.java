package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0hdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215830hdS extends AbstractC1506330pC0 implements InterfaceC1215940hdd {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        Activity activity;
        Map map;
        super.release();
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1345, null);
            Object tag = activity.findViewById(R.id.content).getTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347);
            if ((tag instanceof Map) && (map = (Map) tag) != null) {
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    ((FEDataContainer) ((Map.Entry) it.next()).getValue()).onDestroy();
                }
            }
            activity.findViewById(R.id.content).setTag(com.ss.android.ugc.aweme.R.id.b___res_0x7f0a1347, null);
        }
    }

    @Override // X.InterfaceC1215940hdd
    public final void LIZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        sendEvent("notification", params);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1215830hdS(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "mainArch.getFeedsFlow";
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r8, X.InterfaceC537170KvI r9) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "useV2"
            r3 = 0
            boolean r0 = r8.optBoolean(r0, r3)
            java.lang.String r4 = "react_id"
            r5 = 16908290(0x1020002, float:2.3877235E-38)
            r2 = 0
            if (r0 == 0) goto Ld2
            android.content.Context r1 = r7.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L48
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto L48
            android.view.View r1 = r1.findViewById(r5)
            r0 = 2131366727(0x7f0a1347, float:1.8353356E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L48
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L48
            java.lang.String r0 = r8.optString(r4)
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer r0 = (com.ss.android.ugc.aweme.bullet.bridge.framework.detail.FEDataContainer) r0
            if (r0 == 0) goto L48
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r0.f
            if (r1 != 0) goto L4c
        L48:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        L4c:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            java.lang.String r6 = "aweme_id"
            if (r0 == 0) goto L63
            boolean r0 = r8.has(r4)
            if (r0 == 0) goto L63
            boolean r0 = r8.has(r6)
            if (r0 == 0) goto L63
            r3 = 1
        L63:
            java.util.Iterator r5 = r1.iterator()
        L67:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Ld0
            java.lang.Object r4 = r5.next()
            r0 = r4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r8.optString(r6)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L67
            if (r4 == 0) goto Ld0
            java.lang.String r5 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r4)
        L88:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r0 = "code"
            r4.put(r0, r3)
            if (r3 == 0) goto Lcd
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "aweme_struct"
            org.json.JSONObject r1 = r1.put(r0, r5)
        L9f:
            java.lang.String r0 = "data"
            r4.put(r0, r1)
            r9.onRawSuccess(r4)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "getFeedsFlow result: "
            r1.<init>(r0)
            r1.append(r3)
            java.lang.String r0 = ", targetAweme: "
            r1.append(r0)
            if (r5 == 0) goto Lc0
            int r0 = r5.length()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        Lc0:
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "loadFeedsFlow"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            return
        Lcd:
            java.lang.String r1 = ""
            goto L9f
        Ld0:
            r5 = r2
            goto L88
        Ld2:
            android.content.Context r1 = r7.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto Lf3
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto Lf3
            android.view.View r1 = r1.findViewById(r5)
            r0 = 2131366725(0x7f0a1345, float:1.8353352E38)
            java.lang.Object r0 = r1.getTag(r0)
            X.0cdB r0 = (X.AbstractC1023460cdB) r0
            if (r0 == 0) goto Lf3
            java.util.List r1 = r0.getItems()
            goto L4c
        Lf3:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1215830hdS.handle(org.json.JSONObject, X.0KvI):void");
    }
}
