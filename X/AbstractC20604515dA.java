package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.15dA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20604515dA extends BaseViewHolder {
    public final SmartAvatarBorderView d;
    public final DmtTextView e;
    public final ImageView f;
    public C20605015dF g;
    public IMContact h;
    public final IIMService i;
    public final CircleOptions j;

    public final boolean m2() {
        C20603415cz c20603415czI2 = i2();
        if (c20603415czI2 != null) {
            String strYk1 = C20603415cz.Yk1(this.h);
            if (!TextUtils.isEmpty(strYk1)) {
                return c20603415czI2.e.contains(strYk1);
            }
            return false;
        }
        return false;
    }

    public final void o2() {
        String displayName;
        IMContact iMContact;
        if (m2()) {
            C20603415cz c20603415czI2 = i2();
            if (c20603415czI2 != null && (iMContact = this.h) != null) {
                c20603415czI2.e.remove(C20603415cz.Yk1(iMContact));
                c20603415czI2.f.remove(iMContact);
                c20603415czI2.d.postValue(Boolean.valueOf(!C410370FwG.LIZ(c20603415czI2.f)));
            }
        } else {
            C20603415cz c20603415czI22 = i2();
            if (c20603415czI22 != null) {
                c20603415czI22.Zk1(this.h);
            }
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            imageView.setSelected(m2());
        }
        l2(this.g, m2());
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            C20605015dF c20605015dF = this.g;
            IMContact iMContact2 = this.h;
            if (iMContact2 != null) {
                displayName = iMContact2.getDisplayName();
            } else {
                displayName = null;
            }
            dmtTextView.setContentDescription(k2(c20605015dF, displayName));
        }
    }

    @Override // com.ss.android.ugc.aweme.invite.multiselect.BaseViewHolder
    public void h2(C20605015dF c20605015dF) {
        Object obj;
        IMContact iMContact;
        UrlModel displayAvatar;
        boolean z;
        IMConversation iMConversation;
        this.g = c20605015dF;
        Context context = null;
        if (c20605015dF != null) {
            obj = c20605015dF.LIZJ;
        } else {
            obj = null;
        }
        if ((obj instanceof IMContact) && (iMContact = (IMContact) obj) != null) {
            this.h = iMContact;
            if (iMContact instanceof IMUser) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                displayAvatar = ((IMUser) iMContact).getAvatarThumb();
            } else if (iMContact instanceof IMConversation) {
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMConversation");
                displayAvatar = iMContact.getDisplayAvatar();
            } else {
                displayAvatar = null;
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(displayAvatar));
            SmartAvatarBorderView smartAvatarBorderView = this.d;
            if (smartAvatarBorderView != null) {
                context = smartAvatarBorderView.getContext();
            }
            lightenImageRequestBuilderLoad.with(context);
            lightenImageRequestBuilderLoad.placeholder(R.drawable.ic_img_signin_defaultavatar);
            lightenImageRequestBuilderLoad.circle(this.j);
            lightenImageRequestBuilderLoad.into(this.d);
            lightenImageRequestBuilderLoad.display();
            SmartAvatarBorderView smartAvatarBorderView2 = this.d;
            if (smartAvatarBorderView2 != null) {
                GenericDraweeHierarchy hierarchy = smartAvatarBorderView2.getHierarchy();
                RoundingParams roundingParams = new RoundingParams();
                IMContact iMContact2 = this.h;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
                if ((iMContact2 instanceof IMConversation) && (iMConversation = (IMConversation) iMContact2) != null && iMConversation.getConversationType() == 2) {
                    z = false;
                } else {
                    z = true;
                }
                roundingParams.setRoundAsCircle(z);
                roundingParams.setBorderWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.6d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                if (roundingParams.getRoundAsCircle()) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
                }
                roundingParams.setBorderColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                hierarchy.setRoundingParams(roundingParams);
            }
            DmtTextView dmtTextView = this.e;
            if (dmtTextView != null) {
                dmtTextView.setContentDescription(iMContact.getDisplayName());
            }
        }
    }

    public static void l2(C20605015dF c20605015dF, boolean z) {
        if (c20605015dF == null) {
            return;
        }
        if (c20605015dF.LIZIZ == null) {
            c20605015dF.LIZIZ = new Bundle();
        }
        Bundle bundle = c20605015dF.LIZIZ;
        if (bundle != null) {
            bundle.putBoolean("isSelected", z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20604515dA(Context ctx, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar_iv);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.si5);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dh3);
        this.i = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        this.j = builder.build();
    }

    public static String k2(C20605015dF c20605015dF, String str) {
        boolean z;
        if (c20605015dF == null) {
            if (str == null) {
                return "";
            }
            return str;
        }
        if (str == null) {
            str = "";
        }
        Bundle bundle = c20605015dF.LIZIZ;
        if (bundle != null && bundle.getBoolean("isSelected", false)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已勾选，");
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = new StringBuilder(str);
        Bundle bundle2 = c20605015dF.LIZIZ;
        if (bundle2 != null && bundle2.getBoolean("isOnline", false)) {
            sb2.append("，在线");
        }
        sb2.append("，按钮");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
