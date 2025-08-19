package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314661FcD {
    public final C2316701FfV<String, Pair<Integer, Long>> LIZ = new C2316701FfV<>(false);

    public final void LIZLLL(Effect effect) {
        int iIntValue;
        Integer first;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Pair<Integer, Long> pair = this.LIZ.get(effect.getPanel());
        if (pair != null && (first = pair.getFirst()) != null) {
            iIntValue = first.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZ.put(effect.getPanel(), new Pair<>(Integer.valueOf(iIntValue + 1), Long.valueOf(System.currentTimeMillis())));
    }

    public final void LIZ(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Pair<Integer, Long> pair = this.LIZ.get(effect.getPanel());
        if (pair == null) {
            return;
        }
        int iIntValue = pair.getFirst().intValue() - 1;
        if (iIntValue <= 0) {
            this.LIZ.remove(effect.getPanel());
        } else {
            this.LIZ.put(effect.getPanel(), new Pair<>(Integer.valueOf(iIntValue), pair.getSecond()));
        }
    }

    public final String LIZJ(String str, String str2) {
        String string = "null";
        if (!C2314671FcE.LIZLLL) {
            return "null";
        }
        if (this.LIZ.isEmpty()) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[EffectBlock][BlockList][Source][");
            sb.append(str);
            sb.append("][Scene:");
            sb.append(str2);
            sb.append("][None]");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease, null);
            return "null";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<Map.Entry<String, Pair<Integer, Long>>> it = this.LIZ.entrySet().iterator();
        while (true) {
            int i = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, Pair<Integer, Long>> next = it.next();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('<');
            sb3.append(next.getKey());
            sb3.append(", ");
            sb3.append(next.getValue().getFirst().intValue());
            sb3.append('>');
            StringBuilderCache.release(sb3);
            if (!Intrinsics.areEqual(next.getKey(), str2)) {
                int iIntValue = next.getValue().getFirst().intValue();
                while (i < iIntValue) {
                    i++;
                    sb2.append(next.getKey());
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb2.length() != 0) {
            if (StringsKt__StringsKt.endsWith$default((CharSequence) sb2, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
                string = StringsKt__StringsKt.removeSuffix(sb2, Constants.ACCEPT_TIME_SEPARATOR_SP).toString();
            } else {
                string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n            builder.toString()\n        }");
            }
        }
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZLLL("JKL", "[EffectBlock][BlockList][Source][" + str + "][Scene:" + str2 + "][" + string + ']');
        return string;
    }

    public final String LIZIZ(String str, String str2) {
        String key = "null";
        if (this.LIZ.isEmpty()) {
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[EffectBlock][BlockSingle][Result][");
            sb.append(str);
            sb.append("][Scene:");
            sb.append(str2);
            sb.append("][None]");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZIZ("JKL", strRelease, null);
            return "null";
        }
        int iIntValue = 0;
        long jLongValue = 0;
        for (Map.Entry<String, Pair<Integer, Long>> entry : this.LIZ.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('<');
            sb2.append(entry.getKey());
            sb2.append(", ");
            sb2.append(entry.getValue().getFirst().intValue());
            sb2.append(", ");
            sb2.append(entry.getValue().getSecond().longValue());
            sb2.append('>');
            StringBuilderCache.release(sb2);
            if (!Intrinsics.areEqual(entry.getKey(), str2) && (entry.getValue().getFirst().intValue() > iIntValue || (entry.getValue().getFirst().intValue() == iIntValue && entry.getValue().getSecond().longValue() > jLongValue))) {
                key = entry.getKey();
                jLongValue = entry.getValue().getSecond().longValue();
                iIntValue = entry.getValue().getFirst().intValue();
            }
        }
        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[EffectBlock][BlockSingle][Result][");
        sb3.append(str);
        sb3.append("][Scene:");
        sb3.append(str2);
        sb3.append("][maxScene : ");
        String str3 = key;
        sb3.append(str3);
        sb3.append("][maxCount : ");
        sb3.append(iIntValue);
        sb3.append(']');
        String strRelease2 = StringBuilderCache.release(sb3);
        c2318031Fhe2.getClass();
        C2318031Fhe.LIZ("JKL", strRelease2);
        return str3;
    }
}
