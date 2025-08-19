package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.ui.LiveStickerDialog;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.LiveStickerDialogV2;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerRenderViewModel;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431480nFH {
    public static final List<String> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"search_sug", "search_sug_rec", "search_rec"});
    public final LiveEffectScene LIZ;
    public final Boolean LIZIZ;
    public LiveStickerDialog LIZJ;
    public LiveStickerDialogV2 LIZLLL;
    public C1427530n8u LJ;
    public InsertStickerInfo LJFF;
    public InterfaceC701040RVb LJI;

    public final LiveDialogFragment LIZJ() {
        if (this.LIZIZ.booleanValue()) {
            return this.LIZLLL;
        }
        return this.LIZJ;
    }

    public final void LIZ() {
        LiveStickerDialog liveStickerDialog = this.LIZJ;
        if (liveStickerDialog != null) {
            liveStickerDialog.clearSelectStatus();
        }
        StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(this.LIZ, StickerRenderViewModel.class);
        if (stickerRenderViewModel != null) {
            stickerRenderViewModel.g.setValue(null);
        }
    }

    public final boolean LJ() {
        if (this.LIZIZ.booleanValue()) {
            LiveStickerDialogV2 liveStickerDialogV2 = this.LIZLLL;
            if (liveStickerDialogV2 != null && liveStickerDialogV2.isShowing()) {
                return true;
            }
            return false;
        }
        LiveStickerDialog liveStickerDialog = this.LIZJ;
        if (liveStickerDialog != null && liveStickerDialog.isDialogShowing()) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(boolean z) {
        LiveStickerDialog liveStickerDialog;
        LiveStickerDialogV2 liveStickerDialogV2;
        if (this.LIZIZ.booleanValue()) {
            if (!z && (liveStickerDialogV2 = this.LIZLLL) != null) {
                liveStickerDialogV2.dismiss();
                return;
            }
            return;
        }
        LiveStickerDialog liveStickerDialog2 = this.LIZJ;
        if (liveStickerDialog2 == null || !liveStickerDialog2.shouldDismissWhenPause() || (liveStickerDialog = this.LIZJ) == null) {
            return;
        }
        liveStickerDialog.dismiss();
    }

    public C1431480nFH(LiveEffectContextFactoryDelegate$Type type, LiveEffectScene liveEffectScene) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        this.LIZ = liveEffectScene;
        this.LIZIZ = LiveEffectSettings.LIVE_EFFECT_ENABLE_STICKER_DIALOG_V2_FOR_ANCHOR.getValue();
    }

    public final void LIZLLL(final LiveEffectContextFactoryDelegate$Type type, String page, int i, LiveEffectScene liveEffectScene, int i2, Map<String, String> map, boolean z, final InterfaceC1431790nFm interfaceC1431790nFm) {
        int size;
        List listLIZ;
        LiveStickerDialog liveStickerDialog;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(liveEffectScene, "liveEffectScene");
        ArrayList arrayList = new ArrayList();
        if (LiveEffectSettings.LIVE_STICKER_SEARCH_ENABLE.getValue().booleanValue()) {
            arrayList.add(LiveStickerDialog.Companion.SpecialTabType.SEARCH);
        }
        LiveStickerDialog.Companion.SpecialTabType specialTabType = LiveStickerDialog.Companion.SpecialTabType.FAVORITE;
        arrayList.add(specialTabType);
        if (LiveEffectSettings.LIVE_ANCHOR_PREVIEW_ENABLE_CAMPAIGN_EFFECT_INSERT.getValue().booleanValue()) {
            arrayList.add(LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN);
        }
        if (z && (liveStickerDialog = this.LIZJ) != null) {
            liveStickerDialog.dismiss();
        }
        if (this.LIZIZ.booleanValue()) {
            C1427400n8h c1427400n8h = LiveStickerDialogV2.Companion;
            C1427410n8i c1427410n8i = new C1427410n8i() { // from class: X.0n8j
                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final InterfaceC1431790nFm LIZJ() {
                    return interfaceC1431790nFm;
                }

                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final InsertStickerInfo LIZ() {
                    return this.LJFF;
                }

                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final InterfaceC701040RVb LIZLLL() {
                    return this.LJI;
                }

                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final C1427530n8u LJJJI() {
                    return this.LJ;
                }

                @Override // X.InterfaceC1431810nFo
                public final Sticker LJI() {
                    List<String> list = LiveEffectContext.LJII;
                    return (Sticker) CollectionsKt___CollectionsKt.firstOrNull((List) C1435400nLb.LIZ(type).LIZ().getCurrentSticker(C1431860nFt.LIZJ));
                }

                @Override // X.C1427410n8i, X.InterfaceC1431810nFo
                public final void LJ(C1427530n8u status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    this.LJ = status;
                }
            };
            if (liveEffectScene == LiveEffectScene.Preview) {
                InterfaceC1424630n4E.LIZ.getClass();
                listLIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1424630n4E[]{new C1424610n4C(), new C1425200n59(), new C1431530nFM(), new InterfaceC1424630n4E() { // from class: X.0nFB
                    @Override // X.InterfaceC1424630n4E
                    public final void LIZ(C1425210n5A chain) {
                        Intrinsics.checkNotNullParameter(chain, "chain");
                        StickerRenderViewModel stickerRenderViewModel = (StickerRenderViewModel) C1431410nFA.LIZ(chain.LIZJ, StickerRenderViewModel.class);
                        if (stickerRenderViewModel != null) {
                            stickerRenderViewModel.Zk1(chain.LJ, false, chain.LJII, chain.LJFF);
                        }
                        chain.LIZ();
                    }
                }});
            } else {
                InterfaceC1424630n4E.LIZ.getClass();
                listLIZ = C1425190n58.LIZ();
            }
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new LiveStickerDialog.Companion.SpecialTabType[]{LiveStickerDialog.Companion.SpecialTabType.SEARCH, specialTabType, LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN});
            Boolean value = LiveEffectSettings.LIVE_ANCHOR_ENABLE_EFFECT_SECONDARY_CLASSIFICATION_FOR_ANCHOR.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.LIZLLL = C1427400n8h.LIZ(c1427400n8h, type, liveEffectScene, c1427410n8i, listLIZ, null, listListOf, null, value.booleanValue(), 176);
            return;
        }
        LiveStickerDialog.Companion companion = LiveStickerDialog.Companion;
        String panel = C1431860nFt.LIZJ;
        SettingKey<C1431490nFI> settingKey = LiveEffectSettings.LIVE_ANCHOR_STICKER_DIALOG_CONFIG;
        int iLIZ = settingKey.getValue().LIZ();
        int iLIZIZ = settingKey.getValue().LIZIZ();
        int iLIZLLL = settingKey.getValue().LIZLLL();
        int iLIZJ = settingKey.getValue().LIZJ();
        companion.getClass();
        Intrinsics.checkNotNullParameter(panel, "panel");
        LiveStickerDialog liveStickerDialog2 = new LiveStickerDialog();
        liveStickerDialog2.type = type;
        liveStickerDialog2.scene = i2;
        liveStickerDialog2.enterSourceType = i;
        liveStickerDialog2.panel = panel;
        liveStickerDialog2.page = page;
        liveStickerDialog2.specialTabList = arrayList;
        LiveStickerDialog.Companion.SpecialTabType specialTabType2 = LiveStickerDialog.Companion.SpecialTabType.SEARCH;
        liveStickerDialog2.enableSearch = arrayList.contains(specialTabType2);
        liveStickerDialog2.enableFavorite = arrayList.contains(specialTabType);
        liveStickerDialog2.searchTabPosition = arrayList.indexOf(specialTabType2);
        liveStickerDialog2.favoriteTabPosition = arrayList.indexOf(specialTabType);
        if (arrayList.contains(LiveStickerDialog.Companion.SpecialTabType.CAMPAIGN)) {
            size = arrayList.size() - 1;
        } else {
            size = arrayList.size();
        }
        liveStickerDialog2.defaultTabPosition = size;
        liveStickerDialog2.offScreenPageLimit = iLIZIZ;
        liveStickerDialog2.maxTabSize = iLIZLLL;
        liveStickerDialog2.maxStickerPerPage = iLIZ;
        liveStickerDialog2.searchCount = iLIZJ;
        liveStickerDialog2.mExtras = map;
        liveStickerDialog2.liveEffectScene = liveEffectScene;
        liveStickerDialog2.injectSelectSticker = null;
        liveStickerDialog2.defaultTabKey = "";
        liveStickerDialog2.commonAbility = interfaceC1431790nFm;
        this.LIZJ = liveStickerDialog2;
    }
}
