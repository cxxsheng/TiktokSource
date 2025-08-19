package X;

import android.os.Build;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.dynamicstrategy.api.entity.NFA;
import com.bytedance.android.livesdk.dynamicstrategy.impl.state.cloud.CloudFactorStore;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0nSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1439860nSn {
    public static final Boolean LIZ = C929960aCN.LIZ.getValue();
    public static final Boolean LIZIZ = new SettingKey<Boolean>() { // from class: X.0Und
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final List<C1439790nSg<?, ?>> LIZJ;
    public static final List<C1439760nSd<?>> LIZLLL;

    static {
        C1439820nSj c1439820nSj = new InterfaceC1439800nSh<Integer, Integer>() { // from class: X.0nSj
            @Override // X.InterfaceC1439800nSh
            public final Integer convert(Integer num) {
                return Integer.valueOf(num.intValue());
            }
        };
        LIZJ = CollectionsKt__CollectionsKt.mutableListOf(new C1439790nSg("live_ecom_live_cart_tag_click_count", 0, "live_ecom_live_cart_tag_click_count", 0, c1439820nSj), new C1439790nSg("live_comment_count", 0, "live_comment_count", 0, c1439820nSj), new C1439790nSg("live_gift_send_count", 0, "live_gift_send_count", 0, c1439820nSj), new C1439790nSg("live_like_amount", 0, "live_like_amount", 0, c1439820nSj), new C1439790nSg("live_watch_duration", 0L, "live_watch_duration", 0L, new InterfaceC1439800nSh<Long, Long>() { // from class: X.0nSk
            @Override // X.InterfaceC1439800nSh
            public final Long convert(Long l) {
                return Long.valueOf(l.longValue());
            }
        }), new C1439790nSg("solaria_features_cl_is_wifi", -1, "network_type", 0, c1439820nSj), new C1439790nSg("net_quality", 0, "net_quality", 0, c1439820nSj), new C1439790nSg("battery_level", Float.valueOf(0.0f), "battery_level", 0, new InterfaceC1439800nSh<Float, Integer>() { // from class: X.0nSm
            @Override // X.InterfaceC1439800nSh
            public final Integer convert(Float f) {
                return Integer.valueOf((int) f.floatValue());
            }
        }), new C1439790nSg("battery_state_android", 0, "is_charging", Boolean.FALSE, new InterfaceC1439800nSh<Integer, Boolean>() { // from class: X.0nSl
            @Override // X.InterfaceC1439800nSh
            public final Boolean convert(Integer num) {
                boolean z;
                int iIntValue = num.intValue();
                if (iIntValue != 2 && iIntValue != 5) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
        LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(new C1439760nSd("live_short_touch_ecom_redpack_type", 0), new C1439760nSd("live_short_touch_ecom_redpack_total_amount", 0), new C1439760nSd("live_short_touch_ecom_redpack_total_stock", 0), new C1439760nSd("live_short_touch_ecom_redpack_sub_type", 0));
    }

    public static List LIZ() {
        NFA nfa;
        ArrayList arrayList = new ArrayList();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1620380s9x[]{new AbstractC1620380s9x<Integer>() { // from class: X.0nSq
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return Constants.APP_ID;
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final Integer LIZ() {
                int iAppId;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext != null) {
                    iAppId = iMiddleWareHostContext.appId();
                } else {
                    iAppId = -1;
                }
                return Integer.valueOf(iAppId);
            }
        }, new AbstractC1620380s9x<Long>() { // from class: X.0nSo
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "device_id";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final Long LIZ() {
                long jLongValue;
                String serverDeviceId;
                Long longOrNull;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext != null && (serverDeviceId = iMiddleWareHostContext.getServerDeviceId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(serverDeviceId)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                return Long.valueOf(jLongValue);
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0nSr
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "device_platform";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String devicePlatform;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext == null || (devicePlatform = iMiddleWareHostContext.getDevicePlatform()) == null) {
                    return "";
                }
                return devicePlatform;
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0C3D
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "channel";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String channel;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext == null || (channel = iMiddleWareHostContext.getChannel()) == null) {
                    return "";
                }
                return channel;
            }
        }, new AbstractC1620380s9x<Boolean>() { // from class: X.0Unz
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "is_local_test";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final Boolean LIZ() {
                return Boolean.FALSE;
            }
        }, new AbstractC1620380s9x<Integer>() { // from class: X.0nSp
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "version_code";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final Integer LIZ() {
                int iIntValue;
                String versionCode;
                Integer intOrNull;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext != null && (versionCode = iMiddleWareHostContext.getVersionCode()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(versionCode)) != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 0;
                }
                return Integer.valueOf(iIntValue);
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0nSs
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "version_name";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String versionName;
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext == null || (versionName = iMiddleWareHostContext.getVersionName()) == null) {
                    return "";
                }
                return versionName;
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0Bqs
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "device_type";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String str = Build.MODEL;
                if (str == null) {
                    return "";
                }
                return str;
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0nSv
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "device_brand";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String str = Build.BRAND;
                if (str == null) {
                    return "";
                }
                return str;
            }
        }, new AbstractC1620380s9x<String>() { // from class: X.0nSt
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "os_version";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final String LIZ() {
                String str = Build.VERSION.RELEASE;
                if (str == null) {
                    return "";
                }
                return str;
            }
        }, new AbstractC1620380s9x<Integer>() { // from class: X.0nQp
            @Override // X.AbstractC1620380s9x
            public final String LIZIZ() {
                return "webcast_sdk_version";
            }

            @Override // X.AbstractC1620380s9x
            public final void LIZLLL() {
            }

            @Override // X.AbstractC1620380s9x
            public final void LJ() {
            }

            @Override // X.AbstractC1620380s9x
            public final Integer LIZ() {
                return Integer.valueOf(C468020IGv.LIZ);
            }
        }});
        if (listListOf != null) {
            arrayList.addAll(listListOf);
        }
        if (LIZ.booleanValue()) {
            List<C1619810s92> listLIZ = CloudFactorStore.LIZ();
            ArrayList arrayList2 = new ArrayList();
            for (C1619810s92 c1619810s92 : listLIZ) {
                Intrinsics.checkNotNullParameter(c1619810s92, "<this>");
                if (c1619810s92.LJFF != 6 || (nfa = c1619810s92.LJI) == null || nfa.d != 3) {
                    AbstractC1439930nSu abstractC1439930nSuLIZ = C1620500sA9.LIZ(c1619810s92);
                    if (abstractC1439930nSuLIZ != null) {
                        arrayList2.add(abstractC1439930nSuLIZ);
                    }
                }
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList2);
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        return arrayList;
    }
}
