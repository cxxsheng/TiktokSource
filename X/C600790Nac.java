package X;

import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.store.repository.vo.AuthorReputationVO;

/* renamed from: X.0Nac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600790Nac {
    public static AuthorReputationVO LIZ(AuthorReputationDTO authorReputationDTO) {
        if (authorReputationDTO == null) {
            return null;
        }
        AuthorReputationVO authorReputationVO = new AuthorReputationVO();
        authorReputationVO.setScore(authorReputationDTO.getScore());
        authorReputationVO.setSales(authorReputationDTO.getSales());
        authorReputationVO.setScoreNormalText(authorReputationDTO.getScoreNormalText());
        return authorReputationVO;
    }
}
