package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0oYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482060oYr {
    public static final List<String> LIZ;
    public static final List<Pattern> LIZIZ;

    public static List<String> LIZJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("webcast_activity");
        arrayList.add("webcast_lynx_mini");
        return arrayList;
    }

    public static List<Pattern> LIZ() {
        ArrayList arrayList = new ArrayList();
        if (TTLiveServiceMiddleware.getLiveService() != null) {
            Iterator it = ((ArrayList) TTLiveServiceMiddleware.getLiveService().getLiveSettingValue("live_offline_patterns", new ArrayList())).iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
        }
        return arrayList;
    }

    public static List<Pattern> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        if (TTLiveServiceMiddleware.getLiveService() != null) {
            Iterator it = ((ArrayList) TTLiveServiceMiddleware.getLiveService().getLiveSettingValue("live_gurd_patterns", new ArrayList())).iterator();
            while (it.hasNext()) {
                arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
            }
        }
        return arrayList;
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("webcast_native_lynx_douyin");
        arrayList.add("webcast_douyin");
        arrayList.add("fe_lynx_doupay_promotion");
        arrayList.add("ecom_mix_h5");
        arrayList.add("webcast_lynx_douyin");
        arrayList.add("webcast_native_lynx_game_douyin");
        arrayList.addAll(LIZJ());
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".snssdk.com/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/aweme/resource/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3a.bytecdn.cn/aweme/resource/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".amemv.com/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".bytedance.net/falcon/"));
        arrayList2.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".bytecdn.cn/ies/live/"));
        LIZIZ = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("webcast_pipixia");
        arrayList3.addAll(LIZJ());
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("api.ribaoapi.com/falcon/"));
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("/*.snssdk.com/falcon/"));
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("webcast-ppx.snssdk.com/falcon/"));
        arrayList4.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".bytedance.net/falcon/"));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add("webcast_native_lynx_huoshan");
        arrayList5.add("webcast_lynx_huoshan");
        arrayList5.add("webcast_huoshan");
        arrayList5.add("ecom_mix_h5");
        arrayList5.addAll(LIZJ());
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".snssdk.com/falcon/"));
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".amemv.com/falcon/"));
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".bytedance.net/falcon/"));
        arrayList6.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".huoshan.com/falcon/"));
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add("webcast_native_lynx_xigua");
        arrayList7.add("webcast_lynx_xigua");
        arrayList7.add("webcast_xigua");
        arrayList7.addAll(LIZJ());
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".snssdk.com/falcon/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/ies/resource/falcon/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3a.bytecdn.cn/ies/resource/falcon/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".bytedance.net/falcon/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".ixigua.com/falcon/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("snssdk.com/feoffline/"));
        arrayList8.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("s3.bytecdn.cn/ies/elegant/"));
        ArrayList arrayList9 = new ArrayList();
        arrayList9.add("webcast_native_lynx_toutiao");
        arrayList9.add("webcast_xigua");
        arrayList9.addAll(LIZJ());
    }
}
