package X;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.model.VideoBindMaterial;
import com.ss.ugc.aweme.commerce.CommerceModel;
import java.util.List;
import kotlin.Triple;

/* renamed from: X.16YZ, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16YZ {
    void Eq();

    void GK();

    List<PoiStruct> Ne();

    List<List<String>> Qp();

    CommerceModel getCommerceModel();

    String getContentText();

    String getContributionHotSpot();

    Triple<String, Integer, Integer> getPublishCover();

    String getTitleText();

    VideoBindMaterial getVideoBindMaterial();

    BaseShortVideoContext sE();

    void setCommerceModel(CommerceModel commerceModel);

    String xb();

    boolean yB();

    String yI();
}
