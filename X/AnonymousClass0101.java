package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("previous_recommend_reason_filter")
/* renamed from: X.0101, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0101 {

    @Group(isDefault = true, value = "^粉丝(\\d+)(.*)(\\d*)(\\w?)")
    public static final ArrayList<String> LIZ;
    public static final ArrayList<String> LIZIZ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("^粉丝\\d+\\.?\\d*\\w?", "^可能感兴趣的人$");
        LIZ = arrayListArrayListOf;
        ArrayList<String> arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("previous_recommend_reason_filter", ArrayList.class, arrayListArrayListOf);
        if (arrayList != null) {
            arrayListArrayListOf = arrayList;
        }
        LIZIZ = arrayListArrayListOf;
    }
}
