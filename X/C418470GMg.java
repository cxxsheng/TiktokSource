package X;

import com.ss.android.ugc.aweme.aicreation.bean.AICreationArtStyleKeywordType;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcPromptStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418470GMg {
    public static final C421110GWk LIZ(AigcPromptStruct aigcPromptStruct) {
        AICreationArtStyleKeywordType aICreationArtStyleKeywordType;
        Intrinsics.checkNotNullParameter(aigcPromptStruct, "<this>");
        if (aigcPromptStruct.getContentImpl() == 1) {
            aICreationArtStyleKeywordType = AICreationArtStyleKeywordType.SERVER;
        } else {
            aICreationArtStyleKeywordType = AICreationArtStyleKeywordType.CUSTOMIZED;
        }
        String strM808getContentImpl = aigcPromptStruct.m808getContentImpl();
        if (strM808getContentImpl == null) {
            strM808getContentImpl = "";
        }
        return new C421110GWk(aICreationArtStyleKeywordType, strM808getContentImpl);
    }
}
