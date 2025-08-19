package Y;

import X.C162L;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import android.content.Intent;
import android.text.Editable;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ug.sdk.poi.model.PoiItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.sdk.chat.location.impoi.IMPoiStruct;
import com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class AObjectS9S1110000_42 implements Observer {
    public final int $t;
    public Object l1;
    public String s0;
    public boolean z2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS9S1110000_42 aObjectS9S1110000_42, Object obj) {
        String string;
        long jLJ;
        String str;
        Editable text;
        List list = (List) obj;
        DmtEditText dmtEditText = ((PoiSearchActivity) aObjectS9S1110000_42.l1).j;
        if (dmtEditText != null && (text = dmtEditText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        C162L c162l = ((PoiSearchActivity) aObjectS9S1110000_42.l1).f10653m;
        if (c162l != null) {
            c162l.LLLLIL(string, list);
        }
        String str2 = C1848800y6N.LIZ;
        String str3 = aObjectS9S1110000_42.s0;
        boolean z = aObjectS9S1110000_42.z2;
        if (str3 != null && string != null && string.length() != 0) {
            if (z) {
                jLJ = -1;
            } else {
                jLJ = C1754620veT.LJ(str3);
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str3);
            if (z) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("key_word", string);
            if (jLJ > 0) {
                c1849320y7D.LJIJJLI(jLJ, "to_user_id");
            }
            C1866710yZG.LJFF("chat_location_search", c1849320y7D.builder());
        }
    }

    public static final void onChanged$1(AObjectS9S1110000_42 aObjectS9S1110000_42, Object obj) {
        String str;
        long jLJ;
        String str2;
        Integer num = (Integer) obj;
        PoiItem poiItemCl1 = ((PoiSearchActivity) aObjectS9S1110000_42.l1).X3().cl1();
        if (poiItemCl1 != null) {
            Pair<Integer, IMPoiStruct> pairYk1 = ((PoiSearchActivity) aObjectS9S1110000_42.l1).X3().Yk1(poiItemCl1);
            PoiSearchActivity poiSearchActivity = (PoiSearchActivity) aObjectS9S1110000_42.l1;
            String str3 = aObjectS9S1110000_42.s0;
            boolean z = aObjectS9S1110000_42.z2;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            String str4 = poiItemCl1.a;
            int iIntValue2 = pairYk1.getFirst().intValue();
            IMPoiStruct second = pairYk1.getSecond();
            poiSearchActivity.getClass();
            String str5 = "";
            if (str3 != null) {
                if (z) {
                    jLJ = -1;
                } else {
                    jLJ = C1754620veT.LJ(str3);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("conversation_id", str3);
                if (z) {
                    str2 = "group";
                } else {
                    str2 = "private";
                }
                eventMapBuilderNewBuilder.appendParam("chat_type", str2);
                eventMapBuilderNewBuilder.appendParam("search_result_order", iIntValue);
                if (str4 == null) {
                    str4 = "";
                }
                eventMapBuilderNewBuilder.appendParam("poi_id", str4);
                if (jLJ > 0) {
                    eventMapBuilderNewBuilder.appendParam("to_user_id", jLJ);
                }
                if (second != null) {
                    eventMapBuilderNewBuilder.appendParam("poi_device_distance", second.getDistanceMeter());
                }
                if (iIntValue2 != -1) {
                    eventMapBuilderNewBuilder.appendParam("distance_order", iIntValue2);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("location_search_result_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity", "com.ss.android.ugc.aweme.im.sdk.chat.location.poi.PoiSearchActivity", "logChatLocationSearchResultClick", "(Ljava/lang/String;ZILjava/lang/String;ILcom/ss/android/ugc/aweme/im/sdk/chat/location/impoi/IMPoiStruct;)V", "0");
            }
            Intent intent = new Intent();
            intent.putExtra("target_poi_info", poiItemCl1);
            intent.putExtra("target_poi_index", num.intValue());
            C162L c162l = ((PoiSearchActivity) aObjectS9S1110000_42.l1).f10653m;
            if (c162l != null && (str = c162l.e) != null) {
                str5 = str;
            }
            intent.putExtra("search_key_word", str5);
            intent.putExtra("click_item_distance_in_search_order", pairYk1.getFirst().intValue());
            ((PoiSearchActivity) aObjectS9S1110000_42.l1).setResult(1, intent);
            ((PoiSearchActivity) aObjectS9S1110000_42.l1).finish();
        }
    }

    public AObjectS9S1110000_42(PoiSearchActivity poiSearchActivity, String str, boolean z, int i) {
        this.$t = i;
        this.l1 = poiSearchActivity;
        this.s0 = str;
        this.z2 = z;
    }
}
