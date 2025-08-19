package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.InteractTextStructWrap;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerString;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T2e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744490T2e {
    public static final boolean LIZ(StickerItemModel stickerItemModel) {
        Map<TextStickerString, List<InteractTextStructWrap>> strMap;
        if (stickerItemModel == null) {
            return true;
        }
        TextStickerData textStickerData = (TextStickerData) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), stickerItemModel.extra, TextStickerData.class);
        Iterator<T> it = textStickerData.getTextWrapList().iterator();
        while (it.hasNext() && ((strMap = ((TextStickerTextWrap) it.next()).getStrMap()) == null || strMap.isEmpty())) {
        }
        if (textStickerData.getEffectTextLayoutConfig() != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(StickerItemModel stickerItemModel) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "<this>");
        int i = stickerItemModel.type;
        if (i == 1 || i == 2 || i == 4 || i == 13 || i == 18 || i == 8 || i == 9) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZJ(java.lang.String r8, android.view.View r9, int r10, int r11, int r12, int r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$1
            if (r0 == 0) goto L6e
            r6 = r14
            com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$1 r6 = (com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L6e
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 2
            r1 = 1
            if (r0 == 0) goto L37
            if (r0 == r1) goto L4d
            if (r0 != r3) goto L74
            java.lang.Object r1 = r6.L$0
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            kotlin.ResultKt.throwOnFailure(r5)
        L29:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r0 = r5.booleanValue()
            X.C540660L2f.LJI(r1)
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L37:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.android.HandlerDispatcher r0 = X.C0MDS.LIZ
            com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$bitmap$1 r7 = new com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$bitmap$1
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            r6.L$0 = r8
            r6.label = r1
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r0, r7, r6)
            if (r5 != r4) goto L54
            return r4
        L4d:
            java.lang.Object r8 = r6.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r5)
        L54:
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            kotlinx.coroutines.CoroutineDispatcher r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$result$1 r1 = new com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$result$1
            r0 = 0
            r1.<init>(r5, r8, r0)
            r6.L$0 = r5
            r6.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r6)
            if (r0 != r4) goto L6b
            return r4
        L6b:
            r1 = r5
            r5 = r0
            goto L29
        L6e:
            com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$1 r6 = new com.ss.android.ugc.aweme.tools.draft.extfuns.ViewStickerExtKt$toStickerBitmap$1
            r6.<init>(r14)
            goto L12
        L74:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C744490T2e.LIZJ(java.lang.String, android.view.View, int, int, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
