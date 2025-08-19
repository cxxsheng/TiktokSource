package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceStore;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03RQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03RQ extends SequenceStore {
    public final SequenceConfig LIZLLL;
    public final ThreadSafeLinkedHashMap<String, JSONObject> LJ;
    public final ConcurrentLinkedDeque<Function0<Unit>> LJFF;

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceStore
    public final void LIZ(Keva repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        String string = ((Keva) this.LIZJ.getValue()).getString("id_order", "");
        Intrinsics.checkNotNull(string);
        for (String str : StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"_"}, false, 0, 6, (Object) null)) {
            String string2 = repo.getString(str, "");
            Intrinsics.checkNotNull(string2);
            if (!StringsKt__StringsKt.isBlank(string2)) {
                this.LJ.put(str, new JSONObject(string2));
            }
        }
        Iterator<Function0<Unit>> it = this.LJFF.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        this.LJFF.clear();
    }

    public C03RQ(SequenceConfig config, ThreadSafeLinkedHashMap<String, JSONObject> data) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZLLL = config;
        this.LJ = data;
        this.LJFF = new ConcurrentLinkedDeque<>();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.pack.SequenceStore
    public final void LIZIZ(Keva repo, Object data) {
        String string;
        Object value;
        String string2;
        String strRelease;
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(data, "data");
        String strRelease2 = "";
        if (data instanceof Pair) {
            String string3 = ((Keva) this.LIZJ.getValue()).getString("id_order", "");
            Intrinsics.checkNotNull(string3);
            if (StringsKt__StringsKt.isBlank(string3)) {
                strRelease = String.valueOf(((Pair) data).getFirst());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string3);
                sb.append('_');
                sb.append(((Pair) data).getFirst());
                strRelease = StringBuilderCache.release(sb);
            }
            ((Keva) this.LIZJ.getValue()).storeString("id_order", strRelease);
            Pair pair = (Pair) data;
            repo.storeString(String.valueOf(pair.getFirst()), String.valueOf(pair.getSecond()));
            return;
        }
        if (!(data instanceof ThreadSafeLinkedHashMap)) {
            return;
        }
        ((Keva) this.LIZIZ.getValue()).clear();
        ((Keva) this.LIZJ.getValue()).clear();
        for (Map.Entry entry : ((Map) data).entrySet()) {
            Object key = entry.getKey();
            if (key != null && (string = key.toString()) != null && (value = entry.getValue()) != null && (string2 = value.toString()) != null) {
                repo.storeString(string, string2);
                if (StringsKt__StringsKt.isBlank(strRelease2)) {
                    strRelease2 = string;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease2);
                    sb2.append('_');
                    sb2.append(string);
                    strRelease2 = StringBuilderCache.release(sb2);
                }
            }
        }
        ((Keva) this.LIZJ.getValue()).storeString("id_order", strRelease2);
    }
}
