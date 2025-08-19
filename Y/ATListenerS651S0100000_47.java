package Y;

import X.C086B;
import X.C1CC6;
import X.C1CC7;
import X.C1CCK;
import X.ViewOnClickListenerC2230581CBx;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.ui.VoiceInputDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class ATListenerS651S0100000_47 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS651S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS651S0100000_47 aTListenerS651S0100000_47, View view, MotionEvent event) {
        C1CCK c1cck = (C1CCK) aTListenerS651S0100000_47.l0;
        Intrinsics.checkNotNullExpressionValue(event, "event");
        return c1cck.onTouchEvent(event);
    }

    public static final boolean onTouch$3(ATListenerS651S0100000_47 aTListenerS651S0100000_47, View view, MotionEvent motionEvent) {
        ((ViewOnClickListenerC2230581CBx) aTListenerS651S0100000_47.l0).e.getParent().requestDisallowInterceptTouchEvent(true);
        C1CC7 c1cc7 = ((ViewOnClickListenerC2230581CBx) aTListenerS651S0100000_47.l0).f4626m;
        if (c1cc7 == null) {
            return true;
        }
        C1CC6 c1cc6 = (C1CC6) c1cc7;
        c1cc6.getClass();
        if (motionEvent != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    c1cc6.LIZ.LIZLLL().requestDisallowInterceptTouchEvent(false);
                    return false;
                }
            } else {
                c1cc6.LIZ.LIZLLL().requestDisallowInterceptTouchEvent(true);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$1(Y.ATListenerS651S0100000_47 r6, android.view.View r7, android.view.MotionEvent r8) {
        /*
            java.lang.Object r4 = r6.l0
            X.1HGQ r4 = (X.C1HGQ) r4
            r4.getClass()
            r5 = 0
            r6 = 1
            int r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(r4)     // Catch: java.lang.Exception -> L42
            android.text.Layout r0 = r4.getLayout()     // Catch: java.lang.Exception -> L42
            int r2 = r0.getHeight()     // Catch: java.lang.Exception -> L42
            int r1 = r4.getHeight()     // Catch: java.lang.Exception -> L42
            int r0 = r4.getCompoundPaddingTop()     // Catch: java.lang.Exception -> L42
            int r1 = r1 - r0
            int r0 = r4.getCompoundPaddingBottom()     // Catch: java.lang.Exception -> L42
            int r1 = r1 - r0
            int r2 = r2 - r1
            if (r2 == 0) goto L41
            if (r3 > 0) goto L2b
            int r2 = r2 - r6
            if (r3 >= r2) goto L41
        L2b:
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r6)
            int r0 = r8.getAction()
            r0 = r0 & 255(0xff, float:3.57E-43)
            if (r0 != r6) goto L41
            android.view.ViewParent r0 = r7.getParent()
            r0.requestDisallowInterceptTouchEvent(r5)
        L41:
            return r5
        L42:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.com3.na.tex2"
            java.lang.String r2 = "canver2scr1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r5] = r4
            java.lang.String r0 = "tmg_Textarea"
            com.tt.miniapphost.AppBrandLogger.e(r0, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS651S0100000_47.onTouch$1(Y.ATListenerS651S0100000_47, android.view.View, android.view.MotionEvent):boolean");
    }

    public static final boolean onTouch$4(ATListenerS651S0100000_47 aTListenerS651S0100000_47, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        int i = ((VoiceInputDialog) aTListenerS651S0100000_47.l0).currentRecordState;
        if (i != 2 && i != 1 && i != 0) {
            return false;
        }
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                ((VoiceInputDialog) aTListenerS651S0100000_47.l0).actionDownY = motionEvent.getY();
                ((VoiceInputDialog) aTListenerS651S0100000_47.l0).handler.sendEmptyMessageDelayed(1003, 200L);
            } else if (numValueOf.intValue() == 1) {
                VoiceInputDialog voiceInputDialog = (VoiceInputDialog) aTListenerS651S0100000_47.l0;
                if (voiceInputDialog.currentRecordState == 0) {
                    voiceInputDialog.cancelCurrent();
                    return true;
                }
                if (voiceInputDialog.isLongPress) {
                    float y = motionEvent.getY();
                    VoiceInputDialog voiceInputDialog2 = (VoiceInputDialog) aTListenerS651S0100000_47.l0;
                    if (y - voiceInputDialog2.actionDownY < -100.0f) {
                        Function0<Unit> function0 = voiceInputDialog2.dismissByTouchOutsideCallback;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        ((VoiceInputDialog) aTListenerS651S0100000_47.l0).dismiss();
                    } else {
                        ((TextView) voiceInputDialog2.findViewById(R.id.fv3)).setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118a23));
                    }
                } else {
                    voiceInputDialog.onAsrResult.invoke(((DmtTextView) voiceInputDialog.findViewById(R.id.content)).getText().toString());
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    VoiceInputDialog voiceInputDialog3 = (VoiceInputDialog) aTListenerS651S0100000_47.l0;
                    C086B.LIZ(jElapsedRealtime - voiceInputDialog3.startTime, voiceInputDialog3.mobMap);
                    ((VoiceInputDialog) aTListenerS651S0100000_47.l0).dismiss();
                }
                VoiceInputDialog voiceInputDialog4 = (VoiceInputDialog) aTListenerS651S0100000_47.l0;
                voiceInputDialog4.isLongPress = false;
                QmiHandler.removeMessages2(voiceInputDialog4.handler, 1003);
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean onTouch$2(Y.ATListenerS651S0100000_47 r7, android.view.View r8, android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ATListenerS651S0100000_47.onTouch$2(Y.ATListenerS651S0100000_47, android.view.View, android.view.MotionEvent):boolean");
    }
}
