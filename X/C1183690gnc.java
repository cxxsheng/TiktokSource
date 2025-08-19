package X;

import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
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

/* renamed from: X.0gnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183690gnc extends C1181680gkN<C898510Z6o> {
    public static final /* synthetic */ KProperty<Object>[] LJIIJ;
    public transient String LIZLLL;
    public transient ResponseType LJ;
    public final transient Map<String, String> LJFF;
    public final C1183910gny LJI;
    public final C1183910gny LJII;
    public final C1183910gny LJIIIIZZ;
    public final C1183910gny LJIIIZ;

    public C1183690gnc() {
        int i;
        super(null);
        this.LIZLLL = "";
        this.LJ = ResponseType.COMMON;
        this.LJFF = new LinkedHashMap();
        LIZLLL(null, "level");
        LIZLLL(null, "original_search_id");
        this.LJI = LIZLLL(null, MiPushMessage.KEY_EXTRA);
        this.LJII = LIZLLL(null, "enter_from_second");
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && iLargeFontModeServiceLIZ.isLargeFontMode()) {
            i = 1;
        } else {
            i = 0;
        }
        LIZJ(Integer.valueOf(i), "large_font_mode");
        LIZLLL(Integer.valueOf(MuteModeService.LIZIZ.LIZIZ() ? 1 : 0), "is_mute_status");
        this.LJIIIIZZ = LIZLLL(null, "sort_params");
        this.LJIIIZ = LIZLLL(null, "instant_address");
        LIZ("location_permission", new ALambdaS857S0100000_26(this, 167));
        LIZIZ(new ALambdaS857S0100000_26(this, 168));
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1183690gnc.class, "level", "getLevel()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1183690gnc.class, "originSearchId", "getOriginSearchId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1183690gnc.class, MiPushMessage.KEY_EXTRA, "getExtra()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C1183690gnc.class, "enterFromSecond", "getEnterFromSecond()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C1183690gnc.class, "isLargeFontMode", "isLargeFontMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C1183690gnc.class, "isMuteStatus", "isMuteStatus()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        MutablePropertyReference1Impl mutablePropertyReference1Impl7 = new MutablePropertyReference1Impl(C1183690gnc.class, "sortParams", "getSortParams()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl7);
        MutablePropertyReference1Impl mutablePropertyReference1Impl8 = new MutablePropertyReference1Impl(C1183690gnc.class, "instantAddress", "getInstantAddress()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1183690gnc.class, "locationPermission", "getLocationPermission()I", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1183690gnc.class, "searchReRankInfo", "getSearchReRankInfo()Ljava/lang/String;", 0);
        Reflection.property1(propertyReference1Impl2);
        LJIIJ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6, mutablePropertyReference1Impl7, mutablePropertyReference1Impl8, propertyReference1Impl, propertyReference1Impl2};
    }
}
