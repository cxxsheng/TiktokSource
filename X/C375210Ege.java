package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("im_sleep_notice_gif_text")
/* renamed from: X.0Ege, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C375210Ege {

    @Group(isDefault = true, value = "默认支持晚安表情")
    public static final ArrayList<String> LIZ;
    public static final ArrayList<String> LIZIZ;

    static {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(C0FEA.LIZ(R.string.__res_0x7f114b07));
        LIZ = arrayListArrayListOf;
        ArrayList<String> arrayList = (ArrayList) SettingsManager.getInstance().getValueSafely("im_sleep_notice_gif_text", ArrayList.class, arrayListArrayListOf);
        if (arrayList != null) {
            arrayListArrayListOf = arrayList;
        }
        LIZIZ = arrayListArrayListOf;
    }
}
