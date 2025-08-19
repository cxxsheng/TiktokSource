package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.config.IAvatarBorderConfig;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.live.profit.dress.config.IEnterEffectConfig;
import com.bytedance.android.live.profit.dress.config.IGuestBattleThemeElementConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusConfig;
import com.bytedance.android.live.profit.dress.config.IMainLinkmicDecorationConfig;
import com.bytedance.android.live.profit.dress.config.IOpenAssetConfig;
import com.bytedance.android.live.profit.dress.config.IProfileSkinConfig;
import com.bytedance.android.live.profit.dress.config.IRedEnvelopeSkin;
import com.bytedance.android.live.profit.dress.config.IRolePropConfig;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17qc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21197517qc {
    public static final C0PWU LIZ(IDressModel iDressModel) {
        TextAlignType textAlignType;
        TextAlignType textAlignType2;
        Intrinsics.checkNotNullParameter(iDressModel, "<this>");
        int dressType = iDressModel.getDressType();
        String sponsorBgColor = null;
        if (dressType != 1) {
            if (dressType != 2) {
                if (dressType != 10) {
                    if (dressType != 20) {
                        if (dressType != 23) {
                            if (dressType != 28) {
                                if (dressType != 31) {
                                    if (dressType != 33) {
                                        if (dressType != 35) {
                                            return new C0PWU() { // from class: X.17b0
                                            };
                                        }
                                        ILinkmicRealTimeChorusConfig linkmicRealTimeChorusConfig = iDressModel.getLinkmicRealTimeChorusConfig();
                                        if (linkmicRealTimeChorusConfig == null) {
                                            return null;
                                        }
                                        return new C0PWT(linkmicRealTimeChorusConfig.getGlobalValid(), linkmicRealTimeChorusConfig.getAllowListId(), linkmicRealTimeChorusConfig.getStageList());
                                    }
                                    ILinkmicDecorationConfig linkmicDecorationConfig = iDressModel.getLinkmicDecorationConfig();
                                    if (linkmicDecorationConfig == null) {
                                        return null;
                                    }
                                    String name = linkmicDecorationConfig.getName();
                                    String playValueIcon = linkmicDecorationConfig.getPlayValueIcon();
                                    String linkmicDynamicEffect = linkmicDecorationConfig.getLinkmicDynamicEffect();
                                    String beautyEffectId = linkmicDecorationConfig.getBeautyEffectId();
                                    String linkmicStaticEffect = linkmicDecorationConfig.getLinkmicStaticEffect();
                                    boolean showFlymicEffect = linkmicDecorationConfig.getShowFlymicEffect();
                                    String valueBgColor = linkmicDecorationConfig.getValueBgColor();
                                    String valueNumberColor = linkmicDecorationConfig.getValueNumberColor();
                                    IMainLinkmicDecorationConfig iMainLinkmicDecorationConfig = (IMainLinkmicDecorationConfig) linkmicDecorationConfig.castToOrNull(IMainLinkmicDecorationConfig.class);
                                    if (iMainLinkmicDecorationConfig != null) {
                                        sponsorBgColor = iMainLinkmicDecorationConfig.getSponsorBgColor();
                                    }
                                    return new C665500Pwn(name, playValueIcon, linkmicDynamicEffect, beautyEffectId, linkmicStaticEffect, showFlymicEffect, valueBgColor, valueNumberColor, sponsorBgColor, linkmicDecorationConfig.getHonorIcon(), linkmicDecorationConfig.getPlayType(), linkmicDecorationConfig.getStarWishConfig());
                                }
                                IRolePropConfig rolePropConfig = iDressModel.getRolePropConfig();
                                if (rolePropConfig == null) {
                                    return null;
                                }
                                return new C0Q1C(rolePropConfig.getMvpEmojiDecorationId(), rolePropConfig.getBloodBarStyleWebp(), rolePropConfig.getMvpEmojiDecorationImg(), rolePropConfig.getPlayerProp(), rolePropConfig.getTeamPlayerProp());
                            }
                            IRedEnvelopeSkin redEnvelopeSkin = iDressModel.getRedEnvelopeSkin();
                            if (redEnvelopeSkin == null) {
                                return null;
                            }
                            return new C17S4(redEnvelopeSkin.getName(), redEnvelopeSkin.getShortTouchWaiting(), redEnvelopeSkin.getShortTouchOutNoMore(), redEnvelopeSkin.getShortTouchOutWithMore(), redEnvelopeSkin.getEnterSkin(), redEnvelopeSkin.getUpperCover(), redEnvelopeSkin.getLowerCover(), redEnvelopeSkin.getBackgroud(), redEnvelopeSkin.getBorder(), redEnvelopeSkin.getCardImg(), redEnvelopeSkin.getCounterImg(), redEnvelopeSkin.getBlessIcon(), redEnvelopeSkin.getBlessWord(), redEnvelopeSkin.getSurpriseGifts());
                        }
                        IOpenAssetConfig openAssetConfig = iDressModel.getOpenAssetConfig();
                        if (openAssetConfig == null) {
                            return null;
                        }
                        long assetId = openAssetConfig.getAssetId();
                        long textWidth = openAssetConfig.getTextWidth();
                        long textHeight = openAssetConfig.getTextHeight();
                        IText templateText = openAssetConfig.getTemplateText();
                        String avatarBorderDressId = openAssetConfig.getAvatarBorderDressId();
                        int alignType = openAssetConfig.getAlignType();
                        if (alignType != 0) {
                            if (alignType != 1) {
                                if (alignType != 2) {
                                    textAlignType2 = TextAlignType.Middle;
                                } else {
                                    textAlignType2 = TextAlignType.Right;
                                }
                            } else {
                                textAlignType2 = TextAlignType.Left;
                            }
                        } else {
                            textAlignType2 = TextAlignType.Middle;
                        }
                        return new C1604610rkW(assetId, textWidth, textHeight, templateText, avatarBorderDressId, textAlignType2, openAssetConfig.getSchema());
                    }
                    IGuestBattleThemeElementConfig guestBattleThemeElement = iDressModel.getGuestBattleThemeElement();
                    if (guestBattleThemeElement == null) {
                        return null;
                    }
                    final IGuestBattleThemeElementConfig.IGuestBattleFirstConfig firstConfig = guestBattleThemeElement.getFirstConfig();
                    final IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig stragglerConfig = guestBattleThemeElement.getStragglerConfig();
                    final IImageModel roomBackground = guestBattleThemeElement.getRoomBackground();
                    final IImageModel playRuleImage = guestBattleThemeElement.getPlayRuleImage();
                    return new C0PWU(firstConfig, stragglerConfig, roomBackground, playRuleImage) { // from class: X.17hy
                        public final IGuestBattleThemeElementConfig.IGuestBattleFirstConfig LIZ;
                        public final IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig LIZIZ;
                        public final IImageModel LIZJ;
                        public final IImageModel LIZLLL;

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C21143917hy)) {
                                return false;
                            }
                            C21143917hy c21143917hy = (C21143917hy) obj;
                            return Intrinsics.areEqual(this.LIZ, c21143917hy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21143917hy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21143917hy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21143917hy.LIZLLL);
                        }

                        public final int hashCode() {
                            IGuestBattleThemeElementConfig.IGuestBattleFirstConfig iGuestBattleFirstConfig = this.LIZ;
                            int iHashCode = (iGuestBattleFirstConfig == null ? 0 : iGuestBattleFirstConfig.hashCode()) * 31;
                            IGuestBattleThemeElementConfig.IGuestBattleStragglerConfig iGuestBattleStragglerConfig = this.LIZIZ;
                            int iHashCode2 = (iHashCode + (iGuestBattleStragglerConfig == null ? 0 : iGuestBattleStragglerConfig.hashCode())) * 31;
                            IImageModel iImageModel = this.LIZJ;
                            int iHashCode3 = (iHashCode2 + (iImageModel == null ? 0 : iImageModel.hashCode())) * 31;
                            IImageModel iImageModel2 = this.LIZLLL;
                            return iHashCode3 + (iImageModel2 != null ? iImageModel2.hashCode() : 0);
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GuestBattleDress(firstConfig=");
                            sb.append(this.LIZ);
                            sb.append(", stragglerConfig=");
                            sb.append(this.LIZIZ);
                            sb.append(", roomBackground=");
                            sb.append(this.LIZJ);
                            sb.append(", playRuleImage=");
                            sb.append(this.LIZLLL);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = firstConfig;
                            this.LIZIZ = stragglerConfig;
                            this.LIZJ = roomBackground;
                            this.LIZLLL = playRuleImage;
                        }
                    };
                }
                IProfileSkinConfig profileSkinConfig = iDressModel.getProfileSkinConfig();
                if (profileSkinConfig == null) {
                    return null;
                }
                return new C956860atl(profileSkinConfig.getParallaxAssetId(), profileSkinConfig.getProfileDisplayAssetId(), profileSkinConfig.getOverallBgImg(), profileSkinConfig.getPanelOpenEffect(), profileSkinConfig.getPanelLoopEffect(), profileSkinConfig.getRightPng(), profileSkinConfig.getBorderPoint9(), profileSkinConfig.getBorderPng(), profileSkinConfig.getMainButtonPng(), profileSkinConfig.getMainButtonWebp());
            }
            IEnterEffectConfig enterEffectConfig = iDressModel.getEnterEffectConfig();
            if (enterEffectConfig == null) {
                return null;
            }
            long type = enterEffectConfig.getType();
            IImageModel icon = enterEffectConfig.getIcon();
            long avatarPos = enterEffectConfig.getAvatarPos();
            IText text = enterEffectConfig.getText();
            IImageModel textIcon = enterEffectConfig.getTextIcon();
            long animAssetId = enterEffectConfig.getAnimAssetId();
            IImageModel textIconOverlay = enterEffectConfig.getTextIconOverlay();
            long centerAnimAssetId = enterEffectConfig.getCenterAnimAssetId();
            IImageModel dynamicImage = enterEffectConfig.getDynamicImage();
            long mp4AnimAssetId = enterEffectConfig.getMp4AnimAssetId();
            long alignment = enterEffectConfig.getAlignment();
            long alignmentOffset = enterEffectConfig.getAlignmentOffset();
            IText template = enterEffectConfig.getTemplate();
            IDressProfilePreviewConfig profilePreviewConfig = enterEffectConfig.getProfilePreviewConfig();
            String avatarBorderDressId2 = enterEffectConfig.getAvatarBorderDressId();
            long alignment2 = enterEffectConfig.getAlignment();
            if (alignment2 == 0) {
                textAlignType = TextAlignType.Left;
            } else if (alignment2 == 1) {
                textAlignType = TextAlignType.Right;
            } else if (alignment2 == 2) {
                textAlignType = TextAlignType.Middle;
            } else {
                textAlignType = TextAlignType.Middle;
            }
            return new C1604570rkS(type, icon, avatarPos, text, textIcon, animAssetId, textIconOverlay, centerAnimAssetId, dynamicImage, mp4AnimAssetId, alignment, alignmentOffset, template, profilePreviewConfig, avatarBorderDressId2, textAlignType);
        }
        IAvatarBorderConfig avatarBorderConfig = iDressModel.getAvatarBorderConfig();
        if (avatarBorderConfig == null) {
            return null;
        }
        return new C1604960rl5(avatarBorderConfig.getAvatarBorder(), avatarBorderConfig.getThumbAvatarBorder());
    }
}
