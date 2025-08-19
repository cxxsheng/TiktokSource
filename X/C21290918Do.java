package X;

import Y.AComparatorS78S0000000_25;
import android.text.format.DateFormat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.AwemeToolFeedbackECode;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.AwemeToolFeedbackInfo;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.DraftOperationCode;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.DraftOperationLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.model.PublishBehaviorModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21290918Do implements IRuntimeBehaviorService {
    public static final C21290918Do LIZ = C21291218Dr.LIZ;
    public static final List<AbstractC21290718Dm> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21290718Dm[]{new AbstractC21290718Dm() { // from class: X.0Gj7
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_shark";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do.LIZ.getClass();
            List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "twice_verify");
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder("[");
            arrayList.addAll(listLIZIZ);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append(((C1786300wTZ) arrayList.get(i)).LIZLLL);
                if (i != arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append("]");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(type, "twice_verify");
        }
    }, new AbstractC21290718Dm() { // from class: X.0GnN
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_download";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do.LIZ.getClass();
            List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "download_start");
            List listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, "download_cancel");
            List listLIZIZ3 = C21290918Do.LIZIZ(jCurrentTimeMillis, "download_success");
            List<C1786300wTZ> listLIZIZ4 = C21290918Do.LIZIZ(jCurrentTimeMillis, "download_error");
            List listLIZIZ5 = C21290918Do.LIZIZ(jCurrentTimeMillis, "water_mark_start");
            List listLIZIZ6 = C21290918Do.LIZIZ(jCurrentTimeMillis, "water_mark_cancel");
            List listLIZIZ7 = C21290918Do.LIZIZ(jCurrentTimeMillis, "water_mark_success");
            List listLIZIZ8 = C21290918Do.LIZIZ(jCurrentTimeMillis, "water_mark_error");
            StringBuilder sb = new StringBuilder();
            if (!listLIZIZ.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DownloadTimes: ");
                sb2.append(listLIZIZ.size());
                sb2.append(';');
                sb.append(StringBuilderCache.release(sb2));
            }
            if (!listLIZIZ2.isEmpty()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DownloadCancel: ");
                sb3.append(listLIZIZ2.size());
                sb3.append(';');
                sb.append(StringBuilderCache.release(sb3));
            }
            if (!listLIZIZ3.isEmpty()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("DownloadSuccess: ");
                sb4.append(listLIZIZ3.size());
                sb4.append(';');
                sb.append(StringBuilderCache.release(sb4));
            }
            if (!listLIZIZ4.isEmpty()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("DownloadError: ");
                sb5.append(listLIZIZ4.size());
                sb5.append("(ECode:");
                sb.append(StringBuilderCache.release(sb5));
                boolean z = true;
                for (C1786300wTZ c1786300wTZ : listLIZIZ4) {
                    if (!z) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(c1786300wTZ.LIZLLL);
                    z = false;
                }
                sb.append(");");
            }
            if (!listLIZIZ5.isEmpty()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("WatermarkTimes: ");
                sb6.append(listLIZIZ5.size());
                sb6.append(';');
                sb.append(StringBuilderCache.release(sb6));
            }
            if (!listLIZIZ6.isEmpty()) {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("WatermarkCancel: ");
                sb7.append(listLIZIZ6.size());
                sb7.append(';');
                sb.append(StringBuilderCache.release(sb7));
            }
            if (!listLIZIZ7.isEmpty()) {
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("WatermarkSuccess: ");
                sb8.append(listLIZIZ7.size());
                sb8.append(';');
                sb.append(StringBuilderCache.release(sb8));
            }
            if (!listLIZIZ8.isEmpty()) {
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("WatermarkError: ");
                sb9.append(listLIZIZ8.size());
                sb9.append(';');
                sb.append(StringBuilderCache.release(sb9));
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            switch (type.hashCode()) {
                case -1826452220:
                    if (!type.equals("water_mark_cancel")) {
                        return false;
                    }
                    return true;
                case -210589876:
                    if (!type.equals("download_success")) {
                        return false;
                    }
                    return true;
                case 71186961:
                    if (!type.equals("download_cancel")) {
                        return false;
                    }
                    return true;
                case 974485393:
                    if (!type.equals("download_error")) {
                        return false;
                    }
                    return true;
                case 987458027:
                    if (!type.equals("download_start")) {
                        return false;
                    }
                    return true;
                case 1051818558:
                    if (!type.equals("water_mark_error")) {
                        return false;
                    }
                    return true;
                case 1064791192:
                    if (!type.equals("water_mark_start")) {
                        return false;
                    }
                    return true;
                case 1092137657:
                    if (!type.equals("water_mark_success")) {
                        return false;
                    }
                    return true;
                default:
                    return false;
            }
        }
    }, new AbstractC21290618Dl() { // from class: X.18Dy
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_record";
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), LJ());
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    }, new AbstractC21290618Dl() { // from class: X.18Dj
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_read_record";
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            String strRelease;
            List<AwemeToolFeedbackInfo> listLJ = LJ();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
            Iterator it = ((ArrayList) listLJ).iterator();
            while (it.hasNext()) {
                AwemeToolFeedbackInfo awemeToolFeedbackInfo = (AwemeToolFeedbackInfo) it.next();
                String string = "";
                if (!C0G0D.LIZ(awemeToolFeedbackInfo.getECode()).isEmpty()) {
                    StringBuilder sb = new StringBuilder("(");
                    List<AwemeToolFeedbackECode> listLIZ = C0G0D.LIZ(awemeToolFeedbackInfo.getECode());
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                    for (AwemeToolFeedbackECode awemeToolFeedbackECode : listLIZ) {
                        String stage = awemeToolFeedbackECode.getStage();
                        if (stage == null || stage.length() == 0) {
                            strRelease = "";
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(awemeToolFeedbackECode.getStage());
                            sb2.append(':');
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(strRelease);
                        sb3.append(awemeToolFeedbackECode.getCode());
                        arrayList2.add(StringBuilderCache.release(sb3));
                    }
                    Iterator it2 = arrayList2.iterator();
                    if (it2.hasNext()) {
                        Object next = it2.next();
                        while (it2.hasNext()) {
                            String str = (String) it2.next();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append((String) next);
                            sb4.append(';');
                            sb4.append(str);
                            next = StringBuilderCache.release(sb4);
                        }
                        sb.append((String) next);
                        sb.append(')');
                        string = sb.toString();
                    } else {
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                }
                arrayList.add("[" + awemeToolFeedbackInfo.getName() + ':' + awemeToolFeedbackInfo.getCount() + ' ' + awemeToolFeedbackInfo.getSuccessCount() + "Success|" + awemeToolFeedbackInfo.getCancelCount() + "Cancel|" + C0G0D.LIZ(awemeToolFeedbackInfo.getECode()).size() + "Failed" + string + ']');
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                Object next2 = it3.next();
                while (it3.hasNext()) {
                    String str2 = (String) it3.next();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append((String) next2);
                    sb5.append(str2);
                    next2 = StringBuilderCache.release(sb5);
                }
                return (String) next2;
            }
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
    }, new AbstractC21290718Dm() { // from class: X.0Gj5
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_im";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do.LIZ.getClass();
            List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "message_send_fail");
            List listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, "message_self_visiable");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listLIZIZ);
            arrayList.addAll(listLIZIZ2);
            StringBuilder sb = new StringBuilder("[");
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                sb.append(((C1786300wTZ) arrayList.get(i)).LIZLLL);
                if (i != arrayList.size() - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
            sb.append("]");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Intrinsics.areEqual(type, "message_send_fail") && !Intrinsics.areEqual(type, "message_self_visiable")) {
                return false;
            }
            return true;
        }
    }, new AbstractC21290718Dm() { // from class: X.0GjA
        public final String LIZ = "follow_user";
        public final String LIZIZ = "unfollow_user";

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_follow";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do c21290918Do = C21290918Do.LIZ;
            String str = this.LIZ;
            c21290918Do.getClass();
            List<C1786300wTZ> listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, str);
            List<C1786300wTZ> listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, this.LIZIZ);
            StringBuilder sb = new StringBuilder();
            if (!listLIZIZ.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FollowError: ");
                sb2.append(listLIZIZ.size());
                sb2.append("(ECode:");
                sb.append(StringBuilderCache.release(sb2));
                for (C1786300wTZ c1786300wTZ : listLIZIZ) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(c1786300wTZ.LIZLLL);
                    sb3.append(',');
                    sb.append(StringBuilderCache.release(sb3));
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(");");
            }
            if (!listLIZIZ2.isEmpty()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("UnFollowError: ");
                sb4.append(listLIZIZ2.size());
                sb4.append("(ECode:");
                sb.append(StringBuilderCache.release(sb4));
                for (C1786300wTZ c1786300wTZ2 : listLIZIZ2) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c1786300wTZ2.LIZLLL);
                    sb5.append(',');
                    sb.append(StringBuilderCache.release(sb5));
                }
                sb.deleteCharAt(sb.length() - 1);
                sb.append(");");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Intrinsics.areEqual(type, this.LIZ) && !Intrinsics.areEqual(type, this.LIZIZ)) {
                return false;
            }
            return true;
        }
    }, new AbstractC21290718Dm() { // from class: X.0GjB
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_player";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() throws JSONException {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do.LIZ.getClass();
            List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "block");
            List<C1786300wTZ> listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, "error");
            JSONObject jSONObject = new JSONObject();
            if (!listLIZIZ.isEmpty()) {
                jSONObject.put("block_count", listLIZIZ.size());
            }
            if (!listLIZIZ2.isEmpty()) {
                jSONObject.put("error_count", listLIZIZ2.size());
                JSONArray jSONArray = new JSONArray();
                for (C1786300wTZ c1786300wTZ : listLIZIZ2) {
                    if (c1786300wTZ != null) {
                        jSONArray.put(new JSONObject(c1786300wTZ.LIZLLL));
                    }
                }
                jSONObject.put("error_code_msg", jSONArray);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (!Intrinsics.areEqual(type, "block") && !Intrinsics.areEqual(type, "error")) {
                return false;
            }
            return true;
        }
    }, new C18E9() { // from class: X.18EC
        public int LIZ = -1;

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "publish_log";
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            Collection collectionEmptyList;
            String strRelease;
            String strRelease2;
            if (this.LIZ <= 0) {
                this.LIZ = SettingsManager.getInstance().getIntValue("publish_log_max_length", LivePhotoEditExperiments.DEFAULT);
            }
            if (this.LIZ <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Null maxTextLength:");
                sb.append(this.LIZ);
                return StringBuilderCache.release(sb);
            }
            C18EB c18ebLJI = LJI();
            List<C18EA> list = c18ebLJI.LIZ;
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(CollectionsKt___CollectionsKt.plus((Collection) c18ebLJI.LIZJ, (Iterable) c18ebLJI.LIZLLL), 4);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTakeLast, 10));
            int i = 0;
            for (Object obj : listTakeLast) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C18EA c18ea = (C18EA) obj;
                Iterator<T> it = c18ea.LIZ.iterator();
                while (it.hasNext()) {
                    ((PublishBehaviorModel) it.next()).setIdIndex(i);
                }
                arrayList.add(c18ea);
                i = i2;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((C18EA) it2.next()).LIZ);
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
            if (this.LIZ > 500) {
                collectionEmptyList = new ArrayList();
                Iterator<T> it3 = list.iterator();
                while (it3.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(collectionEmptyList, ((C18EA) it3.next()).LIZ);
                }
            } else {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            mutableList.addAll(collectionEmptyList);
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(mutableList, new AComparatorS78S0000000_25(58));
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it4 = listSortedWith.iterator();
            while (true) {
                strRelease = "";
                if (!it4.hasNext()) {
                    break;
                }
                PublishBehaviorModel publishBehaviorModel = (PublishBehaviorModel) it4.next();
                if (StringsKt__StringsKt.isBlank(publishBehaviorModel.getCode())) {
                    strRelease2 = "";
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(' ');
                    sb2.append(publishBehaviorModel.getCode());
                    strRelease2 = StringBuilderCache.release(sb2);
                }
                if (!StringsKt__StringsKt.isBlank(publishBehaviorModel.getInfo())) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(' ');
                    sb3.append(publishBehaviorModel.getInfo());
                    strRelease = StringBuilderCache.release(sb3);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(publishBehaviorModel.getSimpleTime());
                sb4.append(' ');
                sb4.append(publishBehaviorModel.getIdIndex());
                sb4.append(' ');
                sb4.append(publishBehaviorModel.getStage());
                sb4.append(' ');
                sb4.append(publishBehaviorModel.getType().getSimpleName());
                sb4.append(strRelease2);
                sb4.append(strRelease);
                arrayList3.add(StringBuilderCache.release(sb4));
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                String str = (String) it5.next();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                sb5.append('|');
                sb5.append(str);
                strRelease = StringBuilderCache.release(sb5);
            }
            return StringsKt___StringsKt.take(strRelease, this.LIZ);
        }
    }, new C18E9() { // from class: X.18Dz
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_publish";
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            String str;
            String strRelease;
            List<C18EA> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(LJFF(), new AComparatorS78S0000000_25(59));
            Intrinsics.checkNotNullParameter(listSortedWith, "<this>");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = null;
            for (C18EA c18ea : listSortedWith) {
                C18E1 c18e1 = c18ea.LJI;
                if (arrayList2 != null) {
                    C18EA c18ea2 = (C18EA) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
                    if (c18ea2 != null) {
                        C18E1 c18e12 = c18ea2.LJI;
                        if (c18e12 != null && (Intrinsics.areEqual(c18e1, c18e12) || Intrinsics.areEqual(c18e1.LIZ, c18e12.LIZ))) {
                            Intrinsics.checkNotNull(arrayList2);
                            arrayList2.add(c18ea);
                        } else if (arrayList2 != null) {
                        }
                    }
                    arrayList.add(arrayList2);
                }
                arrayList2 = new ArrayList();
                arrayList2.add(c18ea);
            }
            if (arrayList2 != null) {
                arrayList.add(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (true) {
                String strRelease2 = "";
                if (it.hasNext()) {
                    List<C18EA> list = (List) it.next();
                    if (!(((C18EA) list.get(0)).LJI instanceof C18E2)) {
                        str = "";
                    } else {
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (C18EA c18ea3 : list) {
                            C18E1 c18e13 = c18ea3.LJI;
                            if (c18e13 instanceof C18E3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(((C18E3) c18ea3.LJI).LIZJ);
                                sb.append(':');
                                sb.append(((C18E3) c18ea3.LJI).LIZIZ);
                                strRelease = StringBuilderCache.release(sb);
                            } else if (c18e13 instanceof C18E5) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(((C18E5) c18ea3.LJI).LIZIZ);
                                sb2.append(":Lost");
                                strRelease = StringBuilderCache.release(sb2);
                            } else if (!(c18e13 instanceof C18E4)) {
                                strRelease = "";
                            } else {
                                strRelease = ((C18E4) c18e13).LIZIZ;
                            }
                            arrayList4.add(strRelease);
                        }
                        Iterator it2 = arrayList4.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            while (it2.hasNext()) {
                                String str2 = (String) it2.next();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((String) next);
                                sb3.append(';');
                                sb3.append(str2);
                                next = StringBuilderCache.release(sb3);
                            }
                            str = (String) next;
                        } else {
                            throw new UnsupportedOperationException("Empty collection can't be reduced.");
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(list.size());
                    sb4.append(((C18EA) list.get(0)).LJI.LIZ);
                    if (str.length() > 0) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append('(');
                        sb5.append(str);
                        sb5.append(')');
                        strRelease2 = StringBuilderCache.release(sb5);
                    }
                    sb4.append(strRelease2);
                    arrayList3.add(StringBuilderCache.release(sb4));
                } else {
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        String str3 = (String) it3.next();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(strRelease2);
                        sb6.append('|');
                        sb6.append(str3);
                        strRelease2 = StringBuilderCache.release(sb6);
                    }
                    return strRelease2;
                }
            }
        }
    }, new C18E9() { // from class: X.18E0
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abnor_upload";
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            AwemeToolFeedbackECode awemeToolFeedbackECode;
            List listLJFF = LJFF();
            if (listLJFF.isEmpty()) {
                return "";
            }
            int size = listLJFF.size();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJFF) {
                if (Intrinsics.areEqual(((C18EA) obj).LJI, C18E7.LIZIZ)) {
                    arrayList.add(obj);
                }
            }
            int size2 = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : listLJFF) {
                if (Intrinsics.areEqual(((C18EA) obj2).LJI, C18E6.LIZIZ)) {
                    arrayList2.add(obj2);
                }
            }
            int size3 = arrayList2.size();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listLJFF) {
                if (((C18EA) obj3).LJI instanceof C18E2) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C18E1 c18e1 = ((C18EA) it.next()).LJI;
                Intrinsics.checkNotNull(c18e1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.PublishBaseStrategy.OncePublish.Type.Failed");
                C18E2 c18e2 = (C18E2) c18e1;
                if (c18e2 instanceof C18E3) {
                    C18E3 c18e3 = (C18E3) c18e2;
                    awemeToolFeedbackECode = new AwemeToolFeedbackECode(c18e3.LIZIZ, c18e3.LIZJ);
                } else if (c18e2 instanceof C18E5) {
                    awemeToolFeedbackECode = new AwemeToolFeedbackECode("LO", ((C18E5) c18e2).LIZIZ);
                } else if (c18e2 instanceof C18E4) {
                    awemeToolFeedbackECode = new AwemeToolFeedbackECode(((C18E4) c18e2).LIZIZ, "EX");
                } else {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList4.add(awemeToolFeedbackECode);
            }
            String json = GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf(new AwemeToolFeedbackInfo("Publish", size, size2, size3, arrayList4)));
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }
    }, new AbstractC21290718Dm() { // from class: X.0GiU
        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abor_draft_operation";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
            C21290918Do.LIZ.getClass();
            List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_load_success");
            List listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_load_error");
            List listLIZIZ3 = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_save_success");
            List listLIZIZ4 = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_save_error");
            List listLIZIZ5 = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_delete_success");
            List listLIZIZ6 = C21290918Do.LIZIZ(jCurrentTimeMillis, "draft_delete_error");
            ArrayList arrayList = new ArrayList();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listLIZIZ2.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(new DraftOperationCode(((C1786300wTZ) it.next()).LIZLLL));
            }
            arrayList.add(new DraftOperationLog("draft_load", linkedHashSet.size() + listLIZIZ.size(), CollectionsKt___CollectionsKt.toList(linkedHashSet), listLIZIZ.size()));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            Iterator it2 = listLIZIZ4.iterator();
            while (it2.hasNext()) {
                linkedHashSet2.add(new DraftOperationCode(((C1786300wTZ) it2.next()).LIZLLL));
            }
            arrayList.add(new DraftOperationLog("draft_save", listLIZIZ3.size() + linkedHashSet2.size(), CollectionsKt___CollectionsKt.toList(linkedHashSet2), listLIZIZ3.size()));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            Iterator it3 = listLIZIZ6.iterator();
            while (it3.hasNext()) {
                linkedHashSet3.add(new DraftOperationCode(((C1786300wTZ) it3.next()).LIZLLL));
            }
            arrayList.add(new DraftOperationLog("draft_delete", listLIZIZ5.size() + linkedHashSet3.size(), CollectionsKt___CollectionsKt.toList(linkedHashSet3), listLIZIZ5.size()));
            String json = GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), arrayList);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            return json;
        }

        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            switch (type.hashCode()) {
                case -2112523571:
                    if (!type.equals("draft_load_error")) {
                        return false;
                    }
                    return true;
                case -1144329134:
                    if (!type.equals("draft_delete_error")) {
                        return false;
                    }
                    return true;
                case -826777052:
                    if (!type.equals("draft_save_error")) {
                        return false;
                    }
                    return true;
                case -576852019:
                    if (!type.equals("draft_delete_success")) {
                        return false;
                    }
                    return true;
                case -351979233:
                    if (!type.equals("draft_save_success")) {
                        return false;
                    }
                    return true;
                case 996197256:
                    if (!type.equals("draft_load_success")) {
                        return false;
                    }
                    return true;
                default:
                    return false;
            }
        }
    }, new AbstractC21290718Dm() { // from class: X.0zUV
        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return false;
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "abor_draft_local_info";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x0124  */
        @Override // X.AbstractC21290718Dm
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.String LIZIZ() {
            /*
                Method dump skipped, instructions count: 353
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1902200zUV.LIZIZ():java.lang.String");
        }

        public static String LJ(long j) {
            if (j <= 0) {
                return "Unknown";
            }
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            calendar.setTimeInMillis(j);
            return DateFormat.format("yyyy-MM-dd hh:mm:ss a", calendar).toString();
        }
    }, new AbstractC21290718Dm() { // from class: X.0zUY
        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return false;
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "draft_db_event";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getDBEventAsJSON();
        }
    }, new AbstractC21290718Dm() { // from class: X.0zUa
        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return false;
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "draft_publish_content";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getDraftPublishContent();
        }
    }, new AbstractC21290718Dm() { // from class: X.0zUX
        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return false;
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "draft_creation_id";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getUploadDraftInfo();
        }
    }, new AbstractC21290718Dm() { // from class: X.0zUZ
        @Override // X.AbstractC21290718Dm
        public final boolean LIZ(String type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return false;
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZJ() {
            return "draft_lifecycle";
        }

        @Override // X.AbstractC21290718Dm
        public final long LIZLLL() {
            return TimeUnit.HOURS.toMillis(2L);
        }

        @Override // X.AbstractC21290718Dm
        public final String LIZIZ() {
            return IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).draftService().getDraftLifeCycle();
        }
    }});

    public static boolean LIZ() {
        try {
            Boolean feedbackRecordEnable = C01Z8.LIZIZ.LIZ.getFeedbackRecordEnable();
            Intrinsics.checkNotNull(feedbackRecordEnable);
            return feedbackRecordEnable.booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee2.ru.beh.run2", "feedbackRecordEnable", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public final void event(String type) throws Exception {
        Intrinsics.checkNotNullParameter(type, "type");
        event(type, "");
    }

    public static List LIZIZ(long j, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C21291718Dw c21291718Dw = C21291718Dw.LIZIZ;
        c21291718Dw.getClass();
        return c21291718Dw.LIZ.LIZJ().LIZ(j, type);
    }

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public final void event(final String type, final String msg) throws Exception {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!LIZ()) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        for (final AbstractC21290718Dm abstractC21290718Dm : LIZIZ) {
            if (abstractC21290718Dm.LIZ(type)) {
                Task.call(new Callable() { // from class: X.18Dp
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C21290918Do c21290918Do = this.a;
                        String str = type;
                        String str2 = msg;
                        long j = jCurrentTimeMillis;
                        c21290918Do.getClass();
                        C1786300wTZ c1786300wTZ = new C1786300wTZ(str, j, str2);
                        C21291718Dw c21291718Dw = C21291718Dw.LIZIZ;
                        c21291718Dw.getClass();
                        c21291718Dw.LIZ.LIZJ().LIZIZ(c1786300wTZ);
                        C21290918Do c21290918Do2 = this.a;
                        String type2 = type;
                        long jLIZLLL = jCurrentTimeMillis - abstractC21290718Dm.LIZLLL();
                        c21290918Do2.getClass();
                        Intrinsics.checkNotNullParameter(type2, "type");
                        c21291718Dw.LIZ.LIZJ().LIZJ(jLIZLLL, type2);
                        return Unit.INSTANCE;
                    }
                }, Task.BACKGROUND_EXECUTOR);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type);
        sb.append(" is not support type,please check your code or call zhaoxuan.li");
        throw new Exception(StringBuilderCache.release(sb));
    }
}
