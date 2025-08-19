package com.bytedance.android.live.liveinteract.banner;

import X.C07WH;
import X.C0A2D;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IActivityContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class ActivityContent extends FlexModelBase<IActivityContent> implements IActivityContent, InterfaceC2508409lX, C07WH {
    public static final C0A2D Companion = new Object() { // from class: X.0A2D
    };
    public static final InterfaceC21248117ym<ActivityContent> META;
    public static final InterfaceC21252217zR meta_activity_name;
    public static final InterfaceC21252217zR meta_icon_type;

    @SerializedName("activity_name")
    public final String activityName;

    @SerializedName("icon_type")
    public final String iconType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IActivityContent
    public String getActivityName() {
        return (String) getDataNode().get(meta_activity_name, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IActivityContent
    public String getIconType() {
        return (String) getDataNode().get(meta_icon_type, "");
    }

    public ActivityContent() {
        super(IActivityContent.class);
    }

    public int hashCode() {
        int iHashCode;
        String activityName = getActivityName();
        if (activityName != null) {
            iHashCode = activityName.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + getIconType().hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityContent(activityName='");
        sb.append(getActivityName());
        sb.append("', iconType='");
        sb.append(getIconType());
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2D] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("activity_name", 1, c260390A2g, null);
        meta_activity_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon_type", 2, c260390A2g, null);
        meta_icon_type = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ActivityContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.ActivityContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(ActivityContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(ActivityContent.class, obj.getClass())) {
            return false;
        }
        ActivityContent activityContent = (ActivityContent) obj;
        if (!Intrinsics.areEqual(getActivityName(), activityContent.getActivityName()) || !Intrinsics.areEqual(getIconType(), activityContent.getIconType())) {
            return false;
        }
        return true;
    }
}
