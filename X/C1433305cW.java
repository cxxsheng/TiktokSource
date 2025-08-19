package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05cW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1433305cW extends C1725910uuA {
    public static final /* synthetic */ int LJIIIZ = 0;
    public long LJI;
    public final Map<Integer, Long> LJII;
    public final Map<Integer, Long> LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversation id ");
        sb.append(this.LIZ);
        sb.append(" sizeOnlyMsg ");
        sb.append(this.LJI);
        sb.append(" \n");
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : ((LinkedHashMap) this.LJII).entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("type ");
            sb3.append(((Number) entry.getKey()).intValue());
            sb3.append(" ================= \n");
            sb2.append(StringBuilderCache.release(sb3));
            sb2.append("============== \n");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1433305cW(String conversationId) {
        super(conversationId);
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
    }

    public final boolean LIZIZ(AttachmentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type.ordinal() == AttachmentType.ALL.ordinal()) {
            return true;
        }
        return this.LJII.containsKey(Integer.valueOf(type.ordinal()));
    }

    public final long LIZ(AttachmentType type, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(type, "type");
        if (z) {
            jLongValue = this.LJI;
            Iterator it = ((LinkedHashMap) this.LJIIIIZZ).entrySet().iterator();
            while (it.hasNext()) {
                jLongValue += ((Number) ((Map.Entry) it.next()).getValue()).longValue();
            }
        } else {
            jLongValue = 0;
        }
        if (type.ordinal() == AttachmentType.ALL.ordinal()) {
            Iterator it2 = ((LinkedHashMap) this.LJII).entrySet().iterator();
            while (it2.hasNext()) {
                jLongValue += ((Number) ((Map.Entry) it2.next()).getValue()).longValue();
            }
            return jLongValue;
        }
        Long l = (Long) ((LinkedHashMap) this.LJII).get(Integer.valueOf(type.ordinal()));
        if (l == null) {
            return 0L;
        }
        return l.longValue();
    }
}
