package X;

import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.groot.log.Questionnaire21Logger;
import com.ss.android.ugc.aweme.groot.service.IGrootFeedService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667160tNP implements InterfaceC1653600t1X {
    public String a;
    public Aweme b;
    public String c;
    public int d = -1;
    public final TransmitHandler e;

    @Override // X.InterfaceC1653600t1X
    public final void unBind() {
        this.b = null;
    }

    public C1667160tNP() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "QuestionBulletHolderCallback_<init>_handle");
        this.e = transmitHandler;
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZJ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZLLL(FeedPlayProgressParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJFF(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZ(InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = context.feedDataContext().getCurrentPosition();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LIZIZ(final InterfaceC1659530tB6 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Aweme aweme = this.b;
        if (aweme == null) {
            return;
        }
        this.e.post(new Runnable() { // from class: X.08Fc
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r14 = this;
                    X.0tNP r0 = r14.a
                    java.lang.String r0 = r0.a
                    if (r0 == 0) goto L5f
                    int r0 = r0.length()
                    if (r0 == 0) goto L5f
                    r0 = 0
                Ld:
                    r2 = 0
                    if (r0 == 0) goto L3e
                    X.0tB6 r0 = r2
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    int r5 = r0.getCurrentPosition()
                    X.0tNP r4 = r14.a
                    X.0tB6 r0 = r2
                    com.ss.android.ugc.aweme.feed.model.Aweme r3 = r3
                    if (r5 != 0) goto L55
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
                    if (r0 == 0) goto L53
                    java.lang.String r1 = r0.getRequestId()
                L30:
                    java.lang.String r0 = r3.getRequestId()
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L55
                    java.lang.String r0 = "refresh"
                L3c:
                    r4.a = r0
                L3e:
                    X.0tNP r3 = r14.a
                    com.ss.android.ugc.aweme.feed.model.Aweme r6 = r3
                    java.lang.String r0 = r3.a
                    if (r0 == 0) goto Lb9
                    int r0 = r0.length()
                    if (r0 == 0) goto Lb9
                    com.ss.ugc.aweme.FeedEventCardInfo r0 = r6.feedEventCardInfo
                    if (r0 == 0) goto L61
                    java.lang.String r0 = r0.extra
                    goto L62
                L53:
                    r1 = r2
                    goto L30
                L55:
                    int r0 = r4.d
                    if (r5 != r0) goto L5c
                    java.lang.String r0 = "delete"
                    goto L3c
                L5c:
                    java.lang.String r0 = "slide"
                    goto L3c
                L5f:
                    r0 = 1
                    goto Ld
                L61:
                    r0 = r2
                L62:
                    java.util.HashMap r5 = X.C596802Eh.LIZ(r0)     // Catch: java.lang.Exception -> L67
                    goto L74
                L67:
                    r7 = move-exception
                    java.lang.String r5 = "java/lang/Exception"
                    java.lang.String r4 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.que.que15"
                    java.lang.String r0 = "mqui2que"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r1, r0, r5, r4)
                    r5 = r2
                L74:
                    java.lang.String r7 = "quit_question"
                    com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                    java.lang.String r1 = "aweme_type"
                    int r0 = r6.getAwemeType()
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "enter_from"
                    java.lang.String r0 = r3.c
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "group_id"
                    java.lang.String r0 = r6.getAid()
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "request_id"
                    java.lang.String r0 = r6.getRequestId()
                    r4.appendParam(r1, r0)
                    java.lang.String r1 = "quit_method"
                    java.lang.String r0 = r3.a
                    r4.appendParam(r1, r0)
                    r4.appendParam(r5)
                    java.util.Map r8 = r4.builder()
                    java.lang.String r9 = "com.ss.android.ugc.aweme.questionnaire.QuestionBulletHolderCallback"
                    java.lang.String r10 = "com.ss.android.ugc.aweme.questionnaire.QuestionBulletHolderCallback"
                    java.lang.String r11 = "mobQuitQuestion"
                    java.lang.String r12 = "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V"
                    java.lang.String r13 = "0"
                    com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
                    r3.a = r2
                Lb9:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2127708Fc.run():void");
            }
        });
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJII(InterfaceC1659530tB6 context, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIIZZ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJ(Aweme aweme, InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.b = aweme;
        this.c = feedContext.getFeedParamP().getEventType();
    }

    @Override // X.InterfaceC1653600t1X
    public final void LJIIIZ(InterfaceC1659530tB6 context, Throwable th) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = Questionnaire21Logger.LIZ;
        String str = this.c;
        if (str == null) {
            str = "";
        }
        ((InterfaceC1240890iHs) Questionnaire21Logger.LIZ.getValue()).e(str, "questionnaire load error", th);
    }

    @Override // X.InterfaceC1653600t1X
    public void onJsBroadCastEvent(String eventName, JSONObject optJSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
        if (Intrinsics.areEqual(eventName, "onClickClose")) {
            String strOptString = optJSONObject.optString("quit_method");
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                this.a = strOptString;
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(eventName, "loadDataSuccess")) {
            return;
        }
        IGrootFeedService.LIZ.getClass();
        C1671130tTo.LIZIZ.LIZIZ(null);
    }
}
