package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "已废弃", replaceWith = @ReplaceWith(expression = "ContactsDialogUIConfigs.value.imageUrl", imports = {"com.ss.android.ugc.aweme.contact.experiment.ContactsDialogUIConfigs"}))
@SettingsKey("upload_contacts_policy_pic_new")
/* renamed from: X.02Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C602902Gq {
    public static final String LIZ;

    static {
        String stringValue = SettingsManager.getInstance().getStringValue("upload_contacts_policy_pic_new", "https://sf3-dycdn-tos.pstatp.com/obj/im-resource/img_dialog_contacts.png");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
