package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.LinkShareToThirdDialogFragment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856210yIK {
    public static LinkShareToThirdDialogFragment LIZ(String copiedLink, String enterFrom, String identifier, int i, boolean z, int i2, String str, Map map) {
        Intrinsics.checkNotNullParameter(copiedLink, "copiedLink");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        LinkShareToThirdDialogFragment linkShareToThirdDialogFragment = new LinkShareToThirdDialogFragment();
        Bundle bundle = new Bundle();
        LinkShareToThirdDialogFragment.Companion.getClass();
        bundle.putString(LinkShareToThirdDialogFragment.KEY_COPIED_LINK, copiedLink);
        bundle.putString("enter_from", enterFrom);
        bundle.putString("key_identifier", identifier);
        bundle.putInt("schema_type", i);
        bundle.putBoolean("enable_privacy_user_setting", z);
        bundle.putInt("dialog_type", i2);
        bundle.putString("title_text", str);
        if (map != null) {
            C1837340xnt.LIZJ(bundle, "log_map", map);
        }
        linkShareToThirdDialogFragment.setArguments(bundle);
        return linkShareToThirdDialogFragment;
    }
}
