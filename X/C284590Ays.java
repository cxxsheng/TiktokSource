package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ays, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284590Ays {
    public static final /* synthetic */ int LJ = 0;
    public final Context LIZ;
    public final String LIZIZ = "login_control";
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 228));
    public List<String> LIZLLL;

    public final SharedPreferences LIZIZ() {
        return (SharedPreferences) this.LIZJ.getValue();
    }

    public final void LIZJ() {
        List listSplit$default;
        String string = LIZIZ().getString("key_set", null);
        ArrayList arrayList = new ArrayList();
        if (string != null && !StringsKt__StringsKt.isBlank(string) && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        this.LIZLLL = arrayList;
    }

    public final void LJ() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.LIZLLL;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append("|");
            }
        }
        LIZIZ().edit().putString("key_set", StringsKt__StringsKt.removeSuffix(sb, "|").toString()).apply();
    }

    public C284590Ays(Context context) {
        this.LIZ = context;
    }

    public final void LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringsKt__StringsKt.isBlank(key)) {
            return;
        }
        LIZJ();
        SharedPreferences.Editor editorEdit = LIZIZ().edit();
        List<String> list = this.LIZLLL;
        if (list != null && ((ArrayList) list).contains(key)) {
            List<String> list2 = this.LIZLLL;
            if (list2 != null) {
                ((ArrayList) list2).remove(key);
            }
            LJ();
        }
        Intrinsics.checkNotNull(editorEdit);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("_timestamp");
        SharedPreferences.Editor editorRemove = editorEdit.remove(StringBuilderCache.release(sb)).remove(key);
        Intrinsics.checkNotNullExpressionValue(editorRemove, "remove(...)");
        editorRemove.apply();
    }

    public final void LIZLLL(Object value, String key) {
        List<String> list;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (StringsKt__StringsKt.isBlank(key)) {
            return;
        }
        LIZJ();
        SharedPreferences.Editor editorEdit = LIZIZ().edit();
        List<String> list2 = this.LIZLLL;
        if (list2 != null) {
            if (((ArrayList) list2).contains(key) && (list = this.LIZLLL) != null) {
                ((ArrayList) list).remove(key);
            }
            List<String> list3 = this.LIZLLL;
            if (list3 != null) {
                ((ArrayList) list3).add(0, key);
            }
            LJ();
        }
        Intrinsics.checkNotNull(editorEdit);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append("_timestamp");
        SharedPreferences.Editor editorPutLong = editorEdit.putLong(StringBuilderCache.release(sb), System.currentTimeMillis());
        if (value instanceof String) {
            editorPutLong.putString(key, (String) value);
        } else if (value instanceof Boolean) {
            editorPutLong.putBoolean(key, ((Boolean) value).booleanValue());
        } else if (value instanceof Integer) {
            editorPutLong.putInt(key, ((Number) value).intValue());
        } else if (value instanceof Float) {
            editorPutLong.putFloat(key, ((Number) value).floatValue());
        } else if (value instanceof Long) {
            editorPutLong.putLong(key, ((Number) value).longValue());
        } else if ((value instanceof Set) && (!((Collection) value).isEmpty()) && (CollectionsKt___CollectionsKt.first((Iterable) value) instanceof String)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
            editorPutLong.putStringSet(key, (Set) value);
        }
        Intrinsics.checkNotNullExpressionValue(editorPutLong, "also(...)");
        editorPutLong.apply();
    }
}
