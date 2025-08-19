package X;

import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$GuideType;
import com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class RunnableC1578105zs implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SharedPrefHelper a;
    public final /* synthetic */ AudiencePortraitInteractionFragment b;

    @Override // java.lang.Runnable
    public final void run() {
        SharedPrefHelper sharedPrefHelper = this.a;
        sharedPrefHelper.LJIIIZ(1, "live.pref.SHOW_CLEARSCREEN_MODE_CHECK_TIPS");
        sharedPrefHelper.LIZ();
        this.b.showClearGuideView(ClearScreenConst$GuideType.CLEAR_MODE_CHECK, "", new C06M4() { // from class: X.05zr
            @Override // X.C06M4
            public final void onClick() {
                C06N2 c06n2 = this.LIZ.b.mSlideGuideView;
                if (c06n2 != null) {
                    c06n2.setClickable(false);
                }
                this.LIZ.b.lambda$autoDismissTips$3();
                Boolean bool = this.LIZ.b.mIsAnchor;
                if (bool != null) {
                    C06WE.LIZJ(bool.booleanValue());
                }
            }
        });
    }

    public RunnableC1578105zs(AudiencePortraitInteractionFragment audiencePortraitInteractionFragment, SharedPrefHelper sharedPrefHelper) {
        this.b = audiencePortraitInteractionFragment;
        this.a = sharedPrefHelper;
    }
}
