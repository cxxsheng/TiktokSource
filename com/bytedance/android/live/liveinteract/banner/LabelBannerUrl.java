package com.bytedance.android.live.liveinteract.banner;

import X.C07WH;
import X.C0A2F;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILabelBannerUrl;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LabelBannerUrl extends FlexModelBase<ILabelBannerUrl> implements ILabelBannerUrl, InterfaceC2508409lX, C07WH {
    public static final C0A2F Companion = new Object() { // from class: X.0A2F
    };
    public static final InterfaceC21248117ym<LabelBannerUrl> META;
    public static final InterfaceC21252217zR meta_activity_content;
    public static final InterfaceC21252217zR meta_fail_back_url;
    public static final InterfaceC21252217zR meta_url;

    @SerializedName("activity_content")
    public final ActivityContent activityContent;
    public NullableCachedModelProperty<ActivityContent> activityContentDelegate;

    @SerializedName("fail_back_url")
    public final String fail_back_url;

    @SerializedName("url")
    public final String url;

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILabelBannerUrl
    public ActivityContent getActivityContent() {
        return this.activityContentDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILabelBannerUrl
    public String getFail_back_url() {
        return (String) getDataNode().get(meta_fail_back_url, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILabelBannerUrl
    public String getUrl() {
        return (String) getDataNode().get(meta_url, "");
    }

    public LabelBannerUrl() {
        super(ILabelBannerUrl.class);
        InterfaceC21252217zR interfaceC21252217zR = meta_activity_content;
        this.activityContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new ActivityContent());
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2 = ((getUrl().hashCode() * 31) + getFail_back_url().hashCode()) * 31;
        ActivityContent activityContent = getActivityContent();
        if (activityContent != null) {
            iHashCode = activityContent.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelBannerUrl(url='");
        sb.append(getUrl());
        sb.append("', fail_back_url='");
        sb.append(getFail_back_url());
        sb.append("', activityContent=");
        sb.append(getActivityContent());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2F] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("url", 1, c260390A2g, null);
        meta_url = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("fail_back_url", 2, c260390A2g, null);
        meta_fail_back_url = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("activity_content", 5, new C21247617yh("webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.ActivityContent"), AFLambdaS301S0000000_5.get$arr$(568));
        meta_activity_content = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LabelBannerUrl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.UrlInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LabelBannerUrl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelBannerUrl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InterfaceC21252217zR interfaceC21252217zR = meta_activity_content;
        this.activityContentDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) interfaceC21252217zR, new ActivityContent());
        getDataNode().initWith(reader, META);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(LabelBannerUrl.class, obj.getClass())) {
            return false;
        }
        LabelBannerUrl labelBannerUrl = (LabelBannerUrl) obj;
        if (!Intrinsics.areEqual(getUrl(), labelBannerUrl.getUrl()) || !Intrinsics.areEqual(getFail_back_url(), labelBannerUrl.getFail_back_url()) || !Intrinsics.areEqual(getActivityContent(), labelBannerUrl.getActivityContent())) {
            return false;
        }
        return true;
    }
}
