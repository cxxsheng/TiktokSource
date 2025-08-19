package X;

import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0luH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380020luH {
    public static final ArrayList<C1380230luc> LIZ(ArrayList<InfoStickerItem> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<InfoStickerItem> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C1380230luc(it.next()));
        }
        return new ArrayList<>(arrayList2);
    }
}
