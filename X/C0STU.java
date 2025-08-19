package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0STU, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0STU extends ITextStickerNLEExtraAdapter<List<? extends String>> {
    public C0STU() {
        super("text");
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final String LIZIZ(TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        return GsonProtectorUtils.toJson(C09E0.LIZ(), textStickerV2.LLIILII().LIZIZ.getTextList());
    }

    @Override // com.ss.android.ugc.aweme.sticker.ITextStickerNLEExtraAdapter
    public final void LIZ(TextStickerV2 textStickerV2, String str) throws ITextStickerNLEExtraAdapter.Break {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(textStickerV2, "textStickerV2");
        if (str != null && str.length() != 0) {
            TextStickerModel textStickerModel = textStickerV2.LLIILII().LIZIZ;
            try {
                objCreateFailure = (ArrayList) C09E0.LIZ().fromJson(str, (Class) new ArrayList().getClass());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.tex33", "ext4testi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            ArrayList arrayList = new ArrayList();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = arrayList;
            }
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
            textStickerModel.setTextList((List) objCreateFailure);
            return;
        }
        throw ITextStickerNLEExtraAdapter.Break.INSTANCE;
    }
}
