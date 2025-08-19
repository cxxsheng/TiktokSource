package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.reader.ReaderEventListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.reader.model.custom_view.page.PageElement;
import defpackage.v2;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Brm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2222391Brm extends AbstractC2222411Bro implements InterfaceC2222611Bs8 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f4614m = 0;
    public final UUID k;
    public final PageElement l;

    @Override // X.InterfaceC2222611Bs8
    public boolean LIZ(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LIZLLL(AbstractC2222311Bre abstractC2222311Bre, boolean z) {
        return abstractC2222311Bre == null;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIIZ() {
        return true;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJ() {
        return true;
    }

    @Override // X.AbstractC2222311Bre
    public boolean LJIIJJI() {
        return false;
    }

    public boolean LJIJI(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // X.AbstractC2222311Bre
    public String getViewType() {
        return "lynxView";
    }

    @Override // X.AbstractC2222411Bro, X.AbstractC2222311Bre, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return LJIJJ(this, motionEvent);
    }

    @Override // X.InterfaceC2222611Bs8
    public PageElement getPageElement() {
        return this.l;
    }

    @Override // X.InterfaceC2222611Bs8
    public UUID getUuid() {
        return this.k;
    }

    public static boolean LJIJJ(C2222391Brm c2222391Brm, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(c2222391Brm.LJIJI(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, c2222391Brm);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.LynxContentReaderPage", "com_bytedance_bdp_app_miniapp_reader_ui_page_v2_content_LynxContentReaderPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2222391Brm(Context context, String contentId, C2223141Bsz layoutConfig, C2222501Brx composedChapter, C2222511Bry composedPage, boolean z, InterfaceC2222531Bs0 listener, View lynxView, UUID uuid, PageElement pageElement) throws JSONException {
        float f;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        super(context, contentId, layoutConfig, composedChapter, composedPage, z, listener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(composedChapter, "composedChapter");
        Intrinsics.checkNotNullParameter(composedPage, "composedPage");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(pageElement, "pageElement");
        this.k = uuid;
        this.l = pageElement;
        if (z) {
            f = layoutConfig.LJJIZ;
        } else {
            f = layoutConfig.LIZIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, (int) f));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1, 17);
        layoutParams.setMargins(getPageElement().getPaddingLeft(), getPageElement().getPaddingTop(), getPageElement().getPaddingRight(), getPageElement().getPaddingBottom());
        addView(lynxView, layoutParams);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Rect rect = new Rect();
        lynxView.getGlobalVisibleRect(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sensitive_word_detect", false);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.rea1.ui.pag.v2.con4.LynxContentReaderPage", "<i", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        if (iWidth > 0 && iHeight > 0) {
            listener.LIZ(ReaderEventListener.ViewType.LynxCard, jCurrentTimeMillis, iWidth, iHeight, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }
}
