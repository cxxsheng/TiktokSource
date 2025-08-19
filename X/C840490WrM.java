package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dislike.DislikeReasonHelper$sendRevocable$1;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikeDuxBasicPanel;
import com.ss.android.ugc.aweme.dislike.demension.FeedDislikePanelView;
import com.ss.android.ugc.aweme.dislike.demension.PanelViewType;
import com.ss.android.ugc.aweme.dislike.model.DislikeDimension;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.DislikeDimensionStruct;
import com.ss.ugc.aweme.DislikeEntityStruct;
import com.ss.ugc.aweme.DislikeEntityStructOpt;
import com.ss.ugc.aweme.DislikeStructOpt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0WrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840490WrM {
    public static Map<String, String> LIZ = new LinkedHashMap();

    public static String LIZIZ() {
        if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return "操作成功，将减少此类视频推荐";
        }
        return "操作成功";
    }

    public static PanelViewType LIZJ() {
        C840500WrN c840500WrN = C840470WrK.LIZ;
        if (c840500WrN.LIZIZ() && c840500WrN.LIZ()) {
            return PanelViewType.TYPE_V3;
        }
        boolean z = C224000mx.LIZ;
        if (C224000mx.LIZ) {
            return PanelViewType.TYPE_V2;
        }
        return PanelViewType.TYPE_V1;
    }

    public static void LIZLLL(String str) {
        if (str == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DislikeReasonHelper$sendRevocable$1(str, null, null, null), 3, null);
    }

    public static void LIZ(Context context, Aweme aweme, String eventType, String enterMethod, Aweme aweme2, int i) {
        PanelViewType panelType;
        ArrayList arrayList;
        FragmentActivity fragmentActivity;
        ArrayList arrayList2;
        Aweme aweme3 = aweme2;
        if ((i & 16) != 0) {
            aweme3 = null;
        }
        if ((i & 32) != 0) {
            panelType = LIZJ();
        } else {
            panelType = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        ArrayList arrayList3 = new ArrayList();
        int i2 = 10;
        if (panelType == PanelViewType.TYPE_V3) {
            List<DislikeStructOpt> list = aweme.dislikeDimensionListV2;
            if (list != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<DislikeEntityStructOpt> list2 = ((DislikeStructOpt) it.next()).entitys;
                    if (list2 != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, i2));
                        for (DislikeEntityStructOpt dislikeEntityStructOpt : list2) {
                            int i3 = dislikeEntityStructOpt.dimensionId;
                            String str = dislikeEntityStructOpt.serverExtra;
                            if (str == null) {
                                str = "";
                            }
                            String str2 = dislikeEntityStructOpt.enName;
                            if (str2 == null) {
                                str2 = "";
                            }
                            arrayList2.add(Boolean.valueOf(arrayList3.add(new DislikeDimension(i3, str, str2))));
                        }
                    } else {
                        arrayList2 = null;
                    }
                    arrayList4.add(arrayList2);
                    i2 = 10;
                }
            }
        } else {
            List<DislikeDimensionStruct> list3 = aweme.dislikeDimensionList;
            if (list3 != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                for (DislikeDimensionStruct dislikeDimensionStruct : list3) {
                    List<DislikeEntityStruct> list4 = dislikeDimensionStruct.entitys;
                    if (list4 != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        for (DislikeEntityStruct dislikeEntityStruct : list4) {
                            int i4 = dislikeDimensionStruct.dimensionId;
                            String str3 = dislikeEntityStruct.serverExtra;
                            if (str3 == null) {
                                str3 = "";
                            }
                            String str4 = dislikeDimensionStruct.enName;
                            if (str4 == null) {
                                str4 = "";
                            }
                            arrayList.add(Boolean.valueOf(arrayList3.add(new DislikeDimension(i4, str3, str4))));
                        }
                    } else {
                        arrayList = null;
                    }
                    arrayList5.add(arrayList);
                }
            }
        }
        final FeedDislikeDuxBasicPanel feedDislikeDuxBasicPanel = new FeedDislikeDuxBasicPanel(aweme, arrayList3, eventType, enterMethod, aweme3, LIZJ());
        int i5 = FeedDislikePanelView.z;
        FeedDislikePanelView feedDislikePanelViewLIZ = C840460WrJ.LIZ(context, feedDislikeDuxBasicPanel, panelType, aweme, eventType);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        boolean z = C224000mx.LIZ;
        if (C224000mx.LIZ) {
            builder.useToneBg(false);
            builder.LIZ(new C1EDE() { // from class: X.0WrO
                @Override // X.C1EDE
                public final void LIZJ(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // X.C1EDE
                public final void LIZLLL(View bottomSheet, int i6) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i6 == 4) {
                        feedDislikeDuxBasicPanel.setQuitMethod("drag");
                    }
                }
            });
        }
        builder.content(feedDislikePanelViewLIZ);
        feedDislikeDuxBasicPanel.setPanelConfig(builder);
        feedDislikeDuxBasicPanel.setFloatHeader(true);
        if (C840470WrK.LIZ.LIZJ().length() > 0) {
            feedDislikeDuxBasicPanel.setMaxPanelHeight((int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.73d));
        } else {
            feedDislikeDuxBasicPanel.setMaxPanelHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 600, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        Activity activity = ViewUtils.getActivity(context);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            feedDislikeDuxBasicPanel.show(fragmentActivity.getSupportFragmentManager(), "");
        }
    }
}
