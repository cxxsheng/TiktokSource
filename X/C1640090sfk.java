package X;

import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.recorder.ErrorNo;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640090sfk implements C07VH {
    public final AssetsService a;
    public final C1641720siN b;
    public final String c;
    public final int d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1640090sfk(AssetsService assetsService, C1641720siN resourceRoomService) {
        Intrinsics.checkNotNullParameter(assetsService, "assetsService");
        Intrinsics.checkNotNullParameter(resourceRoomService, "resourceRoomService");
        this.a = assetsService;
        this.b = resourceRoomService;
        this.c = "SendTogetherService";
        this.d = 3;
    }

    public final void LIZIZ(final NormalGiftMessage normalGiftMessage, final InterfaceC1640230sfy resultCallback) {
        List<Integer> requiredAssets;
        AssetDownloadPriority assetDownloadPriority;
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        if (normalGiftMessage == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        InterfaceC1638630sdO interfaceC1638630sdO = normalGiftMessage.f6520t;
        IGift gift = null;
        if (interfaceC1638630sdO instanceof IGiftMessage) {
            IGift iGiftLJI = GiftUtilsKt.LJI(normalGiftMessage.LJIILLIIL());
            if (iGiftLJI == null) {
                return;
            }
            if (!ArraysKt___ArraysKt.contains((long[]) C1640800sgt.LJJIZ.getValue(null, C1640800sgt.LIZ[38]), iGiftLJI.getId())) {
                if (iGiftLJI.getType() != 13) {
                    arrayList.add(Long.valueOf(iGiftLJI.getPrimaryEffectId()));
                } else {
                    List listLIZJ = C1645240so3.LIZJ(iGiftLJI);
                    if (listLIZJ != null && listLIZJ.size() > 0) {
                        Collection collectionLIZJ = C1645240so3.LIZJ(iGiftLJI);
                        if (collectionLIZJ == null) {
                            collectionLIZJ = new ArrayList();
                        }
                        arrayList.addAll(collectionLIZJ);
                    } else if (iGiftLJI.getAssetIds() != null) {
                        arrayList.addAll(iGiftLJI.getAssetIds());
                    }
                }
            } else if (iGiftLJI.getAssetIds() != null) {
                arrayList.addAll(iGiftLJI.getAssetIds());
            }
            if (!arrayList.contains(Long.valueOf(iGiftLJI.getPrimaryEffectId()))) {
                arrayList.add(Long.valueOf(iGiftLJI.getPrimaryEffectId()));
            }
            gift = iGiftLJI;
        } else if (interfaceC1638630sdO instanceof ILightGiftMessage) {
            gift = normalGiftMessage.LJIIZILJ().getGift();
            if (gift != null) {
                if (gift.getAssetIds() != null) {
                    arrayList.addAll(gift.getAssetIds());
                }
                if (!arrayList.contains(Long.valueOf(gift.getPrimaryEffectId()))) {
                    arrayList.add(Long.valueOf(gift.getPrimaryEffectId()));
                }
            }
        } else if (interfaceC1638630sdO instanceof IAssetMessage) {
            arrayList.add(Long.valueOf(normalGiftMessage.LJIILIIL().getAssetId()));
            List<Integer> requiredAssets2 = normalGiftMessage.LJIILIIL().getRequiredAssets();
            if (requiredAssets2 != null && !requiredAssets2.isEmpty() && (requiredAssets = normalGiftMessage.LJIILIIL().getRequiredAssets()) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(requiredAssets, 10));
                Iterator<T> it = requiredAssets.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Long.valueOf(((Number) it.next()).intValue()));
                }
                arrayList.addAll(arrayList2);
            }
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("资源下载id");
        sb.append(arrayList);
        C1638910sdq.LIZ(str, StringBuilderCache.release(sb));
        if (normalGiftMessage.v) {
            assetDownloadPriority = AssetDownloadPriority.LOCAL;
        } else {
            assetDownloadPriority = AssetDownloadPriority.OTHER_SEND;
        }
        if (gift != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                long jLongValue = ((Number) next).longValue();
                IAssetsModel iAssetsModelWa = this.a.Wa(jLongValue);
                if (iAssetsModelWa == null) {
                    LIZ("特效列表找不到该Id", normalGiftMessage, jLongValue);
                    String str2 = this.c;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("checkAssetValid: 特效列表找不到该 Id ");
                    sb2.append(normalGiftMessage.a);
                    C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb2));
                } else if (!this.a.kG0(iAssetsModelWa)) {
                    LIZ("assets 有效性校验失败", normalGiftMessage, jLongValue);
                    InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZJ;
                    Long lValueOf = Long.valueOf(normalGiftMessage.a);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("is not valid ");
                    sb3.append(iAssetsModelWa.getId());
                    String strRelease = StringBuilderCache.release(sb3);
                    ErrorNo errorNo = ErrorNo.RESOURCE_ERROR;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(this.c);
                    sb4.append(" onMsgReceived asset not valid");
                    interfaceC1639040se3.LIZLLL(lValueOf, strRelease, new C1640400sgF(errorNo, StringBuilderCache.release(sb4)));
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                long jLongValue2 = ((Number) next2).longValue();
                String strUi = this.a.Ui(jLongValue2);
                if (strUi != null) {
                    this.b.LIZ(strUi);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("资源ID：");
                    sb5.append(jLongValue2);
                    sb5.append(", md5: ");
                    sb5.append(strUi);
                    sb5.append(", 最近使用时间：");
                    sb5.append(C946800adX.LIZIZ() / 1000);
                    C1638910sdq.LIZIZ("GiftAssetClean", StringBuilderCache.release(sb5));
                }
            }
            normalGiftMessage.setTimeStampMap(6, C946800adX.LIZIZ());
            if (!arrayList.contains(Long.valueOf(gift.getPrimaryEffectId())) ? (true ^ arrayList.isEmpty()) : arrayList.size() > 1) {
                final IAssetsModel iAssetsModelWa2 = this.a.Wa(gift.getPrimaryEffectId());
                Intrinsics.checkNotNull(iAssetsModelWa2);
                final ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(arrayList);
                C1640880sh1.LIZ(this.a, arrayList3, new InterfaceC1640890sh2() { // from class: X.0sfo
                    @Override // X.InterfaceC1640890sh2
                    public final void LIZJ(boolean z) {
                        NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                        if (normalGiftMessage2 != null && normalGiftMessage2.B == -1) {
                            if (z) {
                                normalGiftMessage2.B = 1;
                            } else {
                                normalGiftMessage2.B = 0;
                            }
                        }
                    }

                    @Override // X.InterfaceC1640890sh2
                    public final void LIZIZ(List<C1640270sg2> assetsResult) {
                        Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                        C1640090sfk c1640090sfk = this;
                        NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                        long id = iAssetsModelWa2.getId();
                        c1640090sfk.getClass();
                        C1640090sfk.LIZ("特效资源下载任务被取消", normalGiftMessage2, id);
                        int i = normalGiftMessage.H;
                        C1640090sfk c1640090sfk2 = this;
                        if (i < c1640090sfk2.d) {
                            String str3 = c1640090sfk2.c;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("download cancel ");
                            sb6.append(normalGiftMessage);
                            sb6.append(", retry");
                            C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                            NormalGiftMessage normalGiftMessage3 = normalGiftMessage;
                            normalGiftMessage3.H++;
                            this.LIZIZ(normalGiftMessage3, resultCallback);
                            return;
                        }
                        resultCallback.onFailed();
                        C1640280sg3.LIZLLL(normalGiftMessage);
                        normalGiftMessage.setTimeStampMap(7, C946800adX.LIZIZ());
                    }

                    @Override // X.InterfaceC1640890sh2
                    public final void onFailed(Throwable th) {
                        C1640090sfk c1640090sfk = this;
                        NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                        long id = iAssetsModelWa2.getId();
                        c1640090sfk.getClass();
                        C1640090sfk.LIZ("获取特效资源本地路径失败", normalGiftMessage2, id);
                        NormalGiftMessage normalGiftMessage3 = normalGiftMessage;
                        int i = normalGiftMessage3.H;
                        C1640090sfk c1640090sfk2 = this;
                        if (i < c1640090sfk2.d) {
                            String str3 = c1640090sfk2.c;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("download cancel ");
                            sb6.append(normalGiftMessage);
                            sb6.append(", retry");
                            C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                            NormalGiftMessage normalGiftMessage4 = normalGiftMessage;
                            normalGiftMessage4.H++;
                            this.LIZIZ(normalGiftMessage4, resultCallback);
                            return;
                        }
                        normalGiftMessage3.setTimeStampMap(7, C946800adX.LIZIZ());
                        resultCallback.onFailed();
                        C1640280sg3.LIZLLL(normalGiftMessage);
                    }

                    @Override // X.InterfaceC1640890sh2
                    public final void onResult(List<C1640270sg2> assetsResult) {
                        Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                        NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                        if (normalGiftMessage2.A == null) {
                            normalGiftMessage2.A = new LinkedHashMap();
                        }
                        for (C1640270sg2 c1640270sg2 : assetsResult) {
                            if (c1640270sg2.LIZ == iAssetsModelWa2.getId()) {
                                NormalGiftMessage normalGiftMessage3 = normalGiftMessage;
                                normalGiftMessage3.f6518O = c1640270sg2.LIZIZ;
                                normalGiftMessage3.N = c1640270sg2.LIZLLL;
                            }
                            Map<Long, C1637970scK> map = normalGiftMessage.A;
                            Intrinsics.checkNotNullExpressionValue(map, "getAssetsInfos(...)");
                            map.put(Long.valueOf(c1640270sg2.LIZ), new C1637970scK(c1640270sg2.LIZIZ, c1640270sg2.LIZLLL));
                        }
                        normalGiftMessage.setTimeStampMap(7, C946800adX.LIZIZ());
                        resultCallback.onSuccess();
                        String str3 = this.c;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("资源下载完成，");
                        sb6.append(arrayList3);
                        C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                    }
                }, 4, assetDownloadPriority);
                return;
            }
            AssetsService assetsService = this.a;
            long primaryEffectId = gift.getPrimaryEffectId();
            final long primaryEffectId2 = gift.getPrimaryEffectId();
            assetsService.W3(primaryEffectId, new C1580330r7M() { // from class: X.0sfj
                @Override // X.C1580330r7M
                public final String LIZIZ() {
                    return "SendTogetherService.getResourceResult";
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZJ(boolean z) {
                    NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                    if (normalGiftMessage2.B == -1) {
                        if (z) {
                            normalGiftMessage2.B = 1;
                        } else {
                            normalGiftMessage2.B = 0;
                        }
                    }
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZ(long j) {
                    C1640090sfk c1640090sfk = this;
                    NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                    c1640090sfk.getClass();
                    C1640090sfk.LIZ("特效资源下载任务被取消", normalGiftMessage2, j);
                    NormalGiftMessage normalGiftMessage3 = normalGiftMessage;
                    int i = normalGiftMessage3.H;
                    C1640090sfk c1640090sfk2 = this;
                    if (i < c1640090sfk2.d) {
                        String str3 = c1640090sfk2.c;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("download cancel ");
                        sb6.append(normalGiftMessage);
                        sb6.append(", retry");
                        C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                        NormalGiftMessage normalGiftMessage4 = normalGiftMessage;
                        normalGiftMessage4.H++;
                        this.LIZIZ(normalGiftMessage4, resultCallback);
                        return;
                    }
                    normalGiftMessage3.setTimeStampMap(7, C946800adX.LIZIZ());
                    resultCallback.onFailed();
                    C1640280sg3.LIZLLL(normalGiftMessage);
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C1640090sfk c1640090sfk = this;
                    NormalGiftMessage normalGiftMessage2 = normalGiftMessage;
                    long j = primaryEffectId2;
                    c1640090sfk.getClass();
                    C1640090sfk.LIZ("获取特效资源本地路径失败", normalGiftMessage2, j);
                    NormalGiftMessage normalGiftMessage3 = normalGiftMessage;
                    int i = normalGiftMessage3.H;
                    C1640090sfk c1640090sfk2 = this;
                    if (i < c1640090sfk2.d) {
                        String str3 = c1640090sfk2.c;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("download cancel ");
                        sb6.append(normalGiftMessage);
                        sb6.append(", retry");
                        C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                        NormalGiftMessage normalGiftMessage4 = normalGiftMessage;
                        normalGiftMessage4.H++;
                        this.LIZIZ(normalGiftMessage4, resultCallback);
                        return;
                    }
                    normalGiftMessage3.setTimeStampMap(7, C946800adX.LIZIZ());
                    resultCallback.onFailed();
                    C1640280sg3.LIZLLL(normalGiftMessage);
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j, String path) {
                    Intrinsics.checkNotNullParameter(path, "path");
                    super.LIZLLL(j, path);
                    normalGiftMessage.f6518O = path;
                    IAssetsModel iAssetsModelWa3 = this.a.Wa(j);
                    if (iAssetsModelWa3 != null) {
                        normalGiftMessage.N = iAssetsModelWa3.getResourceType();
                        Map<Long, C1637970scK> map = normalGiftMessage.A;
                        Intrinsics.checkNotNullExpressionValue(map, "getAssetsInfos(...)");
                        map.put(Long.valueOf(j), new C1637970scK(path, normalGiftMessage.N));
                    }
                    normalGiftMessage.setTimeStampMap(7, C946800adX.LIZIZ());
                    resultCallback.onSuccess();
                    String str3 = this.c;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("前置拦截特效下载成功，资源ID ");
                    sb6.append(j);
                    C1638910sdq.LIZ(str3, StringBuilderCache.release(sb6));
                }
            }, 4, assetDownloadPriority);
            return;
        }
        String str3 = this.c;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("资源校验错误，丢掉此次消息，消息id ");
        sb6.append(normalGiftMessage.a);
        sb6.append(", 特效ID ");
        sb6.append(arrayList);
        C1638910sdq.LIZIZ(str3, StringBuilderCache.release(sb6));
    }

    public static void LIZ(String str, NormalGiftMessage normalGiftMessage, long j) {
        HashMap map = new HashMap();
        map.put("gift_id", Long.valueOf(normalGiftMessage.b));
        map.put("msg_id", Long.valueOf(normalGiftMessage.a));
        map.put("asset_id", Long.valueOf(j));
        map.put("log_id", normalGiftMessage.getLogId());
        if (str.length() > 0) {
            map.put("desc", str);
        }
        C21223317um.LIZJ(4, "ttlive_gift", map.toString(), null);
    }
}
