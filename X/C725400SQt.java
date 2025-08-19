package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725400SQt {
    public static void LIZ(INLEEditor iNLEEditor, String debug) {
        Intrinsics.checkNotNullParameter(debug, "debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("INLEEditor inner | ");
        sb.append(iNLEEditor.getClass().getSimpleName());
        sb.append(" | ");
        sb.append(debug);
        C725390SQs.LIZ(new AbstractC725420SQv() { // from class: X.0SQx
        }, StringBuilderCache.release(sb));
    }
}
