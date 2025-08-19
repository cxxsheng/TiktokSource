package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.ProfileBubbleManager;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotOptExp;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19274810Md extends AbstractC19412610qP {
    public final C0X0C g;
    public final DmtTextView h;
    public final DmtTextView i;
    public final SmartImageView j;
    public final View k;
    public ProfileBubbleManager l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3910m;

    @Override // X.AbstractC19412610qP
    public SmartImageView getIconView() {
        return this.j;
    }

    @Override // X.AbstractC19412610qP
    public View getPointView() {
        return this.k;
    }

    public final ProfileBubbleManager getProfileBubbleManager() {
        return this.l;
    }

    public final boolean getShouldNotPop() {
        return this.f3910m;
    }

    @Override // X.AbstractC19412610qP
    public DmtTextView getSubTitle() {
        return this.i;
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public boolean getPointVisible() {
        if (this.k.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void setProfileBubbleManager(ProfileBubbleManager profileBubbleManager) {
        this.l = profileBubbleManager;
    }

    public final void setShouldNotPop(boolean z) {
        this.f3910m = z;
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJ(View view) {
        this.g.setCustomSubTitle(view);
    }

    @Override // X.AbstractC19412610qP
    public final void LJIL(CharSequence charSequence) {
        this.i.setText(charSequence);
    }

    @Override // X.AbstractC19412610qP
    public final void LJJ(CharSequence charSequence) {
        this.h.setText(charSequence);
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final boolean LIZIZ(String str) {
        ProfileBubbleManager profileBubbleManager;
        if (this.f3910m || (profileBubbleManager = this.l) == null) {
            return false;
        }
        return ProfileBubbleManager.LJIIIIZZ(profileBubbleManager, str, this);
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIL(boolean z) {
        if (z) {
            ViewUtils.LJIILLIIL(this.k);
        } else {
            ViewUtils.LJ(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILLIIL(boolean z) {
        String cardId = getCardId();
        if (ProfileDotOptExp.LIZ() && cardId != null) {
            EventBusWrapper.post(new C19352110ge(cardId));
        } else {
            LJIIL(z);
        }
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJLI(UrlModel urlModel) {
        LJIIZILJ(this.j, C0X0D.LIZ(), C0X0D.LIZ(), urlModel, R.drawable.__res_0x7f0826b6);
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LIZJ(C19408410pj c19408410pj) {
        CardEntry cardEntry;
        UrlModel urlModel;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            this.h.setText(cardEntry.title);
            this.i.setText(cardEntry.subtitle);
            if (TiktokSkinHelper.isNightMode()) {
                urlModel = cardEntry.iconDark;
            } else {
                urlModel = cardEntry.iconLight;
            }
            LJIIZILJ(this.j, C0X0D.LIZ(), C0X0D.LIZ(), urlModel, R.drawable.__res_0x7f0826b6);
        }
    }

    @Override // X.AbstractC19412610qP, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.LegacyCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_LegacyCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19274810Md(int i, FragmentActivity context, IProfileCardEntryView.CardAppearance appearance, String str) {
        super(i, context, appearance, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        C0X0C c0x0c = new C0X0C(context, i);
        this.g = c0x0c;
        this.h = c0x0c.getMTitleText();
        this.i = c0x0c.getMSubtitleText();
        this.j = c0x0c.getMIconView();
        this.k = c0x0c.getMYellowPoint();
        addView(c0x0c);
    }
}
