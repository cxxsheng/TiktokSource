package X;

import O.O;
import com.bytedance.android.shopping.api.image.IECImageCallerContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0z4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1886380z4z implements IECImageCallerContext, InterfaceC1884730z2K {
    public static final C612440NtP LJII = new C612440NtP();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Map<String, Object> LJ;
    public Map<String, Object> LJFF;
    public final WeakReference<Function0<Map<String, Object>>> LJI;

    public final Map<String, Object> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.shopping.api.image.IECImageCallerContext
    public final String getBizTag() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.image.IECImageCallerContext
    public final String getSceneTag() {
        return this.LIZIZ;
    }

    public String getCacheKey() {
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        String str3 = this.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        String strC = O.C("ImageCallerContextbiz_tag:", str, ",scene_tag:", str2, ",page_name:", str3, Constants.ACCEPT_TIME_SEPARATOR_SP);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public final String toString() {
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("biz_tag", this.LIZ);
        pairArr[1] = TuplesKt.to("scene_tag", this.LIZIZ);
        String str = this.LIZJ;
        if (str == null) {
            str = "";
        }
        pairArr[2] = TuplesKt.to("page_name", str);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        mapMutableMapOf.putAll(this.LJFF);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageCallerContext ");
        sb.append(mapMutableMapOf);
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LJFF.get(key);
    }

    public final void LJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJFF.remove(key);
    }

    public final void LJ(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF.put(key, value);
    }

    public final void LJFF(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJ.put(key, value);
    }

    public final void LJII(String str, String str2) {
        if (str != null && str.length() > 0) {
            this.LIZ = str;
        }
        if (str2 != null && str2.length() > 0) {
            this.LIZIZ = str2;
        }
    }

    @Override // com.bytedance.android.shopping.api.image.IECImageCallerContext
    public final void recordBizCategory(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, Object> map = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("biz_extra_");
        sb.append(key);
        map.put(StringBuilderCache.release(sb), value);
    }

    public C1886380z4z(String bizTag, String sceneTag) {
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        this.LIZ = bizTag;
        this.LIZIZ = sceneTag;
        this.LIZLLL = "native";
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1886380z4z(String mBizTag, String mSceneTag, Function0<? extends Map<String, ? extends Object>> function0) {
        this(mBizTag, mSceneTag);
        Intrinsics.checkNotNullParameter(mBizTag, "mBizTag");
        Intrinsics.checkNotNullParameter(mSceneTag, "mSceneTag");
        this.LJI = new WeakReference<>(function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1886380z4z(String bizTag, String sceneTag, String pageName) {
        this(bizTag, sceneTag);
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        Intrinsics.checkNotNullParameter(sceneTag, "sceneTag");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZJ = pageName;
    }
}
