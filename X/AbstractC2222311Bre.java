package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bre, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public abstract class AbstractC2222311Bre extends FrameLayout {
    public final String a;
    public final AbstractC2222631BsA b;
    public final C2223141Bsz c;
    public final boolean d;
    public final InterfaceC2222531Bs0 e;
    public final boolean f;
    public boolean g;

    public boolean LIZIZ(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract boolean LIZLLL(AbstractC2222311Bre abstractC2222311Bre, boolean z);

    public void LJIIIIZZ(Integer num, Integer num2) {
    }

    public abstract boolean LJIIIZ();

    public abstract boolean LJIIJ();

    public abstract boolean LJIIJJI();

    public abstract String getViewType();

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LIZJ(this, motionEvent);
    }

    public final boolean LJFF() {
        return this.f;
    }

    public final boolean LJI() {
        return this.g;
    }

    public final boolean LJII() {
        return this.d;
    }

    public final String getContentId() {
        return this.a;
    }

    public final AbstractC2222631BsA getIndexOfContent() {
        return this.b;
    }

    public final C2223141Bsz getLayoutConfig() {
        return this.c;
    }

    public final InterfaceC2222531Bs0 getListener() {
        return this.e;
    }

    @Override // android.view.View
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getViewType());
        sb.append("(contentId=");
        sb.append(this.a);
        sb.append(", indexOfContent=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setLastOfReaderPageList(boolean z) {
        this.g = z;
    }

    public static boolean LIZJ(AbstractC2222311Bre abstractC2222311Bre, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(abstractC2222311Bre.LIZIZ(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, abstractC2222311Bre);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.IReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_IReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2222311Bre(Context context, String contentId, AbstractC2222631BsA indexOfContent, C2223141Bsz layoutConfig, boolean z, InterfaceC2222531Bs0 listener) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(indexOfContent, "indexOfContent");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = contentId;
        this.b = indexOfContent;
        this.c = layoutConfig;
        this.d = z;
        this.e = listener;
        this.f = !C2220031Bny.LIZ(layoutConfig.LJFF);
    }
}
