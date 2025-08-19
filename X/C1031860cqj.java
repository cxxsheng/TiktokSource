package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031860cqj extends AbstractC1506330pC0 {
    public final String a;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1031860cqj(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "controlFeedVideo";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r4, X.InterfaceC537170KvI r5) throws org.json.JSONException {
        /*
            r3 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "iReturn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "enter_from"
            r4.optString(r0)
            java.lang.String r0 = "control"
            java.lang.String r1 = r4.optString(r0)
            java.lang.String r0 = "pause"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r2 = 1
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = X.C1690690tzM.LIZJ()
            com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3 r0 = (com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3) r0
            r0.LJIIIZ()
        L27:
            r0 = 1
        L28:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            if (r0 != 0) goto L30
            r2 = -1
        L30:
            java.lang.String r0 = "code"
            r1.put(r0, r2)
            r5.onRawSuccess(r1)
            return
        L39:
            java.lang.String r0 = "play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = X.C1690690tzM.LIZJ()
            com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3 r0 = (com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3) r0
            r0.resumePlay()
            goto L27
        L4b:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1031860cqj.handle(org.json.JSONObject, X.0KvI):void");
    }
}
