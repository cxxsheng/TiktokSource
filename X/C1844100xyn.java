package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelLiveTrackFixSetting;
import com.ss.android.ugc.aweme.im.internal.IContactSelectService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.selectpanel.internal.ContactSelectService;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.experiment.IMShareVideoSuccessMobFixExp;
import com.ss.android.ugc.aweme.im.service.model.AvatarAttachedType;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.ChooseMode;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.service.IIMContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844100xyn implements InterfaceC1034410cuq {
    @Override // X.InterfaceC1034410cuq
    public final void LIZ(Context context, C1034450cuu c1034450cuu, final C1082370eAC config, IMContact iMContact, IMShareContactType itemType, C776290UQm c776290UQm) {
        InterfaceC1840010xsC interfaceC1840010xsC;
        IContactSelectService iContactSelectServiceLIZ;
        IImShareCallback iImShareCallback;
        ShowType showType;
        LinkedHashSet linkedHashSet;
        List<IMContact> listZk1;
        String string;
        String aid;
        String authorUid;
        Bundle extras;
        Bundle extras2;
        Context context2;
        List<IMContact> listZk12;
        Bundle extras3;
        Bundle extras4;
        String string2;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        final Aweme awemeExtractAwemeFromSharePackage = platformAbility.getShare().extractAwemeFromSharePackage(config.LIZLLL);
        SharePackage sharePackage = config.LIZLLL;
        if (sharePackage != null) {
            if (C1708780uSX.LIZ()) {
                string2 = "click_share_button_more";
            } else {
                string2 = sharePackage.getExtras().getString("enter_method", "");
            }
            sharePackage.getExtras().putString("enter_method", string2);
            sharePackage.getExtras().putString("platform", "chat_list");
            if (platformAbility.getNearby().LIZ(awemeExtractAwemeFromSharePackage)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            sharePackage.setLocal(str);
            sharePackage.setDistanceKm(platformAbility.getNearby().LIZLLL(awemeExtractAwemeFromSharePackage, TokenCert.Companion.with("bpea-nearby_to_more_friend_share_get_mob_distance_from_cache")));
        }
        SharePackage sharePackage2 = config.LIZLLL;
        if (sharePackage2 != null && (extras4 = sharePackage2.getExtras()) != null) {
            extras4.putBoolean("hideToast", true);
        }
        boolean zLIZ = C1839400xrD.LIZ();
        if (IMShareVideoSuccessMobFixExp.LIZ() && sharePackage2 != null && (extras3 = sharePackage2.getExtras()) != null) {
            extras3.putString("click_from", "more");
        }
        if (config.LJIIJ != null && config.LJIIJJI) {
            interfaceC1840010xsC = new InterfaceC1840010xsC() { // from class: X.0e5D
                @Override // X.InterfaceC1840010xsC
                public final void onDialogDismiss() {
                    Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2 = config.LJIIJ;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.DISMISS_DIALOG, null);
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void onDialogShow() {
                    Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2 = config.LJIIJ;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.ON_DIALOG_SHOW, null);
                    }
                }

                @Override // X.InterfaceC1840010xsC
                public final void LIZJ(Bundle data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    Function2<? super LongPressPanelClickEvent, ? super Bundle, Unit> function2 = config.LJIIJ;
                    if (function2 != null) {
                        function2.invoke(LongPressPanelClickEvent.CLICK_IM_SHARE, data);
                    }
                }
            };
        } else {
            interfaceC1840010xsC = config.LJIL;
        }
        String string3 = null;
        boolean z = false;
        if (config.LJJI) {
            IIMInternalService.Companion.getClass();
            IIMContactSelectPanelService contactSelectPanelService = C1844710xzm.LIZ().getContactSelectPanelService();
            Fragment fragment = config.LIZIZ;
            if (fragment != null) {
                context2 = fragment.getContext();
            } else {
                context2 = null;
            }
            EnterRelationParams.V2.getClass();
            EnterRelationParams.Builder builderLIZ = EnterRelationParams.Companion.LIZ(20, null);
            builderLIZ.LIZ.z = 3;
            SharePackage sharePackage3 = config.LIZLLL;
            if (sharePackage3 != null) {
                if (IMShareVideoSuccessMobFixExp.LIZ()) {
                    sharePackage3.getExtras().putString("click_from", "more");
                }
            } else {
                sharePackage3 = null;
            }
            builderLIZ.LIZ.b = sharePackage3;
            if (c1034450cuu != null) {
                listZk12 = c1034450cuu.Zk1();
            } else {
                listZk12 = null;
            }
            builderLIZ.LIZ.x = new LinkedHashSet<>(listZk12);
            ListParams.Builder builder = new ListParams.Builder();
            builder.chatIconLocation("more_share");
            builder.avatarAttachedType(CollectionsKt__CollectionsKt.mutableListOf(AvatarAttachedType.ONLINE));
            ListParams listParams = builder.build();
            Intrinsics.checkNotNullParameter(listParams, "listParams");
            EnterRelationParams enterRelationParams = builderLIZ.LIZ;
            enterRelationParams.a = listParams;
            contactSelectPanelService.enterChooseContact(context2, enterRelationParams);
        } else {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactSelectService.class, false);
            if (serviceFromMap != null) {
                iContactSelectServiceLIZ = (IContactSelectService) serviceFromMap;
            } else {
                iContactSelectServiceLIZ = ContactSelectService.LIZ();
            }
            if (platformAbility.getShare().isMiniLunaSharePackage(config.LIZLLL)) {
                iImShareCallback = config.LJIIIZ;
            } else if (((Boolean) IMSharePanelLiveTrackFixSetting.LIZ.getValue()).booleanValue() && platformAbility.getShare().isLiveSharePackage(config.LIZLLL)) {
                iImShareCallback = config.LJIIIZ;
            } else {
                iImShareCallback = null;
            }
            Callback callback = new Callback() { // from class: X.0xz4
                @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                public final void run(Object obj) {
                    String aid2;
                    if (((RelationPanelData) obj).getShareStatus() == 1) {
                        InterfaceC1854590yFi poi = PlatformAbility.LIZIZ.getPoi();
                        Aweme aweme = awemeExtractAwemeFromSharePackage;
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        poi.LJ(aid2);
                    }
                }
            };
            if (zLIZ) {
                showType = ShowType.SHORT_NEW;
            } else {
                showType = ShowType.SHORT;
            }
            if (ABTestSelectPanelUIRefactor.LIZ()) {
                if (c1034450cuu != null) {
                    listZk1 = c1034450cuu.Zk1();
                } else {
                    listZk1 = null;
                }
                linkedHashSet = new LinkedHashSet(listZk1);
            } else {
                linkedHashSet = null;
            }
            ChatEnterParams chatEnterParams = new ChatEnterParams();
            chatEnterParams.setEnterChatWithFloatMode(true);
            if (c776290UQm != null) {
                z = c776290UQm.LIZ;
            }
            chatEnterParams.setSearchAutoFocus(z);
            iContactSelectServiceLIZ.enterChooseContactForFeedMore(context, sharePackage2, iImShareCallback, "share_panel_more", "direct_share_more", callback, "8", showType, new ChooseMode.Button("分享"), false, false, null, null, linkedHashSet, true, true, chatEnterParams, false, interfaceC1840010xsC, config.LJIIJJI, false);
        }
        SharePackage sharePackage4 = config.LIZLLL;
        if (sharePackage4 != null && (extras2 = sharePackage4.getExtras()) != null) {
            string3 = extras2.getString(ExtraKey.enterFrom.getValue(), "");
        }
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", string3);
        SharePackage sharePackage5 = config.LIZLLL;
        if (sharePackage5 == null || (extras = sharePackage5.getExtras()) == null || (string = extras.getString("enter_method", "")) == null) {
            string = "";
        }
        c1849320y7DLJI.LJJIFFI("enter_method", string);
        if (awemeExtractAwemeFromSharePackage == null || (aid = awemeExtractAwemeFromSharePackage.getAid()) == null) {
            aid = "";
        }
        c1849320y7DLJI.LJJIFFI("group_id", aid);
        if (awemeExtractAwemeFromSharePackage == null || (authorUid = awemeExtractAwemeFromSharePackage.getAuthorUid()) == null) {
            authorUid = "";
        }
        c1849320y7DLJI.LJJIFFI("author_id", authorUid);
        mobEvent.onEventV3("click_more_trans_layer", c1849320y7DLJI.builder());
        InterfaceC1034380cun interfaceC1034380cun = config.LJIIIIZZ;
        if (interfaceC1034380cun != null) {
            interfaceC1034380cun.LJ(itemType, iMContact);
        }
    }
}
