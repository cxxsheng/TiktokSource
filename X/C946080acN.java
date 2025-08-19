package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0acN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C946080acN extends FrameLayout implements InterfaceC953320ao3<C946090acO> {
    public static final /* synthetic */ int e = 0;
    public ViewGroup a;
    public ImageView b;
    public ImageView c;
    public TextView d;

    public final ViewGroup getContentView() {
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public /* synthetic */ C946080acN(Context context) {
        this(context, null, 0);
    }

    public final void setContentView(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.a = viewGroup;
    }

    public final void setTextResId(int i) {
        String string = getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setText(string);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.ui.com3.v.ProfileButtonView", "com_bytedance_android_live_profile_ui_component_view_ProfileButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String text) {
        boolean z;
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = null;
        if (z) {
            TextView textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
                textView2 = null;
            }
            textView2.setText(text);
            TextView textView3 = this.d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textView");
            } else {
                textView = textView3;
            }
            UtilityKotlinExtentionsKt.LJIL(textView);
            return;
        }
        TextView textView4 = this.d;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
        } else {
            textView = textView4;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView);
    }

    public void LJ(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_BUTTON;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4065, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setContentView((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public void LJI(C946090acO data) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(data, "data");
        switch (data.LIZ) {
            case 0:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1c);
                break;
            case 1:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac19);
                break;
            case 2:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac15);
                break;
            case 3:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac21);
                break;
            case 4:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1e);
                break;
            case 5:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1f);
                break;
            case 6:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac20);
                break;
            case 7:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1c);
                break;
            case 8:
            case 12:
            case 13:
            default:
                return;
            case 9:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1d);
                break;
            case 10:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac18);
                break;
            case 11:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac16);
                break;
            case 14:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac17);
                break;
            case 15:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1a);
                break;
            case 16:
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ac1b);
                break;
        }
        if (strLJJIII == null) {
            return;
        }
        setContentDescription(strLJJIII);
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJII, reason: merged with bridge method [inline-methods] */
    public void LJFF(C946090acO data, ProfileSkin skin) {
        ProfileCustomSkin.SecondaryButtonUI secondaryButtonUI;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(skin, "skin");
        ProfileCustomSkin profileCustomSkin = skin.skin;
        if (profileCustomSkin != null && (secondaryButtonUI = profileCustomSkin.secondaryButtonSkin) != null) {
            String str = secondaryButtonUI.iconColor;
            String str2 = secondaryButtonUI.borderColor;
            C953670aoc.LJFF(getContentView(), secondaryButtonUI.backgroundColor);
            C953670aoc.LIZJ(getContentView(), str2);
            C953670aoc.LJ(getContentView(), str);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C946090acO data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        if (data.LIZ == -1) {
            UtilityKotlinExtentionsKt.LJIJJ(getContentView());
            return;
        }
        if (data.LJFF) {
            ImageView imageView = this.b;
            ImageView imageView2 = null;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftImage");
                imageView = null;
            }
            LayoutParamExtensionsKt.LJIILL(imageView, UtilityKotlinExtentionsKt.LJIIJ(24));
            ImageView imageView3 = this.b;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leftImage");
            } else {
                imageView2 = imageView3;
            }
            LayoutParamExtensionsKt.LJIIJ(imageView2, UtilityKotlinExtentionsKt.LJIIJ(24));
        }
        LJIIJ(Integer.valueOf(data.LIZLLL), Integer.valueOf(data.LJ));
        setText(data.LIZIZ);
    }

    public final void LJIIJ(Integer num, Integer num2) {
        ImageView imageView = null;
        if (num != null) {
            num.intValue();
            if (num.intValue() != -1) {
                ImageView imageView2 = this.b;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftImage");
                    imageView2 = null;
                }
                imageView2.setImageResource(num.intValue());
                ImageView imageView3 = this.b;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftImage");
                    imageView3 = null;
                }
                UtilityKotlinExtentionsKt.LJIL(imageView3);
            } else {
                ImageView imageView4 = this.b;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("leftImage");
                    imageView4 = null;
                }
                UtilityKotlinExtentionsKt.LJIJI(imageView4);
            }
        }
        if (num2 != null) {
            num2.intValue();
            if (num2.intValue() != -1) {
                ImageView imageView5 = this.c;
                if (imageView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightImage");
                    imageView5 = null;
                }
                imageView5.setImageResource(num2.intValue());
                ImageView imageView6 = this.c;
                if (imageView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rightImage");
                } else {
                    imageView = imageView6;
                }
                UtilityKotlinExtentionsKt.LJIL(imageView);
                return;
            }
            ImageView imageView7 = this.c;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rightImage");
            } else {
                imageView = imageView7;
            }
            UtilityKotlinExtentionsKt.LJIJI(imageView);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public void LIZ(C946090acO data, NewProfileUser user) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(user, "user");
        getContentView().setBackgroundResource(R.drawable.__res_0x7f086470);
        ImageView imageView = this.b;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("leftImage");
            imageView = null;
        }
        imageView.clearColorFilter();
        ImageView imageView2 = this.c;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rightImage");
            imageView2 = null;
        }
        imageView2.clearColorFilter();
        TextView textView2 = this.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textView");
        } else {
            textView = textView2;
        }
        textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f062117));
        LIZIZ(data, user);
        ProfileSkin profileSkin = user.mProfileSkin;
        if (profileSkin != null) {
            LJFF(data, profileSkin);
        }
    }

    @Override // X.InterfaceC953320ao3
    /* renamed from: LJIIIIZZ, reason: merged with bridge method [inline-methods] */
    public void LIZJ(C946090acO c946090acO, NewProfileUser newProfileUser, InterfaceC945950acA interfaceC945950acA) {
        C945990acE.LIZ(newProfileUser, interfaceC945950acA);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C946080acN(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LJ(context);
    }
}
