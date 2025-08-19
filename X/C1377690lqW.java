package X;

import android.net.Uri;
import bolts.Continuation;
import bolts.Task;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.LightInteractionForSkylight;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.LightInteractionForSkylights;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377690lqW<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    public C1377690lqW(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        ArrayList arrayList;
        List<LightInteractionForSkylight> listLIZ;
        if (task.isFaulted()) {
            IMLog iMLog = IMLog.LIZ;
        }
        IBusinessData iBusinessData = (IBusinessData) task.getResult();
        if ((iBusinessData instanceof LightInteractionForSkylights) && (listLIZ = ((LightInteractionForSkylights) iBusinessData).LIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
            for (LightInteractionForSkylight lightInteractionForSkylight : listLIZ) {
                String strLIZ = lightInteractionForSkylight.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                String strLIZIZ = lightInteractionForSkylight.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                String strLIZJ = lightInteractionForSkylight.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String strLIZLLL = lightInteractionForSkylight.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                arrayList.add(new C1377570lqK(strLIZ, strLIZIZ, strLIZJ, strLIZLLL));
            }
        } else {
            arrayList = new ArrayList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C1377570lqK c1377570lqK = (C1377570lqK) next;
            if (c1377570lqK.LIZLLL != null && c1377570lqK.LIZ != null) {
                arrayList2.add(next);
            }
        }
        String str = this.a;
        String str2 = this.b;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            C1377570lqK c1377570lqK2 = (C1377570lqK) next2;
            if (StringsKt__StringsKt.contains$default((CharSequence) c1377570lqK2.LIZLLL, (CharSequence) "//im/send_light_interaction", false, 2, (Object) null)) {
                String queryParameter = Uri.parse(c1377570lqK2.LIZLLL).getQueryParameter("name");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (C1735120v91.LIZIZ(queryParameter, false, null, 6) != null) {
                    arrayList3.add(next2);
                }
            } else {
                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                if (!platformAbility.getXrtcAwemeService().LJJJJ(c1377570lqK2.LIZLLL) || platformAbility.getXrtcAwemeService().LJJIJIIJI(c1377570lqK2.LIZLLL, str, str2)) {
                    arrayList3.add(next2);
                }
            }
        }
        return arrayList3;
    }
}
