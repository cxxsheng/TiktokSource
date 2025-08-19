package X;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.ecom.arch.slice.adapter.ISlcAdapterItem;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateNode;
import com.bytedance.android.ecom.arch.slice.slices.template.TemplateSlice;
import com.bytedance.android.shopping.anchorv3.ExceptionFixer;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Co8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328890Co8 {
    public static final C0D4B LJ = new C0D4B();
    public JSONObject LIZ = new JSONObject();
    public final JSONArray LIZIZ = new JSONArray();
    public final JSONArray LIZJ = new JSONArray();
    public final JSONArray LIZLLL = new JSONArray();

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("TAG", "AnchorV4CrashHelper");
        jSONObject.put("recyclerViewInfo", this.LIZ);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("cvoRecords", this.LIZIZ);
        jSONObject2.put("requestRecords", this.LIZJ);
        jSONObject2.put("gulRecords", this.LIZLLL);
        jSONObject.put("pdpInfo", jSONObject2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LIZJ(List<? extends ISlcAdapterItem> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    JSONArray jSONArray = this.LIZIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(String.valueOf(SystemClock.elapsedRealtime()), LIZ(list));
                    Result.m1866constructorimpl(jSONArray.put(jSONObject));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.anc47", "reccom2voscha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static JSONArray LIZ(List list) {
        String name;
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ISlcAdapterItem iSlcAdapterItem = (ISlcAdapterItem) it.next();
            String simpleName = "";
            if (iSlcAdapterItem instanceof SliceGroup) {
                String sliceId = ((BaseSlice) iSlcAdapterItem).getSliceId();
                if (sliceId != null) {
                    simpleName = sliceId;
                }
            } else {
                if (iSlcAdapterItem instanceof VOIdentifier) {
                    simpleName = iSlcAdapterItem.getClass().getSimpleName();
                } else if (iSlcAdapterItem instanceof TemplateSlice) {
                    StringBuilder sb = StringBuilderCache.get();
                    TemplateSlice templateSlice = (TemplateSlice) iSlcAdapterItem;
                    String sliceId2 = templateSlice.getSliceId();
                    if (sliceId2 == null) {
                        sliceId2 = "";
                    }
                    sb.append(sliceId2);
                    TemplateNode template = templateSlice.getTemplate();
                    if (template != null && (name = template.getName()) != null) {
                        simpleName = name;
                    }
                    sb.append(simpleName);
                    simpleName = StringBuilderCache.release(sb);
                }
                if (simpleName != null) {
                }
            }
            jSONArray.put(simpleName);
        }
        return jSONArray;
    }

    public final void LIZIZ(RecyclerView recyclerView, StaggeredGridLayoutManager layoutManager) {
        List list;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        try {
            this.LIZ = new JSONObject();
            ExceptionFixer.LIZ.getClass();
            Object objLIZJ = ExceptionFixer.LIZJ(layoutManager, "mLazySpanLookup", ExceptionFixer.LIZIZ, null);
            Object objLIZJ2 = ExceptionFixer.LIZJ(objLIZJ, "mData", ExceptionFixer.LIZJ, null);
            Object objLIZJ3 = ExceptionFixer.LIZJ(objLIZJ, "mFullSpanItems", ExceptionFixer.LIZLLL, null);
            if (objLIZJ2 instanceof int[]) {
                this.LIZ.put("mLazySpanLookup.mData.size", ((int[]) objLIZJ2).length);
            }
            if ((objLIZJ3 instanceof List) && (list = (List) objLIZJ3) != null) {
                JSONArray jSONArray = new JSONArray();
                for (Object obj : list) {
                    ExceptionFixer.LIZ.getClass();
                    jSONArray.put(ExceptionFixer.LIZJ(obj, "mPosition", ExceptionFixer.LJ, null));
                }
                this.LIZ.put("mLazySpanLookup.mFullSpanItems", jSONArray);
            }
            JSONObject jSONObject = this.LIZ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("childCount", recyclerView.getChildCount());
            int[] iArr = new int[layoutManager.getSpanCount()];
            Arrays.fill(iArr, -1);
            layoutManager.findFirstVisibleItemPositions(iArr);
            jSONObject2.put("firstVisiblePosition", CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.toList(iArr), null, null, null, 0, null, null, 63, null));
            Arrays.fill(iArr, -1);
            layoutManager.findLastVisibleItemPositions(iArr);
            jSONObject2.put("lastVisiblePosition", CollectionsKt___CollectionsKt.joinToString$default(ArraysKt___ArraysKt.toList(iArr), null, null, null, 0, null, null, 63, null));
            Result.m1866constructorimpl(jSONObject.put("recyclerView", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.anc47", "col1rec8vi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
