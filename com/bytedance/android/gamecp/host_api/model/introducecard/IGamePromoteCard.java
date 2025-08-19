package com.bytedance.android.gamecp.host_api.model.introducecard;

import android.view.View;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes35.dex */
public interface IGamePromoteCard {
    void LIZ(Map<String, ? extends Object> map);

    void LIZIZ(GameIntroduceCardItem gameIntroduceCardItem);

    void LIZJ(String str);

    void LIZLLL(View view, GameIntroduceCardItem gameIntroduceCardItem, ICloseClickCallback iCloseClickCallback, IGameCardIconCallBack iGameCardIconCallBack);

    View getView();

    Pair<Boolean, String> isHookSuccess();

    boolean isLynxReuse();

    void onCardShow(GameIntroduceCardItem gameIntroduceCardItem, boolean z);

    void onViewDetached();

    void shouldCloseExplainCard(int i);

    void updateAtmosphereContent(AtmosphereContent atmosphereContent);

    /* loaded from: classes45.dex */
    public static final class DefaultImpls {
        public static Pair<Boolean, String> isHookSuccess(IGamePromoteCard iGamePromoteCard) {
            return new Pair<>(Boolean.FALSE, null);
        }
    }
}
