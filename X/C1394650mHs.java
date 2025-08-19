package X;

import com.ss.ugc.effectplatform.EffectPlatformEncryptorKt$decryptList$2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS154S1100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mHs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394650mHs {
    public static List LIZ(InterfaceC1394640mHr interfaceC1394640mHr, List list) {
        Intrinsics.checkNotNullParameter(interfaceC1394640mHr, "<this>");
        if (list == null) {
            return null;
        }
        return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(list), new ALambdaS154S1100000_29(interfaceC1394640mHr, "0.0.10.15", 24)), (EffectPlatformEncryptorKt$decryptList$2) new Function1<String, Boolean>() { // from class: com.ss.ugc.effectplatform.EffectPlatformEncryptorKt$decryptList$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(String str) {
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(!StringsKt__StringsKt.isBlank(it));
            }
        }));
    }
}
