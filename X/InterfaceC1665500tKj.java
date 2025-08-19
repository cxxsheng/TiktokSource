package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;

/* renamed from: X.0tKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1665500tKj {
    void LJIILLIIL();

    void S9();

    void T9();

    void U9(boolean z);

    void W9(InteractStickerStruct interactStickerStruct, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 interfaceC1666970tN6);

    void X9(boolean z);

    void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num);

    ViewGroup.LayoutParams Z9();

    void aa(boolean z);

    void ba(InteractStickerContainer interactStickerContainer);

    void clearData();

    InteractStickerStruct getStruct();

    void onDestroy();

    void onPause();

    void onRenderFirstFrame(String str);
}
