package X;

import X.C0NXN;
import X.C0NYP;
import X.C337620D5h;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import com.bytedance.android.ec.core.utils.LoginUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0NYA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYA {
    public static void LIZ(final Context fromAct, final Uri uri, final String uid, final String secUid, final String shopId, final String secShopId, final String entranceLocation, final String enterFrom, final String enterMethod, final String materialId, final String materialTitle, final String token, final boolean z, final String tempId, final String followStatus, final String customIds, final String customIdType, boolean z2, final String storeSourcePage, final String storeSourceMethod, final String storeGroupType, final String passThroughApi, final String logExtra, final String tabNameSecond, final String tabName, final String roomId, final String anchorId, final String pageType, final String tmpId, final String metaInfo, final String tabLabel, final String categoryId, final String tabType, final String pageVersion, final String preProductId, final String preGroupId, final String preRoomId, final String searchParams, final String str, final int i, final String entranceInfo) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(shopId, "shopId");
        Intrinsics.checkNotNullParameter(secShopId, "secShopId");
        Intrinsics.checkNotNullParameter(entranceLocation, "entranceLocation");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(materialId, "materialId");
        Intrinsics.checkNotNullParameter(materialTitle, "materialTitle");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(tempId, "tempId");
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
        Intrinsics.checkNotNullParameter(customIds, "customIds");
        Intrinsics.checkNotNullParameter(customIdType, "customIdType");
        Intrinsics.checkNotNullParameter(storeSourcePage, "storeSourcePage");
        Intrinsics.checkNotNullParameter(storeSourceMethod, "storeSourceMethod");
        Intrinsics.checkNotNullParameter(storeGroupType, "storeGroupType");
        Intrinsics.checkNotNullParameter(passThroughApi, "passThroughApi");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Intrinsics.checkNotNullParameter(tabNameSecond, "tabNameSecond");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(tmpId, "tmpId");
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(tabLabel, "tabLabel");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(pageVersion, "pageVersion");
        Intrinsics.checkNotNullParameter(preProductId, "preProductId");
        Intrinsics.checkNotNullParameter(preGroupId, "preGroupId");
        Intrinsics.checkNotNullParameter(preRoomId, "preRoomId");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        final String queryParameter = uri.getQueryParameter("live_user_act_params");
        if (queryParameter == null) {
            queryParameter = "";
        }
        final boolean z3 = false;
        CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(fromAct, z2, null, new Function1<Activity, Unit>() { // from class: com.bytedance.android.shopping.store.aggregate.ShopAggregatePageActivity$Companion$start$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Activity activity) {
                Activity it = activity;
                Intrinsics.checkNotNullParameter(it, "it");
                LoginUtil loginUtil = LoginUtil.INSTANCE;
                final String str2 = enterFrom;
                final String str3 = enterMethod;
                final String str4 = secShopId;
                final Context context = fromAct;
                final String str5 = shopId;
                final String str6 = uid;
                final String str7 = secUid;
                final String str8 = entranceLocation;
                final String str9 = materialId;
                final String str10 = materialTitle;
                final String str11 = token;
                final String str12 = tempId;
                final boolean z4 = z;
                final String str13 = followStatus;
                final boolean z5 = z3;
                final String str14 = tabNameSecond;
                final String str15 = tabName;
                final String str16 = str;
                final int i2 = i;
                final String str17 = roomId;
                final String str18 = anchorId;
                final String str19 = pageType;
                final String str20 = tmpId;
                final String str21 = metaInfo;
                final String str22 = tabLabel;
                final String str23 = categoryId;
                final String str24 = tabType;
                final String str25 = pageVersion;
                final Uri uri2 = uri;
                final String str26 = passThroughApi;
                final String str27 = storeSourcePage;
                final String str28 = storeGroupType;
                final String str29 = preGroupId;
                final String str30 = preProductId;
                final String str31 = preRoomId;
                final String str32 = queryParameter;
                final String str33 = customIds;
                final String str34 = customIdType;
                final String str35 = storeSourceMethod;
                final String str36 = logExtra;
                final String str37 = searchParams;
                final String str38 = entranceInfo;
                loginUtil.checkLogin(it, str2, str3, new Function0<Unit>() { // from class: com.bytedance.android.shopping.store.aggregate.ShopAggregatePageActivity$Companion$start$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        String str39;
                        ShopAggregateParam shopAggregateParam = new ShopAggregateParam(str4);
                        String str40 = str5;
                        String str41 = str6;
                        String str42 = str7;
                        String str43 = str8;
                        String str44 = str2;
                        String str45 = str3;
                        String str46 = str9;
                        String str47 = str10;
                        String str48 = str11;
                        String str49 = str12;
                        boolean z6 = z4;
                        String str50 = str13;
                        boolean z7 = z5;
                        String str51 = str14;
                        String str52 = str15;
                        String str53 = str16;
                        int i3 = i2;
                        String str54 = str17;
                        String str55 = str18;
                        String str56 = str19;
                        String str57 = str20;
                        String str58 = str21;
                        String str59 = str22;
                        String str60 = str23;
                        String str61 = str24;
                        String str62 = str25;
                        Uri uri3 = uri2;
                        String str63 = str26;
                        String str64 = str27;
                        String str65 = str28;
                        String str66 = str29;
                        String str67 = str30;
                        String str68 = str31;
                        String str69 = str32;
                        String str70 = str33;
                        String str71 = str34;
                        String str72 = str35;
                        String str73 = str36;
                        String str74 = str37;
                        shopAggregateParam.setShopId(str40);
                        shopAggregateParam.getStoreAccountParam().setUserId(str41);
                        shopAggregateParam.getStoreAccountParam().setSecUserId(str42);
                        shopAggregateParam.setEntranceLocation(str43);
                        shopAggregateParam.setEnterFrom(str44);
                        shopAggregateParam.setEnterMethod(str45);
                        shopAggregateParam.getProductBasicRequestParam().setMaterialId(str46);
                        shopAggregateParam.getStoreUIParam().setMaterialTitle(str47);
                        shopAggregateParam.getProductBasicRequestParam().setToken(str48);
                        shopAggregateParam.setTempId(str49);
                        shopAggregateParam.setShowAddCart(z6);
                        shopAggregateParam.setFollowStatus(StringsKt__StringNumberConversionsKt.toIntOrNull(str50));
                        shopAggregateParam.getProductBasicRequestParam().setCustom(z7);
                        shopAggregateParam.setTabNameSecond(str51);
                        shopAggregateParam.setTabName(str52);
                        shopAggregateParam.setTagData(str53);
                        shopAggregateParam.setSelectIndex(i3);
                        shopAggregateParam.setRoomId(str54);
                        shopAggregateParam.setAnchorId(str55);
                        shopAggregateParam.setPageType(str56);
                        shopAggregateParam.getProductBasicRequestParam().setTmpId(str57);
                        shopAggregateParam.setMetaInfo(str58);
                        shopAggregateParam.setTabLabel(str59);
                        shopAggregateParam.setCategoryId(str60);
                        shopAggregateParam.setClassificationTabType(str61);
                        if (Intrinsics.areEqual(str56, AggregatePageTypes.CLASSIFICATION.getType())) {
                            str39 = "classification_secondary_page";
                        } else {
                            str39 = "store_page";
                        }
                        shopAggregateParam.setPageName(str39);
                        shopAggregateParam.setPageVersion(str62);
                        shopAggregateParam.setProductCnt(C337620D5h.LJIILJJIL(uri3.getQueryParameter("product_cnt"), 0));
                        shopAggregateParam.putPassThroughParam("pass_through_api", C0NXN.LIZ(str63, str43, str64, str65, str66, str67, str68, str69));
                        shopAggregateParam.getProductBasicRequestParam().setCustomIds(str70);
                        shopAggregateParam.getProductBasicRequestParam().setCustomIdType(StringsKt__StringNumberConversionsKt.toIntOrNull(str71));
                        shopAggregateParam.setStoreSourcePage(str64);
                        shopAggregateParam.setStoreSourceMethod(str72);
                        shopAggregateParam.setSourceBtmToken(uri3.getQueryParameter("source_btm_token"));
                        shopAggregateParam.setStoreGroupType(str65);
                        String queryParameter2 = uri3.getQueryParameter("page_params");
                        if (queryParameter2 == null) {
                            queryParameter2 = "";
                        }
                        shopAggregateParam.setPageParams(queryParameter2);
                        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str73);
                        if (jSONObjectOrNull != null && C337620D5h.LIZJ(jSONObjectOrNull.optString("is_ec_shopping")) && Intrinsics.areEqual(jSONObjectOrNull.optString("is_ec_shopping"), ProfileManager.VERSION)) {
                            shopAggregateParam.setEcShare(true);
                            shopAggregateParam.setShareContent(jSONObjectOrNull.optString("share_content"));
                            shopAggregateParam.setShareObject(jSONObjectOrNull.optString("share_object"));
                        }
                        shopAggregateParam.setSearchParams(str74);
                        Intent intent = new Intent(context, (Class<?>) ShopAggregatePageActivity.class);
                        C0NYP.LJI(intent, str38, null);
                        Bundle bundle = new Bundle();
                        bundle.putSerializable("store_param", shopAggregateParam);
                        intent.putExtras(bundle);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }, AFLambdaS311S0000000_14.get$arr$(375));
    }
}
