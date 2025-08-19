package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback;
import com.bytedance.ies.ugc.aweme.fmp.core.diff.DiffResult;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.NearbyUndertakePerfOptManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.toptools.mob.TopToolEntranceFmpManager;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponNewFulllinkFmpExp;
import com.bytedance.locallife.aweme.groupon.experiment.GrouponNewTtiImageCheckConfig;
import com.bytedance.locallife.aweme.groupon.struct.InterruptedReason;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.utils.CommonDialogPerfManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987910bhq extends AbstractC981210bX2 {
    public C1907590zdC i;

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onStop() {
        super.onStop();
        if (AppStatusManager.getInstance().isAppBackground()) {
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.e);
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_BACKGROUND);
                return;
            }
            return;
        }
        C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.e);
        if (nearbyC2FmpManagerLIZIZ2 == null) {
            return;
        }
        nearbyC2FmpManagerLIZIZ2.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_INNER_PAGE);
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        Boolean boolValueOf;
        if (C013V.LIZ) {
            C1GPI.LIZ();
        }
        NearbyUndertakePerfOptManager nearbyUndertakePerfOptManagerLIZ = NearbyUndertakePerfOptManager.Companion.LIZ(this.a.getPageType());
        if (nearbyUndertakePerfOptManagerLIZ != null) {
            nearbyUndertakePerfOptManagerLIZ.LJFF(this.a);
            nearbyUndertakePerfOptManagerLIZ.LJ();
        }
        NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
        if (nearbyContainerViewModelLJII != null) {
            boolValueOf = Boolean.valueOf(nearbyContainerViewModelLJII.getHasTriggerFeedStyleSwitch());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C547560LSt.LIZLLL(boolValueOf, false);
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.a.getPageType());
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LJJJJJ(zLIZLLL);
        }
        C972830bJW<CommonDialogPerfManager> c972830bJW2 = CommonDialogPerfManager.LJFF;
        CommonDialogPerfManager commonDialogPerfManagerLIZ = C973570bKi.LIZ(this.a.getPageType());
        if (commonDialogPerfManagerLIZ != null && commonDialogPerfManagerLIZ.LIZ <= 0) {
            commonDialogPerfManagerLIZ.LIZ = System.currentTimeMillis();
        }
        C972830bJW<TopToolEntranceFmpManager> c972830bJW3 = TopToolEntranceFmpManager.LJIIIZ;
        NearbyPageType pageType = this.a.getPageType();
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        TopToolEntranceFmpManager topToolEntranceFmpManagerLIZ = TopToolEntranceFmpManager.LJIIIZ.LIZ(pageType, true);
        if (topToolEntranceFmpManagerLIZ != null && topToolEntranceFmpManagerLIZ.LIZIZ <= 0) {
            topToolEntranceFmpManagerLIZ.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        super.handlePauseP(c1690660tzJ);
        if (c1690660tzJ != null && c1690660tzJ.LIZ == 8) {
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.a.getPageType());
            if (nearbyC2FmpManagerLIZIZ != null) {
                nearbyC2FmpManagerLIZIZ.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_SWITCH);
            }
        } else {
            C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.a.getPageType());
            if (nearbyC2FmpManagerLIZIZ2 != null) {
                nearbyC2FmpManagerLIZIZ2.LJIJ(System.currentTimeMillis(), InterruptedReason.JUMP_OTHER_TAB);
            }
        }
        C1907590zdC c1907590zdC = this.i;
        if (c1907590zdC != null) {
            c1907590zdC.LIZJ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C987910bhq(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onViewCreated(View view, Bundle bundle) {
        C1B2O fragment;
        FragmentActivity activity;
        Window window;
        long jCurrentTimeMillis;
        C1907590zdC c1907590zdC;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (GrouponNewFulllinkFmpExp.LIZ() && (fragment = this.a.getFragment()) != null && (activity = fragment.getActivity()) != null && (window = activity.getWindow()) != null) {
            final long jCurrentTimeMillis2 = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
            NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.a.getPageType());
            if (nearbyC2FmpManagerLIZIZ != null) {
                jCurrentTimeMillis = nearbyC2FmpManagerLIZIZ.LJIJ;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            this.i = new C1907590zdC("life_mall_homepage", view, window, jCurrentTimeMillis - jCurrentTimeMillis2, 50, 2.0f, true, null, !Intrinsics.areEqual(((C987920bhr) GrouponNewTtiImageCheckConfig.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE), 832);
            if (((IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)).isFmpDebugOpen() && (c1907590zdC = this.i) != null) {
                c1907590zdC.LIZ.LJIJ();
            }
            C1907590zdC c1907590zdC2 = this.i;
            if (c1907590zdC2 != null) {
                c1907590zdC2.LIZ(new FmpCallback() { // from class: X.0bhQ
                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean canStartCalculate() {
                        C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.LIZ.a.getPageType());
                        if (nearbyC2FmpManagerLIZIZ2 == null || nearbyC2FmpManagerLIZIZ2.LJJIII <= 0) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final String getViewGroupName(View view2) {
                        return FmpCallback.DefaultImpls.getViewGroupName(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    @Deprecated(level = DeprecationLevel.WARNING, message = "not recommend", replaceWith = @ReplaceWith(expression = "View#setTag(R.id.poi_dynamic_fmp_invalid_view_mark,true)", imports = {}))
                    public final boolean isViewValid(View view2) {
                        return FmpCallback.DefaultImpls.isViewValid(this, view2);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final boolean needCalculateCardFmp(View targetCard) {
                        Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                        if (targetCard.getTag(R.id.c4x) != null) {
                            return true;
                        }
                        return false;
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onFmpResult(FmpCallback.Type type, long j, long j2, FmpCallback.Metrics metrics) {
                        C404360FmZ c404360FmZ;
                        String str;
                        Intrinsics.checkNotNullParameter(type, "type");
                        Intrinsics.checkNotNullParameter(metrics, "metrics");
                        FmpCallback.DefaultImpls.onFmpResult(this, type, j, j2, metrics);
                        C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.LIZ.a.getPageType());
                        if (nearbyC2FmpManagerLIZIZ2 != null) {
                            long j3 = j2 + jCurrentTimeMillis2;
                            ArrayList arrayList = new ArrayList();
                            for (Map.Entry<View, C960740b01> entry : linkedHashMap.entrySet()) {
                                if (entry.getKey().isAttachedToWindow()) {
                                    View key = entry.getKey();
                                    Intrinsics.checkNotNullParameter(key, "<this>");
                                    Object tag = key.getTag(R.id.c4x);
                                    if ((tag instanceof C404360FmZ) && (c404360FmZ = (C404360FmZ) tag) != null && (str = c404360FmZ.LIZ) != null) {
                                        Map<String, String> mapEmptyMap = c404360FmZ.LIZIZ;
                                        if (mapEmptyMap == null) {
                                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                        }
                                        arrayList.add(new C967280bAZ(str, c404360FmZ.LIZJ, entry.getValue().LIZ, entry.getValue().LIZIZ, mapEmptyMap));
                                    }
                                }
                                View key2 = entry.getKey();
                                Intrinsics.checkNotNullParameter(key2, "<this>");
                                key2.setTag(R.id.c4x, null);
                            }
                            if (nearbyC2FmpManagerLIZIZ2.LJJIJIIJI && nearbyC2FmpManagerLIZIZ2.LJJIIZ) {
                                nearbyC2FmpManagerLIZIZ2.LJJLIIIJ(j3, ProfileManager.VERSION, "", "", false);
                            }
                            for (InterfaceC987530bhE interfaceC987530bhE : nearbyC2FmpManagerLIZIZ2.LJIILL()) {
                                if (interfaceC987530bhE != null) {
                                    interfaceC987530bhE.LJJIJL(type, j3, metrics, arrayList);
                                }
                            }
                        }
                        C1907590zdC c1907590zdC3 = this.LIZ.i;
                        if (c1907590zdC3 != null) {
                            c1907590zdC3.LIZJ();
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCardStateChange(View view2, boolean z, boolean z2, long j, long j2) {
                        Intrinsics.checkNotNullParameter(view2, "view");
                        FmpCallback.DefaultImpls.onCardStateChange(this, view2, z, z2, j, j2);
                        if (z || z2) {
                            long j3 = j2 + jCurrentTimeMillis2;
                            Map<View, C960740b01> map = linkedHashMap;
                            C960740b01 c960740b01 = map.get(view2);
                            if (c960740b01 == null) {
                                c960740b01 = new C960740b01(new C958800awt(j, j3), new C958800awt(j, j3));
                                map.put(view2, c960740b01);
                            }
                            C960740b01 c960740b012 = c960740b01;
                            if (z) {
                                c960740b012.LIZ = new C958800awt(j, j3);
                            }
                            if (z2) {
                                c960740b012.LIZIZ = new C958800awt(j, j3);
                            }
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, int i, int i2, int i3, int i4, float f, float f2, boolean z) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, i, i2, i3, i4, f, f2, z);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.fmp.core.FmpCallback
                    public final void onCalculateLayoutChange(long j, long j2, byte[] bArr, byte[] bArr2, int i, int i2, int i3, int i4, float f, float f2, boolean z, DiffResult diffResult) {
                        FmpCallback.DefaultImpls.onCalculateLayoutChange(this, j, j2, bArr, bArr2, i, i2, i3, i4, f, f2, z, diffResult);
                    }
                });
            }
            C1907590zdC c1907590zdC3 = this.i;
            if (c1907590zdC3 != null) {
                c1907590zdC3.LIZIZ();
            }
        }
    }
}
