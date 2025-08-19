package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0AfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272450AfI {
    @JvmStatic
    public static final boolean LIZ(InterfaceC275220Ajl interfaceC275220Ajl) {
        Fragment fragment;
        Bundle arguments;
        if (interfaceC275220Ajl != null && (fragment = interfaceC275220Ajl.getFragment()) != null && (arguments = fragment.getArguments()) != null) {
            int i = arguments.getInt("live.intent.extra.ITEM_TYPE", -1);
            if (i == 14 || i == 15 || i == 16) {
                return true;
            }
            return false;
        }
        return false;
    }
}
