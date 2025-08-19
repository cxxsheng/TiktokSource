package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0So2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736510So2 {
    public InterfaceC736650SoG LIZ;
    public final C736570So8 LIZIZ;

    public C736510So2(final String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        this.LIZ = C736480Snz.LIZ;
        this.LIZIZ = new C736570So8(C736440Snv.LJ);
        new Observer<C736440Snv>() { // from class: X.0Snw
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C736440Snv t2 = (C736440Snv) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                C732700Sht tag = C732700Sht.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n                printerStickerSizeInfo(");
                sb.append(packUuid);
                sb.append(") | from=");
                sb.append(t2.LIZ);
                sb.append(" | style=");
                sb.append(t2.LIZIZ);
                sb.append("\n                detail=");
                sb.append(t2);
                sb.append("\n            ");
                StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
                int i = C1G59.LIZ;
                Intrinsics.checkNotNullParameter(tag, "tag");
            }
        };
    }
}
