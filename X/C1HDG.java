package X;

import com.google.common.base.Function;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.model.AVTextExtraStruct;

/* renamed from: X.1HDG, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HDG implements Function<AVTextExtraStruct, TextExtraStruct> {
    @Override // com.google.common.base.Function
    public final TextExtraStruct apply(AVTextExtraStruct aVTextExtraStruct) {
        AVTextExtraStruct aVTextExtraStruct2 = aVTextExtraStruct;
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setCid(aVTextExtraStruct2.getCid());
        textExtraStruct.setHashTagName(aVTextExtraStruct2.getHashTagName());
        textExtraStruct.setUserId(aVTextExtraStruct2.getUserId());
        textExtraStruct.setAtUserType(aVTextExtraStruct2.getAtUserType());
        textExtraStruct.setType(aVTextExtraStruct2.getType());
        textExtraStruct.setStart(aVTextExtraStruct2.getStart());
        textExtraStruct.setEnd(aVTextExtraStruct2.getEnd());
        textExtraStruct.setAwemeId(aVTextExtraStruct2.getAwemeId());
        textExtraStruct.setSubType(aVTextExtraStruct2.getSubType());
        textExtraStruct.setSecUid(aVTextExtraStruct2.getmSecUid());
        textExtraStruct.setUserUserFollowStatus(aVTextExtraStruct2.getFollowStatus());
        return textExtraStruct;
    }
}
