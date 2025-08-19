package X;

import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDeleteHelper$deletePublishInfoImage$1;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Jh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502830Jh0 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(String imageId, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(imageId, "imageId");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((C520490KMq) it.next()).LIZIZ, imageId)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() < 0) {
            return -1;
        }
        int iIntValue = numValueOf.intValue();
        list.remove(iIntValue);
        return iIntValue;
    }

    public static void LIZ(AVPublishInfo aVPublishInfo, String str, Function1 function1) {
        String str2;
        Object next;
        if (str != null && aVPublishInfo != null) {
            PoiContentSetting.LIZ.getClass();
            if (PoiContentSetting.LIZJ()) {
                Iterator<T> it = aVPublishInfo.getImageList().iterator();
                while (true) {
                    str2 = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C520490KMq) next).LIZIZ, str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C520490KMq c520490KMq = (C520490KMq) next;
                if (c520490KMq != null) {
                    str2 = c520490KMq.LIZLLL;
                }
                ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS94S1200000_12(str2, (String) new ALambdaS94S1200000_12(aVPublishInfo, (AVPublishInfo) str, (String) function1, (Function1<? super Boolean, Unit>) 34), (Function1<? super Boolean, Unit>) aVPublishInfo, (AVPublishInfo) 35));
                return;
            }
            C438810H2m.LIZ.execute(new PoiImageDeleteHelper$deletePublishInfoImage$1(aVPublishInfo, str));
            if (function1 == null) {
                return;
            }
            function1.invoke(Boolean.TRUE);
            return;
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
