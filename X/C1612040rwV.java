package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.widget.EnterpriseVerifyTagHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612040rwV extends AbstractC1612000rwR {
    public final ViewGroup f;
    public TextView g;
    public HSImageView h;
    public ViewGroup.MarginLayoutParams i;
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f3497m;
    public final int n;

    @Override // X.AbstractC1612000rwR
    public final void LJ() {
        TextView textView;
        Integer numValueOf;
        super.LJ();
        if (this.i != null && (textView = this.g) != null) {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            if (layoutParams != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = this.i;
                if (marginLayoutParams != null) {
                    numValueOf = Integer.valueOf(marginLayoutParams.height);
                } else {
                    numValueOf = null;
                }
                Intrinsics.checkNotNull(numValueOf);
                layoutParams.height = numValueOf.intValue();
            }
            TextView textView2 = this.g;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = this.i;
            Intrinsics.checkNotNull(marginLayoutParams2);
            int i = marginLayoutParams2.leftMargin;
            ViewGroup.MarginLayoutParams marginLayoutParams3 = this.i;
            Intrinsics.checkNotNull(marginLayoutParams3);
            int i2 = marginLayoutParams3.topMargin;
            ViewGroup.MarginLayoutParams marginLayoutParams4 = this.i;
            Intrinsics.checkNotNull(marginLayoutParams4);
            int i3 = marginLayoutParams4.rightMargin;
            ViewGroup.MarginLayoutParams marginLayoutParams5 = this.i;
            Intrinsics.checkNotNull(marginLayoutParams5);
            UIUtils.updateLayoutMargin(textView2, i, i2, i3, marginLayoutParams5.bottomMargin);
            this.i = null;
        }
        if (this.g != null && LIZLLL() && C1408290mds.LIZ.getValue().booleanValue()) {
            TextView textView3 = this.g;
            Intrinsics.checkNotNull(textView3);
            textView3.setIncludeFontPadding(false);
        }
        UIUtils.setViewVisibility(this.h, 8);
    }

    public final void LJII(int i) {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.f, layoutParams);
        }
    }

    public final void LJIIIIZZ(Boolean bool) {
        IBaseUser owner;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        RoomAvator roomAvatorLIZJ;
        IImageModel authenticationInfo;
        IRoom iRoomLIZIZ = LIZIZ();
        if (iRoomLIZIZ != null && (owner = iRoomLIZIZ.getOwner()) != null) {
            boolean z = true;
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, LIZ());
                if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null && value.canTemplateElementLoad("anchor_avatar")) {
                    IRoom iRoomLIZIZ2 = LIZIZ();
                    if (iRoomLIZIZ2 != null && (roomAvatorLIZJ = C0AGY.LIZJ(iRoomLIZIZ2)) != null && (authenticationInfo = roomAvatorLIZJ.getAuthenticationInfo()) != null) {
                        EnterpriseVerifyTagHelper.INSTANCE.handleVerifyTag(this.h, owner, authenticationInfo);
                    }
                } else {
                    EnterpriseVerifyTagHelper.INSTANCE.handleVerifyTag(this.h, owner);
                }
            }
            String str = "";
            if (C1408290mds.LIZ.getValue().booleanValue()) {
                String name = this.a.getName();
                if (name != null) {
                    str = name;
                }
                TextView textView = this.g;
                if (textView != null) {
                    textView.setText(str);
                    if (LIZLLL()) {
                        TextView textView2 = this.g;
                        Intrinsics.checkNotNull(textView2);
                        if (!textView2.getIncludeFontPadding()) {
                            TextView textView3 = this.g;
                            Intrinsics.checkNotNull(textView3);
                            textView3.measure(0, 0);
                            TextView textView4 = this.g;
                            Intrinsics.checkNotNull(textView4);
                            TextView textView5 = this.g;
                            Intrinsics.checkNotNull(textView5);
                            if (textView5.getMeasuredHeight() <= C1621630sBy.LIZJ(18.0f)) {
                                z = false;
                            }
                            textView4.setIncludeFontPadding(z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            TextView textView6 = this.g;
            if (textView6 == null) {
                return;
            }
            String name2 = this.a.getName();
            if (name2 != null) {
                str = name2;
            }
            textView6.setText(str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1612040rwV(InterfaceC1612240rwp userInfoAbility, ViewGroup mUserNameLayout) {
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(mUserNameLayout, "mUserNameLayout");
        this.f = mUserNameLayout;
        this.j = LivePhotoEditExperiments.DEFAULT;
        this.k = 100;
        this.l = C1621630sBy.LIZJ(32.0f);
        this.f3497m = 150;
        this.n = 84;
    }
}
