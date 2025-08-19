package X;

import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.DefaultSelectStickerPoi;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.anchor.common.AnchorRepository;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.poi.experiment.AppendExifLocationToRecommendExperiment;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.poi.POIModel;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.16XT, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XT extends ViewModel {
    public String A;
    public String B;
    public List<String> C;
    public boolean D;
    public ExtensionMisc E;
    public String F;
    public boolean G;
    public final C16XH a;
    public AnchorPostRole b;
    public C16XW c;
    public final C16XR d;
    public int e;
    public boolean f;
    public boolean g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public List<? extends PoiStruct> l;

    /* renamed from: m, reason: collision with root package name */
    public DefaultSelectStickerPoi f4295m;
    public Anchor n;
    public String o;
    public String p;
    public String q;
    public final MutableLiveData<C20831916Xa> r;
    public final MutableLiveData<C16XG> s;

    /* renamed from: t, reason: collision with root package name */
    public SearchPOI f4296t;
    public final MutableLiveData<Boolean> u;
    public final Lazy v;
    public final Lazy w;
    public final Keva x;
    public POIModel y;
    public String z;

    public final String Yk1() {
        String str;
        if (TextUtils.isEmpty(this.k) || (str = this.k) == null) {
            return "";
        }
        return str;
    }

    public final boolean cl1() {
        Long activityId;
        POIModel pOIModel = this.y;
        if (pOIModel != null && (activityId = pOIModel.getActivityId()) != null && activityId.longValue() > 0) {
            return true;
        }
        return false;
    }

    public final boolean dl1() {
        List<Integer> listLJLI;
        SearchPOI searchPOI = this.f4296t;
        if (searchPOI == null || (listLJLI = searchPOI.LJLI()) == null || !listLJLI.contains(1)) {
            return false;
        }
        return true;
    }

    public final boolean fl1() {
        String poiRatingId;
        POIModel pOIModel = this.y;
        if (pOIModel != null) {
            poiRatingId = pOIModel.getPoiRatingId();
        } else {
            poiRatingId = null;
        }
        return !TextUtils.isEmpty(poiRatingId);
    }

    public final boolean gl1() {
        double dDoubleValue;
        double dDoubleValue2;
        C16XW c16xw = this.c;
        if (c16xw == null) {
            return true;
        }
        Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(c16xw.LIZ);
        if (doubleOrNull != null) {
            dDoubleValue = doubleOrNull.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        Double doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(c16xw.LIZIZ);
        if (doubleOrNull2 != null) {
            dDoubleValue2 = doubleOrNull2.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        if (dDoubleValue == 0.0d && dDoubleValue2 == 0.0d) {
            return true;
        }
        return false;
    }

    public final boolean bl1() {
        boolean z;
        boolean zBooleanValue;
        boolean z2;
        Boolean boolLJFF;
        if (1 == ((Number) AppendExifLocationToRecommendExperiment.LIZ.getValue()).intValue()) {
            z = true;
        } else {
            z = false;
        }
        PoiVideoSetting.LIZ.getClass();
        PoiVideoSettingEntity poiVideoSettingEntityLJFF = PoiVideoSetting.LJFF();
        if (poiVideoSettingEntityLJFF != null && (boolLJFF = poiVideoSettingEntityLJFF.LJFF()) != null) {
            zBooleanValue = boolLJFF.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean zIsExifPermissionSwitchOn = SettingServiceImpl.LIZ().isExifPermissionSwitchOn();
        if (zBooleanValue) {
            if (SimpleLocationHelper.Companion.isLocationEnabled() && zIsExifPermissionSwitchOn) {
                zIsExifPermissionSwitchOn = true;
            } else {
                zIsExifPermissionSwitchOn = false;
            }
        }
        if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(AppContextManager.INSTANCE.getApplicationContext(), "android.permission.ACCESS_MEDIA_LOCATION") != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && this.D && zIsExifPermissionSwitchOn && z2) {
            return true;
        }
        return false;
    }

    public static AnchorPostRole Zk1(C16XT c16xt) {
        AnchorPostRole anchorPostRole = c16xt.b;
        if (anchorPostRole == AnchorPostRole.UNKNOWN) {
            return AnchorPostRole.UGC;
        }
        return anchorPostRole;
    }

    public final boolean el1(PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        List<? extends PoiStruct> list = this.l;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String str = ((PoiStruct) it.next()).poiId;
                if (str != null && StringsKt__StringsJVMKt.equals(str, poiStruct.poiId, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public C16XT(AnchorRepository repo) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.a = repo;
        this.b = AnchorPostRole.UNKNOWN;
        this.d = new C16XR();
        this.o = "";
        this.p = "";
        this.r = new MutableLiveData<>();
        this.s = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(792));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(241));
        this.x = Keva.getRepo("red_packet_publish_keva");
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x022f A[PHI: r1
      0x022f: PHI (r1v13 java.lang.String) = (r1v9 java.lang.String), (r1v14 java.lang.String) binds: [B:79:0x022d, B:77:0x022a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0233 A[PHI: r1
      0x0233: PHI (r1v12 java.lang.String) = (r1v9 java.lang.String), (r1v13 java.lang.String) binds: [B:79:0x022d, B:81:0x0231] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20831916Xa al1(com.ss.android.ugc.aweme.poi.model.SearchPOI r31) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 995
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16XT.al1(com.ss.android.ugc.aweme.poi.model.SearchPOI):X.16Xa");
    }

    public final void hl1(String enterFrom, Map publishParams) {
        Map<String, String> extra;
        String str;
        Intrinsics.checkNotNullParameter(publishParams, "publishParams");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        String str2 = (String) publishParams.get("life_task_id");
        if ((str2 != null && str2.length() == 0) || this.g) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = publishParams.get("life_task_id");
        String str3 = "";
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("task_id", obj);
        Object obj2 = publishParams.get("life_task_order_id");
        if (obj2 == null) {
            obj2 = "";
        }
        linkedHashMap.put("plan_id", obj2);
        Object obj3 = publishParams.get("life_task_type");
        if (obj3 == null) {
            obj3 = "";
        }
        linkedHashMap.put("plan_type", obj3);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        POIModel pOIModel = this.y;
        if (pOIModel != null && (extra = pOIModel.getExtra()) != null && (str = extra.get("user_type")) != null) {
            str3 = str;
        }
        eventMapBuilderNewBuilder.appendParam("user_type", str3);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.z);
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("task_info", GsonProtectorUtils.toJson(GsonUtil.getGson(), linkedHashMap));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("show_video_post_page_from_task", mapBuilder);
        this.g = true;
    }
}
