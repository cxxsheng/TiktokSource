package Y;

import X.C1IUN;
import X.C21579419Qn;
import X.C21580019Qt;
import X.InterfaceC21579719Qq;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.experiment.FeedBarRelatedSearchExp;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes40.dex */
public class ATListenerS217S0300000_44 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            default:
                return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$1(Y.ATListenerS217S0300000_44 r5, android.view.View r6, android.view.MotionEvent r7) {
        /*
            r4 = 1
            if (r7 == 0) goto L50
            int r0 = r7.getAction()
            if (r0 != 0) goto L2b
            java.lang.Object r0 = r5.l0
            X.197h r0 = (X.C215294197h) r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r0.LIZLLL
            if (r1 == 0) goto L18
            java.lang.Object r0 = r5.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        L18:
            java.lang.Object r0 = r5.l0
            X.197h r0 = (X.C215294197h) r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r0.LIZLLL
            if (r3 == 0) goto L29
            java.lang.Object r2 = r5.l1
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r0 = 500(0x1f4, double:2.47E-321)
            r3.postDelayed(r2, r0)
        L29:
            if (r7 == 0) goto L50
        L2b:
            int r0 = r7.getAction()
            if (r0 != r4) goto L50
            java.lang.Object r0 = r5.l0
            X.197h r0 = (X.C215294197h) r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r0.LIZLLL
            if (r1 == 0) goto L40
            java.lang.Object r0 = r5.l1
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        L40:
            java.lang.Object r1 = r5.l2
            android.view.View r1 = (android.view.View) r1
            r0 = 8
            r1.setVisibility(r0)
            java.lang.Object r0 = r5.l0
            X.197h r0 = (X.C215294197h) r0
            r0.LIZ()
        L50:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS217S0300000_44.onTouch$1(Y.ATListenerS217S0300000_44, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    public static final boolean onTouch$0(ATListenerS217S0300000_44 aTListenerS217S0300000_44, View v, MotionEvent event) {
        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter;
        InterfaceC21579719Qq interfaceC21579719Qq;
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        C21580019Qt c21580019Qt = ((FeedSearchBaseBarPresenter) aTListenerS217S0300000_44.l0).I;
        if (c21580019Qt != null) {
            c21580019Qt.LIZ(event, Long.valueOf(((Number) FeedBarRelatedSearchExp.LJIILIIL.getValue()).longValue()), ((Number) FeedBarRelatedSearchExp.LJIILJJIL.getValue()).intValue());
        }
        if (C21579419Qn.LIZIZ() && (!((FeedSearchBaseBarPresenter) aTListenerS217S0300000_44.l0).LJLI())) {
            int action = event.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        Ref.ObjectRef objectRef = (Ref.ObjectRef) aTListenerS217S0300000_44.l1;
                        String str2 = (String) objectRef.element;
                        if (str2 != null) {
                            C21579419Qn.LIZ(str2, "slide");
                            objectRef.element = null;
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                if (((Boolean) FeedBarRelatedSearchExp.LJIIIIZZ.getValue()).booleanValue() && (interfaceC21579719Qq = (feedSearchBaseBarPresenter = (FeedSearchBaseBarPresenter) aTListenerS217S0300000_44.l0).s) != null && (str = (String) ((Ref.ObjectRef) aTListenerS217S0300000_44.l1).element) != null) {
                    feedSearchBaseBarPresenter.LJLJLLL(interfaceC21579719Qq, str);
                }
                ((Ref.ObjectRef) aTListenerS217S0300000_44.l1).element = null;
                return false;
            }
            FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = (FeedSearchBaseBarPresenter) aTListenerS217S0300000_44.l0;
            InterfaceC21579719Qq interfaceC21579719Qq2 = feedSearchBaseBarPresenter2.s;
            if (interfaceC21579719Qq2 == null) {
                return false;
            }
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aTListenerS217S0300000_44.l1;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aTListenerS217S0300000_44.l2;
            C1IUN.LIZJ.LLLLZLLLI();
            ?? LIZJ = C21579419Qn.LIZJ();
            objectRef2.element = LIZJ;
            objectRef3.element = LIZJ;
            if (!((Boolean) FeedBarRelatedSearchExp.LJII.getValue()).booleanValue()) {
                return false;
            }
            feedSearchBaseBarPresenter2.LJLJLLL(interfaceC21579719Qq2, LIZJ);
            return false;
        }
        return false;
    }

    public ATListenerS217S0300000_44(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj3;
        this.l2 = obj;
    }
}
