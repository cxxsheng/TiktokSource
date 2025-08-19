package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.TagReverseType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tag.ab.TagReverseConfig;
import com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagElementType;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelExternalEvent;
import com.ss.ugc.aweme.StaticLabelInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14FV, reason: invalid class name */
/* loaded from: classes36.dex */
public class C14FV extends C14FR {
    public Map<String, String> LJIILIIL(C14FQ ability, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        return null;
    }

    public Map LJIILJJIL(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        return null;
    }

    @Override // X.C14FR
    public void LJII(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        C14FT c14ftLIZ = ability.LIZ();
        String str = labelCandidate.businessId;
        if (str == null) {
            str = "";
        }
        c14ftLIZ.getClass();
        c14ftLIZ.LIZ = str;
    }

    @Override // X.C14FR
    public final Map LJIIJJI(CommonFeedTagManager ability, LabelCandidate labelCandidate) {
        String displayContent;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        Map mapLJIILJJIL = LJIILJJIL(ability, labelCandidate);
        if (mapLJIILJJIL == null) {
            mapLJIILJJIL = MapsKt__MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt__MapsKt.toMutableMap(mapLJIILJJIL);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TemplateTagView templateTagViewLIZ = ability.LIZ().LIZ();
        if (templateTagViewLIZ != null && (displayContent = templateTagViewLIZ.getDisplayContent()) != null) {
            linkedHashMap.put("label_title", displayContent);
        }
        mutableMap.putAll(linkedHashMap);
        return mutableMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (r4 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0080, code lost:
    
        if (r0 != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0082, code lost:
    
        r3 = new android.view.ViewGroup.MarginLayoutParams(-2, -2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0092, code lost:
    
        if (X.C21620319cc.LIZIZ.LIZJ().LJIILIIL() != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0094, code lost:
    
        r2 = 8;
        r4.setPadding(0, kotlin.math.MathKt__MathJVMKt.roundToInt(android.util.TypedValue.applyDimension(1, r2, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, kotlin.math.MathKt__MathJVMKt.roundToInt(android.util.TypedValue.applyDimension(1, r2, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ba, code lost:
    
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00bd, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C14FR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView LJIIJ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager r9, com.ss.ugc.aweme.LabelCandidate r10) {
        /*
            r8 = this;
            java.lang.String r0 = "ability"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "labelCandidate"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r4 = r9.LIZIZ()
            r7 = 0
            if (r4 == 0) goto Lbe
            X.14Ep r3 = new X.14Ep
            android.content.Context r2 = r9.LJ()
            kotlin.jvm.internal.ALambdaS314S0300000_40 r1 = new kotlin.jvm.internal.ALambdaS314S0300000_40
            r0 = 6
            r1.<init>(r8, r9, r10, r0)
            r3.<init>(r2, r4, r10, r1)
            com.ss.ugc.aweme.LabelCandidate r0 = r3.LIZJ
            com.ss.ugc.aweme.DynamicLabelsInfo r1 = r0.dynamicLabels
            com.ss.ugc.aweme.StaticLabelInfo r0 = r0.staticLabel
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L6d
            java.util.List<com.ss.ugc.aweme.StaticLabelInfo> r1 = r1.labels
            if (r1 == 0) goto Lbe
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lbe
            android.content.Context r0 = r3.LIZ
            X.08ez r4 = new X.08ez
            r4.<init>(r0)
            boolean r0 = r1 instanceof com.ss.ugc.aweme.StaticLabelInfo
            if (r0 == 0) goto L4c
            r4.setOrientation(r5)
            r0 = 16
            r4.setGravity(r0)
            r0 = r1
            com.ss.ugc.aweme.StaticLabelInfo r0 = (com.ss.ugc.aweme.StaticLabelInfo) r0
            r4.a = r0
        L4c:
            java.util.Iterator r2 = r1.iterator()
        L50:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L76
            java.lang.Object r0 = r2.next()
            com.ss.ugc.aweme.StaticLabelInfo r0 = (com.ss.ugc.aweme.StaticLabelInfo) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView r1 = com.ss.android.ugc.aweme.feed.tag.template.view.TemplateTagViewFactory.LIZ(r3, r0)
            if (r1 == 0) goto L50
            java.util.List<com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView> r0 = r4.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L50
        L6d:
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView r4 = com.ss.android.ugc.aweme.feed.tag.template.view.TemplateTagViewFactory.LIZ(r3, r0)
            if (r4 == 0) goto Lbe
            goto L82
        L76:
            java.util.List<com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView> r0 = r4.c
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lbe
        L82:
            android.view.ViewGroup$MarginLayoutParams r3 = new android.view.ViewGroup$MarginLayoutParams
            r0 = -2
            r3.<init>(r0, r0)
            X.19cc r0 = X.C21620319cc.LIZIZ
            X.0ti5 r0 = r0.LIZJ()
            java.lang.Integer r0 = r0.LJIILIIL()
            if (r0 != 0) goto Lba
            r0 = 8
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r2, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r4.setPadding(r5, r1, r5, r0)
        Lba:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r4, r3)
            return r4
        Lbe:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14FV.LJIIJ(com.ss.android.ugc.aweme.feed.tag.CommonFeedTagManager, com.ss.ugc.aweme.LabelCandidate):com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView");
    }

    @Override // X.C14FR
    public boolean LJIIL(Aweme aweme, String str, LabelCandidate labelCandidate) {
        List<LabelContainer> list;
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        StaticLabelInfo staticLabelInfo = labelCandidate.staticLabel;
        if (staticLabelInfo != null) {
            list = staticLabelInfo.containers;
        } else {
            list = null;
        }
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (LabelContainer labelContainer : list) {
            Intrinsics.checkNotNull(labelContainer);
            if (C20276014Ff.LIZLLL(labelContainer)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("findValidCandidates valid candidate ");
                sb.append(labelCandidate.businessId);
                C1900080zR5.LIZ("TemplateTagDataVal", StringBuilderCache.release(sb), false);
                C784120Uid c784120Uid = TagReverseConfig.LIZ;
                if (TagReverseConfig.LIZ(TagReverseType.TAG_TEMPLATE, labelCandidate.businessId, str, aweme)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.C14FR
    public final void LIZJ(CommonFeedTagManager ability, LabelCandidate labelCandidate, C1050920dLT blockChangedModel) {
        List<LabelExternalEvent> list;
        Aweme aweme;
        LabelData labelData;
        List<User> list2;
        List<LabelContainer> list3;
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        Intrinsics.checkNotNullParameter(blockChangedModel, "blockChangedModel");
        if (blockChangedModel.LIZJ == 1) {
            StaticLabelInfo staticLabelInfo = labelCandidate.staticLabel;
            boolean z = false;
            if (staticLabelInfo != null && (list = staticLabelInfo.externalEvents) != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    return;
                }
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((LabelExternalEvent) it.next()).eventType == 1) {
                        String str = blockChangedModel.LIZ;
                        StaticLabelInfo staticLabelInfo2 = labelCandidate.staticLabel;
                        ArrayList arrayList = new ArrayList();
                        if (staticLabelInfo2 != null && (list3 = staticLabelInfo2.containers) != null) {
                            Iterator<T> it2 = list3.iterator();
                            while (it2.hasNext()) {
                                List<LabelElement> list4 = ((LabelContainer) it2.next()).elements;
                                if (list4 != null) {
                                    for (LabelElement labelElement : list4) {
                                        if (labelElement.type == TemplateTagElementType.IMAGE.getValue() || labelElement.type == TemplateTagElementType.MULTI_IMAGES.getValue()) {
                                            C20224513y4.LIZIZ(arrayList, labelElement.dataRef);
                                        }
                                    }
                                }
                            }
                        }
                        StaticLabelInfo staticLabelInfo3 = labelCandidate.staticLabel;
                        List<LabelDataMap> list5 = null;
                        if (staticLabelInfo3 != null) {
                            list5 = staticLabelInfo3.dataMap;
                        }
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (list5 != null) {
                                for (LabelDataMap labelDataMap : list5) {
                                    if (Intrinsics.areEqual(labelDataMap.key, next) && (labelData = labelDataMap.data) != null && (list2 = labelData.userList) != null) {
                                        Iterator<T> it4 = list2.iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                Object next2 = it4.next();
                                                if (Intrinsics.areEqual(((User) next2).getUid(), str)) {
                                                    if (next2 != null) {
                                                        z = true;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (!z) {
                            return;
                        }
                        ability.LJI();
                        VideoItemParams videoItemParamsLIZIZ = ability.LIZIZ();
                        if (videoItemParamsLIZIZ == null || (aweme = videoItemParamsLIZIZ.getAweme()) == null) {
                            return;
                        }
                        C14F4.LJII(aweme, labelCandidate.businessId);
                        return;
                    }
                }
            }
        }
    }
}
