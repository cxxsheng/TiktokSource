package X;

import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.window.base.repository.vo.WindowAuthorReputationVO;

/* renamed from: X.0NpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609870NpG {
    public static WindowAuthorReputationVO LIZ(AuthorReputationDTO authorReputationDTO) {
        if (authorReputationDTO == null) {
            return null;
        }
        WindowAuthorReputationVO windowAuthorReputationVO = new WindowAuthorReputationVO();
        windowAuthorReputationVO.setScore(authorReputationDTO.getScore());
        windowAuthorReputationVO.setSales(authorReputationDTO.getSales());
        windowAuthorReputationVO.setScoreNormalText(authorReputationDTO.getScoreNormalText());
        return windowAuthorReputationVO;
    }
}
