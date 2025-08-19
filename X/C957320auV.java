package X;

import android.graphics.Typeface;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ProfileImageFormat;
import com.bytedance.android.live.base.model.user.ProfileText;
import com.bytedance.android.live.base.model.user.ProfileTextFormat;
import com.bytedance.android.live.base.model.user.ProfileTextPiece;
import com.bytedance.android.live.base.model.user.ProfileTextPieceImage;
import com.bytedance.android.live.base.model.user.ProfileTextPieceString;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0auV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957320auV {
    public static final C957330auW LIZ = new InterfaceC957360auZ() { // from class: X.0auW
        @Override // X.InterfaceC957360auZ
        public final void LIZ(TextView view, ProfileText profileText, ProfileTextPiece profileTextPiece) {
            String value;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(profileText, "profileText");
            Intrinsics.checkNotNullParameter(profileTextPiece, "profileTextPiece");
            ProfileTextPieceString stringValue = profileTextPiece.getStringValue();
            if (stringValue != null && (value = stringValue.getValue()) != null && value.length() != 0) {
                view.setContentDescription(value);
            }
        }

        @Override // X.InterfaceC957360auZ
        public final void LIZIZ(HSImageView view, ProfileText profileText, ProfileTextPiece profileTextPiece) {
            IImageModel imageModel;
            IImageModel.IContent imageContent;
            String accessibilityText;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(profileText, "profileText");
            Intrinsics.checkNotNullParameter(profileTextPiece, "profileTextPiece");
            ProfileTextPieceImage imageValue = profileTextPiece.getImageValue();
            if (imageValue != null && (imageModel = imageValue.getImageModel()) != null && (imageContent = imageModel.getImageContent()) != null && (accessibilityText = imageContent.getAccessibilityText()) != null && accessibilityText.length() != 0) {
                view.setContentDescription(accessibilityText);
            } else {
                view.setImportantForAccessibility(2);
            }
        }
    };

    public static void LIZ(LinearLayout linearLayout, ProfileText profileText, C0ZSW c0zsw, InterfaceC957360auZ interfaceC957360auZ) {
        List<ProfileTextPiece> pieces;
        ProfileTextFormat format;
        String value;
        int fontSize;
        int fontType;
        int fontStyle;
        Typeface typefaceDefaultFromStyle;
        int i;
        String fontColor;
        String fontColor2;
        ProfileTextPieceImage imageValue;
        IImageModel imageModel;
        int i2;
        ProfileImageFormat imageFormat;
        String fontColor3;
        String fontColor4;
        if (linearLayout != null && profileText != null && (pieces = profileText.getPieces()) != null) {
            for (ProfileTextPiece profileTextPiece : pieces) {
                if (profileTextPiece != null) {
                    int type = profileTextPiece.getType();
                    RoundingParams roundingParams = null;
                    if (type == ProfileTextPiece.PIECE_TYPE_STRING) {
                        ProfileTextPieceString stringValue = profileTextPiece.getStringValue();
                        if (stringValue != null && stringValue.getValue() != null) {
                            ProfileTextPieceString stringValue2 = profileTextPiece.getStringValue();
                            if (stringValue2 != null) {
                                format = stringValue2.getFormat();
                            } else {
                                format = null;
                            }
                            TextView textView = new TextView(linearLayout.getContext());
                            ProfileTextPieceString stringValue3 = profileTextPiece.getStringValue();
                            if (stringValue3 != null) {
                                value = stringValue3.getValue();
                            } else {
                                value = null;
                            }
                            textView.setText(value);
                            if (format != null) {
                                fontSize = format.getFontSize();
                            } else {
                                fontSize = 0;
                            }
                            textView.setTextSize(1, fontSize);
                            if (format != null) {
                                fontType = format.getFontType();
                                fontStyle = format.getFontStyle();
                            } else {
                                fontType = ProfileTextFormat.FONT_TYPE_DEFAULT;
                                fontStyle = ProfileTextFormat.FONT_STYLE_NORMAL;
                            }
                            if (fontType != ProfileTextFormat.FONT_TYPE_NORMAL && fontType != ProfileTextFormat.FONT_TYPE_DEFAULT && fontType != ProfileTextFormat.FONT_TYPE_COMPATIBLE_NORMAL) {
                                if (fontType == ProfileTextFormat.FONT_TYPE_CLARITY_MONO_BOLD) {
                                    C953670aoc.LIZ(textView);
                                }
                            } else {
                                if (fontStyle == ProfileTextFormat.FONT_STYLE_BOLD) {
                                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                                } else {
                                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                                }
                                textView.setTypeface(typefaceDefaultFromStyle);
                            }
                            if (format != null && (fontColor = format.getFontColor()) != null && fontColor.length() != 0) {
                                if (format == null) {
                                    fontColor2 = null;
                                } else {
                                    try {
                                        fontColor2 = format.getFontColor();
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.pr.pro88.pro89", "pastr", "java/lang/Exception", ProfileManager.VERSION);
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("parse string color error: ");
                                        sb.append(e.getMessage());
                                        ALogger.e("ProfileTextParser", StringBuilderCache.release(sb));
                                        SafetyGuard.ensureNotReachHere(e, (String) null);
                                    }
                                }
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor2));
                            }
                            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                            int alignment = profileTextPiece.getAlignment();
                            if (alignment == ProfileTextPiece.ALIGNMENT_TOP) {
                                i = 48;
                            } else if (alignment == ProfileTextPiece.ALIGNMENT_CENTER) {
                                i = 16;
                            } else {
                                i = 80;
                            }
                            layoutParams.gravity = i;
                            linearLayout.addView(textView, layoutParams);
                            if (interfaceC957360auZ != null) {
                                interfaceC957360auZ.LIZ(textView, profileText, profileTextPiece);
                            }
                        }
                    } else if (type == ProfileTextPiece.PIECE_TYPE_IMAGE && (imageValue = profileTextPiece.getImageValue()) != null && (imageModel = imageValue.getImageModel()) != null) {
                        HSImageView hSImageView = new HSImageView(linearLayout.getContext());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(imageModel.getWidth()), UtilityKotlinExtentionsKt.LJIIJ(imageModel.getHeight()));
                        int alignment2 = profileTextPiece.getAlignment();
                        if (alignment2 == ProfileTextPiece.ALIGNMENT_TOP) {
                            i2 = 48;
                        } else if (alignment2 == ProfileTextPiece.ALIGNMENT_CENTER) {
                            i2 = 16;
                        } else {
                            i2 = 80;
                        }
                        layoutParams2.gravity = i2;
                        linearLayout.addView(hSImageView, layoutParams2);
                        IImageModel.IContent imageContent = imageModel.getImageContent();
                        if (imageContent != null && (fontColor3 = imageContent.getFontColor()) != null && fontColor3.length() != 0) {
                            try {
                                IImageModel.IContent imageContent2 = imageModel.getImageContent();
                                if (imageContent2 != null) {
                                    fontColor4 = imageContent2.getFontColor();
                                } else {
                                    fontColor4 = null;
                                }
                                hSImageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor4));
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.pr.pro88.pro89", "paim", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("parse image color error: ");
                                sb2.append(e2.getMessage());
                                ALogger.e("ProfileTextParser", StringBuilderCache.release(sb2));
                                SafetyGuard.ensureNotReachHere(e2, (String) null);
                            }
                        }
                        ProfileTextPieceImage imageValue2 = profileTextPiece.getImageValue();
                        if (imageValue2 != null && (imageFormat = imageValue2.getImageFormat()) != null) {
                            if (new SettingKey<Boolean>() { // from class: X.07zn
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue()) {
                                if (imageFormat.isImageCircle()) {
                                    roundingParams = RoundingParams.asCircle();
                                }
                                Float fValueOf = Float.valueOf(imageFormat.getImageRadius());
                                if (fValueOf.floatValue() > 0.0f) {
                                    float fFloatValue = fValueOf.floatValue();
                                    if (roundingParams == null) {
                                        roundingParams = new RoundingParams();
                                    }
                                    roundingParams.setCornersRadius(fFloatValue);
                                } else if (roundingParams != null) {
                                }
                                GenericDraweeHierarchy hierarchy = hSImageView.getHierarchy();
                                if (hierarchy != null) {
                                    hierarchy.setRoundingParams(roundingParams);
                                }
                            } else {
                                Float fValueOf2 = Float.valueOf(imageFormat.getImageRadius());
                                if (fValueOf2.floatValue() > 0.0f) {
                                    float fFloatValue2 = fValueOf2.floatValue();
                                    GenericDraweeHierarchy hierarchy2 = hSImageView.getHierarchy();
                                    if (hierarchy2 != null) {
                                        hierarchy2.setRoundingParams(RoundingParams.fromCornersRadius(fFloatValue2));
                                    }
                                }
                            }
                        }
                        if (new SettingKey<Boolean>() { // from class: X.0Ojo
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue()) {
                            if (new SettingKey<Boolean>() { // from class: X.07zV
                                {
                                    Boolean bool = Boolean.TRUE;
                                }
                            }.getValue().booleanValue()) {
                                ImageLoader.LJIILIIL(hSImageView, imageModel, null, 300, -1, -1, null, c0zsw, true, false, true, true);
                            } else {
                                ImageUtil.LJIIIZ(hSImageView, imageModel, c0zsw);
                            }
                        } else {
                            ImageLoader.LJIIIIZZ(hSImageView, imageModel, c0zsw);
                        }
                        if (interfaceC957360auZ != null) {
                            interfaceC957360auZ.LIZIZ(hSImageView, profileText, profileTextPiece);
                        }
                    }
                }
            }
        }
    }
}
