package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Bra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222271Bra extends FrameLayout {
    public final InterfaceC2222581Bs5 a;
    public final InterfaceC2222531Bs0 b;
    public View c;
    public InterfaceC2222301Brd d;
    public C2220501Boj e;

    public final InterfaceC2222531Bs0 getListener() {
        return this.b;
    }

    public final InterfaceC2222581Bs5 getPageFactory() {
        return this.a;
    }

    public final AbstractC2222311Bre getCurrentPage() {
        InterfaceC2222301Brd interfaceC2222301Brd = this.d;
        if (interfaceC2222301Brd != null) {
            return interfaceC2222301Brd.getCurrentPage();
        }
        return null;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.e = C2220501Boj.LIZ(this.e, null, i, 13);
        super.setBackgroundColor(i);
    }

    public final void LIZJ(String title) {
        TextView textView;
        Intrinsics.checkNotNullParameter(title, "title");
        View view = this.c;
        if ((view instanceof ViewGroup) && view != null && (textView = (TextView) view.findViewWithTag(Integer.valueOf(R.id.bjy))) != null) {
            textView.setText(title);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.ReaderLayout", "com_bytedance_bdp_app_miniapp_reader_ui_ReaderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.1Bra, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.1Bs2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2222271Bra.LIZIZ(java.lang.String):void");
    }

    public final void LIZ(String contentId, C2222321Brf indexOfContent) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(indexOfContent, "indexOfContent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("directRender, contentId=");
        sb.append(contentId);
        sb.append(", indexOfContent=");
        sb.append(indexOfContent);
        BdpLogger.i("ReaderLayout", StringBuilderCache.release(sb));
        InterfaceC2222301Brd interfaceC2222301Brd = this.d;
        if (interfaceC2222301Brd != null) {
            interfaceC2222301Brd.LIZ(contentId, indexOfContent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222271Bra(Context context, C2220501Boj flipContainerConfig, PageFactory pageFactory, C2222691BsG listener) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flipContainerConfig, "flipContainerConfig");
        Intrinsics.checkNotNullParameter(pageFactory, "pageFactory");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = pageFactory;
        this.b = listener;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1BrV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReaderLayout, width: ");
                sb.append(this.a.getWidth());
                sb.append(", height: ");
                sb.append(this.a.getHeight());
                BdpLogger.i("ReaderSize", StringBuilderCache.release(sb));
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                final C2222271Bra c2222271Bra = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1BrW
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ReaderLayout, onGlobalLayout, width: ");
                        sb2.append(c2222271Bra.getWidth());
                        sb2.append(", height: ");
                        sb2.append(c2222271Bra.getHeight());
                        BdpLogger.i("ReaderSize", StringBuilderCache.release(sb2));
                    }
                });
            }
        });
        C2220501Boj c2220501Boj = C2220501Boj.LJ;
        this.e = flipContainerConfig;
    }
}
