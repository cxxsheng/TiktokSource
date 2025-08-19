package X;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.model.response.PromotionProductCommentSurveyDTO;
import com.bytedance.android.shopping.anchorv3.comment.PostSource;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.api.TabModel;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.15So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20565515So extends C11KZ {
    CommentParams LJI();

    boolean LJII();

    StatTagItem LJIIIZ();

    List<Long> LJIIJJI();

    boolean LJIIL();

    RecyclerView.RecycledViewPool LJIILIIL();

    void LJIILJJIL();

    void LJIILL();

    void LJIILLIIL(int i);

    void LJIIZILJ(PostSource postSource, int i, int i2);

    StatTagItem LJIJ();

    void LJIJI(boolean z, CommentNodeVO commentNodeVO);

    void LJIJJ();

    void LJIJJLI();

    void LJJ(JSONObject jSONObject, PromotionProductCommentSurveyDTO promotionProductCommentSurveyDTO, boolean z, String str);

    Map<?, ?> LJJI();

    boolean LJJII();

    C15PA LJJIII();

    void LJJIIJ();

    boolean LJJIIJZLJL();

    void LJJIIZI(StatTagItem statTagItem, StatTagItem statTagItem2, boolean z, CommentRefreshFrom commentRefreshFrom, TabModel tabModel);

    void LJJIJ(CommentRefreshFrom commentRefreshFrom);

    boolean LJJIJIIJI();

    void LJJIJIIJIL(long j, long j2, Function1<? super Boolean, Unit> function1);

    boolean LJJIJIL();

    void LJJIJL(Map<?, ?> map);

    void LJJIJLIJ();

    StatTagItem LJJIL();

    int LJJIZ();

    TabModel LJJJ();

    List<String> LJJJI();

    void LJJJJI();

    String LJJJJIZL();

    MutableLiveData getAdapterData();

    int getDataType();

    String getProductId();
}
