package X;

import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelUIComponent;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.ss.ugc.effectplatform.model.net.InfoStickerListModel;
import com.ss.ugc.effectplatform.model.net.InfoStickerListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0luC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379970luC implements IEffectPlatformBaseListener<InfoStickerListResponse> {
    public final /* synthetic */ StickerPanelUIComponent LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ boolean LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onSuccess(InfoStickerListResponse infoStickerListResponse) {
        ?? EmptyList;
        Boolean has_more;
        List<InfoStickerEffect> sticker_list;
        List<InfoStickerEffect> sticker_list2;
        InfoStickerListResponse response = infoStickerListResponse;
        Intrinsics.checkNotNullParameter(response, "response");
        InfoStickerListModel data = response.getData();
        boolean zBooleanValue = true;
        if (data != null && (sticker_list2 = data.getSticker_list()) != null && sticker_list2.isEmpty() && !this.LIZLLL) {
            this.LIZ.setState(AFLambdaS387S0000000_29.get$arr$(355));
            this.LIZ.U0(0, false);
            return;
        }
        InfoStickerListModel data2 = response.getData();
        if (data2 != null && (sticker_list = data2.getSticker_list()) != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sticker_list, 10));
            Iterator it = sticker_list.iterator();
            while (it.hasNext()) {
                EmptyList.add(new C1380200luZ((InfoStickerEffect) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.LIZ.setState(new ALambdaS98S0110000_29(this.LIZJ, (boolean) EmptyList, (List<C1380200luZ>) 9));
        StickerPanelUIComponent stickerPanelUIComponent = this.LIZ;
        InfoStickerListModel data3 = response.getData();
        if (data3 != null && (has_more = data3.getHas_more()) != null) {
            zBooleanValue = has_more.booleanValue();
        }
        stickerPanelUIComponent.r = zBooleanValue;
        StickerPanelUIComponent stickerPanelUIComponent2 = this.LIZ;
        if (!stickerPanelUIComponent2.r) {
            stickerPanelUIComponent2.setState(AFLambdaS387S0000000_29.get$arr$(356));
        }
        if (this.LIZJ) {
            this.LIZ.s = false;
        }
        this.LIZ.s0().Mq0(this.LIZIZ);
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(InfoStickerListResponse infoStickerListResponse, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        StickerPanelUIComponent stickerPanelUIComponent = this.LIZ;
        stickerPanelUIComponent.getClass();
        stickerPanelUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(364));
        this.LIZ.s0().vS(this.LIZIZ, infoStickerListResponse, exception);
        if (this.LIZJ) {
            this.LIZ.s = false;
        }
    }

    public C1379970luC(StickerPanelUIComponent stickerPanelUIComponent, String str, boolean z, boolean z2) {
        this.LIZ = stickerPanelUIComponent;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
