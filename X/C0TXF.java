package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0TXF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TXF {
    public static final boolean LIZJ(NLETrack nLETrack) {
        if (nLETrack == null) {
            return false;
        }
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackType = NLETrackType.AUDIO;
        if (nLETrackTypeLJJLJ != nLETrackType && nLETrack.LJJJZ() != nLETrackType) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(NLETrack nLETrack) {
        if (nLETrack == null) {
            return false;
        }
        NLETrackType nLETrackTypeLJJLJ = nLETrack.LJJLJ();
        NLETrackType nLETrackType = NLETrackType.VIDEO;
        if (nLETrackTypeLJJLJ != nLETrackType && nLETrack.LJJJZ() != nLETrackType) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(AwemeDraft awemeDraft) {
        KtvRecordParam ktvRecordParamLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(awemeDraft, "<this>");
        if (awemeDraft.LJJIJIL() == 1032 && ((ktvRecordParamLJJLIIIJLJLI = awemeDraft.LJJLIIIJLJLI()) == null || ktvRecordParamLJJLIIIJLJLI.getRecordMode() != 1)) {
            return false;
        }
        int iLJJIJIL = awemeDraft.LJJIJIL();
        if (iLJJIJIL == 10 || iLJJIJIL == 17 || iLJJIJIL == 1025 || iLJJIJIL == 1032) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        int i = stickerItemModel.type;
        if (i == -1 || i == 0 || i == 1 || i == 2 || i == 3 || i == 4 || i == 8 || i == 9 || i == 18 || i == 21 || i == 22) {
            return true;
        }
        switch (i) {
        }
        return true;
    }

    public static final String LIZ(InteractStickerStruct interactStickerStruct) {
        Intrinsics.checkNotNullParameter(interactStickerStruct, "<this>");
        if (interactStickerStruct.getAttr() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(interactStickerStruct.getAttr());
        int type = interactStickerStruct.getType();
        if (type != 1) {
            if (type == 12) {
                return null;
            }
            if (type != 14) {
                if (type != 8) {
                    if (type != 9) {
                        return null;
                    }
                    return jSONObject.optString("hashtag_sticker_id");
                }
                return jSONObject.optString("mention_sticker_id");
            }
            return jSONObject.optString("groot_sticker_id");
        }
        return jSONObject.optString("poi_sticker_id");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a1, code lost:
    
        r7.put(r3, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft r8) {
        /*
            com.ss.android.ugc.aweme.tools.draft.extfuns.NLEExtKt$getStickerItemModelMap$1 r4 = com.ss.android.ugc.aweme.tools.draft.extfuns.NLEExtKt$getStickerItemModelMap$1.INSTANCE
            com.ss.android.ugc.aweme.tools.draft.extfuns.NLEExtKt$getStickerItemModelMap$2 r6 = com.ss.android.ugc.aweme.tools.draft.extfuns.NLEExtKt$getStickerItemModelMap$2.INSTANCE
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "filterAction"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "associatedPredicate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel r0 = r8.LJJLIIIJ()
            r5 = 0
            if (r0 == 0) goto La5
            java.util.List<com.ss.android.ugc.aweme.editSticker.model.StickerItemModel> r0 = r0.stickers
            if (r0 == 0) goto La5
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L27:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r1 = r2.next()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Object r0 = r4.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L27
            r3.add(r1)
            goto L27
        L44:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto La5
            java.lang.String r1 = r8.LJJLIIJ()
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage r0 = com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage.TRACK_PAGE_EDIT
            java.util.List r8 = X.C0TMS.LJIILJJIL(r1, r0)
            if (r8 != 0) goto L5b
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L5b:
            java.util.TreeMap r7 = new java.util.TreeMap
            r0 = 8
            kotlin.jvm.internal.AFLambdaS430S0000000_17 r2 = kotlin.jvm.internal.AFLambdaS430S0000000_17.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS430S0000000_17 r2 = (kotlin.jvm.internal.AFLambdaS430S0000000_17) r2
            Y.AComparatorS801S0100000_18 r1 = new Y.AComparatorS801S0100000_18
            r0 = 2
            r1.<init>(r2, r0)
            r7.<init>(r1)
            java.util.Iterator r4 = r3.iterator()
        L72:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La9
            java.lang.Object r3 = r4.next()
            java.util.Iterator r2 = r8.iterator()
        L80:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r1 = r2.next()
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r3, r1)
            java.lang.Object r0 = r6.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L80
            if (r1 == 0) goto La1
            r7.put(r3, r1)
            goto L72
        La1:
            r7.put(r3, r5)
            goto L72
        La5:
            java.util.Map r7 = kotlin.collections.MapsKt.emptyMap()
        La9:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TXF.LIZIZ(com.ss.android.ugc.aweme.draft.model.AwemeDraft):java.util.Map");
    }
}
