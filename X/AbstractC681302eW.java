package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC681302eW<T extends JsonElement> extends C681402eX<T> {
    public final String LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;
    public final Class<T> LJ;
    public volatile boolean LJFF;
    public WeakReference<T> LJI;
    public Keva LJII;

    public abstract JsonObject LIZJ(JsonElement jsonElement);

    public abstract JsonObject LIZLLL();

    @Override // X.C681402eX
    public final String LIZIZ() {
        if (this.LJFF) {
            String string = LJ().getString(this.LIZJ, "");
            if (string == null) {
                return "";
            }
            return string;
        }
        T t2 = this.LIZ;
        if (t2 == null) {
            return "";
        }
        String string2 = t2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final Keva LJ() {
        if (this.LJII == null) {
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("json_mem_opt");
            String str2 = File.separator;
            sb.append(str2);
            sb.append(C997103oM.LIZ.LJIIIIZZ);
            sb.append(str2);
            Keva repoSyncWithPath = Keva.getRepoSyncWithPath(str, StringBuilderCache.release(sb), 1);
            Intrinsics.checkNotNullExpressionValue(repoSyncWithPath, "getRepoSyncWithPath(...)");
            this.LJII = repoSyncWithPath;
        }
        Keva keva = this.LJII;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("keva");
            return null;
        }
        return keva;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Object] */
    @Override // X.C681402eX
    public final Object LIZ() {
        T t2;
        WeakReference<T> weakReference = this.LJI;
        if (weakReference != null) {
            t2 = weakReference.get();
        } else {
            t2 = null;
        }
        if (t2 == null) {
            synchronized (this.LIZLLL) {
                if (this.LIZ == null && this.LJFF) {
                    String string = LJ().getString(this.LIZJ, "");
                    if (!TextUtils.isEmpty(string)) {
                        this.LIZ = GsonUtil.fromJson(string, (Class) this.LJ);
                    }
                }
                T t3 = this.LIZ;
                if (t3 != null) {
                    JsonObject jsonObjectLIZJ = LIZJ(t3);
                    this.LJI = new WeakReference<>(jsonObjectLIZJ);
                    Intrinsics.checkNotNull(jsonObjectLIZJ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.json.LargeJsonElementOptDelegator");
                    return jsonObjectLIZJ;
                }
                return LIZLLL();
            }
        }
        return t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC681302eW(JsonElement json) {
        super(json);
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZIZ = "comb_unified_setting";
        this.LIZJ = MiPushMessage.KEY_CONTENT;
        this.LIZLLL = new Object();
        this.LJ = (Class<T>) json.getClass();
    }
}
