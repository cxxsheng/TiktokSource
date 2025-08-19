package X;

import com.ss.android.ugc.aweme.feed.tag.ab.FeedTagsPrioritySetting;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagContainerTemplate;
import com.ss.android.ugc.aweme.feed.tag.template.constant.TemplateTagElementType;
import com.ss.ugc.aweme.ContainerStyle;
import com.ss.ugc.aweme.LabelCandidate;
import com.ss.ugc.aweme.LabelContainer;
import com.ss.ugc.aweme.LabelData;
import com.ss.ugc.aweme.LabelDataMap;
import com.ss.ugc.aweme.LabelElement;
import com.ss.ugc.aweme.LabelTextInfo;
import com.ss.ugc.aweme.LabelTextStyle;
import com.ss.ugc.aweme.StaticLabelInfo;
import com.ss.ugc.aweme.StaticLabelStyle;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.14dR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20351414dR {
    public static final /* synthetic */ int LIZ = 0;

    public static LabelCandidate LIZ(String str, boolean z) {
        long jLJ;
        LabelCandidate labelCandidate = new LabelCandidate();
        labelCandidate.businessId = "recommend_follow_reason";
        if (z) {
            jLJ = FeedTagsPrioritySetting.LIZ().LIZIZ();
        } else {
            jLJ = FeedTagsPrioritySetting.LIZIZ().LJ();
        }
        labelCandidate.priority = jLJ;
        StaticLabelInfo staticLabelInfo = new StaticLabelInfo();
        StaticLabelStyle staticLabelStyle = new StaticLabelStyle();
        staticLabelStyle.containerNumber = 1;
        staticLabelInfo.style = staticLabelStyle;
        LabelContainer[] labelContainerArr = new LabelContainer[1];
        LabelContainer labelContainer = new LabelContainer();
        labelContainer.template = TemplateTagContainerTemplate.TEXT.getValue();
        ContainerStyle containerStyle = new ContainerStyle();
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        String strLIZ = c19452010wl.tagService().LIZ(null);
        if (strLIZ == null) {
            strLIZ = "#FFFFFF";
        }
        containerStyle.color = strLIZ;
        containerStyle.transparency = 90;
        containerStyle.borderRadius = 4;
        containerStyle.padding = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{6, 6});
        containerStyle.height = 20;
        labelContainer.style = containerStyle;
        LabelElement[] labelElementArr = new LabelElement[1];
        LabelElement labelElement = new LabelElement();
        labelElement.type = TemplateTagElementType.TEXT.getValue();
        LabelTextInfo labelTextInfo = new LabelTextInfo();
        labelTextInfo.content = str;
        LabelTextStyle labelTextStyle = new LabelTextStyle();
        labelTextStyle.size = 12;
        labelTextStyle.bold = true;
        String strLIZJ = c19452010wl.tagService().LIZJ(null);
        if (strLIZJ == null) {
            strLIZJ = "#161823";
        }
        labelTextStyle.fontColor = strLIZJ;
        labelTextStyle.maxCharacter = 20;
        labelTextInfo.style = labelTextStyle;
        labelElement.text = labelTextInfo;
        labelElement.dataRef = "recommend_reason_data_ref";
        labelElementArr[0] = labelElement;
        labelContainer.elements = CollectionsKt__CollectionsKt.mutableListOf(labelElementArr);
        labelContainerArr[0] = labelContainer;
        staticLabelInfo.containers = CollectionsKt__CollectionsKt.mutableListOf(labelContainerArr);
        LabelDataMap labelDataMap = new LabelDataMap();
        labelDataMap.key = "recommend_reason_data_ref";
        LabelData labelData = new LabelData();
        labelData.recommendReason = str;
        labelDataMap.data = labelData;
        staticLabelInfo.dataMap = CollectionsKt__CollectionsJVMKt.listOf(labelDataMap);
        labelCandidate.staticLabel = staticLabelInfo;
        return labelCandidate;
    }
}
