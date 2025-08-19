package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.serialize.Json;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0si6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641550si6 implements C07VH {
    public final InterfaceC1636450sZs a;
    public final InterfaceC1641570si8 b;
    public final InterfaceC1641590siA c;
    public final C1641560si7 d;
    public final Map<Long, List<InterfaceC1638720sdX>> e;
    public final C1641540si5 f;

    @Override // X.C07VH
    public final void onStart() {
        this.b.jb(this.f);
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.jd(this.f);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0si5] */
    public C1641550si6(InterfaceC1636450sZs roomDataService, InterfaceC1641570si8 assetService, InterfaceC1641590siA messageService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        this.a = roomDataService;
        this.b = assetService;
        this.c = messageService;
        this.d = new C1641560si7();
        this.e = new LinkedHashMap();
        this.f = new InterfaceC1640970shA() { // from class: X.0si5
            @Override // X.InterfaceC1640970shA
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1640970shA
            public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                long giftId;
                IGiftMessage iGiftMessage;
                Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                StringBuilder sb = new StringBuilder("onSyncAssetsListSuccess, assetIdList = ");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assetsModels, 10));
                Iterator<T> it = assetsModels.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((IAssetsModel) it.next()).getId()));
                }
                String json = GsonProtectorUtils.toJson(Json.getGson(), arrayList);
                Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
                sb.append(json);
                C21223317um.LIZ("GiftMessageAssetInterceptor", sb.toString());
                Iterator it2 = ((LinkedHashMap) this.LIZ.e).entrySet().iterator();
                while (it2.hasNext()) {
                    long jLongValue = ((Number) ((Map.Entry) it2.next()).getKey()).longValue();
                    if (this.LIZ.b.Wa(jLongValue) != null) {
                        List<InterfaceC1638720sdX> list = (List) ((LinkedHashMap) this.LIZ.e).get(Long.valueOf(jLongValue));
                        if (list != null) {
                            C1641550si6 c1641550si6 = this.LIZ;
                            for (InterfaceC1638720sdX interfaceC1638720sdX : list) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("insert message， giftId = ");
                                if ((interfaceC1638720sdX instanceof IGiftMessage) && (iGiftMessage = (IGiftMessage) interfaceC1638720sdX) != null) {
                                    giftId = iGiftMessage.getGiftId();
                                } else {
                                    giftId = -1;
                                }
                                sb2.append(giftId);
                                C21223317um.LIZ("GiftMessageAssetInterceptor", StringBuilderCache.release(sb2));
                                c1641550si6.c.n6(interfaceC1638720sdX, true);
                            }
                        }
                        List list2 = (List) ((LinkedHashMap) this.LIZ.e).get(Long.valueOf(jLongValue));
                        if (list2 != null) {
                            list2.clear();
                        }
                        it2.remove();
                    }
                }
                C1641550si6 c1641550si62 = this.LIZ;
                C1641560si7 c1641560si7 = c1641550si62.d;
                InterfaceC1641570si8 assetManager = c1641550si62.b;
                InterfaceC1641590siA interfaceC1641590siA = c1641550si62.c;
                c1641560si7.getClass();
                Intrinsics.checkNotNullParameter(assetManager, "assetManager");
                try {
                    Iterator it3 = ((ArrayList) c1641560si7.LIZ).iterator();
                    HashSet hashSet = new HashSet();
                    while (it3.hasNext()) {
                        Pair pair = (Pair) it3.next();
                        if (pair.getFirst() != null && pair.getSecond() != null) {
                            Iterator it4 = ((Iterable) pair.getFirst()).iterator();
                            boolean z = true;
                            while (it4.hasNext()) {
                                long jLongValue2 = ((Number) it4.next()).longValue();
                                if (!hashSet.contains(Long.valueOf(jLongValue2))) {
                                    if (assetManager.Wa(jLongValue2) != null) {
                                        hashSet.add(Long.valueOf(jLongValue2));
                                    } else {
                                        z = false;
                                    }
                                }
                            }
                            if (z && interfaceC1641590siA != null) {
                                interfaceC1641590siA.n6((InterfaceC1638720sdX) pair.getSecond(), true);
                                it3.remove();
                            }
                        } else {
                            it3.remove();
                        }
                    }
                } catch (Error e) {
                    CatcherTrace.reportThrowable(e, "c.b.km.li.gi.pla.se.int2.GiftMessageAssetInterceptor$AssetPendingChecker", "chsyres", "java/lang/Error", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
    }
}
