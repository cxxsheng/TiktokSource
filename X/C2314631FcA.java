package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.model.FileCompressType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314631FcA {
    public static final void LJI(InterfaceC965670b7y interfaceC965670b7y, EffectConfig config, Map<String, ? extends Object> extraMap) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[3];
        String str = config.LJIILJJIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str3);
        InterfaceC2314641FcB interfaceC2314641FcB = config.LJJJJLI;
        if (interfaceC2314641FcB != null && (strLIZ = interfaceC2314641FcB.LIZ()) != null) {
            str2 = strLIZ;
        }
        pairArr[2] = TuplesKt.to("connect_type", str2);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        interfaceC965670b7y.monitorStatusRate("ep_lru_lost_info", 0, mapMutableMapOf);
    }

    public static final void LJ(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Map<String, ? extends Object> extraMap) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[3];
        String str = config.LJIILJJIL;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str3);
        InterfaceC2314641FcB interfaceC2314641FcB = config.LJJJJLI;
        if (interfaceC2314641FcB != null && (strLIZ = interfaceC2314641FcB.LIZ()) != null) {
            str2 = strLIZ;
        }
        pairArr[2] = TuplesKt.to("connect_type", str2);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        interfaceC965670b7y.monitorStatusRate("effect_download_info", !z ? 1 : 0, mapMutableMapOf);
    }

    public static void LJIIL(InterfaceC965670b7y interfaceC965670b7y, String localBusinessKeyList, String resourceKey, long j) {
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(localBusinessKeyList, "localBusinessKeyList");
        Intrinsics.checkNotNullParameter(resourceKey, "resourceKey");
        interfaceC965670b7y.monitorStatusRate("resource_provider_load", 0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("local_busi_key_list", localBusinessKeyList), TuplesKt.to("resource_key", resourceKey), TuplesKt.to("load_time", 0L), TuplesKt.to("size", Long.valueOf(j)), TuplesKt.to("load_type", "preload"), TuplesKt.to("synthesize_time", 0L)));
    }

    public static final void LIZ(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Map<String, ? extends Object> extraMap, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (config.LJJJJLL) {
            LIZIZ(interfaceC965670b7y, z, "category", config, extraMap, str2);
        }
        Pair[] pairArr = new Pair[2];
        String str3 = config.LJIILJJIL;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str3);
        String str4 = config.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str4);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put("error_msg", str2);
        }
        interfaceC965670b7y.monitorStatusRate("category_list_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJFF(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Map<String, ? extends Object> extraMap, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (config.LJJJJLL) {
            LIZIZ(interfaceC965670b7y, z, "all_effect", config, extraMap, str2);
        }
        Pair[] pairArr = new Pair[2];
        String str3 = config.LJIILJJIL;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str3);
        String str4 = config.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str4);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put("error_msg", str2);
        }
        interfaceC965670b7y.monitorStatusRate("effect_list_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJIIIIZZ(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Map<String, ? extends Object> extraMap, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (config.LJJJJLL) {
            LIZIZ(interfaceC965670b7y, z, "hot", config, extraMap, str2);
        }
        Pair[] pairArr = new Pair[2];
        String str3 = config.LJIILJJIL;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str3);
        String str4 = config.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str4);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put("error_msg", str2);
        }
        interfaceC965670b7y.monitorStatusRate("hot_list_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJIIJ(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, String modelName, String str) {
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Pair[] pairArr = new Pair[3];
        String str2 = config.LJIILJJIL;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str2);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str3);
        pairArr[2] = TuplesKt.to("model_name", modelName);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!z) {
            if (str == null) {
                str = "";
            }
            mapMutableMapOf.put("error_msg", str);
        }
        interfaceC965670b7y.monitorStatusRate("find_model_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJIIJJI(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Map<String, ? extends Object> extraMap, String str) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (config.LJJJJLL) {
            LIZIZ(interfaceC965670b7y, z, "panel", config, extraMap, str2);
        }
        Pair[] pairArr = new Pair[2];
        String str3 = config.LJIILJJIL;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str3);
        String str4 = config.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str4);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put("error_msg", str2);
        }
        interfaceC965670b7y.monitorStatusRate("panel_info_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJIILIIL(InterfaceC965670b7y interfaceC965670b7y, boolean z, Effect effect, RemoteAssetModel remoteAssetModel, Map<String, ? extends Object> extraMap) {
        FileCompressType fileCompressType;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(remoteAssetModel, "remoteAssetModel");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[8];
        pairArr[0] = TuplesKt.to("effect_id", effect.getEffect_id());
        pairArr[1] = TuplesKt.to("panel", effect.getPanel());
        pairArr[2] = TuplesKt.to("res_id", remoteAssetModel.getId());
        pairArr[3] = TuplesKt.to("res_name", remoteAssetModel.getName());
        C2314541Fc1 c2314541Fc1 = FileCompressType.Companion;
        int compress_type = remoteAssetModel.getCompress_type();
        c2314541Fc1.getClass();
        if (compress_type > 0 && compress_type < FileCompressType.values().length) {
            fileCompressType = FileCompressType.values()[compress_type];
        } else {
            fileCompressType = FileCompressType.ORIGIN;
        }
        pairArr[4] = TuplesKt.to("compress_type", fileCompressType.name());
        pairArr[5] = TuplesKt.to("res_version", remoteAssetModel.getVersion());
        pairArr[6] = TuplesKt.to("res_type", remoteAssetModel.getResource_type());
        pairArr[7] = TuplesKt.to("md5", remoteAssetModel.getFile_uri());
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        interfaceC965670b7y.monitorStatusRate("remote_asset_download", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LIZIZ(InterfaceC965670b7y interfaceC965670b7y, boolean z, String eventName, EffectConfig config, Map<String, ? extends Object> extraMap, String str) {
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[3];
        String str2 = config.LJIILJJIL;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str2);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str3);
        pairArr[2] = TuplesKt.to("event_name", eventName);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            mapMutableMapOf.put("error_msg", str);
        }
        interfaceC965670b7y.monitorStatusRate("ep_common_event", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJII(InterfaceC965670b7y interfaceC965670b7y, boolean z, boolean z2, EffectConfig config, Effect effect, String str) {
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("effect_id", effect.getEffect_id());
        pairArr[1] = TuplesKt.to("effect_name", effect.getName());
        String str2 = config.LJIILJJIL;
        if (str2 == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to(Constants.APP_ID, str2);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("access_key", str3);
        pairArr[4] = TuplesKt.to("native_unzip_success", Boolean.valueOf(z2));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!z) {
            if (str == null) {
                str = "";
            }
            mapMutableMapOf.put("error_msg", str);
        }
        interfaceC965670b7y.monitorStatusRate("effect_resource_unzip_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LIZLLL(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Effect effect, Map<String, ? extends Object> extraMap, String str) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[10];
        String str2 = config.LJIILJJIL;
        if (str2 == null) {
            str2 = "";
        }
        int size = 0;
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str2);
        String str3 = config.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str3);
        pairArr[2] = TuplesKt.to("effect_id", effect.getEffect_id());
        pairArr[3] = TuplesKt.to("effect_name", effect.getName());
        Integer url_type = effect.getFile_url().getUrl_type();
        if (url_type == null) {
            iIntValue = 0;
        } else {
            iIntValue = url_type.intValue();
        }
        pairArr[4] = TuplesKt.to("effect_type", Integer.valueOf(iIntValue));
        pairArr[5] = TuplesKt.to("source", Integer.valueOf(effect.getSource()));
        pairArr[6] = TuplesKt.to("panel", effect.getPanel());
        String strExpectedMd5 = EffectKt.expectedMd5(effect);
        if (strExpectedMd5 == null) {
            strExpectedMd5 = "";
        }
        pairArr[7] = TuplesKt.to("md5", strExpectedMd5);
        pairArr[8] = TuplesKt.to("updated", Integer.valueOf(effect.getUpdated() ? 1 : 0));
        List<RemoteAssetModel> remote_asset_list = effect.getRemote_asset_list();
        if (remote_asset_list != null) {
            size = remote_asset_list.size();
        }
        pairArr[9] = TuplesKt.to("remote_res_count", Integer.valueOf(size));
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str == null) {
                str = "";
            }
            mapMutableMapOf.put("error_msg", str);
        }
        interfaceC965670b7y.monitorStatusRate("effect_download_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }

    public static final void LJIIIZ(InterfaceC965670b7y interfaceC965670b7y, boolean z, EffectConfig config, Effect effect, String modelName, String str, String modelType, Map<String, ? extends Object> extraMap, String str2) {
        Intrinsics.checkNotNullParameter(interfaceC965670b7y, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(modelName, "modelName");
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        Pair[] pairArr = new Pair[7];
        String str3 = config.LJIILJJIL;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to(Constants.APP_ID, str3);
        String str4 = config.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[1] = TuplesKt.to("access_key", str4);
        pairArr[2] = TuplesKt.to("effect_id", effect.getEffect_id());
        pairArr[3] = TuplesKt.to("panel", effect.getPanel());
        pairArr[4] = TuplesKt.to("model_name", modelName);
        pairArr[5] = TuplesKt.to("resource_type", modelType);
        if (str == null) {
            str = "";
        }
        pairArr[6] = TuplesKt.to("model_version", str);
        Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(extraMap);
        if (!z) {
            if (str2 == null) {
                str2 = "";
            }
            mapMutableMapOf.put("error_msg", str2);
        }
        interfaceC965670b7y.monitorStatusRate("model_download_success_rate", !z ? 1 : 0, mapMutableMapOf);
    }
}
