package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.base.HybridKitType;
import com.bytedance.lynx.hybrid.param.HybridSchemaParam;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0qen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562620qen {
    public static final HybridSchemaParam LIZ(String str) throws Exception {
        HybridSchemaParam hybridSchemaParam;
        boolean z;
        boolean z2;
        Integer intOrNull;
        int iIntValue;
        boolean z3;
        boolean z4;
        int iIntValue2;
        boolean z5;
        int iIntValue3;
        boolean z6;
        boolean z7;
        boolean z8;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        Integer intOrNull6;
        Integer intOrNull7;
        int iIntValue4;
        boolean z9;
        boolean z10;
        int iIntValue5;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Integer intOrNull8;
        Integer intOrNull9;
        Integer intOrNull10;
        Integer intOrNull11;
        Integer intOrNull12;
        Integer intOrNull13;
        Integer intOrNull14;
        Integer intOrNull15;
        Integer intOrNull16;
        Integer intOrNull17;
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "uri");
        int i = C1563130qfc.LIZ[C1563050qfU.LIZ(uri).ordinal()];
        int iIntValue6 = -1;
        String str2 = "";
        Integer intOrNull18 = null;
        int iIntValue7 = 0;
        z = false;
        z = false;
        boolean z15 = false;
        iIntValue7 = 0;
        int iIntValue8 = 1;
        if (i != 1) {
            if (i == 2) {
                hybridSchemaParam = new HybridSchemaParam(HybridKitType.WEB);
                String queryParameter = uri.getQueryParameter("ignore_cache_policy");
                if (queryParameter != null && (intOrNull17 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
                    iIntValue4 = intOrNull17.intValue();
                } else {
                    iIntValue4 = 0;
                }
                hybridSchemaParam.setIgnoreCachePolicy(iIntValue4);
                String queryParameter2 = uri.getQueryParameter("disable_save_image");
                if (queryParameter2 != null && (intOrNull16 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2)) != null && intOrNull16.intValue() == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                hybridSchemaParam.setDisableSaveImage(z9);
                String queryParameter3 = uri.getQueryParameter("__use_ttnet");
                if (queryParameter3 != null && (intOrNull15 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter3)) != null) {
                    iIntValue6 = intOrNull15.intValue();
                }
                hybridSchemaParam.set_useTtnet(iIntValue6);
                String queryParameter4 = uri.getQueryParameter("sec_link_scene");
                if (queryParameter4 == null) {
                    queryParameter4 = "";
                }
                hybridSchemaParam.setSecLinkScene(queryParameter4);
                String queryParameter5 = uri.getQueryParameter("need_sec_link");
                if (queryParameter5 != null && (intOrNull14 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter5)) != null && intOrNull14.intValue() == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                hybridSchemaParam.setNeedSecLink(z10);
                String queryParameter6 = uri.getQueryParameter("auto_play_bgm");
                if (queryParameter6 != null && (intOrNull13 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter6)) != null) {
                    iIntValue5 = intOrNull13.intValue();
                } else {
                    iIntValue5 = 0;
                }
                hybridSchemaParam.setAutoPlayBgm(iIntValue5);
                String queryParameter7 = uri.getQueryParameter("hide_system_video_poster");
                if (queryParameter7 != null && (intOrNull12 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter7)) != null && intOrNull12.intValue() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                hybridSchemaParam.setHideSystemVideoPoster(z11);
                String queryParameter8 = uri.getQueryParameter("append_common_params");
                if (queryParameter8 != null && (intOrNull11 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter8)) != null && intOrNull11.intValue() == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                hybridSchemaParam.setAppendCommonParams(z12);
                String queryParameter9 = uri.getQueryParameter("use_preload_resource_h5");
                if (queryParameter9 != null && (intOrNull10 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter9)) != null && intOrNull10.intValue() == 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                hybridSchemaParam.setUsePreloadResourceH5(z13);
                String queryParameter10 = uri.getQueryParameter("redirect_cdn_by_region");
                if (queryParameter10 != null && (intOrNull9 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter10)) != null && intOrNull9.intValue() == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                hybridSchemaParam.setCdnRegionRedirect(z14);
                String queryParameter11 = uri.getQueryParameter("redirect_regions");
                if (queryParameter11 == null) {
                    queryParameter11 = "";
                }
                hybridSchemaParam.setRedirectRegions(queryParameter11);
                String queryParameter12 = uri.getQueryParameter("resource_ctrl_all");
                if (queryParameter12 != null && (intOrNull8 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter12)) != null && intOrNull8.intValue() == 1) {
                    z15 = true;
                }
                hybridSchemaParam.setResourceCtrlAll(Boolean.valueOf(z15));
            } else {
                throw new Exception("Illegal Type");
            }
        } else {
            hybridSchemaParam = new HybridSchemaParam(HybridKitType.LYNX);
            String queryParameter13 = uri.getQueryParameter("enable_canvas");
            if (queryParameter13 != null) {
                z = Boolean.parseBoolean(queryParameter13);
            } else {
                z = false;
            }
            hybridSchemaParam.setEnableCanvas(z);
            String queryParameter14 = uri.getQueryParameter("force_h5");
            if (queryParameter14 != null) {
                z2 = Boolean.parseBoolean(queryParameter14);
            } else {
                z2 = false;
            }
            hybridSchemaParam.setForceH5(z2);
            String queryParameter15 = uri.getQueryParameter("group");
            if (queryParameter15 == null) {
                queryParameter15 = "";
            }
            hybridSchemaParam.setGroup(queryParameter15);
            String queryParameter16 = uri.getQueryParameter("initial_data");
            if (queryParameter16 == null) {
                queryParameter16 = "";
            }
            hybridSchemaParam.setInitialData(queryParameter16);
            String queryParameter17 = uri.getQueryParameter("preloadFonts");
            if (queryParameter17 == null) {
                queryParameter17 = "";
            }
            hybridSchemaParam.setPreloadFonts(queryParameter17);
            String queryParameter18 = uri.getQueryParameter("lynxview_width");
            if (queryParameter18 != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter18);
            } else {
                intOrNull = null;
            }
            hybridSchemaParam.setLynxviewWidth(intOrNull);
            String queryParameter19 = uri.getQueryParameter("lynxview_height");
            if (queryParameter19 != null) {
                intOrNull18 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter19);
            }
            hybridSchemaParam.setLynxviewHeight(intOrNull18);
            String queryParameter20 = uri.getQueryParameter("preset_width");
            if (queryParameter20 != null && (intOrNull6 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter20)) != null) {
                iIntValue = intOrNull6.intValue();
            } else {
                iIntValue = -1;
            }
            hybridSchemaParam.setPresetWidth(iIntValue);
            String queryParameter21 = uri.getQueryParameter("preset_height");
            if (queryParameter21 != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter21)) != null) {
                iIntValue6 = intOrNull5.intValue();
            }
            hybridSchemaParam.setPresetHeight(iIntValue6);
            String queryParameter22 = uri.getQueryParameter("preset_safe_point");
            if (queryParameter22 != null) {
                z3 = Boolean.parseBoolean(queryParameter22);
            } else {
                z3 = false;
            }
            hybridSchemaParam.setPresetSafePoint(z3);
            String queryParameter23 = uri.getQueryParameter("share_group");
            if (queryParameter23 != null) {
                z4 = Boolean.parseBoolean(queryParameter23);
            } else {
                z4 = false;
            }
            hybridSchemaParam.setShareGroup(z4);
            String queryParameter24 = uri.getQueryParameter("thread_strategy");
            if (queryParameter24 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter24)) != null) {
                iIntValue2 = intOrNull4.intValue();
            } else {
                iIntValue2 = 0;
            }
            hybridSchemaParam.setThreadStrategy(iIntValue2);
            String queryParameter25 = uri.getQueryParameter("ui_running_mode");
            if (queryParameter25 != null) {
                z5 = Boolean.parseBoolean(queryParameter25);
            } else {
                z5 = true;
            }
            hybridSchemaParam.setUiRunningMode(z5);
            String queryParameter26 = uri.getQueryParameter("enable_prefetch");
            if (queryParameter26 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter26)) != null) {
                iIntValue3 = intOrNull3.intValue();
            } else {
                iIntValue3 = 0;
            }
            hybridSchemaParam.setEnablePrefetch(iIntValue3);
            String queryParameter27 = uri.getQueryParameter("enable_pending_js_task");
            if (queryParameter27 != null) {
                z6 = Boolean.parseBoolean(queryParameter27);
            } else {
                z6 = false;
            }
            hybridSchemaParam.setEnablePendingJsTask(z6);
            String queryParameter28 = uri.getQueryParameter("enable_js_runtime");
            if (queryParameter28 != null) {
                z7 = Boolean.parseBoolean(queryParameter28);
            } else {
                z7 = true;
            }
            hybridSchemaParam.setEnableJSRuntime(z7);
            String queryParameter29 = uri.getQueryParameter("parallel_fetch_resource");
            if (queryParameter29 != null) {
                z8 = Boolean.parseBoolean(queryParameter29);
            } else {
                z8 = false;
            }
            hybridSchemaParam.setParallelFetchResource(z8);
            String queryParameter30 = uri.getQueryParameter("enable_code_cache");
            if (queryParameter30 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter30)) != null) {
                iIntValue7 = intOrNull2.intValue();
            }
            hybridSchemaParam.setEnableCodeCache(iIntValue7);
        }
        String queryParameter31 = uri.getQueryParameter("url");
        if (queryParameter31 == null) {
            queryParameter31 = "";
        }
        hybridSchemaParam.setUrl(queryParameter31);
        String queryParameter32 = uri.getQueryParameter("surl");
        if (queryParameter32 == null) {
            queryParameter32 = "";
        }
        hybridSchemaParam.setSurl(queryParameter32);
        String queryParameter33 = uri.getQueryParameter("bundle");
        if (queryParameter33 == null) {
            queryParameter33 = "";
        }
        hybridSchemaParam.setBundle(queryParameter33);
        String queryParameter34 = uri.getQueryParameter("channel");
        if (queryParameter34 != null) {
            str2 = queryParameter34;
        }
        hybridSchemaParam.setChannel(str2);
        String queryParameter35 = uri.getQueryParameter("dynamic");
        if (queryParameter35 != null && (intOrNull7 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter35)) != null) {
            iIntValue8 = intOrNull7.intValue();
        }
        hybridSchemaParam.setDynamic(iIntValue8);
        String queryParameter36 = uri.getQueryParameter("wait_gecko_update");
        if (queryParameter36 != null) {
            hybridSchemaParam.setWaitGeckoUpdate(Boolean.valueOf(Intrinsics.areEqual(queryParameter36, ProfileManager.VERSION)));
        }
        String queryParameter37 = uri.getQueryParameter("disable_builtin");
        if (queryParameter37 != null) {
            hybridSchemaParam.setDisableBuiltin(Boolean.valueOf(Intrinsics.areEqual(queryParameter37, ProfileManager.VERSION)));
        }
        String queryParameter38 = uri.getQueryParameter("disable_offline");
        if (queryParameter38 != null) {
            hybridSchemaParam.setDisableOffline(Boolean.valueOf(Intrinsics.areEqual(queryParameter38, ProfileManager.VERSION)));
        }
        String queryParameter39 = uri.getQueryParameter("disable_cdn");
        if (queryParameter39 != null) {
            hybridSchemaParam.setDisableCDN(Boolean.valueOf(Intrinsics.areEqual(queryParameter39, ProfileManager.VERSION)));
        }
        String queryParameter40 = uri.getQueryParameter("enable_memory_cache");
        if (queryParameter40 != null) {
            hybridSchemaParam.setEnableMemoryCache(Boolean.valueOf(Intrinsics.areEqual(queryParameter40, ProfileManager.VERSION)));
        }
        String queryParameter41 = uri.getQueryParameter("only_local");
        if (queryParameter41 != null) {
            hybridSchemaParam.setOnlyLocal(Boolean.valueOf(Intrinsics.areEqual(queryParameter41, ProfileManager.VERSION)));
        }
        String queryParameter42 = uri.getQueryParameter("accessKey");
        if (queryParameter42 != null) {
            hybridSchemaParam.setAccessKey(queryParameter42);
        }
        String queryParameter43 = uri.getQueryParameter("lock_resource");
        if (queryParameter43 != null) {
            hybridSchemaParam.setLockResource(Intrinsics.areEqual(queryParameter43, ProfileManager.VERSION));
        }
        String queryParameter44 = uri.getQueryParameter("session_id");
        if (queryParameter44 != null) {
            hybridSchemaParam.setSessionId(queryParameter44);
        }
        String queryParameter45 = uri.getQueryParameter("use_forest");
        if (queryParameter45 != null) {
            hybridSchemaParam.setUseForest(Intrinsics.areEqual(queryParameter45, ProfileManager.VERSION));
        }
        String queryParameter46 = uri.getQueryParameter("bid");
        if (queryParameter46 == null) {
            queryParameter46 = "hybridkit_default_bid";
        }
        hybridSchemaParam.setBid(queryParameter46);
        return hybridSchemaParam;
    }
}
