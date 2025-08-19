package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.DateUtils;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ZCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899950ZCc {
    public static final C899950ZCc LIZ = new C899950ZCc();

    public final C898510Z6o LIZJ() {
        return LJIIIIZZ(123456, "", null, 1, 0, 999663, null, null);
    }

    public final C898510Z6o LJI() {
        return LJIIIIZZ(123456, "", null, 1, 0, 666982, null, null);
    }

    public final C898510Z6o LJII(C1203410hJQ data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return LJIIIIZZ(666653, data, null, 1, 0, 105604, null, null);
    }

    public static C898510Z6o LJ(C899950ZCc c899950ZCc) {
        c899950ZCc.getClass();
        C898510Z6o c898510Z6o = new C898510Z6o();
        c898510Z6o.setBusinessData(new CopyOnWriteArrayList<>());
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.setChildren(new CopyOnWriteArrayList<>());
        c898510Z6o.setStruct(feedStructModel);
        FeedStructModel struct = c898510Z6o.getStruct();
        if (struct != null) {
            struct.setLayoutType(1);
        }
        c898510Z6o.setRenderInfo(new CopyOnWriteArrayList<>());
        return c898510Z6o;
    }

    public final C898510Z6o LIZLLL(String schema) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(schema, "schema");
        DynamicCardData dynamicCardData = new DynamicCardData();
        int iIntValue2 = 1;
        dynamicCardData.setFromAI(true);
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(ProfileManager.VERSION);
        if (intOrNull != null) {
            iIntValue2 = intOrNull.intValue();
        }
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull("999");
        if (intOrNull2 != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 999;
        }
        return LJIIIIZZ(999, dynamicCardData, null, 1, iIntValue2, iIntValue, schema, null);
    }

    public final C898510Z6o LJFF(long j) {
        String str;
        String str2;
        Date date = new Date(j);
        if (DateUtils.LJI(j, System.currentTimeMillis())) {
            str = new SimpleDateFormat("今天 HH:mm", Locale.CHINESE).format(date);
            Intrinsics.checkNotNull(str);
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setFirstDayOfWeek(2);
            Calendar calendar2 = Calendar.getInstance();
            calendar2.setTimeInMillis(j);
            calendar2.setFirstDayOfWeek(2);
            if (calendar2.get(3) == calendar.get(3) && calendar2.get(1) == calendar.get(1)) {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTimeInMillis(j);
                switch (calendar3.get(7)) {
                    case 1:
                        str2 = "周日";
                        break;
                    case 2:
                        str2 = "周一";
                        break;
                    case 3:
                        str2 = "周二";
                        break;
                    case 4:
                        str2 = "周三";
                        break;
                    case 5:
                        str2 = "周四";
                        break;
                    case 6:
                        str2 = "周五";
                        break;
                    case 7:
                        str2 = "周六";
                        break;
                    default:
                        str2 = "";
                        break;
                }
                str = new SimpleDateFormat(str2.concat(" HH:mm"), Locale.CHINESE).format(date);
                Intrinsics.checkNotNull(str);
            } else {
                Calendar calendar4 = Calendar.getInstance();
                Calendar calendar5 = Calendar.getInstance();
                calendar5.setTimeInMillis(j);
                if (calendar5.get(1) == calendar4.get(1)) {
                    str = new SimpleDateFormat("MM月dd日 HH:mm", Locale.CHINESE).format(date);
                    Intrinsics.checkNotNull(str);
                } else {
                    str = new SimpleDateFormat("yyyy年MM月dd日 HH:mm", Locale.CHINESE).format(date);
                    Intrinsics.checkNotNull(str);
                }
            }
        }
        return LJIIIIZZ(123456, str, null, 1, 0, 666987, null, null);
    }

    public final C898510Z6o LIZ(int i, Integer num, String str) {
        return LJIIIIZZ(666981, new C796902xA(i, num), null, 1, 0, 666981, null, str);
    }

    public final C898510Z6o LJIIIIZZ(int i, Object obj, JsonObject jsonObject, Integer num, int i2, int i3, String str, String str2) {
        C898510Z6o c898510Z6oLJ = LJ(this);
        if (c898510Z6oLJ.getBusinessData() == null) {
            c898510Z6oLJ.setBusinessData(new CopyOnWriteArrayList<>());
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        CopyOnWriteArrayList<BusinessDataItem> businessData = c898510Z6oLJ.getBusinessData();
        if (businessData != null) {
            BusinessDataItem businessDataItem = new BusinessDataItem();
            businessDataItem.setDataId(string);
            businessDataItem.setType(Integer.valueOf(i));
            businessDataItem.setData(obj);
            businessDataItem.setLog(jsonObject);
            businessData.add(businessDataItem);
        }
        if (c898510Z6oLJ.getStruct() == null) {
            c898510Z6oLJ.setStruct(new FeedStructModel());
        }
        FeedStructModel struct = c898510Z6oLJ.getStruct();
        if (struct != null) {
            if (num == null) {
                num = 1;
            }
            struct.setLayoutType(num);
        }
        FeedStructModel struct2 = c898510Z6oLJ.getStruct();
        if (struct2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append('0');
            struct2.setId(StringBuilderCache.release(sb));
        }
        FeedStructModel struct3 = c898510Z6oLJ.getStruct();
        if (struct3 != null) {
            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            FeedStructModel feedStructModel = new FeedStructModel();
            feedStructModel.setId(string);
            feedStructModel.setDataId(string);
            feedStructModel.setRenderId(string);
            copyOnWriteArrayList.add(feedStructModel);
            struct3.setChildren(copyOnWriteArrayList);
        }
        if (c898510Z6oLJ.getRenderInfo() == null) {
            c898510Z6oLJ.setRenderInfo(new CopyOnWriteArrayList<>());
        }
        CopyOnWriteArrayList<RenderInfoItem> renderInfo = c898510Z6oLJ.getRenderInfo();
        if (renderInfo != null) {
            RenderInfoItem renderInfoItem = new RenderInfoItem();
            renderInfoItem.LJFF(string);
            renderInfoItem.LJI(String.valueOf(i2));
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("type", Integer.valueOf(i3));
            if (str != null) {
                jsonObject2.addProperty("schema", str);
            }
            if (str2 != null) {
                jsonObject2.addProperty("card_type_name", str2);
            }
            renderInfoItem.LJ(jsonObject2);
            renderInfo.add(renderInfoItem);
        }
        return c898510Z6oLJ;
    }
}
