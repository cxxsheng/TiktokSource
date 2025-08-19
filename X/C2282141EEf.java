package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel;
import com.ss.android.ugc.aweme.playlet.related.RelatedSeriesFlow;
import defpackage.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282141EEf extends x0 {
    public static void LIZ(CompletionBlock completionBlock, AbstractC2282201EEl abstractC2282201EEl) {
        if (abstractC2282201EEl instanceof C2282181EEj) {
            C2282181EEj c2282181EEj = (C2282181EEj) abstractC2282201EEl;
            InterfaceC2282111EEc interfaceC2282111EEc = (InterfaceC2282111EEc) XBridgeKTXKt.createXModel(InterfaceC2282111EEc.class);
            interfaceC2282111EEc.setSeriesId(c2282181EEj.LIZJ);
            interfaceC2282111EEc.setBrifeAwemeList(c2282181EEj.LIZ);
            interfaceC2282111EEc.setTagId(Integer.valueOf(c2282181EEj.LIZLLL));
            interfaceC2282111EEc.setHasMore(Boolean.valueOf(c2282181EEj.LIZIZ));
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC2282111EEc, null, 2, null);
            return;
        }
        if (abstractC2282201EEl instanceof C2282191EEk) {
            C2282191EEk c2282191EEk = (C2282191EEk) abstractC2282201EEl;
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, c2282191EEk.LIZ, c2282191EEk.LIZIZ, null, 4, null);
            return;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static AbstractC2282201EEl LIZIZ(int i, int i2, RelatedSeriesFlow relatedSeriesFlow) {
        boolean z;
        if (!((ArrayList) relatedSeriesFlow.nl1()).isEmpty() && ((ArrayList) relatedSeriesFlow.nl1()).size() > i) {
            int iMax = Math.max(0, i);
            int i3 = i + i2;
            try {
                List listSubList = ((ArrayList) relatedSeriesFlow.nl1()).subList(iMax, Math.min(i3, ((ArrayList) relatedSeriesFlow.nl1()).size()));
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    String str = ((Aweme) it.next()).briefAweme;
                    if (str == null) {
                        str = "";
                    }
                    arrayList.add(str);
                }
                if (i3 < ((ArrayList) relatedSeriesFlow.nl1()).size()) {
                    z = true;
                } else {
                    z = BaseDataFlowViewModel.this.q;
                }
                return new C2282181EEj(relatedSeriesFlow.v, relatedSeriesFlow.w, arrayList, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.js.id.get96", "tarli", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("client exception e = ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    return new C2282191EEk(StringBuilderCache.release(sb));
                }
                return new C2282191EEk("unkown");
            }
        }
        List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        boolean z2 = BaseDataFlowViewModel.this.q;
        return new C2282181EEj(relatedSeriesFlow.v, relatedSeriesFlow.w, listEmptyList, z2);
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        FragmentActivity fragmentActivity;
        String string;
        Bundle extras;
        InterfaceC2282131EEe params = (InterfaceC2282131EEe) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String seriesId = params.getSeriesId();
        String awemeId = params.getAwemeId();
        final int iIntValue = params.getCount().intValue();
        int iIntValue2 = params.getTagId().intValue();
        Activity ownerActivity = bridgeContext.getOwnerActivity();
        if ((ownerActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) ownerActivity) != null) {
            Intent intent = fragmentActivity.getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("previous_page", "");
            } else {
                string = null;
            }
            boolean zEquals = TextUtils.equals(string, "playlet_detail");
            C857520Xdj.LIZ.getClass();
            final RelatedSeriesFlow relatedSeriesFlowTl1 = ((SeriesViewModel) C857520Xdj.LJ(fragmentActivity, null, zEquals).get(SeriesViewModel.class)).Tl1(iIntValue2, seriesId);
            if (awemeId != null && awemeId.length() != 0) {
                Iterator it = ((ArrayList) relatedSeriesFlowTl1.nl1()).iterator();
                final int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.areEqual(((Aweme) it.next()).getAid(), awemeId)) {
                        if (i >= 0) {
                            if ((((ArrayList) relatedSeriesFlowTl1.nl1()).size() - 1) - i < iIntValue && BaseDataFlowViewModel.this.q) {
                                relatedSeriesFlowTl1.Gl1(false, new InterfaceC1696690u92() { // from class: X.1EEi
                                    @Override // X.InterfaceC1696690u92
                                    public final void onLoadFailed() {
                                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "get related list request error", null, 4, null);
                                    }

                                    @Override // X.InterfaceC1696690u92
                                    public final void onLoadSuccess() {
                                        C2282141EEf c2282141EEf = this.LIZ;
                                        CompletionBlock<InterfaceC2282111EEc> completionBlock = callback;
                                        int i2 = i + 1;
                                        int i3 = iIntValue;
                                        RelatedSeriesFlow relatedSeriesFlow = relatedSeriesFlowTl1;
                                        c2282141EEf.getClass();
                                        C2282141EEf.LIZ(completionBlock, C2282141EEf.LIZIZ(i2, i3, relatedSeriesFlow));
                                    }
                                });
                                return;
                            } else {
                                LIZ(callback, LIZIZ(i + 1, iIntValue, relatedSeriesFlowTl1));
                                return;
                            }
                        }
                    } else {
                        i++;
                    }
                }
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "get related list aweme id error", null, 4, null);
                return;
            }
            if (relatedSeriesFlowTl1.z == 0) {
                relatedSeriesFlowTl1.Gl1(true, new InterfaceC1696690u92() { // from class: X.1EEg
                    @Override // X.InterfaceC1696690u92
                    public final void onLoadFailed() {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "get related list request error", null, 4, null);
                    }

                    @Override // X.InterfaceC1696690u92
                    public final void onLoadSuccess() {
                        C2282141EEf c2282141EEf = this.LIZ;
                        CompletionBlock<InterfaceC2282111EEc> completionBlock = callback;
                        int i2 = iIntValue;
                        RelatedSeriesFlow relatedSeriesFlow = relatedSeriesFlowTl1;
                        c2282141EEf.getClass();
                        C2282141EEf.LIZ(completionBlock, C2282141EEf.LIZIZ(0, i2, relatedSeriesFlow));
                    }
                });
            } else if (((ArrayList) relatedSeriesFlowTl1.nl1()).size() < iIntValue && BaseDataFlowViewModel.this.q) {
                relatedSeriesFlowTl1.Gl1(false, new InterfaceC1696690u92() { // from class: X.1EEh
                    @Override // X.InterfaceC1696690u92
                    public final void onLoadFailed() {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -2, "get related list request error", null, 4, null);
                    }

                    @Override // X.InterfaceC1696690u92
                    public final void onLoadSuccess() {
                        C2282141EEf c2282141EEf = this.LIZ;
                        CompletionBlock<InterfaceC2282111EEc> completionBlock = callback;
                        int i2 = iIntValue;
                        RelatedSeriesFlow relatedSeriesFlow = relatedSeriesFlowTl1;
                        c2282141EEf.getClass();
                        C2282141EEf.LIZ(completionBlock, C2282141EEf.LIZIZ(0, i2, relatedSeriesFlow));
                    }
                });
            } else {
                LIZ(callback, LIZIZ(0, iIntValue, relatedSeriesFlowTl1));
            }
        }
    }
}
