package X;

import android.graphics.drawable.Drawable;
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
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.EditPageInfoStruct;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.106e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192333106e extends AbstractC19412610qP implements InterfaceC19418310rK {
    public final C1108704Fe g;

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILLIIL(boolean z) {
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public boolean getPointVisible() {
        return false;
    }

    @Override // X.InterfaceC19418310rK
    public View getEditIconView() {
        return this.g.getEditIcon();
    }

    @Override // X.AbstractC19412610qP
    public SmartImageView getIconView() {
        return this.g.getIcon();
    }

    @Override // X.AbstractC19412610qP
    public DmtTextView getSubTitle() {
        return this.g.getSubTitle();
    }

    @Override // X.AbstractC19412610qP
    public final void LJIL(CharSequence charSequence) {
        this.g.getSubTitle().setText(charSequence);
    }

    @Override // X.AbstractC19412610qP
    public final void LJJ(CharSequence charSequence) {
        this.g.getTitle().setText(charSequence);
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJLI(UrlModel urlModel) {
        LJIIZILJ(this.g.getIcon(), C0X0D.LIZ(), C0X0D.LIZ(), urlModel, R.drawable.__res_0x7f0826b6);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.cardview.ServiceCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_cardview_ServiceCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LIZJ(C19408410pj c19408410pj) {
        CardEntry cardEntry;
        String str;
        String str2;
        UrlModel urlModel = null;
        if (c19408410pj != null && (cardEntry = c19408410pj.LIZLLL) != null) {
            DmtTextView title = this.g.getTitle();
            EditPageInfoStruct editPageInfoStruct = cardEntry.editPageInfo;
            if (editPageInfoStruct != null) {
                str = editPageInfoStruct.title;
            } else {
                str = null;
            }
            title.setText(str);
            DmtTextView subTitle = this.g.getSubTitle();
            EditPageInfoStruct editPageInfoStruct2 = cardEntry.editPageInfo;
            if (editPageInfoStruct2 != null) {
                str2 = editPageInfoStruct2.subtitle;
            } else {
                str2 = null;
            }
            subTitle.setText(str2);
            if (TiktokSkinHelper.isNightMode()) {
                EditPageInfoStruct editPageInfoStruct3 = cardEntry.editPageInfo;
                if (editPageInfoStruct3 != null) {
                    urlModel = editPageInfoStruct3.iconUrlDark;
                }
            } else {
                EditPageInfoStruct editPageInfoStruct4 = cardEntry.editPageInfo;
                if (editPageInfoStruct4 != null) {
                    urlModel = editPageInfoStruct4.iconUrlLight;
                }
            }
            LJIIZILJ(this.g.getIcon(), C0X0D.LIZ(), C0X0D.LIZ(), urlModel, R.drawable.__res_0x7f0826b6);
        }
    }

    @Override // X.InterfaceC19418310rK
    public final void LIZ(int i, int i2) {
        this.g.setPadding(0, i, 0, i2);
        this.g.setClipToPadding(false);
    }

    @Override // X.InterfaceC19418310rK
    public final void LJIIJJI(Drawable src, Drawable background, boolean z) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(background, "background");
        this.g.getEditIcon().setImageDrawable(src);
        this.g.getEditIcon().setBackground(background);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C192333106e(int i, FragmentActivity context, IProfileCardEntryView.CardAppearance appearance, String str) {
        super(i, context, appearance, str);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        C1108704Fe c1108704Fe = new C1108704Fe(context, false, i, 2);
        addView(c1108704Fe);
        this.g = c1108704Fe;
    }
}
