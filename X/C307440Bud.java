package X;

import com.bytedance.android.live.liveinteract.playmode.IncompatibleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307440Bud {
    public final IncompatibleTag LIZ;
    public final C307420Bub LIZIZ;
    public final HashMap<Integer, String> LIZJ;

    public final String LIZJ() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<Integer, String> entry : this.LIZJ.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[key: ");
            sb2.append(entry.getKey().intValue());
            sb2.append(" toast: ");
            sb2.append(entry.getValue());
            sb2.append("], ");
            sb.append(StringBuilderCache.release(sb2));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZ(Pair<Integer, String> newRule) {
        Intrinsics.checkNotNullParameter(newRule, "newRule");
        if (!this.LIZJ.containsKey(newRule.getFirst())) {
            this.LIZJ.put(newRule.getFirst(), newRule.getSecond());
        }
    }

    public final C307460Buf LIZIZ(List<Integer> currentRuleKeys, Map<Integer, ? extends InterfaceC307520Bul> loadedPlayModes) {
        int iIntValue;
        Integer num;
        boolean z;
        String strLJJIIJ;
        String str;
        C307420Bub playModeInfo;
        Intrinsics.checkNotNullParameter(currentRuleKeys, "currentRuleKeys");
        Intrinsics.checkNotNullParameter(loadedPlayModes, "loadedPlayModes");
        Iterator<Integer> it = currentRuleKeys.iterator();
        while (it.hasNext()) {
            int iIntValue2 = it.next().intValue();
            if (this.LIZJ.containsKey(Integer.valueOf(iIntValue2))) {
                String str2 = this.LIZJ.get(Integer.valueOf(iIntValue2));
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String str3 = "";
                if (!z) {
                    strLJJIIJ = this.LIZJ.get(Integer.valueOf(iIntValue2));
                } else if (C307450Bue.LIZ[this.LIZ.ordinal()] != 1) {
                    strLJJIIJ = "";
                } else {
                    InterfaceC307520Bul interfaceC307520Bul = (InterfaceC307520Bul) ((ConcurrentHashMap) loadedPlayModes).get(Integer.valueOf(iIntValue2));
                    if (interfaceC307520Bul != null && (playModeInfo = interfaceC307520Bul.getPlayModeInfo()) != null) {
                        str = playModeInfo.LIZIZ;
                    } else {
                        str = null;
                    }
                    strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11ab2a, str, this.LIZIZ.LIZIZ);
                }
                IncompatibleTag incompatibleTag = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZ);
                sb.append('_');
                sb.append(iIntValue2);
                String strRelease = StringBuilderCache.release(sb);
                if (strLJJIIJ != null) {
                    str3 = strLJJIIJ;
                }
                return new C307460Buf(incompatibleTag, iIntValue2, false, strRelease, str3);
            }
        }
        if (currentRuleKeys.size() == 1 && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) currentRuleKeys)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        return new C307460Buf(this.LIZ, iIntValue, true, (String) null, 24);
    }

    public C307440Bud(IncompatibleTag incompatibleTag, C307420Bub playModeInfo, HashMap<Integer, String> incompatibleRules) {
        Intrinsics.checkNotNullParameter(incompatibleTag, "incompatibleTag");
        Intrinsics.checkNotNullParameter(playModeInfo, "playModeInfo");
        Intrinsics.checkNotNullParameter(incompatibleRules, "incompatibleRules");
        this.LIZ = incompatibleTag;
        this.LIZIZ = playModeInfo;
        this.LIZJ = incompatibleRules;
    }
}
