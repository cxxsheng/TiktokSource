package X;

import android.content.Context;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.CreationParamsConfig;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C737240SpD {
    public static final boolean LIZJ(IEditDataDelegate editData) {
        InterfaceC737630Spq interfaceC737630SpqLJLZ;
        CreationParamsConfig creationParamsConfigLIZ;
        Intrinsics.checkNotNullParameter(editData, "editData");
        if (editData.LJLLILLLL().LJIJ() || editData.LJLLILLLL().tf() || (interfaceC737630SpqLJLZ = editData.LJLZ()) == null || (creationParamsConfigLIZ = interfaceC737630SpqLJLZ.LIZ()) == null || !creationParamsConfigLIZ.getNewMention()) {
            return false;
        }
        return true;
    }

    public static final float LIZIZ(Context context, InterfaceC738150Sqg hashTagStickerApi, InterfaceC738680SrX mentionStickerApi) {
        float fLJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hashTagStickerApi, "hashTagStickerApi");
        Intrinsics.checkNotNullParameter(mentionStickerApi, "mentionStickerApi");
        List<HashTagSticker> listLJLLI = hashTagStickerApi.LJLLI();
        List<C737040Sot> listLJLLI2 = mentionStickerApi.LJLLI();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listLJLLI);
        arrayList.addAll(listLJLLI2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InteractStickerRestoreHelper:getNextStickerPosition] containerHeight: ");
        C736350Snm.LIZ.getClass();
        sb.append(C736350Snm.LJII(null));
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        float fFloatValue = 0.75f;
        if (!arrayList.isEmpty()) {
            float fLJ = C734770SlE.LJ(UIUtils.dip2Px(context, 43.0f), null);
            float fLJ2 = C734770SlE.LJ(UIUtils.dip2Px(context, 16.0f), null);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BaseSticker baseSticker = (BaseSticker) it.next();
                if (baseSticker.LJJIL() > 0.0f) {
                    fLJJIL = baseSticker.LJJIL();
                } else {
                    fLJJIL = fLJ + fLJ2;
                }
                arrayList2.add(Float.valueOf(fLJJIL));
            }
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                while (it2.hasNext()) {
                    next = Float.valueOf(((Number) next).floatValue() + ((Number) it2.next()).floatValue());
                }
                fFloatValue = 0.75f - ((Number) next).floatValue();
            } else {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
        }
        C737430SpW.LIZ("[MentionStickerRestoreComponent:getNextStickerPosition] newY: " + fFloatValue + ", size: " + arrayList.size());
        return fFloatValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.String r60, com.ss.android.ugc.aweme.shortvideo.AVChallenge r61, X.InterfaceC734140SkD r62, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r63, androidx.fragment.app.FragmentActivity r64, X.InterfaceC733950Sju r65, java.lang.String r66) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C737240SpD.LIZ(java.lang.String, com.ss.android.ugc.aweme.shortvideo.AVChallenge, X.0SkD, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate, androidx.fragment.app.FragmentActivity, X.0Sju, java.lang.String):void");
    }
}
