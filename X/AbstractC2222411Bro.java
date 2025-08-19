package X;

import android.content.Context;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2222411Bro extends AbstractC2222311Bre {
    public final C2222501Brx h;
    public final C2222511Bry i;
    public boolean j;

    public boolean LJIIL(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public void LJIILLIIL() {
    }

    public void LJIIZILJ() {
    }

    public void LJIJ() {
    }

    @Override // X.AbstractC2222311Bre, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LJIILIIL(this, motionEvent);
    }

    public final C2222501Brx getComposedChapter() {
        return this.h;
    }

    public final C2222511Bry getComposedPage() {
        return this.i;
    }

    public final boolean getIgnorePageAfter() {
        return this.j;
    }

    public boolean LJIILJJIL() {
        if (this.i.LJ == 0) {
            return true;
        }
        return false;
    }

    public boolean LJIILL() {
        if (this.j) {
            return true;
        }
        return this.i.LIZIZ();
    }

    public final void setIgnorePageAfter(boolean z) {
        this.j = z;
    }

    public static boolean LJIILIIL(AbstractC2222411Bro abstractC2222411Bro, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC2222411Bro.LJIIL(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC2222411Bro);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.ContentReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_ContentReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2222411Bro(Context context, String contentId, C2223141Bsz layoutConfig, C2222501Brx composedChapter, C2222511Bry composedPage, boolean z, InterfaceC2222531Bs0 listener) {
        super(context, contentId, new C2222321Brf(composedPage.LJ), layoutConfig, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = composedChapter;
        this.i = composedPage;
    }
}
