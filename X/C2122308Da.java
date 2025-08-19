package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122308Da {
    public static final boolean LIZ(GenericTemplate genericTemplate) {
        CKGenericTemplateModel genericTemplateModel;
        List listEmptyList;
        String str;
        if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
            try {
                Map<String, Object> business_data = genericTemplateModel.getBusiness_data();
                Object obj = null;
                if (business_data != null) {
                    obj = business_data.get("labels");
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                Object objFromJson = GsonUtil.fromJson(str, new TypeToken<List<? extends C2122408Db>>() { // from class: X.08B5
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                listEmptyList = (List) objFromJson;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pix.uti.PublishExtensionKt", "labels", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listEmptyList != null && (!(listEmptyList instanceof Collection) || !listEmptyList.isEmpty())) {
                Iterator it = listEmptyList.iterator();
                while (it.hasNext()) {
                    Integer numLIZ = ((C2122408Db) it.next()).LIZ();
                    if (numLIZ != null && numLIZ.intValue() == 5558) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
