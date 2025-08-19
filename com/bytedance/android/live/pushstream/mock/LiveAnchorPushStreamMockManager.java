package com.bytedance.android.live.pushstream.mock;

import X.C066Y;
import X.C1435400nLb;
import X.C1486650ogG;
import X.C1580330r7M;
import X.C289910BHu;
import X.InterfaceC1636390sZm;
import X.InterfaceC21236817wx;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModel;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.pushstream.mock.LiveAnchorPushStreamMockManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.api.IUtilsCommonService;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.DataEntryUrlBox;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS40S0000100_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes39.dex */
public final class LiveAnchorPushStreamMockManager {
    public static final Companion LIZ = new Companion();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public static final Map<Long, IGift> LIZLLL = new LinkedHashMap();

    @JvmStatic
    public static final void changeResolution(String str) {
        LIZ.changeResolution(str);
    }

    @JvmStatic
    public static final void changeResolution(String str, String str2) {
        LIZ.changeResolution(str, str2);
    }

    @JvmStatic
    public static final void changeVideoResolutionAndStreamSize(String str, String str2) {
        LIZ.changeVideoResolutionAndStreamSize(str, str2);
    }

    @JvmStatic
    public static final boolean checkApplyEffectListValid() {
        return LIZ.checkApplyEffectListValid();
    }

    @JvmStatic
    public static final String checkEffectRenderStatus(String str, String str2) {
        return LIZ.checkEffectRenderStatus(str, str2);
    }

    @JvmStatic
    public static final boolean checkGiftEffectResource(String str, String str2) {
        return LIZ.checkGiftEffectResource(str, str2);
    }

    @JvmStatic
    public static final boolean checkGiftResourceExist(String str) {
        return LIZ.checkGiftResourceExist(str);
    }

    @JvmStatic
    public static final String checkInteractEffectInfo(String str) {
        return LIZ.checkInteractEffectInfo(str);
    }

    @JvmStatic
    public static final void clearEffect(String str) {
        LIZ.clearEffect(str);
    }

    @JvmStatic
    public static final void downloadGiftEffect(String str, String str2) {
        LIZ.downloadGiftEffect(str, str2);
    }

    @JvmStatic
    public static final void enableEffectNotice(boolean z) {
        LIZ.enableEffectNotice(z);
    }

    @JvmStatic
    public static final void enableVideoMockPushStream(boolean z) {
        LIZ.enableVideoMockPushStream(z);
    }

    @JvmStatic
    public static final void fetchGiftAsset(String str) {
        LIZ.fetchGiftAsset(str);
    }

    @JvmStatic
    public static final Map<String, List<String>> getCurrentApplyEffect() {
        return LIZ.getCurrentApplyEffect();
    }

    @JvmStatic
    public static final Map<String, List<String>> getCurrentSelectedEffect() {
        return LIZ.getCurrentSelectedEffect();
    }

    @JvmStatic
    public static final String getDownloadedPath(String str) {
        return LIZ.getDownloadedPath(str);
    }

    @JvmStatic
    public static final void getInteractEffectInfo(String str) {
        LIZ.getInteractEffectInfo(str);
    }

    @JvmStatic
    public static final void openLiveBeautyPanel() {
        LIZ.openLiveBeautyPanel();
    }

    @JvmStatic
    public static final void openLiveEffectPanel() {
        LIZ.openLiveEffectPanel();
    }

    @JvmStatic
    public static final void removeEffectByID(String str, String str2) {
        LIZ.removeEffectByID(str, str2);
    }

    @JvmStatic
    public static final boolean removePkEffect(String str, String str2) {
        return LIZ.removePkEffect(str, str2);
    }

    @JvmStatic
    public static final boolean removeTopEffect(String str, String str2) {
        return LIZ.removeTopEffect(str, str2);
    }

    @JvmStatic
    public static final void renderEffect(String str, String str2) {
        LIZ.renderEffect(str, str2);
    }

    @JvmStatic
    public static final void renderGift(String str, boolean z) {
        LIZ.renderGift(str, z);
    }

    @JvmStatic
    public static final boolean renderGiftEffect(String str, String str2, String str3) {
        return LIZ.renderGiftEffect(str, str2, str3);
    }

    @JvmStatic
    public static final boolean renderGiftEffect(String str, String str2, String str3, String str4) {
        return LIZ.renderGiftEffect(str, str2, str3, str4);
    }

    @JvmStatic
    public static final boolean renderPkEffect(String str, String str2) {
        return LIZ.renderPkEffect(str, str2);
    }

    @JvmStatic
    public static final boolean renderTopEffect(String str, String str2) {
        return LIZ.renderTopEffect(str, str2);
    }

    @JvmStatic
    public static final void replaceMockVideo(String str) {
        LIZ.replaceMockVideo(str);
    }

    @JvmStatic
    public static final void replayMockVideo() {
        LIZ.replayMockVideo();
    }

    @JvmStatic
    public static final void sendEffectMessage(String str, String str2, String str3, String str4) {
        LIZ.sendEffectMessage(str, str2, str3, str4);
    }

    @JvmStatic
    public static final void sendGift(String str) {
        LIZ.sendGift(str);
    }

    @JvmStatic
    public static final void setMockVideoPath(String str) {
        LIZ.setMockVideoPath(str);
    }

    @JvmStatic
    public static final void setMockVideoSize(int i, int i2) {
        LIZ.setMockVideoSize(i, i2);
    }

    @JvmStatic
    public static final void setPreviewMockConfig(long j, long j2) {
        LIZ.setPreviewMockConfig(j, j2);
    }

    @JvmStatic
    public static final void showCustomToast(String str) {
        LIZ.showCustomToast(str);
    }

    @JvmStatic
    public static final void showToast(String str) {
        LIZ.showToast(str);
    }

    @JvmStatic
    public static final void switchPanelOn(String str) {
        LIZ.switchPanelOn(str);
    }

    public static final class Companion {
        @JvmStatic
        public final boolean checkApplyEffectListValid() {
            return true;
        }

        @JvmStatic
        public final void openLiveBeautyPanel() {
        }

        @JvmStatic
        public final void openLiveEffectPanel() {
        }

        @JvmStatic
        public final void replayMockVideo() {
        }

        @JvmStatic
        public final Map<String, List<String>> getCurrentApplyEffect() {
            return MapsKt__MapsKt.emptyMap();
        }

        @JvmStatic
        public final Map<String, List<String>> getCurrentSelectedEffect() {
            return MapsKt__MapsKt.emptyMap();
        }

        @JvmStatic
        public final void enableVideoMockPushStream(boolean z) {
        }

        @JvmStatic
        public final void changeResolution(String percent) {
            Intrinsics.checkNotNullParameter(percent, "percent");
        }

        @JvmStatic
        public final boolean checkGiftResourceExist(String giftId) {
            Intrinsics.checkNotNullParameter(giftId, "giftId");
            return false;
        }

        @JvmStatic
        public final String checkInteractEffectInfo(String effectID) {
            Intrinsics.checkNotNullParameter(effectID, "effectID");
            return "";
        }

        @JvmStatic
        public final void clearEffect(String panel) {
            Intrinsics.checkNotNullParameter(panel, "panel");
        }

        @JvmStatic
        public final void getInteractEffectInfo(String effectID) {
            Intrinsics.checkNotNullParameter(effectID, "effectID");
        }

        @JvmStatic
        public final void setMockVideoPath(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
        }

        @JvmStatic
        public final void switchPanelOn(String panel) {
            Intrinsics.checkNotNullParameter(panel, "panel");
        }

        @JvmStatic
        public final void enableEffectNotice(boolean z) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_EFFECT_DEGRADE_NOTICE_WINDOW_SWITCH;
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
        }

        @JvmStatic
        public final void replaceMockVideo(String path) {
            Intrinsics.checkNotNullParameter(path, "path");
            RxBus.LIZJ().LIZ(new Object(path) { // from class: X.0nPW
                {
                    Intrinsics.checkNotNullParameter(path, "path");
                }
            });
            ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).showCenterToast("替换视频源");
        }

        @JvmStatic
        public final void showCustomToast(String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).makeShowCustomToast(content, 3000, true);
        }

        @JvmStatic
        public final void showToast(String toastText) {
            Intrinsics.checkNotNullParameter(toastText, "toastText");
            ((IUtilsCommonService) ServiceManager.LJIIJ(IUtilsCommonService.class)).showCenterToast(toastText);
        }

        @JvmStatic
        public final void sendGift(String giftId) {
            Intrinsics.checkNotNullParameter(giftId, "giftId");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(giftId);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).PZ((IGift) ((LinkedHashMap) LiveAnchorPushStreamMockManager.LIZLLL).get(Long.valueOf(jLongValue)), jLongValue);
            }
        }

        public static void LIZ(IGift iGift) {
            if (iGift == null) {
                return;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(Long.valueOf(iGift.getPrimaryEffectId()));
            List<Long> requiredAssets = iGift.getRequiredAssets();
            if (requiredAssets != null && (!requiredAssets.isEmpty())) {
                linkedHashSet.addAll(requiredAssets);
            }
            List<Long> assetIds = iGift.getAssetIds();
            if (assetIds != null && (!assetIds.isEmpty())) {
                linkedHashSet.addAll(assetIds);
            }
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).downloadAssets("test_api", ((Number) it.next()).longValue(), null, 1000, AssetDownloadPriority.OPEN_DIY_PAGE);
            }
        }

        @JvmStatic
        public final void fetchGiftAsset(String giftId) {
            Intrinsics.checkNotNullParameter(giftId, "giftId");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(giftId);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).syncAssetsList("test_api", 2);
                IGift iGiftFindGiftById = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).findGiftById(jLongValue);
                if (iGiftFindGiftById == null) {
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).Km(jLongValue).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS40S0000100_43(jLongValue, 3), 148));
                } else {
                    LIZ(iGiftFindGiftById);
                    LiveAnchorPushStreamMockManager.LIZLLL.put(Long.valueOf(jLongValue), iGiftFindGiftById);
                }
            }
        }

        @JvmStatic
        public final String getDownloadedPath(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            Map<String, String> map = LiveAnchorPushStreamMockManager.LIZJ;
            String str = (String) ((LinkedHashMap) map).get(url);
            String str2 = "";
            if (str == null) {
                str = "";
            }
            if (str.length() == 0) {
                ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).w91(url);
            } else {
                str2 = str;
            }
            ALogger.e("LiveAnchorPushStreamMockManager", map.toString());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDownloadedPath, url ");
            sb.append(url);
            sb.append(", ret ");
            sb.append(str2);
            ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
            return str2;
        }

        @JvmStatic
        public final void setMockVideoSize(int i, int i2) {
        }

        @JvmStatic
        public final void setPreviewMockConfig(long j, long j2) {
        }

        @JvmStatic
        public final void renderGift(String giftID, boolean z) {
            Intrinsics.checkNotNullParameter(giftID, "giftID");
        }

        @JvmStatic
        public final void changeResolution(String widthPercent, String heightPercent) {
            Intrinsics.checkNotNullParameter(widthPercent, "widthPercent");
            Intrinsics.checkNotNullParameter(heightPercent, "heightPercent");
        }

        @JvmStatic
        public final void changeVideoResolutionAndStreamSize(String width, String height) {
            Intrinsics.checkNotNullParameter(width, "width");
            Intrinsics.checkNotNullParameter(height, "height");
        }

        @JvmStatic
        public final String checkEffectRenderStatus(String panel, String effectID) {
            Intrinsics.checkNotNullParameter(panel, "panel");
            Intrinsics.checkNotNullParameter(effectID, "effectID");
            return "";
        }

        @JvmStatic
        public final void removeEffectByID(String panel, String effectId) {
            Intrinsics.checkNotNullParameter(panel, "panel");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
        }

        @JvmStatic
        public final void renderEffect(String effectID, String panel) {
            Intrinsics.checkNotNullParameter(effectID, "effectID");
            Intrinsics.checkNotNullParameter(panel, "panel");
        }

        public static Sticker LIZIZ(long j, String str) {
            boolean zIsHighCostAsset;
            Sticker sticker = new Sticker();
            sticker.setId(j);
            sticker.setEffectId(sticker.getEffectId());
            sticker.setUnzipPath(str);
            sticker.setStickerPanel("effect_gift");
            IAssetsModel iAssetsModelWa = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager().Wa(j);
            if (iAssetsModelWa instanceof IMainAssetModel) {
                zIsHighCostAsset = iAssetsModelWa.isHighCostAsset();
            } else {
                zIsHighCostAsset = false;
            }
            sticker.setHighCost(zIsHighCostAsset);
            return sticker;
        }

        @JvmStatic
        public final boolean checkGiftEffectResource(String url, String effectId) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (url.length() > 0) {
                ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).Qz0(url);
                return false;
            }
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effectId);
            if (longOrNull == null) {
                return false;
            }
            long jLongValue = longOrNull.longValue();
            IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
            if (iGiftServiceExternal != null && iGiftServiceExternal.isAssetsDownloaded("effects", jLongValue)) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final boolean removePkEffect(String url, String effectId) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (url.length() > 0) {
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-removePkEffect, start render with url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoAssetsTest-removePkEffect, checkGiftEffectResource ");
                sb.append(checkGiftEffectResource(url, effectId));
                ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).mP(url);
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderPkEffect, render failed: target effectId is null");
            }
            return false;
        }

        @JvmStatic
        public final boolean removeTopEffect(String url, String effectId) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (url.length() > 0) {
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-removeTopEffect, start render with url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoAssetsTest-removeTopEffect, checkGiftEffectResource ");
                sb.append(checkGiftEffectResource(url, effectId));
                ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).mP(url);
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderTopEffect, render failed: target effectId is null");
            }
            return false;
        }

        @JvmStatic
        public final void downloadGiftEffect(final String url, String effectId) {
            IGiftServiceExternal iGiftServiceExternal;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(DataEntryUrlBox.TYPE);
            sb.append(url);
            sb.append(", effectId ");
            sb.append(effectId);
            ALogger.e("downloadGiftEffect", StringBuilderCache.release(sb));
            if (url.length() > 0) {
                InterfaceC21236817wx interfaceC21236817wx = (InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class);
                new C1580330r7M() { // from class: X.17zq
                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void LIZ(long j) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadGiftEffect, onCancel: resourceId ");
                        sb2.append(j);
                        ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void onFailed(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        super.onFailed(t2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadGiftEffect, onFailed:  ");
                        sb2.append(t2.getMessage());
                        ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    }

                    @Override // X.C1580330r7M, X.InterfaceC21212917t6
                    public final void LIZLLL(long j, String path) {
                        Intrinsics.checkNotNullParameter(path, "path");
                        LiveAnchorPushStreamMockManager.LIZJ.put(url, path);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("downloadGiftEffect, onResult: resourceId ");
                        sb2.append(j);
                        sb2.append(", path ");
                        sb2.append(path);
                        ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    }
                };
                interfaceC21236817wx.qH(url);
                return;
            }
            boolean zCheckGiftEffectResource = checkGiftEffectResource("", effectId);
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effectId);
            if (longOrNull != null) {
                long jLongValue = longOrNull.longValue();
                if (!zCheckGiftEffectResource && (iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)) != null) {
                    iGiftServiceExternal.downloadAssets("effects", jLongValue, new C1580330r7M() { // from class: X.17zr
                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void LIZ(long j) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("downloadGiftEffect 2, onCancel: resourceId ");
                            sb2.append(j);
                            ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                        }

                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void onFailed(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            super.onFailed(t2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("downloadGiftEffect 2, onFailed:  ");
                            sb2.append(t2.getMessage());
                            ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                        }

                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void LIZLLL(long j, String path) {
                            Intrinsics.checkNotNullParameter(path, "path");
                            LiveAnchorPushStreamMockManager.LIZJ.put(url, path);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("downloadGiftEffect 2, onResult: resourceId ");
                            sb2.append(j);
                            sb2.append(", path ");
                            sb2.append(path);
                            ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                        }
                    }, 4);
                }
            }
        }

        @JvmStatic
        public final boolean renderPkEffect(String url, String effectId) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (url.length() > 0) {
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderPkEffect, start render with url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoAssetsTest-renderPkEffect, checkGiftEffectResource ");
                sb.append(checkGiftEffectResource(url, effectId));
                ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                if (checkGiftEffectResource(url, effectId)) {
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).w91(url);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AutoAssetsTest-renderPkEffect, get AssetPath ");
                    sb2.append((String) null);
                    ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).mP(url);
                    ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderPkEffect, render failed: target effectId is null");
                    return false;
                }
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderPkEffect, render failed: checkGiftEffectResource failed");
            }
            return false;
        }

        @JvmStatic
        public final boolean renderTopEffect(String url, String effectId) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (url.length() > 0) {
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderTopEffect, start render with url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoAssetsTest-renderTopEffect, checkGiftEffectResource ");
                sb.append(checkGiftEffectResource(url, effectId));
                ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                if (checkGiftEffectResource(url, effectId)) {
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).w91(url);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AutoAssetsTest-renderTopEffect, get AssetPath ");
                    sb2.append((String) null);
                    ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).mP(url);
                    ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderTopEffect, render failed: target effectId is null");
                    return false;
                }
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderTopEffect, render failed: checkGiftEffectResource failed");
            }
            return false;
        }

        @JvmStatic
        public final boolean renderGiftEffect(String url, String effectId, String duration) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(duration, "duration");
            return renderGiftEffect(url, effectId, duration, "0");
        }

        @JvmStatic
        public final void sendEffectMessage(String messageType, String arg1, String arg2, String arg3) {
            Intrinsics.checkNotNullParameter(messageType, "messageType");
            Intrinsics.checkNotNullParameter(arg1, "arg1");
            Intrinsics.checkNotNullParameter(arg2, "arg2");
            Intrinsics.checkNotNullParameter(arg3, "arg3");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void LIZJ(Sticker sticker, long j, boolean z, int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPlayGift duration ");
            sb.append(j);
            sb.append(", autoStop ");
            sb.append(z);
            sb.append(" channel ");
            sb.append(i);
            ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "effect_gift";
            if (i == -1) {
                objectRef.element = "effect_gift_top_effect";
            } else if (i == 1) {
                objectRef.element = "effect_gift_special";
            } else if (i == 2) {
                objectRef.element = "effect_interact_gift_pk_env";
            }
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().addCurrentSticker((String) objectRef.element, sticker, "LiveAnchorPushStreamMockManager_renderGift");
            RxBus.LIZJ().LIZ(new C066Y("播放中"));
            if (z) {
                MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0n26
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ALogger.e("LiveAnchorPushStreamMockManager", "removeCurrentPanelSticker");
                        List<String> list2 = LiveEffectContext.LJII;
                        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().removeCurrentPanelSticker(objectRef.element, "LiveAnchorPushStreamMockManager_renderGift");
                        RxBus.LIZJ().LIZ(new C066Y("已播放"));
                    }
                }, j);
            }
        }

        @JvmStatic
        public final boolean renderGiftEffect(String url, String effectId, String duration, String channel) {
            boolean z;
            Long longOrNull;
            String assetsPath;
            long jLongValue;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            Intrinsics.checkNotNullParameter(duration, "duration");
            Intrinsics.checkNotNullParameter(channel, "channel");
            int iIntValue = 0;
            if (url.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderGiftEffect, start render with url");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AutoAssetsTest-renderGiftEffect, checkGiftEffectResource ");
                sb.append(checkGiftEffectResource(url, effectId));
                ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                if (checkGiftEffectResource(url, effectId)) {
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).w91(url);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AutoAssetsTest-renderGiftEffect, get AssetPath ");
                    sb2.append((String) null);
                    ALogger.e("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb2));
                    ((InterfaceC21236817wx) C1486650ogG.LIZJ(InterfaceC21236817wx.class)).mP(url);
                    ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderGiftEffect, render failed: target effectId is null");
                    return false;
                }
                ALogger.e("LiveAnchorPushStreamMockManager", "AutoAssetsTest-renderGiftEffect, render failed: checkGiftEffectResource failed");
                return false;
            }
            if (checkGiftEffectResource("", effectId) && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(effectId)) != null) {
                long jLongValue2 = longOrNull.longValue();
                IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
                if (iGiftServiceExternal != null && (assetsPath = iGiftServiceExternal.getAssetsPath("effects", jLongValue2)) != null && assetsPath.length() != 0) {
                    Sticker stickerLIZIZ = LIZIZ(jLongValue2, assetsPath);
                    Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(duration);
                    if (longOrNull2 != null) {
                        jLongValue = longOrNull2.longValue();
                    } else {
                        jLongValue = PageSessionHandleDelay.DEFAULT;
                    }
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(channel);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    }
                    LIZJ(stickerLIZIZ, jLongValue, true, iIntValue);
                    return true;
                }
            }
            return false;
        }
    }
}
