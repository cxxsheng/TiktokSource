package X;

import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.salamander.anniex.BidSource;
import com.bytedance.salamander.anniex.ClientComponent;
import com.bytedance.salamander.anniex.ContainerName;
import com.bytedance.salamander.anniex.ContainerType;
import com.bytedance.salamander.anniex.CoreViewType;
import com.bytedance.salamander.anniex.SLEventType;
import com.bytedance.salamander.anniex.TemplateResType;
import com.bytedance.salamander.anniex.ViewType;
import com.bytedance.salamander.anniex.WebviewType;
import com.coremedia.iso.boxes.PerformerBox;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import com.xiaomi.push.BuildConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.1HvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377501HvN {
    public static final Map<String, Object> LIZLLL(C2377421HvF jsBase) {
        Intrinsics.checkNotNullParameter(jsBase, "jsBase");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = jsBase.LIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            linkedHashMap.put("env", str);
        }
        String str2 = jsBase.LIZIZ;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            linkedHashMap.put(BuildConfig.BUILD_TYPE, str2);
        }
        if (jsBase.LIZJ.size() > 0) {
            linkedHashMap.put("context", jsBase.LIZJ);
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> LJIIIIZZ(C2377611HvY event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("invoke_ts", Long.valueOf(event.LIZJ.LIZ));
        return LIZ(SLEventType.PV, mapLIZIZ, mapLIZLLL, linkedHashMap);
    }

    public static final Map<String, Object> LIZJ(C2377581HvV event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("stage", event.LIZJ.LIZ);
        linkedHashMap.put("status", event.LIZJ.LIZIZ);
        linkedHashMap.put("duration", Long.valueOf(event.LIZJ.LIZJ));
        Integer num = event.LIZJ.LIZLLL;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            linkedHashMap.put("error_code", num);
        }
        String str = event.LIZJ.LJ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            linkedHashMap.put("error_msg", str);
        }
        return LIZ(SLEventType.END_TO_END, mapLIZIZ, mapLIZLLL, linkedHashMap);
    }

    public static final Map<String, Object> LJI(C2377491HvM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("jsb_name", event.LIZJ.LIZ.LIZ);
        int i = event.LIZJ.LIZ.LIZIZ;
        if (i != -1) {
            linkedHashMap.put("jsb_protocol_version", Integer.valueOf(i));
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("jsb_call", Long.valueOf(event.LIZJ.LIZIZ.LIZ));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("info", linkedHashMap);
        linkedHashMap3.put(PerformerBox.TYPE, linkedHashMap2);
        return LIZ(SLEventType.JSB_PERF, mapLIZIZ, mapLIZLLL, linkedHashMap3);
    }

    public static final Map<String, Object> LJII(C2377621HvZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("container_timing", event.LIZJ.LIZ);
        JSONObject jSONObject = event.LIZJ.LIZIZ;
        if (jSONObject != null) {
            linkedHashMap.put("metrics", C1F6D.LIZIZ(jSONObject));
        }
        JSONObject jSONObject2 = event.LIZJ.LIZJ;
        if (jSONObject2 != null) {
            linkedHashMap.put("webview_timing", C1F6D.LIZIZ(jSONObject2));
        }
        JSONObject jSONObject3 = event.LIZJ.LIZLLL;
        if (jSONObject3 != null) {
            linkedHashMap.put("webview_navigation_timing", C1F6D.LIZIZ(jSONObject3));
        }
        Map<String, Map<String, Object>> map = event.LIZJ.LJ;
        if (map != null) {
            linkedHashMap.put("lynx_timing", map);
        }
        return LIZ(SLEventType.PERFORMANCE, mapLIZIZ, mapLIZLLL, linkedHashMap);
    }

    public static final Map<String, Object> LJ(C2377601HvX event) {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        C2305651F6q c2305651F6q = event.LIZJ.LIZ;
        LinkedHashMap linkedHashMap2 = null;
        if (c2305651F6q != null) {
            linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(linkedHashMap);
            linkedHashMap.put("error_code", Integer.valueOf(c2305651F6q.LIZ));
            String str = c2305651F6q.LIZIZ;
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("error_msg", str);
        } else {
            linkedHashMap = null;
        }
        C2305661F6r c2305661F6r = event.LIZJ.LIZIZ;
        if (c2305661F6r != null) {
            linkedHashMap2 = new LinkedHashMap();
            Intrinsics.checkNotNull(linkedHashMap2);
            linkedHashMap2.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, c2305661F6r.LIZ);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("error_ts", Long.valueOf(event.LIZJ.LIZJ));
        if (linkedHashMap != null) {
            linkedHashMap3.put("native_info", linkedHashMap);
        }
        if (linkedHashMap2 != null) {
            linkedHashMap3.put("js_info", linkedHashMap2);
        }
        String str2 = event.LIZJ.LIZLLL;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            linkedHashMap3.put("root_cause", str2);
        }
        Map<String, String> map = event.LIZJ.LJ;
        if (map != null) {
            Intrinsics.checkNotNull(map);
            if (map.size() > 0) {
                Map<String, String> map2 = event.LIZJ.LJ;
                Intrinsics.checkNotNull(map2);
                Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>{ com.bytedance.rts.foundation.RTSMapKt.RTSMap<kotlin.String, kotlin.String> }");
                linkedHashMap3.put("js_error_context", TypeIntrinsics.asMutableMap(map2));
            }
        }
        return LIZ(SLEventType.JS_EXCEPTION, mapLIZIZ, mapLIZLLL, linkedHashMap3);
    }

    public static final Map<String, Object> LIZIZ(C2377541HvR containerBase) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(containerBase, "containerBase");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        CoreViewType coreViewType = containerBase.LJIIZILJ.LIZ;
        Intrinsics.checkNotNullParameter(coreViewType, "coreViewType");
        int i = C2377511HvO.LJFF[coreViewType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    str = "BDXView";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "BulletCard";
            }
        } else {
            str = "AnnieXCard";
        }
        linkedHashMap2.put("core_view_type", str);
        linkedHashMap2.put("biz", containerBase.LJIIZILJ.LIZIZ);
        linkedHashMap2.put("hit_sample", Long.valueOf(containerBase.LJIIZILJ.LJFF));
        linkedHashMap2.put("setting_bid", containerBase.LJIIZILJ.LIZLLL);
        linkedHashMap2.put("setting_id", Long.valueOf(containerBase.LJIIZILJ.LJ));
        if (containerBase.LJIIZILJ.LJI.size() > 0) {
            linkedHashMap2.put("context", containerBase.LJIIZILJ.LJI);
        }
        ClientComponent clientComponent = containerBase.LJIIZILJ.LIZJ;
        if (clientComponent != null) {
            Intrinsics.checkNotNull(clientComponent);
            int i2 = C2377511HvO.LJI[clientComponent.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            str5 = "fragment";
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        str5 = "dialogFragment";
                    }
                } else {
                    str5 = "activity";
                }
            } else {
                str5 = "view";
            }
            linkedHashMap2.put("client_component", str5);
        }
        linkedHashMap.put("monitor_metric_version", UPnP.VERSION);
        ContainerName containerName = containerBase.LIZ;
        Intrinsics.checkNotNullParameter(containerName, "containerName");
        int[] iArr = C2377511HvO.LIZJ;
        containerName.ordinal();
        linkedHashMap.put("container_name", "AnnieX");
        String str6 = "schema";
        linkedHashMap.put("schema", containerBase.LIZIZ);
        TemplateResType resType = containerBase.LIZJ;
        Intrinsics.checkNotNullParameter(resType, "resType");
        int i3 = C2377511HvO.LIZLLL[resType.ordinal()];
        String str7 = "unknown";
        switch (i3) {
            case 1:
                str2 = "builtin";
                break;
            case 2:
                str2 = "cdn";
                break;
            case 3:
                str2 = "cdn_cache";
                break;
            case 4:
                str2 = "gecko";
                break;
            case 5:
                str2 = "gecko_update";
                break;
            case 6:
                str2 = BuiltinFetcher.BUILTIN_DIR;
                break;
            case 7:
                str2 = "template_bundle";
                break;
            case 8:
                str2 = "binary_data";
                break;
            case 9:
                str2 = "unknown";
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        linkedHashMap.put("template_res_type", str2);
        ViewType viewType = containerBase.LIZLLL;
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        int i4 = C2377511HvO.LJ[viewType.ordinal()];
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 == 3) {
                    str3 = "card";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str3 = "popup";
            }
        } else {
            str3 = "page";
        }
        linkedHashMap.put("view_type", str3);
        linkedHashMap.put("navigation_id", containerBase.LJ);
        ContainerType containerType = containerBase.LJI;
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        int i5 = C2377511HvO.LIZIZ[containerType.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3) {
                    str4 = "unknown";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str4 = "webview";
            }
        } else {
            str4 = "lynx";
        }
        linkedHashMap.put("container_type", str4);
        linkedHashMap.put("container_reuse", Boolean.valueOf(containerBase.LJII));
        linkedHashMap.put("sdk_version", containerBase.LJIIIIZZ);
        if (containerBase.LJIIIZ.length() > 0) {
            linkedHashMap.put("native_page", containerBase.LJIIIZ);
        }
        String str8 = containerBase.LJFF;
        if (str8 != null) {
            Intrinsics.checkNotNull(str8);
            linkedHashMap.put("gecko_id", str8);
        }
        String str9 = containerBase.LJIIJ;
        if (str9 != null) {
            Intrinsics.checkNotNull(str9);
            linkedHashMap.put("lynx_version", str9);
        }
        WebviewType webviewType = containerBase.LJIIJJI;
        if (webviewType != null) {
            Intrinsics.checkNotNull(webviewType);
            int i6 = C2377511HvO.LIZ[webviewType.ordinal()];
            if (i6 != 1) {
                if (i6 != 2) {
                    if (i6 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str7 = "system";
                }
            } else {
                str7 = "ttwebview";
            }
            linkedHashMap.put("webview_type", str7);
        }
        String str10 = containerBase.LJIIL;
        if (str10 != null) {
            Intrinsics.checkNotNull(str10);
            linkedHashMap.put("web_engine_version", str10);
        }
        String str11 = containerBase.LJIILIIL;
        if (str11 != null) {
            Intrinsics.checkNotNull(str11);
            linkedHashMap.put("url", str11);
        }
        linkedHashMap.put("bid", containerBase.LJIILJJIL);
        BidSource bidSource = containerBase.LJIILL;
        Intrinsics.checkNotNullParameter(bidSource, "bidSource");
        int i7 = C2377511HvO.LJII[bidSource.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str6 = "default";
        }
        linkedHashMap.put("bid_source", str6);
        String str12 = containerBase.LJIILLIIL;
        if (str12 != null) {
            Intrinsics.checkNotNull(str12);
            linkedHashMap.put("pid", str12);
        }
        linkedHashMap.put("__internal", linkedHashMap2);
        return linkedHashMap;
    }

    public static final Map<String, Object> LJFF(C2377461HvJ event, C2377661Hvd config) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(config, "config");
        Map<String, Object> mapLIZIZ = LIZIZ(event.LIZ);
        Map<String, Object> mapLIZLLL = LIZLLL(event.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, event.LIZJ.LIZ);
        linkedHashMap.put("error_ts", Long.valueOf(event.LIZJ.LIZIZ));
        linkedHashMap.put("bridge_name", event.LIZJ.LIZJ);
        linkedHashMap.put("error_code", Integer.valueOf(event.LIZJ.LIZLLL));
        event.LIZJ.getClass();
        if (config.LIZ) {
            String str = event.LIZJ.LJ;
            if (str == null) {
                str = "{}";
            }
            linkedHashMap.put("jsb_params", str);
        }
        return LIZ(SLEventType.JSB_ERROR, mapLIZIZ, mapLIZLLL, linkedHashMap);
    }

    public static final Map<String, Object> LIZ(SLEventType eventType, Map<String, Object> containerBase, Map<String, Object> jsBase, Map<String, Object> eventInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(containerBase, "containerBase");
        Intrinsics.checkNotNullParameter(jsBase, "jsBase");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap.put("event_type", C1GX7.LIZ(eventType));
        linkedHashMap.put("container_base", containerBase);
        linkedHashMap.put("js_base", jsBase);
        linkedHashMap.put("event_info", C1F6D.LIZJ(eventInfo));
        linkedHashMap2.put(MiPushMessage.KEY_EXTRA, linkedHashMap);
        return linkedHashMap2;
    }
}
