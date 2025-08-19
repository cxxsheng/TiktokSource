package X;

import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import java.util.Map;

/* renamed from: X.11vg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC19700111vg extends InterfaceC1721506hu {
    void LIZ(Map<String, ? extends Object> map);

    void LIZIZ(GameIntroduceCardItem gameIntroduceCardItem);

    void LJ(boolean z);

    void LJFF();

    IGamePromoteCard LJI();

    void LJIIIIZZ(boolean z);

    void LJIIIZ(GameIntroduceCardItem gameIntroduceCardItem);

    void LJIIJ();

    PromoteCardLoadOpt LJIIJJI();

    void LJIIL(Boolean bool);

    void LJIILIIL(AtmosphereContent atmosphereContent);

    void LJIILJJIL();

    CardAnimationControllerPreView LJIILL();

    void LJIILLIIL();

    void onCardShow(GameIntroduceCardItem gameIntroduceCardItem, boolean z);

    void shouldCloseExplainCard(int i);
}
