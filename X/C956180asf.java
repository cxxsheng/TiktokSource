package X;

import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0asf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C956180asf implements InterfaceC956270aso {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public WeakReference<AbstractC956220asj> LIZLLL;
    public Long LJ;
    public HashMap<String, Object> LJFF;
    public int LJI = -1;
    public HashMap<String, Object> LJII;

    @Override // X.InterfaceC956270aso
    public final String getGroupId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC956270aso
    public final int getItemType() {
        return this.LIZIZ;
    }

    public final void LIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (this.LJII == null) {
            this.LJII = new HashMap<>();
        }
        HashMap<String, Object> map2 = this.LJII;
        if (map2 != null) {
            map2.putAll(map);
            HashMap<String, Object> map3 = this.LJFF;
            if (map3 != null) {
                map3.putAll(map2);
            }
        }
    }

    public final void LIZIZ(Map<String, ? extends Object> params) {
        AbstractC956220asj abstractC956220asj;
        Intrinsics.checkNotNullParameter(params, "params");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLJ = C950980akH.LJ(params, "merge_type");
        if (strLJ == null) {
            strLJ = ProfileManager.VERSION;
        }
        if (Intrinsics.areEqual(strLJ, ProfileManager.VERSION)) {
            HashMap<String, Object> map = this.LJFF;
            if (map != null) {
                map.putAll(params);
            }
        } else {
            this.LJFF = new HashMap<>(params);
        }
        WeakReference<AbstractC956220asj> weakReference = this.LIZLLL;
        if (weakReference != null && (abstractC956220asj = weakReference.get()) != null) {
            C956180asf c956180asf = abstractC956220asj.a;
            if (c956180asf == null) {
                SlcDebug.assertNotPossible(null, AFLambdaS303S0000000_7.get$arr$(246));
            } else {
                abstractC956220asj.h2(c956180asf, true);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        ALogger.d("DSLItem", StringBuilderCache.release(sb));
    }

    public C956180asf(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
