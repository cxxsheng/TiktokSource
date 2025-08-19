package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("f2f_inner_intro")
/* renamed from: X.0QX6, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QX6 {

    @Group(isDefault = true, value = "默认配置")
    public static final C0QX5 LIZ = new C0QX5(3.0d, CollectionsKt__CollectionsKt.mutableListOf(ApplicationHolder.getApplication().getString(R.string.__res_0x7f112c9a), "面对面一起抖，就能添加对方为抖音朋友哦..."));
}
