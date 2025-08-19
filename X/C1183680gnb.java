package X;

import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.op.standard.AbstractSearchRequest;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183680gnb extends AbstractSearchRequest<AiStreamCommand> {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final transient Map<String, String> LIZLLL;

    public C1183680gnb() {
        int i;
        super(null);
        this.LIZLLL = new LinkedHashMap();
        LIZLLL(null, MiPushMessage.KEY_EXTRA);
        LIZJ(0, "query_correct_type");
        LIZJ(0, "cursor");
        LIZLLL(null, "level");
        LIZLLL(null, "original_search_id");
        LIZLLL(null, "enter_from_second");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        } else {
            i = 0;
        }
        LIZJ(Integer.valueOf(i), "large_font_mode");
        LIZLLL(Integer.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0), "is_mute_status");
        LIZLLL(null, "sort_params");
        LIZLLL(null, "instant_address");
        LIZ("location_permission", new ALambdaS857S0100000_26(this, 502));
        LIZIZ(new ALambdaS857S0100000_26(this, 503));
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183680gnb.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1183680gnb.class, "correctType", "getCorrectType()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1183680gnb.class, "cursor", "getCursor()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1183680gnb.class, "level", "getLevel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1183680gnb.class, "originSearchId", "getOriginSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1183680gnb.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1183680gnb.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1183680gnb.class, "isMuteStatus", "isMuteStatus()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        MutablePropertyReference1Impl mutablePropertyReference1Impl9 = new MutablePropertyReference1Impl(C1183680gnb.class, "sortParams", "getSortParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl9);
        MutablePropertyReference1Impl mutablePropertyReference1Impl10 = new MutablePropertyReference1Impl(C1183680gnb.class, "instantAddress", "getInstantAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1183680gnb.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1183680gnb.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, mutablePropertyReference1Impl9, mutablePropertyReference1Impl10, propertyReference1Impl, propertyReference1Impl2};
    }
}
