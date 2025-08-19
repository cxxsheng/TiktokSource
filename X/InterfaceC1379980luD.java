package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.model.StickerListType;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent$chooseFunctionSticker$1;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.data.InfoStickerItem;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0luD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1379980luD extends InterfaceC383470Ety {
    void Di1(ArrayList<InfoStickerItem> arrayList, Function1<? super ArrayList<InfoStickerItem>, Unit> function1);

    MutableLiveData KR0();

    void MY0(C1379050lsi c1379050lsi, boolean z, String str, Effect effect, C1380200luZ c1380200luZ, int i, StickerPanelUIComponent$chooseFunctionSticker$1 stickerPanelUIComponent$chooseFunctionSticker$1);

    void Sx(InterfaceC741680SwN interfaceC741680SwN);

    void cE();

    void e4(Effect effect, String str, StickerMobParams stickerMobParams);

    boolean l4(InfoStickerEffect infoStickerEffect);

    void lI0(CustomSticker customSticker, StickerListType stickerListType, boolean z, String str, String str2, int i, int i2, InterfaceC1379840ltz interfaceC1379840ltz);

    void ov0();

    C1379260lt3 pe0(C1379050lsi c1379050lsi);

    void vw0(boolean z, C1379050lsi c1379050lsi, boolean z2, C1380200luZ c1380200luZ, int i, String str, C1380040luJ c1380040luJ);

    void wr(boolean z, C1380230luc c1380230luc, int i, boolean z2, C1380090luO c1380090luO);

    void yD(C1380200luZ c1380200luZ, int i, C1380100luP c1380100luP);
}
