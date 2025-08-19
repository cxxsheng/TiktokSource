package X;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Tir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758780Tir {
    @JvmStatic
    public static final AVChallenge LIZ(TextExtraStruct textExtraStruct) {
        if (textExtraStruct.getCid() != null && textExtraStruct.inspireId != null) {
            AVChallenge aVChallenge = new AVChallenge();
            aVChallenge.cid = textExtraStruct.getCid();
            aVChallenge.challengeName = textExtraStruct.hashtagname;
            aVChallenge.inspireId = textExtraStruct.inspireId;
            return aVChallenge;
        }
        return null;
    }
}
