package X;

import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2284251EMi implements C0UZ0 {
    public static final String LJIIJ;
    public final String[] LIZ = {"直播"};
    public final String[] LIZIZ;
    public final String[] LIZJ;
    public final int[] LIZLLL;
    public final int[] LJ;
    public final int[] LJFF;
    public final int[] LJI;
    public final int[] LJII;
    public final int[] LJIIIIZZ;
    public final String[] LJIIIZ;

    static {
        String hostDomain;
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Ooa
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!value.booleanValue() || ServiceManager.getService(INetworkService.class) != null) {
            hostDomain = ((INetworkService) ServiceManager.getService(INetworkService.class)).getHostDomain();
        } else {
            hostDomain = "webcast.amemv.com";
        }
        LJIIJ = hostDomain;
    }

    @Override // X.C0UZ0
    public final List<C2284211EMe> LIZ() {
        ArrayList arrayList = new ArrayList(1);
        for (int i = 0; i < this.LIZ.length; i++) {
            C2284211EMe c2284211EMe = new C2284211EMe();
            c2284211EMe.LJJI(this.LJI[i]);
            c2284211EMe.LJJ(this.LIZJ[i]);
            c2284211EMe.LJJIII(this.LIZJ[i]);
            c2284211EMe.LJJII(this.LIZ[i]);
            c2284211EMe.LJJIJ(this.LIZIZ[i]);
            c2284211EMe.LJJIIJ(this.LIZLLL[i]);
            c2284211EMe.LJJIIZ(this.LJ[i]);
            c2284211EMe.LJJIIZI(this.LJFF[i]);
            c2284211EMe.LJJIIJZLJL(this.LJII[i]);
            c2284211EMe.LJIJJLI(this.LJIIIIZZ[i]);
            c2284211EMe.LJJIFFI(this.LJIIIZ[i]);
            arrayList.add(c2284211EMe);
        }
        return arrayList;
    }

    public C2284251EMi() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = LJIIJ;
        sb.append(str);
        sb.append("/webcast/feed/");
        this.LIZIZ = new String[]{StringBuilderCache.release(sb)};
        this.LIZJ = new String[]{"live"};
        this.LIZLLL = new int[]{1};
        int[] iArr = {1};
        this.LJ = iArr;
        this.LJFF = new int[]{1};
        this.LJI = new int[]{1};
        this.LJII = new int[]{1001};
        this.LJIIIIZZ = new int[]{0};
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str);
        sb2.append("/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=3&sub_channel_id=0&sub_type=live_merge&tab_id=1&type=live");
        this.LJIIIZ = new String[]{StringBuilderCache.release(sb2)};
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(str);
        sb3.append("/webcast/feed/?cate_id=0&channel_id=21&content_type=0&req_type=0&show_location=0&style=2&sub_channel_id=0&sub_type=live_merge&tab_id=1&type=live");
        this.LIZIZ = new String[]{StringBuilderCache.release(sb3)};
        iArr[0] = 3;
    }
}
