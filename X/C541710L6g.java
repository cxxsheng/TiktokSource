package X;

import Y.AComparatorS55S0000000_1;
import android.app.Activity;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0L6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541710L6g {
    public static final /* synthetic */ int LIZ = 0;

    public static final String LIZIZ() {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110e63);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    public static final String LIZ(Activity activity) {
        Intent intent;
        String stringExtra;
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("signature_enter_method")) == null) {
            return "";
        }
        return stringExtra;
    }

    @JvmStatic
    public static final void LJ(String enterFrom, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (str2 == null) {
            str2 = "";
        }
        if (str2.length() == 0) {
            str2 = "click_bio";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            eventMapBuilderNewBuilder.appendParam("event_type", str);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        C0L4L.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("save_profile_bio", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileSignatureHelper", "com.ss.android.ugc.aweme.profile.util.ProfileSignatureHelper", "mobSaveSignatureEdit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final void LIZLLL(String enterFrom, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (str == null) {
            str = "";
        }
        if (str.length() == 0) {
            str = "click_bio";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("is_enterprise", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("is_verified_enterprise", Boolean.valueOf(z2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_profile_bio", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.ProfileSignatureHelper", "com.ss.android.ugc.aweme.profile.util.ProfileSignatureHelper", "mobEnterSignatureEdit", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final boolean LIZJ(String str, String str2, List<? extends TextExtraStruct> oldList, List<? extends TextExtraStruct> currentList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(currentList, "currentList");
        if ((str != null && !StringsKt__StringsKt.isBlank(str)) || (str2 != null && !StringsKt__StringsKt.isBlank(str2))) {
            if (!Intrinsics.areEqual(str, str2) || oldList.size() != currentList.size()) {
                return false;
            }
            if (!oldList.isEmpty()) {
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(oldList, new AComparatorS55S0000000_1(33));
                List listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(currentList, new AComparatorS55S0000000_1(34));
                int size = listSortedWith2.size();
                for (int i = 0; i < size; i++) {
                    if (((TextExtraStruct) listSortedWith2.get(i)).getStart() != ((TextExtraStruct) listSortedWith.get(i)).getStart() || ((TextExtraStruct) listSortedWith2.get(i)).getEnd() != ((TextExtraStruct) listSortedWith.get(i)).getEnd() || ((TextExtraStruct) listSortedWith2.get(i)).getType() != ((TextExtraStruct) listSortedWith.get(i)).getType()) {
                        return false;
                    }
                    int type = ((TextExtraStruct) listSortedWith2.get(i)).getType();
                    if (type != 0) {
                        if (type == 1 && !Intrinsics.areEqual(((TextExtraStruct) listSortedWith2.get(i)).getHashTagName(), ((TextExtraStruct) listSortedWith2.get(i)).getHashTagName())) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(((TextExtraStruct) listSortedWith2.get(i)).getUserId(), ((TextExtraStruct) listSortedWith.get(i)).getUserId())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
