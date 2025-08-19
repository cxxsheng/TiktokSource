package X;

import android.app.Application;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.Highlight;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734050Sk4 {
    public static final int LIZ = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 6.0f);
    public static final int LIZIZ = (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 3.0f);

    public static final int LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return Math.min((text.length() * 40) + ((int) UIUtils.dip2Px(CukaieManifest.LIZ(), LIZ * 2)), 640);
    }

    public static final TextTemplateStickerModel LIZJ(UtteranceWithWords utteranceWithWords) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(utteranceWithWords, "<this>");
        TextTemplateStickerModel textTemplateStickerModel = new TextTemplateStickerModel(-1, UUID.randomUUID().toString(), 0.0f, 0.0f, 0.0f, 0.0f, "", "", "", new ArrayList(), new ArrayList(), 0, new ArrayList(), false, -1, "", null, 0, null, null, new ArrayList(), null, new String[0], null, false, null, null, null, null, null, null, false, false, 0, 0, new ArrayList(), "", 1.0f, 0L, 0, false, false, null, null, false, null, null, null, false, null, false, true);
        textTemplateStickerModel.setStartTime(utteranceWithWords.getStartTime());
        textTemplateStickerModel.setEndTime(utteranceWithWords.getEndTime());
        textTemplateStickerModel.setTextList(CollectionsKt__CollectionsKt.arrayListOf(new TextContent(0, utteranceWithWords.getText(), 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null)));
        textTemplateStickerModel.setUseNewTextTemplate(true);
        textTemplateStickerModel.setOffsetX(utteranceWithWords.getX());
        textTemplateStickerModel.setOffsetY(utteranceWithWords.getY());
        ArrayList<Highlight> highlight = utteranceWithWords.getHighlight();
        if (highlight != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(highlight, 10));
            Iterator<Highlight> it = highlight.iterator();
            while (it.hasNext()) {
                Highlight next = it.next();
                arrayList.add(new Pair(Integer.valueOf(next.getStartIndex()), Integer.valueOf(next.getStartIndex() + next.getLength())));
            }
        } else {
            arrayList = null;
        }
        textTemplateStickerModel.setHighlightList(arrayList);
        return textTemplateStickerModel;
    }

    public static final int LIZ(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        int length = text.length() * 40;
        Application applicationLIZ = CukaieManifest.LIZ();
        int i2 = LIZ;
        float f = 2;
        if (length + ((int) UIUtils.dip2Px(applicationLIZ, i2 * f)) != i) {
            return (int) (80 + UIUtils.dip2Px(CukaieManifest.LIZ(), (i2 * f) + LIZIZ));
        }
        return ((int) UIUtils.dip2Px(CukaieManifest.LIZ(), i2 * f)) + 40;
    }
}
