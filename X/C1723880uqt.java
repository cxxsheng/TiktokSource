package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.consult.biz.IMConsultApi;

/* renamed from: X.0uqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723880uqt {
    public static final IMConsultApi LIZ;

    static {
        String str;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getLocalTest().enableBoe()) {
            str = "webcast.amemv.com.boe-gateway.byted.org";
        } else {
            str = "webcast.amemv.com";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        sb.append('/');
        LIZ = (IMConsultApi) platformAbility.getNetwork().LJFF(IMConsultApi.class, StringBuilderCache.release(sb));
    }
}
