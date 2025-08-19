package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.FeedBarRelatedSearchExp;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSearchBaseBarPresenter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.19Qi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewOnTouchListenerC21578919Qi implements View.OnTouchListener {
    public String a;
    public final C21580019Qt b;
    public final /* synthetic */ FeedSearchBaseBarPresenter c;
    public final /* synthetic */ Ref.ObjectRef<String> d;

    public ViewOnTouchListenerC21578919Qi(final FeedSearchBaseBarPresenter feedSearchBaseBarPresenter, Ref.ObjectRef<String> objectRef) {
        C21580019Qt c21580019Qt;
        this.c = feedSearchBaseBarPresenter;
        this.d = objectRef;
        if (((Boolean) FeedBarRelatedSearchExp.LJIIJJI.getValue()).booleanValue()) {
            InterfaceC21580219Qv interfaceC21580219Qv = new InterfaceC21580219Qv() { // from class: X.19Qo
                @Override // X.InterfaceC21580219Qv
                public final void LIZ() {
                    String str;
                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = feedSearchBaseBarPresenter;
                    InterfaceC21579719Qq interfaceC21579719Qq = feedSearchBaseBarPresenter2.s;
                    if (interfaceC21579719Qq != null && (str = this.a) != null) {
                        feedSearchBaseBarPresenter2.LJLJLLL(interfaceC21579719Qq, str);
                    }
                }

                @Override // X.InterfaceC21580219Qv
                public final void LIZIZ() {
                    String str;
                    FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = feedSearchBaseBarPresenter;
                    InterfaceC21579719Qq interfaceC21579719Qq = feedSearchBaseBarPresenter2.s;
                    if (interfaceC21579719Qq != null && (str = this.a) != null) {
                        feedSearchBaseBarPresenter2.LJLJLLL(interfaceC21579719Qq, str);
                    }
                }
            };
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedSearchBaseBarPresenter$handlePredictForAnchorV2$1_<init>");
            c21580019Qt = new C21580019Qt(interfaceC21580219Qv, transmitHandler);
        } else {
            c21580019Qt = null;
        }
        this.b = c21580019Qt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter;
        InterfaceC21579719Qq interfaceC21579719Qq;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        C21580019Qt c21580019Qt = this.b;
        if (c21580019Qt != null) {
            c21580019Qt.LIZ(event, Long.valueOf(((Number) FeedBarRelatedSearchExp.LJIILIIL.getValue()).longValue()), ((Number) FeedBarRelatedSearchExp.LJIILJJIL.getValue()).intValue());
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (str2 = this.a) != null) {
                    C21579419Qn.LIZ(str2, "slide");
                    this.a = null;
                    return false;
                }
                return false;
            }
            if (((Boolean) FeedBarRelatedSearchExp.LJIIIIZZ.getValue()).booleanValue() && (interfaceC21579719Qq = (feedSearchBaseBarPresenter = this.c).s) != null && (str = this.a) != null) {
                feedSearchBaseBarPresenter.LJLJLLL(interfaceC21579719Qq, str);
            }
            this.a = null;
            return false;
        }
        FeedSearchBaseBarPresenter feedSearchBaseBarPresenter2 = this.c;
        InterfaceC21579719Qq interfaceC21579719Qq2 = feedSearchBaseBarPresenter2.s;
        if (interfaceC21579719Qq2 == null) {
            return false;
        }
        Ref.ObjectRef<String> objectRef = this.d;
        C1IUN.LIZJ.LLLLZLLLI();
        ?? LIZJ = C21579419Qn.LIZJ();
        this.a = LIZJ;
        objectRef.element = LIZJ;
        if (!((Boolean) FeedBarRelatedSearchExp.LJII.getValue()).booleanValue()) {
            return false;
        }
        feedSearchBaseBarPresenter2.LJLJLLL(interfaceC21579719Qq2, LIZJ);
        return false;
    }
}
