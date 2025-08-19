package com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting;

import X.AbstractC1443570nYm;
import X.C0BEL;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1469650oEq;
import X.C1469740oEz;
import X.C1470080oFX;
import X.C1470520oGF;
import X.C1471530oHs;
import X.C1471600oHz;
import X.C1473370oKq;
import X.C1621630sBy;
import X.C1654106Sy;
import X.C268930AZc;
import X.C639570Ow4;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcastgame.api.feature_panel.PreviewOpenFeatureTalentSettingUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.AuditInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ExplainCardSettingViewModel extends ViewModel {
    public static final /* synthetic */ int p = 0;
    public final /* synthetic */ C639570Ow4 a;
    public InterfaceC1469380oEP b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public ExplainCardSettingsInfo j;
    public ExplainCardSettingsInfo k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6025m;
    public final Lazy n;
    public final Lazy o;

    public final String Zk1() {
        return (String) this.l.getValue();
    }

    public final C0BEL<C1470520oGF> al1() {
        return (C0BEL) this.c.getValue();
    }

    public final InterfaceC1469380oEP bl1() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.b;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    public final boolean fl1() {
        return ((Boolean) this.n.getValue()).booleanValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.LIZIZ();
    }

    public final String cl1() {
        String strLJJIJIIJIL;
        ExplainCardSettingsInfo explainCardSettingsInfo = this.j;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
        if (shelfCardInfo != null && (strLJJIJIIJIL = shelfCardInfo.LJJIJIIJIL()) != null && strLJJIJIIJIL.length() != 0) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a93c);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJJIII);
            sb.append((char) 65306);
            sb.append(strLJJIJIIJIL);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public ExplainCardSettingViewModel() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        Observable<AbstractC1443570nYm<ShelfInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C639570Ow4 c639570Ow4 = new C639570Ow4();
        this.a = c639570Ow4;
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(338));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(341));
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(336));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(335));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(337));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(340));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(339));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 591));
        this.f6025m = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 592));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 593));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 594));
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.b = interfaceC1469380oEP;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162704ZyZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE), 389))) != null) {
            c639570Ow4.LIZ(disposableSubscribe);
        }
    }

    public final boolean el1() {
        ShelfInfo curShelfInfo;
        ShelfCardInfo shelfCardInfo;
        String schema;
        String schema2;
        if (fl1()) {
            return true;
        }
        OpenPlatformContext openPlatformContextLIZ = bl1().LIZ();
        if (openPlatformContextLIZ == null || (curShelfInfo = ((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class)).getCurShelfInfo()) == null) {
            return false;
        }
        List<ShelfCardInfo> list = curShelfInfo.b;
        ExplainCardSettingsInfo explainCardSettingsInfo = null;
        if (list != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (schema = shelfCardInfo.getSchema()) != null) {
            ExplainCardSettingsInfo explainCardSettingsInfo2 = this.j;
            if (explainCardSettingsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo2 = null;
            }
            ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo2.b;
            if (shelfCardInfo2 == null || (schema2 = shelfCardInfo2.getSchema()) == null) {
                schema2 = "";
            }
            String strLIZIZ = C1469650oEq.LIZIZ(schema);
            String strLIZIZ2 = C1469650oEq.LIZIZ(schema2);
            String strLIZ = C1469650oEq.LIZ(schema);
            String strLIZ2 = C1469650oEq.LIZ(schema2);
            if ((!StringsKt__StringsKt.isBlank(strLIZ)) && Intrinsics.areEqual(strLIZ, strLIZ2) && (!StringsKt__StringsKt.isBlank(strLIZIZ)) && Intrinsics.areEqual(strLIZIZ, strLIZIZ2)) {
                int i = curShelfInfo.g;
                ExplainCardSettingsInfo explainCardSettingsInfo3 = this.j;
                if (explainCardSettingsInfo3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                } else {
                    explainCardSettingsInfo = explainCardSettingsInfo3;
                }
                if (i == explainCardSettingsInfo.LJ()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void hl1() {
        String strLJII;
        String strLJI;
        ImageModel imageModel;
        String str;
        String str2;
        ProductInfo productInfo;
        String str3;
        C0BEL<C1470520oGF> c0belAl1 = al1();
        ExplainCardSettingsInfo explainCardSettingsInfo = this.j;
        String strLJII2 = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
        if (shelfCardInfo != null) {
            ExplainCardSettingsInfo explainCardSettingsInfo2 = this.j;
            if (explainCardSettingsInfo2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo2 = null;
            }
            ShelfMicroAppInfo shelfMicroAppInfoLJFF = explainCardSettingsInfo2.LJFF();
            if (shelfMicroAppInfoLJFF != null) {
                str3 = shelfMicroAppInfoLJFF.b;
            } else {
                str3 = null;
            }
            strLJII = shelfCardInfo.LJII(str3);
        } else {
            strLJII = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo3 = this.j;
        if (explainCardSettingsInfo3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo3 = null;
        }
        ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo3.b;
        if (shelfCardInfo2 != null) {
            strLJI = shelfCardInfo2.LJI();
        } else {
            strLJI = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo4 = this.j;
        if (explainCardSettingsInfo4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo4 = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfoLJFF2 = explainCardSettingsInfo4.LJFF();
        if (shelfMicroAppInfoLJFF2 != null) {
            imageModel = shelfMicroAppInfoLJFF2.c;
        } else {
            imageModel = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo5 = this.j;
        if (explainCardSettingsInfo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo5 = null;
        }
        ShelfMicroAppInfo shelfMicroAppInfoLJFF3 = explainCardSettingsInfo5.LJFF();
        if (shelfMicroAppInfoLJFF3 != null) {
            str = shelfMicroAppInfoLJFF3.b;
        } else {
            str = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo6 = this.j;
        if (explainCardSettingsInfo6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo6 = null;
        }
        ShelfCardInfo shelfCardInfo3 = explainCardSettingsInfo6.b;
        if (shelfCardInfo3 != null && (productInfo = shelfCardInfo3.getProductInfo()) != null) {
            str2 = productInfo.g;
        } else {
            str2 = null;
        }
        gl1(c0belAl1, new C1470520oGF(strLJII, strLJI, imageModel, str, str2, 387));
        kl1();
        C0BEL c0bel = (C0BEL) this.g.getValue();
        ExplainCardSettingsInfo explainCardSettingsInfo7 = this.j;
        if (explainCardSettingsInfo7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo7 = null;
        }
        ShelfCardInfo shelfCardInfo4 = explainCardSettingsInfo7.b;
        if (shelfCardInfo4 != null) {
            ExplainCardSettingsInfo explainCardSettingsInfo8 = this.j;
            if (explainCardSettingsInfo8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo8 = null;
            }
            ShelfMicroAppInfo shelfMicroAppInfoLJFF4 = explainCardSettingsInfo8.LJFF();
            if (shelfMicroAppInfoLJFF4 != null) {
                strLJII2 = shelfMicroAppInfoLJFF4.b;
            }
            strLJII2 = shelfCardInfo4.LJII(strLJII2);
        }
        gl1(c0bel, strLJII2);
    }

    public final void il1() {
        OpenPlatformContext openPlatformContextLIZ;
        String str;
        String strLIZIZ;
        String schema;
        JSONObject jSONObjectLIZIZ;
        String strOptString;
        String schema2;
        ExplainCardSettingsInfo explainCardSettingsInfo = this.j;
        ExplainCardSettingsInfo explainCardSettingsInfo2 = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        if (explainCardSettingsInfo.LJII()) {
            ExplainCardSettingsInfo explainCardSettingsInfo3 = this.j;
            if (explainCardSettingsInfo3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                explainCardSettingsInfo3 = null;
            }
            if (explainCardSettingsInfo3.LJI()) {
                RxBus.LIZJ().LIZ(new C1471530oHs());
                ExplainCardSettingsInfo explainCardSettingsInfo4 = this.j;
                if (explainCardSettingsInfo4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo4 = null;
                }
                ShelfCardInfo shelfCardInfo = explainCardSettingsInfo4.b;
                if (shelfCardInfo != null) {
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    ExplainCardSettingsInfo explainCardSettingsInfo5 = this.j;
                    if (explainCardSettingsInfo5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    } else {
                        explainCardSettingsInfo2 = explainCardSettingsInfo5;
                    }
                    rxBusLIZJ.LIZ(new C1471600oHz(2, shelfCardInfo, explainCardSettingsInfo2.LIZJ()));
                }
            } else {
                OpenPlatformContext openPlatformContextLIZ2 = bl1().LIZ();
                if (openPlatformContextLIZ2 != null) {
                    AnchorShelfContextService anchorShelfContextService = (AnchorShelfContextService) openPlatformContextLIZ2.LIZIZ(AnchorShelfContextService.class);
                    ExplainCardSettingsInfo explainCardSettingsInfo6 = this.j;
                    if (explainCardSettingsInfo6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    } else {
                        explainCardSettingsInfo2 = explainCardSettingsInfo6;
                    }
                    anchorShelfContextService.putCardOnShelf(explainCardSettingsInfo2, AFLambdaS328S0000000_30.get$arr$(342));
                }
            }
        } else {
            if (!el1() && (openPlatformContextLIZ = bl1().LIZ()) != null) {
                AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                ExplainCardSettingsInfo explainCardSettingsInfo7 = this.j;
                if (explainCardSettingsInfo7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo7 = null;
                }
                ShelfMicroAppInfo shelfMicroAppInfoLJFF = explainCardSettingsInfo7.LJFF();
                String str2 = "";
                if (shelfMicroAppInfoLJFF == null || (str = shelfMicroAppInfoLJFF.a) == null) {
                    str = "";
                }
                ExplainCardSettingsInfo explainCardSettingsInfo8 = this.j;
                if (explainCardSettingsInfo8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo8 = null;
                }
                ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo8.b;
                if (shelfCardInfo2 == null || (schema2 = shelfCardInfo2.getSchema()) == null) {
                    strLIZIZ = "";
                } else {
                    strLIZIZ = C1469650oEq.LIZIZ(schema2);
                }
                ExplainCardSettingsInfo explainCardSettingsInfo9 = this.j;
                if (explainCardSettingsInfo9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo9 = null;
                }
                String strLIZLLL = explainCardSettingsInfo9.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                ExplainCardSettingsInfo explainCardSettingsInfo10 = this.j;
                if (explainCardSettingsInfo10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo10 = null;
                }
                explainCardSettingsInfo10.getClass();
                JSONObject jSONObject = SchemaInfo.LJIILL;
                ShelfCardInfo shelfCardInfo3 = explainCardSettingsInfo10.b;
                if (shelfCardInfo3 != null) {
                    schema = shelfCardInfo3.getSchema();
                } else {
                    schema = null;
                }
                SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
                if (schemaInfoLIZ != null && (jSONObjectLIZIZ = schemaInfoLIZ.LIZIZ()) != null && (strOptString = jSONObjectLIZIZ.optString("enter_position")) != null) {
                    str2 = strOptString;
                }
                anchorMiniAppAppLogContextService.reportSmallProgramAdd(str, strLIZIZ, strLIZLLL, str2);
            }
            if (C1654106Sy.LIZ.getValue().booleanValue()) {
                ExplainCardSettingsInfo explainCardSettingsInfo11 = this.j;
                if (explainCardSettingsInfo11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo11 = null;
                }
                if (explainCardSettingsInfo11.LJ() == ShelfInfo.MountType.TalentMount.getValue()) {
                    C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_DIALOG);
                    c1470080oFXLIZIZ.LJIILL();
                    C1473370oKq.LIZ(c1470080oFXLIZIZ, "talent");
                }
            }
            OpenPlatformContext openPlatformContextLIZ3 = bl1().LIZ();
            if (openPlatformContextLIZ3 != null) {
                AnchorShelfContextService anchorShelfContextService2 = (AnchorShelfContextService) openPlatformContextLIZ3.LIZIZ(AnchorShelfContextService.class);
                ExplainCardSettingsInfo explainCardSettingsInfo12 = this.j;
                if (explainCardSettingsInfo12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                } else {
                    explainCardSettingsInfo2 = explainCardSettingsInfo12;
                }
                AnchorShelfContextService.modifyShelf$default(anchorShelfContextService2, explainCardSettingsInfo2.LJIIIIZZ(), false, new ALambdaS914S0100000_30(this, 886), null, 10, null);
            }
        }
        if (((Boolean) this.o.getValue()).booleanValue()) {
            SharedPrefHelper sharedPrefHelper = PreviewOpenFeatureTalentSettingUtil.LIZ;
            PreviewOpenFeatureTalentSettingUtil.LIZ(PreviewOpenFeatureTalentSettingUtil.Type.TALENT);
        } else {
            SharedPrefHelper sharedPrefHelper2 = PreviewOpenFeatureTalentSettingUtil.LIZ;
            PreviewOpenFeatureTalentSettingUtil.LIZ(PreviewOpenFeatureTalentSettingUtil.Type.MINIAPP);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kl1() {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingViewModel.kl1():void");
    }

    public final void dl1(ExplainCardSettingsInfo explainCardSettingsInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(explainCardSettingsInfo, "explainCardSettingsInfo");
        this.j = explainCardSettingsInfo;
        this.k = explainCardSettingsInfo;
        hl1();
        C0BEL c0bel = (C0BEL) this.h.getValue();
        ExplainCardSettingsInfo explainCardSettingsInfo2 = this.j;
        if (explainCardSettingsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo2 = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo2.b;
        if (shelfCardInfo != null && shelfCardInfo.getStatus() == 1) {
            z = true;
        } else {
            z = false;
        }
        gl1(c0bel, Boolean.valueOf(z));
    }

    public final <T> void gl1(C0BEL<T> c0bel, T t2) {
        c0bel.getClass();
        Intrinsics.checkNotNullParameter(this, "<this>");
        c0bel.LIZ.postValue(t2);
    }

    public final ExplainCardSettingsInfo Yk1(ShelfCardInfo shelfCardInfo, int i, String str) {
        List<AuditInfo> listLJIIJJI;
        ExplainCardSettingsInfo explainCardSettingsInfo = this.j;
        ArrayList arrayList = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ExplainCardSettingsInfo explainCardSettingsInfo2 = this.j;
        if (explainCardSettingsInfo2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo2 = null;
        }
        ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo2.b;
        if (shelfCardInfo2 != null && (listLJIIJJI = shelfCardInfo2.LJIIJJI()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
            for (AuditInfo auditInfoLIZ : listLJIIJJI) {
                if (auditInfoLIZ.LIZIZ() == 1) {
                    auditInfoLIZ = AuditInfo.LIZ(auditInfoLIZ);
                }
                arrayList.add(auditInfoLIZ);
            }
        }
        return ExplainCardSettingsInfo.LIZ(explainCardSettingsInfo, ShelfCardInfo.LJFF(shelfCardInfo, null, null, str, null, false, null, 0L, 0, null, arrayList, null, 0, null, null, null, null, null, i, 0, -6292625, 1));
    }

    public final void jl1(int i, int i2, ImageModel imageModel) {
        ExplainCardSettingsInfo explainCardSettingsInfoYk1;
        C1470520oGF c1470520oGFLIZ;
        String strLJI;
        List<String> urls;
        String str;
        ArrayList arrayList;
        String strLJIILJJIL;
        String str2;
        List<AuditInfo> listLJIIJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set cover, type: ");
        sb.append(i);
        sb.append(", customized type: ");
        sb.append(i2);
        sb.append(", img: ");
        sb.append(imageModel);
        C268930AZc.LIZJ("ExplainCardSettingViewModel", StringBuilderCache.release(sb));
        ExplainCardSettingsInfo explainCardSettingsInfo = this.j;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        if (explainCardSettingsInfo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
            explainCardSettingsInfo = null;
        }
        ShelfCardInfo shelfCardInfo = explainCardSettingsInfo.b;
        if (shelfCardInfo != null && i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && i2 != 0 && imageModel != null && (urls = imageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null && str.length() != 0) {
                            ExplainCardSettingsInfo explainCardSettingsInfo2 = this.j;
                            if (explainCardSettingsInfo2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                                explainCardSettingsInfo2 = null;
                            }
                            ExplainCardSettingsInfo explainCardSettingsInfo3 = this.j;
                            if (explainCardSettingsInfo3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                                explainCardSettingsInfo3 = null;
                            }
                            ShelfCardInfo shelfCardInfo2 = explainCardSettingsInfo3.b;
                            if (shelfCardInfo2 != null && (listLJIIJJI = shelfCardInfo2.LJIIJJI()) != null) {
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIJJI, 10));
                                for (AuditInfo auditInfoLIZ : listLJIIJJI) {
                                    if (auditInfoLIZ.LIZIZ() == 1) {
                                        auditInfoLIZ = AuditInfo.LIZ(auditInfoLIZ);
                                    }
                                    arrayList.add(auditInfoLIZ);
                                }
                            } else {
                                arrayList = null;
                            }
                            int value = ShelfCardInfo.Source.Phone.getValue();
                            try {
                                ExplainCardSettingsInfo explainCardSettingsInfo4 = this.j;
                                if (explainCardSettingsInfo4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                                    explainCardSettingsInfo4 = null;
                                }
                                ShelfCardInfo shelfCardInfo3 = explainCardSettingsInfo4.b;
                                if (shelfCardInfo3 == null || (strLJIILJJIL = shelfCardInfo3.LJIILJJIL()) == null) {
                                    strLJIILJJIL = "{}";
                                }
                                JSONObject jSONObject = new JSONObject(strLJIILJJIL);
                                OpenPlatformContext openPlatformContextLIZ = bl1().LIZ();
                                if (openPlatformContextLIZ != null && openPlatformContextLIZ.LJ()) {
                                    str2 = "in_live";
                                } else {
                                    str2 = "before_live";
                                }
                                jSONObject.put("adding_page_live_status", str2);
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.exp8.exp29", "bucus3covset1i", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            explainCardSettingsInfoYk1 = ExplainCardSettingsInfo.LIZ(explainCardSettingsInfo2, ShelfCardInfo.LJFF(shelfCardInfo, null, null, null, null, false, str, 0L, value, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, arrayList, null, 0, null, null, null, null, null, 4, i2, -4293762, 1));
                        } else {
                            return;
                        }
                    } else {
                        String strLJJIIZ = shelfCardInfo.LJJIIZ();
                        if (strLJJIIZ != null && strLJJIIZ.length() != 0) {
                            explainCardSettingsInfoYk1 = Yk1(shelfCardInfo, i, strLJJIIZ);
                        } else {
                            return;
                        }
                    }
                } else {
                    String strLJJIJIL = shelfCardInfo.LJJIJIL();
                    if (strLJJIJIL != null && strLJJIJIL.length() != 0) {
                        explainCardSettingsInfoYk1 = Yk1(shelfCardInfo, i, strLJJIJIL);
                    } else {
                        return;
                    }
                }
            } else {
                String strLJJII = shelfCardInfo.LJJII();
                if (strLJJII != null && strLJJII.length() != 0) {
                    explainCardSettingsInfoYk1 = Yk1(shelfCardInfo, i, strLJJII);
                } else {
                    return;
                }
            }
            this.j = explainCardSettingsInfoYk1;
            kl1();
            if (i == 1 || i == 2 || i == 3) {
                ToastUtil.centerToast(R.string.__res_0x7f11a889);
            }
            C0BEL<C1470520oGF> c0belAl1 = al1();
            C1470520oGF value2 = al1().LIZ.getValue();
            if (value2 != null) {
                ExplainCardSettingsInfo explainCardSettingsInfo5 = this.j;
                if (explainCardSettingsInfo5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("explainCardSettingsInfo");
                    explainCardSettingsInfo5 = null;
                }
                ShelfCardInfo shelfCardInfo4 = explainCardSettingsInfo5.b;
                if (shelfCardInfo4 != null) {
                    strLJI = shelfCardInfo4.LJI();
                } else {
                    strLJI = null;
                }
                c1470520oGFLIZ = C1470520oGF.LIZ(value2, null, strLJI, 503);
            } else {
                c1470520oGFLIZ = null;
            }
            gl1(c0belAl1, c1470520oGFLIZ);
        }
    }
}
