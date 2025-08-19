package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel;
import com.ss.ugc.aweme.BtnData;
import com.ss.ugc.aweme.CommonBtnBasicInfoStruct;
import com.ss.ugc.aweme.CommonBtnInfoStruct;
import com.ss.ugc.aweme.CommonBtnStruct;
import com.ss.ugc.aweme.GeneralLabelStruct;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.StaticLabelInfo;
import com.ss.ugc.aweme.TabGuideLabelInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20273814Ej {
    public static final List<CommonBtnInfoStruct> LIZJ(Aweme aweme) {
        List<CommonBtnInfoStruct> list;
        String str;
        if (aweme == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        CommonBtnStruct commonBtnStruct = aweme.commonButton;
        if (commonBtnStruct != null && (list = commonBtnStruct.buttonList) != null) {
            for (CommonBtnInfoStruct commonBtnInfoStruct : list) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = commonBtnInfoStruct.basicInfo;
                if (commonBtnBasicInfoStruct != null) {
                    str = commonBtnBasicInfoStruct.btnGroup;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "hp_tab_guide")) {
                    Intrinsics.checkNotNull(commonBtnInfoStruct);
                    arrayList.add(commonBtnInfoStruct);
                }
            }
        }
        return arrayList;
    }

    public static final List<LabelCandidate> LJFF(Aweme aweme) {
        List<LabelCandidate> list;
        if (aweme == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        GeneralLabelStruct generalLabelStruct = aweme.generalLabel;
        if (generalLabelStruct != null && (list = generalLabelStruct.candidates) != null) {
            for (LabelCandidate labelCandidate : list) {
                if (Intrinsics.areEqual(labelCandidate.labelGroup, "hp_tab_guide")) {
                    Intrinsics.checkNotNull(labelCandidate);
                    arrayList.add(labelCandidate);
                }
            }
        }
        return arrayList;
    }

    public static final Pair LIZLLL(Aweme aweme) {
        List<CommonBtnInfoStruct> listLIZJ;
        List<BtnData> list;
        Object next;
        String str;
        Object next2;
        String str2;
        Object next3;
        String str3;
        if (aweme != null && (listLIZJ = LIZJ(aweme)) != null) {
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) it.next()).basicInfo;
                if (commonBtnBasicInfoStruct != null && (list = commonBtnBasicInfoStruct.btnDatas) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BtnData) next).key, "target_tab_id")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    BtnData btnData = (BtnData) next;
                    if (btnData != null && (str = btnData.value) != null) {
                        Iterator<T> it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (Intrinsics.areEqual(((BtnData) next2).key, "main_title")) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        BtnData btnData2 = (BtnData) next2;
                        if (btnData2 != null) {
                            str2 = btnData2.value;
                        } else {
                            str2 = null;
                        }
                        Iterator<T> it4 = list.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next3 = it4.next();
                                if (Intrinsics.areEqual(((BtnData) next3).key, "sub_title")) {
                                    break;
                                }
                            } else {
                                next3 = null;
                                break;
                            }
                        }
                        BtnData btnData3 = (BtnData) next3;
                        if (btnData3 != null) {
                            str3 = btnData3.value;
                        } else {
                            str3 = null;
                        }
                        if (Intrinsics.areEqual("homepage_mall", str)) {
                            return TuplesKt.to(str2, str3);
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final AwemeFeedTabGuideModel LIZ(Aweme aweme, String str) {
        if (aweme == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_guide_model_key");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        return (AwemeFeedTabGuideModel) aweme.getOtherParam(StringBuilderCache.release(sb));
    }

    public static final void LJIIIIZZ(Aweme aweme, String str) {
        if (aweme == null || LIZ(aweme, str) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_guide_model_key");
        sb.append(str);
        aweme.removeOtherParam(StringBuilderCache.release(sb));
    }

    public static final C14EW LJI(Aweme aweme, String str) {
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ;
        C14EZ c14ez;
        CopyOnWriteArrayList<C14EW> copyOnWriteArrayList;
        if (aweme == null || (awemeFeedTabGuideModelLIZ = LIZ(aweme, str)) == null || (c14ez = awemeFeedTabGuideModelLIZ.LIZIZ) == null || (copyOnWriteArrayList = c14ez.LJFF) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(copyOnWriteArrayList);
        return (C14EW) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
    }

    public static final boolean LJII(Aweme aweme, String eventType) {
        AwemeFeedTabGuideModel awemeFeedTabGuideModelLIZ;
        AwemeFeedTabGuideModel.State state;
        AwemeFeedTabGuideModel.State state2;
        AwemeFeedTabGuideModel.State state3;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (aweme == null || (awemeFeedTabGuideModelLIZ = LIZ(aweme, eventType)) == null) {
            return false;
        }
        C14EZ c14ez = awemeFeedTabGuideModelLIZ.LIZIZ;
        AwemeFeedTabGuideModel.State state4 = null;
        if (c14ez != null) {
            state = c14ez.LIZIZ;
        } else {
            state = null;
        }
        AwemeFeedTabGuideModel.State state5 = AwemeFeedTabGuideModel.State.SHOWING;
        if (state != state5) {
            if (c14ez != null) {
                state2 = c14ez.LIZIZ;
            } else {
                state2 = null;
            }
            AwemeFeedTabGuideModel.State state6 = AwemeFeedTabGuideModel.State.AFTER_SHOW;
            if (state2 != state6) {
                C20274214En c20274214En = awemeFeedTabGuideModelLIZ.LIZJ;
                if (c20274214En != null) {
                    state3 = c20274214En.LIZIZ;
                } else {
                    state3 = null;
                }
                if (state3 != state5) {
                    if (c20274214En != null) {
                        state4 = c20274214En.LIZIZ;
                    }
                    if (state4 != state6) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static final String LIZIZ(Aweme aweme, String tabId) {
        List<CommonBtnInfoStruct> listLIZJ;
        List<BtnData> list;
        Object next;
        String str;
        Object next2;
        String str2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (aweme != null && (listLIZJ = LIZJ(aweme)) != null) {
            Iterator it = ((ArrayList) listLIZJ).iterator();
            while (it.hasNext()) {
                CommonBtnBasicInfoStruct commonBtnBasicInfoStruct = ((CommonBtnInfoStruct) it.next()).basicInfo;
                if (commonBtnBasicInfoStruct != null && (list = commonBtnBasicInfoStruct.btnDatas) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BtnData) next).key, "target_tab_id")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    BtnData btnData = (BtnData) next;
                    if (btnData != null && (str = btnData.value) != null) {
                        Iterator<T> it3 = list.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (Intrinsics.areEqual(((BtnData) next2).key, "client_extra")) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        BtnData btnData2 = (BtnData) next2;
                        if (btnData2 == null || (str2 = btnData2.value) == null) {
                            str2 = "";
                        }
                        if (Intrinsics.areEqual(tabId, str)) {
                            return str2;
                        }
                    }
                }
            }
        }
        return null;
    }

    public static final String LJ(Aweme aweme, String tabId) {
        List<LabelDataMap> list;
        Object next;
        LabelData labelData;
        TabGuideLabelInfo tabGuideLabelInfo;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        List<LabelCandidate> listLJFF = LJFF(aweme);
        if (listLJFF != null) {
            Iterator it = ((ArrayList) listLJFF).iterator();
            while (it.hasNext()) {
                StaticLabelInfo staticLabelInfo = ((LabelCandidate) it.next()).staticLabel;
                if (staticLabelInfo != null && (list = staticLabelInfo.dataMap) != null) {
                    Iterator<T> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((LabelDataMap) next).key, "default_data")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    LabelDataMap labelDataMap = (LabelDataMap) next;
                    if (labelDataMap != null && (labelData = labelDataMap.data) != null && (tabGuideLabelInfo = labelData.tabGuideInfo) != null && Intrinsics.areEqual(tabId, tabGuideLabelInfo.targetTabId)) {
                        return tabGuideLabelInfo.clientExtra;
                    }
                }
            }
        }
        return null;
    }
}
