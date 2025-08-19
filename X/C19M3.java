package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.SpareOpenAppSchemaItem;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.19M3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19M3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(C19M4 c19m4) {
        List<SpareOpenAppSchemaItem> schemaList;
        if (c19m4 != null) {
            schemaList = c19m4.getSchemaList();
        } else {
            schemaList = null;
        }
        if (schemaList != null && schemaList.isEmpty()) {
            return false;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (schemaList != null) {
            Iterator<T> it = schemaList.iterator();
            while (it.hasNext()) {
                if (ToolUtils.isInstalledApp(applicationContext, ((SpareOpenAppSchemaItem) it.next()).getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }
}
