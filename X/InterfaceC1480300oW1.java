package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PreDownloadService$preDownloadFloatAsset$1$1;
import com.bytedance.android.livesdk.revenue.service.effect.RevStickerPanel;
import io.reactivex.Single;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0oW1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1480300oW1 extends InterfaceC926170a6G {
    boolean AS(IAssetsModel iAssetsModel);

    void EL0(List<String> list, Map<String, ? extends List<String>> map, InterfaceC1455380nrp interfaceC1455380nrp);

    C907580ZcH Sl();

    void Ub0(InterfaceC1480270oVy interfaceC1480270oVy, RevStickerPanel revStickerPanel);

    void YC();

    boolean Yn();

    void bK(List list, PreDownloadService$preDownloadFloatAsset$1$1 preDownloadService$preDownloadFloatAsset$1$1);

    List<InterfaceC1480270oVy> e80(List<? extends InterfaceC1480280oVz> list);

    List<InterfaceC1480270oVy> fs0(RevStickerPanel revStickerPanel);

    String getEffectSDKVersion();

    void initDownloadableModelSupport();

    Single q90(C1480260oVx c1480260oVx);

    C1480220oVt u90(C1480370oW8 c1480370oW8);

    void uv(InterfaceC1480270oVy interfaceC1480270oVy, String str, RevStickerPanel revStickerPanel);

    void v30(RevStickerPanel revStickerPanel, InterfaceC1480270oVy interfaceC1480270oVy, InterfaceC1480250oVw interfaceC1480250oVw, Function1<? super Integer, Unit> function1);

    void wl(String str, C1480310oW2 c1480310oW2);
}
