package X;

import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11G9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G9 implements BdpHostFlavorUIService {
    @Override // com.bytedance.bdp.serviceapi.defaults.ui.BdpHostFlavorUIService
    public final IContactView createContactView(final ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        return new IContactView(parentView) { // from class: X.09BO
            public final View LIZ;
            public final AvatarImageView LIZIZ;
            public final TextView LIZJ;
            public final ImageView LIZLLL;
            public String LJ;
            public String LJFF;
            public final /* synthetic */ ViewGroup LJI;

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView
            public final View getView() {
                return this.LIZ;
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView
            public final void setMaxContactNameLines(int i) {
                this.LIZJ.setMaxLines(i);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView
            public final void updateSelectedStatus(boolean z) {
                int i;
                float f;
                ImageView imageView = this.LIZLLL;
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                imageView.setVisibility(i);
                AvatarImageView avatarImageView = this.LIZIZ;
                if (z) {
                    f = 0.3f;
                } else {
                    f = 1.0f;
                }
                avatarImageView.setAlpha(f);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView
            public final void onClick(Function1<? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                if (this.LIZLLL.getVisibility() == 8) {
                    this.LIZLLL.setVisibility(0);
                    this.LIZIZ.setAlpha(0.3f);
                    listener.invoke(Boolean.TRUE);
                } else {
                    this.LIZLLL.setVisibility(8);
                    this.LIZIZ.setAlpha(1.0f);
                    listener.invoke(Boolean.FALSE);
                }
            }

            {
                float f;
                this.LJI = parentView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parentView.getContext()), R.layout.__res_0x7f0d2532, parentView, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ex1);
                AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, new FrameLayout.LayoutParams(C09BP.LIZ(48.0f), C09BP.LIZ(48.0f)));
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
                this.LIZIZ = avatarImageView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.eya);
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                float fontScale = LargeFontModeService.LIZ().getFontMode().getFontScale();
                if ((1.1f <= fontScale && fontScale <= 1.2f) || (1.25f <= fontScale && fontScale <= 1.35f)) {
                    f = 1.15f;
                } else {
                    f = 1.0f;
                }
                textView.setTextSize(1, (int) ((f * 11.0f) + 0.5f));
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
                this.LIZJ = textView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kh__res_0x7f0a4762);
                ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C09BP.LIZ(16.0f), C09BP.LIZ(16.0f));
                layoutParams.gravity = 8388693;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
                this.LIZLLL = imageView;
                this.LJ = "";
                this.LJFF = "";
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView
            public final void updateData(Object newData) throws Resources.NotFoundException {
                List<String> urlList;
                boolean z;
                List<String> urlList2;
                Intrinsics.checkNotNullParameter(newData, "newData");
                String str = null;
                boolean z2 = false;
                if (newData instanceof IMConversation) {
                    IMConversation iMConversation = (IMConversation) newData;
                    UrlModel displayAvatar = iMConversation.getDisplayAvatar();
                    if (displayAvatar != null && (urlList2 = displayAvatar.getUrlList()) != null) {
                        str = urlList2.get(0);
                    }
                    if (!Intrinsics.areEqual(str, this.LJ)) {
                        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            this.LIZIZ.setActualImageResource(R.drawable.__res_0x7f0823b6);
                        } else {
                            this.LIZIZ.getHierarchy().setFailureImage(R.drawable.__res_0x7f0823b6, ScalingUtils.ScaleType.FIT_CENTER);
                            RoundingParams roundingParams = this.LIZIZ.getHierarchy().getRoundingParams();
                            if (roundingParams != null) {
                                roundingParams.setRoundAsCircle(false);
                                roundingParams.setBorderWidth(0.0f);
                            }
                            AvatarImageView avatarImageView = this.LIZIZ;
                            FrescoHelper.LJIILIIL(avatarImageView, str, avatarImageView.getWidth(), this.LIZIZ.getHeight());
                        }
                        this.LJ = str;
                    }
                    String displayName = iMConversation.getDisplayName();
                    if (displayName == null) {
                        displayName = "";
                    }
                    String string = this.LIZJ.getContext().getString(R.string.__res_0x7f11414d, Integer.valueOf(iMConversation.getConversationMemberCount()));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    int dimensionPixelSize = this.LIZJ.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070828);
                    int length = string.length();
                    int iMeasureText = (int) (this.LIZJ.getPaint().measureText(string) + 0.5f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(displayName);
                    sb.append(string);
                    String string2 = C2199508co.LIZIZ(new SpannableStringBuilder(StringBuilderCache.release(sb)), this.LIZJ.getPaint(), dimensionPixelSize, this.LIZJ.getMaxLines(), length, iMeasureText, false).toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    if (!Intrinsics.areEqual(string2, this.LJFF)) {
                        this.LIZJ.setText(string2);
                        this.LJFF = string2;
                        return;
                    }
                    return;
                }
                if (newData instanceof IMUser) {
                    IMContact iMContact = (IMContact) newData;
                    UrlModel displayAvatar2 = iMContact.getDisplayAvatar();
                    if (displayAvatar2 != null && (urlList = displayAvatar2.getUrlList()) != null) {
                        str = urlList.get(0);
                    }
                    if (!Intrinsics.areEqual(str, this.LJ)) {
                        if (str == null || StringsKt__StringsKt.isBlank(str)) {
                            z2 = true;
                        }
                        if (z2) {
                            this.LIZIZ.setActualImageResource(R.drawable.__res_0x7f08741b);
                        } else {
                            this.LIZIZ.getHierarchy().setFailureImage(R.drawable.__res_0x7f08741b, ScalingUtils.ScaleType.FIT_CENTER);
                            RoundingParams roundingParams2 = this.LIZIZ.getHierarchy().getRoundingParams();
                            if (roundingParams2 != null) {
                                ViewGroup viewGroup = this.LJI;
                                roundingParams2.setRoundAsCircle(true);
                                roundingParams2.setBorderWidth(0.5f);
                                roundingParams2.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.LineReverse2));
                            }
                            AvatarImageView avatarImageView2 = this.LIZIZ;
                            FrescoHelper.LJIILIIL(avatarImageView2, str, avatarImageView2.getWidth(), this.LIZIZ.getHeight());
                        }
                        this.LJ = str;
                    }
                    String displayName2 = iMContact.getDisplayName();
                    if (!(!Intrinsics.areEqual(displayName2, this.LJFF)) || displayName2 == null) {
                        return;
                    }
                    this.LIZJ.setText(displayName2);
                    this.LJFF = displayName2;
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unsupported data: ");
                sb2.append(newData);
                BdpLogger.i("BdpCustomHostFlavorUIServiceImpl", StringBuilderCache.release(sb2));
            }
        };
    }
}
