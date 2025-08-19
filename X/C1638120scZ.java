package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0scZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638120scZ implements C07VH {
    public final AssetsService a;
    public final Map<String, List<NormalGiftMessage>> b;
    public AssetsService c;

    @Override // X.C07VH
    public final void onStart() {
        this.c = this.a;
    }

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.b).clear();
        this.c = null;
    }

    public C1638120scZ(AssetsService assetsService) {
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        this.a = assetsService;
        this.b = new LinkedHashMap();
    }

    public final void LIZ(InterfaceC1638630sdO interfaceC1638630sdO) {
        NormalGiftMessage normalGiftMessageLIZ;
        InterfaceC1702306eo<C1638800sdf> interfaceC1702306eoZl1;
        C1638800sdf value;
        ILiteGiftProtocol iLiteGiftProtocol;
        Integer numValueOf;
        final IAssetsModel iAssetsModelWa;
        AssetDownloadPriority assetDownloadPriority;
        if (interfaceC1638630sdO == null) {
            return;
        }
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        String logId = null;
        if (giftContextLIZIZ != null && (interfaceC1702306eoZl1 = giftContextLIZIZ.zl1()) != null && (value = interfaceC1702306eoZl1.getValue()) != null) {
            normalGiftMessageLIZ = value.LIZ(interfaceC1638630sdO);
            if (normalGiftMessageLIZ != null && (iLiteGiftProtocol = normalGiftMessageLIZ.w) != null && (numValueOf = Integer.valueOf(iLiteGiftProtocol.getType())) != null && numValueOf.intValue() == 15 && normalGiftMessageLIZ != null) {
                long primaryEffectId = normalGiftMessageLIZ.w.getPrimaryEffectId();
                AssetsService assetsService = this.c;
                if (assetsService != null && (iAssetsModelWa = assetsService.Wa(primaryEffectId)) != null) {
                    if (this.b.containsKey(normalGiftMessageLIZ.LJIJI())) {
                        List list = (List) ((LinkedHashMap) this.b).get(normalGiftMessageLIZ.LJIJI());
                        if (list != null) {
                            list.add(normalGiftMessageLIZ);
                            return;
                        }
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(normalGiftMessageLIZ);
                    this.b.put(normalGiftMessageLIZ.LJIJI(), arrayList);
                    if (normalGiftMessageLIZ.v) {
                        assetDownloadPriority = AssetDownloadPriority.LOCAL;
                    } else {
                        assetDownloadPriority = AssetDownloadPriority.OTHER_SEND;
                    }
                    AssetsService assetsService2 = this.c;
                    if (assetsService2 == null) {
                        return;
                    }
                    iAssetsModelWa.getId();
                    final String strLJIJI = normalGiftMessageLIZ.LJIJI();
                    Intrinsics.checkNotNullExpressionValue(strLJIJI, "getUniqueKey(...)");
                    assetsService2.u60(iAssetsModelWa, new C1580330r7M() { // from class: X.0scY
                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void LIZ(long j) {
                            List<NormalGiftMessage> listRemove = this.b.remove(strLJIJI);
                            if (listRemove != null) {
                                Iterator<T> it = listRemove.iterator();
                                while (it.hasNext()) {
                                    C1638690sdU.LIZ().LJI((NormalGiftMessage) it.next());
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("effect download cancel, uniqueKey is ");
                            sb.append(strLJIJI);
                            sb.append(", resourceId is ");
                            sb.append(j);
                            C1638910sdq.LIZIZ("GiftTrayMessageService", StringBuilderCache.release(sb));
                        }

                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void onFailed(Throwable t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            super.onFailed(t2);
                            List<NormalGiftMessage> listRemove = this.b.remove(strLJIJI);
                            if (listRemove != null) {
                                Iterator<T> it = listRemove.iterator();
                                while (it.hasNext()) {
                                    C1638690sdU.LIZ().LJI((NormalGiftMessage) it.next());
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("effect download failed, uniqueKey is ");
                            sb.append(strLJIJI);
                            sb.append(", throwable is ");
                            sb.append(t2);
                            C1638910sdq.LIZIZ("GiftTrayMessageService", StringBuilderCache.release(sb));
                        }

                        @Override // X.C1580330r7M, X.InterfaceC21212917t6
                        public final void LIZLLL(long j, String path) {
                            Intrinsics.checkNotNullParameter(path, "path");
                            super.LIZLLL(j, path);
                            C1637970scK c1637970scK = new C1637970scK(path, iAssetsModelWa.getResourceType());
                            List<NormalGiftMessage> listRemove = this.b.remove(strLJIJI);
                            if (listRemove != null) {
                                for (NormalGiftMessage normalGiftMessage : listRemove) {
                                    normalGiftMessage.z = c1637970scK;
                                    C1638690sdU.LIZ().LJI(normalGiftMessage);
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("effect download complete, uniqueKey is ");
                            sb.append(strLJIJI);
                            sb.append(", resourceId is ");
                            sb.append(j);
                            sb.append(", path is ");
                            sb.append(path);
                            C1638910sdq.LIZ("GiftTrayMessageService", StringBuilderCache.release(sb));
                        }
                    }, 4, assetDownloadPriority);
                    return;
                }
            }
        } else {
            normalGiftMessageLIZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message do not need to download special effects，message is ");
        if (normalGiftMessageLIZ != null) {
            logId = normalGiftMessageLIZ.getLogId();
        }
        sb.append(logId);
        sb.append(' ');
        C1638910sdq.LIZ("GiftTrayMessageService", StringBuilderCache.release(sb));
        C1638690sdU.LIZ().LJI(normalGiftMessageLIZ);
    }
}
