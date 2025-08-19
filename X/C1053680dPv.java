package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.abtest.InputBarIconOptAB;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0dPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053680dPv {
    public static final Map<Context, C1053590dPm> LIZ = new ConcurrentHashMap();

    public static void LIZ(FragmentActivity fragmentActivity) {
        C1053590dPm c1053590dPm;
        if (fragmentActivity != null && ((Boolean) InputBarIconOptAB.LIZ.getValue()).booleanValue() && (c1053590dPm = (C1053590dPm) ((ConcurrentHashMap) LIZ).remove(fragmentActivity)) != null) {
            c1053590dPm.LIZJ = false;
            ((ConcurrentHashMap) c1053590dPm.LIZLLL).clear();
        }
    }
}
