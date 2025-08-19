package X;

import android.content.Context;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.CreatorDiagnoseSturct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e6K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079970e6K implements InterfaceC2264281Dd9 {
    public static final /* synthetic */ int LJFF = 0;
    public final InterfaceC550250LbI LIZ;
    public final Context LIZIZ;
    public InterfaceC1079990e6M LIZJ;
    public final C1079960e6J LIZLLL;
    public final C1079950e6I LJ;

    @Override // X.InterfaceC2264281Dd9
    public final void onDestroyView() {
        EventCenter.unregisterJsEventSubscriber("event_scheduled_cancel_publish", this.LIZLLL);
        EventCenter.unregisterJsEventSubscriber("event_scheduled_reedit", this.LJ);
        this.LIZJ = null;
    }

    @Override // X.InterfaceC2264281Dd9
    public final boolean LIZIZ() {
        Aweme aweme;
        CreatorDiagnoseSturct creatorDiagnoseSturct;
        String bizData;
        VideoItemParams value = this.LIZ.getViewModel().c.getValue();
        if (value != null) {
            aweme = value.getAweme();
        } else {
            aweme = null;
        }
        if (aweme == null || (creatorDiagnoseSturct = aweme.creatorDiagnose) == null || (bizData = creatorDiagnoseSturct.getBizData()) == null) {
            return false;
        }
        int iOptInt = new JSONObject(bizData).optInt("ReviewStatus", -1);
        if (iOptInt != 0 && 4 != iOptInt) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2264281Dd9
    public final void LIZ(InterfaceC1079990e6M listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        EventCenter.registerJsEventSubscriber("event_scheduled_cancel_publish", this.LIZLLL);
        EventCenter.registerJsEventSubscriber("event_scheduled_reedit", this.LJ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0e6J] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0e6I] */
    public C1079970e6K(InterfaceC550250LbI mManagerContext, Context context) {
        Intrinsics.checkNotNullParameter(mManagerContext, "mManagerContext");
        this.LIZ = mManagerContext;
        this.LIZIZ = context;
        this.LIZLLL = new JsEventSubscriber() { // from class: X.0e6J
            /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "jsEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.bytedance.ies.xbridge.XReadableMap r1 = r9.getParams()
                    r7 = 0
                    if (r1 == 0) goto Lb8
                    java.lang.String r0 = "aid"
                    java.lang.String r5 = r1.getString(r0)
                L12:
                    X.0e6K r0 = r8.a
                    X.0LbI r0 = r0.LIZ
                    X.0LUc r0 = r0.getViewModel()
                    androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.c
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
                    if (r0 == 0) goto Lb5
                    com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAweme()
                L28:
                    X.0e6K r2 = r8.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r4 = "cancelPublish >>> request aid = "
                    r1.append(r4)
                    r1.append(r5)
                    java.lang.String r0 = ", current aid ="
                    r1.append(r0)
                    if (r6 == 0) goto Lb3
                    java.lang.String r0 = r6.getAid()
                L41:
                    r1.append(r0)
                    java.lang.String r0 = " , == ? "
                    r1.append(r0)
                    if (r5 == 0) goto Lb1
                    if (r6 == 0) goto Laf
                    java.lang.String r0 = r6.getAid()
                L51:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto Lb1
                    r0 = 1
                L58:
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.getClass()
                    if (r5 == 0) goto Lac
                    if (r6 == 0) goto Lad
                    java.lang.String r0 = r6.getAid()
                L69:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r0 == 0) goto Lac
                    X.19Ty r0 = X.C21588319Ty.LIZIZ
                    r0.LIZLLL(r6)
                    X.0e6K r0 = r8.a
                    X.0LbI r0 = r0.LIZ
                    X.08j8 r3 = r0.nL()
                    if (r3 == 0) goto L8c
                    X.19e5 r2 = new X.19e5
                    com.ss.android.ugc.aweme.feed.model.DeleteItemParam r1 = new com.ss.android.ugc.aweme.feed.model.DeleteItemParam
                    r1.<init>(r6, r7)
                    r0 = 2
                    r2.<init>(r0, r1)
                    r3.onInternalEvent(r2)
                L8c:
                    X.0e6K r0 = r8.a
                    X.0e6M r0 = r0.LIZJ
                    if (r0 == 0) goto L95
                    r0.closePanel()
                L95:
                    X.0e6K r2 = r8.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r4)
                    r1.append(r5)
                    java.lang.String r0 = " . closePanel"
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.getClass()
                Lac:
                    return
                Lad:
                    r0 = r7
                    goto L69
                Laf:
                    r0 = r7
                    goto L51
                Lb1:
                    r0 = 0
                    goto L58
                Lb3:
                    r0 = r7
                    goto L41
                Lb5:
                    r6 = r7
                    goto L28
                Lb8:
                    r5 = r7
                    goto L12
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1079960e6J.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
        this.LJ = new JsEventSubscriber() { // from class: X.0e6I
            /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "jsEvent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    com.bytedance.ies.xbridge.XReadableMap r1 = r8.getParams()
                    r4 = 0
                    if (r1 == 0) goto Lda
                    java.lang.String r0 = "aid"
                    java.lang.String r3 = r1.getString(r0)
                L12:
                    X.0e6K r0 = r7.a
                    X.0LbI r0 = r0.LIZ
                    X.0LUc r0 = r0.getViewModel()
                    androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.VideoItemParams> r0 = r0.c
                    java.lang.Object r0 = r0.getValue()
                    com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = (com.ss.android.ugc.aweme.feed.model.VideoItemParams) r0
                    if (r0 == 0) goto Ld7
                    com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.getAweme()
                L28:
                    X.0e6K r2 = r7.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "reedit >>> request aid = "
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r0 = ", current aid ="
                    r1.append(r0)
                    if (r6 == 0) goto Ld4
                    java.lang.String r0 = r6.getAid()
                L41:
                    r1.append(r0)
                    java.lang.String r0 = " , == ? "
                    r1.append(r0)
                    if (r3 == 0) goto Ld2
                    if (r6 == 0) goto Ld0
                    java.lang.String r0 = r6.getAid()
                L51:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
                    if (r0 == 0) goto Ld2
                    r0 = 1
                L58:
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.getClass()
                    if (r3 == 0) goto Lcf
                    if (r6 == 0) goto L69
                    java.lang.String r4 = r6.getAid()
                L69:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
                    if (r0 == 0) goto Lcf
                    X.0e6K r4 = r7.a
                    r4.getClass()
                    com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r6.getStatus()
                    if (r0 == 0) goto Ldd
                    com.ss.ugc.aweme.EditAwemeBarInfo r0 = r0.awemeEditInfo
                    if (r0 == 0) goto Ldd
                    int r0 = r0.buttonStatus
                    if (r0 != 0) goto Ldd
                    com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
                    com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
                    if (r0 == 0) goto Lcf
                    com.ss.android.ugc.aweme.services.video.IAVPublishService r5 = r0.publishService()
                    if (r5 == 0) goto Lcf
                    com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig$Builder r1 = new com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig$Builder
                    java.lang.String r0 = ""
                    r1.<init>(r0)
                    java.lang.String r0 = "reedit"
                    r1.shootWay(r0)
                    java.lang.String r0 = "personal_homepage_scheduled_video_popup"
                    r1.enterFrom(r0)
                    com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig r3 = r1.build()
                    android.content.Context r0 = r4.LIZIZ
                    android.app.Activity r2 = X.C0WV8.LIZ(r0)
                    if (r2 == 0) goto Lcf
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "reedit >>> aid "
                    r1.append(r0)
                    java.lang.String r0 = r6.getAid()
                    r1.append(r0)
                    java.lang.String r0 = " -> startEditAwemePublishPage"
                    r1.append(r0)
                    com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r5.startEditAwemePublishPage(r2, r3, r6)
                    X.0e6M r0 = r4.LIZJ
                    if (r0 == 0) goto Lcf
                    r0.closePanel()
                Lcf:
                    return
                Ld0:
                    r0 = r4
                    goto L51
                Ld2:
                    r0 = 0
                    goto L58
                Ld4:
                    r0 = r4
                    goto L41
                Ld7:
                    r6 = r4
                    goto L28
                Lda:
                    r3 = r4
                    goto L12
                Ldd:
                    com.ss.android.ugc.aweme.feed.model.AwemeStatus r0 = r6.getStatus()
                    if (r0 == 0) goto Leb
                    com.ss.ugc.aweme.EditAwemeBarInfo r0 = r0.awemeEditInfo
                    if (r0 == 0) goto Leb
                    java.lang.String r1 = r0.buttonToast
                    if (r1 != 0) goto Led
                Leb:
                    java.lang.String r1 = "暂时不支持修改"
                Led:
                    android.content.Context r0 = r4.LIZIZ
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r0, r1)
                    r0.show()
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1079950e6I.onReceiveJsEvent(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
            }
        };
    }
}
