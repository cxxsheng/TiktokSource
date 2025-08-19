package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileTagContent;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ajn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C950680ajn extends FrameLayout implements InterfaceC946160acV {
    public final ViewGroup a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C950680ajn(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (ProfilePreInflateUtil.LIZ()) {
            ProfilePreInflateViewInfo profilePreInflateViewInfo = ProfilePreInflateViewInfo.TTLIVE_PROFILE_TAG;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
            ProfilePreInflateUtil.LIZJ(profilePreInflateViewInfo, context, layoutInflaterFrom, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d405e, this, true);
        }
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u00);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.v.sta26", "com_bytedance_android_live_profile_standard_tag_view_StandardTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC946160acV
    public final void LJ(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        ViewGroup viewGroup = this.a;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 != null) {
            viewGroup2.setPadding(UtilityKotlinExtentionsKt.LJIIJ(6), 0, UtilityKotlinExtentionsKt.LJIIJ(6), 0);
        }
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 != null) {
            viewGroup3.setBackgroundResource(R.drawable.__res_0x7f086476);
        }
        LIZLLL(user, tagContent, tagItem, profileContext);
    }

    @Override // X.InterfaceC946160acV
    public final void LIZLLL(NewProfileUser user, ProfileTagContent tagContent, InterfaceC954200apT tagItem, InterfaceC954850aqW profileContext) {
        String str;
        String str2;
        Drawable background;
        ViewGroup viewGroup;
        String strJoinToString$default;
        String color;
        String color2;
        ITextPieceImage imageValue;
        IImageModel imageModel;
        String accessibilityText;
        String fontColor;
        String fontColor2;
        Intrinsics.checkNotNullParameter(tagContent, "tagContent");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        IText iText = tagContent.tagContent;
        boolean zLJI = tagItem.LJI(tagContent, user, profileContext);
        if (iText != null && (viewGroup = this.a) != null) {
            ArrayList arrayList = new ArrayList();
            List<ITextPiece> pieces = iText.getPieces();
            if (pieces != null) {
                for (ITextPiece iTextPiece : pieces) {
                    if (iTextPiece != null) {
                        int type = iTextPiece.getType();
                        if (type == PieceType.STRING.getPieceType()) {
                            String stringValue = iTextPiece.getStringValue();
                            ITextFormat format = iTextPiece.getFormat();
                            if (stringValue != null) {
                                TextView textView = new TextView(getContext());
                                textView.setText(stringValue);
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#7F161823"));
                                textView.setTextSize(1, 10.0f);
                                textView.setGravity(17);
                                if (format != null) {
                                    try {
                                        int fontSize = format.getFontSize();
                                        if (fontSize > 0) {
                                            textView.setTextSize(1, fontSize);
                                        }
                                        if (format != null) {
                                            if (format.getWeight() >= 700) {
                                                textView.setTypeface(Typeface.defaultFromStyle(1));
                                            }
                                            if (format != null && (color = format.getColor()) != null && color.length() != 0) {
                                                if (format == null) {
                                                    color2 = null;
                                                } else {
                                                    color2 = format.getColor();
                                                }
                                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color2));
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.pr.sta7.tag.v.sta26", "pastr", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("parse String piece error: ");
                                        sb.append(e.getMessage());
                                        ALogger.e("StandardTagView", StringBuilderCache.release(sb));
                                    }
                                }
                                textView.setImportantForAccessibility(2);
                                viewGroup.addView(textView, new ViewGroup.LayoutParams(-2, -2));
                                arrayList.add(stringValue);
                            }
                        } else if (type == PieceType.IMAGE.getPieceType() && (imageValue = iTextPiece.getImageValue()) != null && (imageModel = imageValue.getImageModel()) != null) {
                            HSImageView hSImageView = new HSImageView(getContext());
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(imageModel.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(imageModel.getHeight()));
                            layoutParams.gravity = 16;
                            viewGroup.addView(hSImageView, layoutParams);
                            IImageModel.IContent imageContent = imageModel.getImageContent();
                            if (imageContent != null && (fontColor = imageContent.getFontColor()) != null && fontColor.length() != 0) {
                                try {
                                    IImageModel.IContent imageContent2 = imageModel.getImageContent();
                                    if (imageContent2 != null) {
                                        fontColor2 = imageContent2.getFontColor();
                                    } else {
                                        fontColor2 = null;
                                    }
                                    hSImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor2));
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.sta7.tag.v.sta26", "paim", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("parse image color error: ");
                                    sb2.append(e2.getMessage());
                                    ALogger.e("StandardTagView", StringBuilderCache.release(sb2));
                                }
                            }
                            ImageLoader.LJFF(hSImageView, imageModel);
                            hSImageView.setImportantForAccessibility(2);
                            IImageModel.IContent imageContent3 = imageModel.getImageContent();
                            if (imageContent3 != null && (accessibilityText = imageContent3.getAccessibilityText()) != null) {
                                arrayList.add(accessibilityText);
                            }
                        }
                    }
                }
            }
            if (!arrayList.isEmpty() && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                if (zLJI) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strJoinToString$default);
                    sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11ac05));
                    strJoinToString$default = StringBuilderCache.release(sb3);
                }
                setContentDescription(strJoinToString$default);
            }
        }
        if (tagContent.isBgPicture) {
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 != null) {
                viewGroup2.setPadding(0, 0, 0, 0);
            }
            ViewGroup viewGroup3 = this.a;
            if (viewGroup3 != null) {
                viewGroup3.setBackgroundColor(0);
                return;
            }
            return;
        }
        ProfileTagContent.BgColor bgColor = tagContent.bgColor;
        if (bgColor != null) {
            str = bgColor.bgColorStart;
            str2 = bgColor.bgColorEnd;
        } else {
            str = null;
            str2 = null;
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
            ViewGroup viewGroup4 = this.a;
            if (viewGroup4 != null) {
                background = viewGroup4.getBackground();
            } else {
                background = null;
            }
            if (!(background instanceof GradientDrawable)) {
                return;
            }
            ((GradientDrawable) background).mutate();
            ((GradientDrawable) background).setShape(0);
            ((GradientDrawable) background).setGradientType(0);
            ((GradientDrawable) background).setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            ((GradientDrawable) background).setColors(new int[]{iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2});
            ViewGroup viewGroup5 = this.a;
            if (viewGroup5 == null) {
                return;
            }
            viewGroup5.setBackground(background);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.pr.sta7.tag.v.sta26", "paiba", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("StandardTagView", "paint background error: " + e3.getMessage());
        }
    }
}
