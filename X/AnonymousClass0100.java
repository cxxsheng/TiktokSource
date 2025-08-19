package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("account_cert_error_code_settings")
/* renamed from: X.0100, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0100 {

    @Group(isDefault = true, value = "默认")
    public static final ArrayList<Integer> LIZ;
    public static final ArrayList<Integer> LIZIZ;

    static {
        ArrayList<Integer> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(2079, 2080, 2124);
        LIZ = arrayListArrayListOf;
        ArrayList<Integer> arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("account_cert_error_code_settings", ArrayList.class, arrayListArrayListOf);
        if (arrayList != null) {
            arrayListArrayListOf = arrayList;
        }
        LIZIZ = arrayListArrayListOf;
    }
}
