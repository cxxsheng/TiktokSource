package X;

import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ql3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683700Ql3 {
    public static final String[] LIZ = {C739390Ssg.LIZJ(R.string.__res_0x7f117445), C739390Ssg.LIZJ(R.string.__res_0x7f117439), C739390Ssg.LIZJ(R.string.__res_0x7f11744d), C739390Ssg.LIZJ(R.string.__res_0x7f11743f), C739390Ssg.LIZJ(R.string.__res_0x7f117446)};
    public static final String[] LIZIZ = new String[0];
    public static final String[] LIZJ = {C739390Ssg.LIZJ(R.string.__res_0x7f110e56), C739390Ssg.LIZJ(R.string.__res_0x7f11749d)};
    public static final String[] LIZLLL = {C739390Ssg.LIZJ(R.string.__res_0x7f11742f), C739390Ssg.LIZJ(R.string.__res_0x7f11744a), C739390Ssg.LIZJ(R.string.__res_0x7f117428), C739390Ssg.LIZJ(R.string.__res_0x7f11742a), C739390Ssg.LIZJ(R.string.__res_0x7f117429), C739390Ssg.LIZJ(R.string.__res_0x7f11743a), C739390Ssg.LIZJ(R.string.__res_0x7f11743e), C739390Ssg.LIZJ(R.string.__res_0x7f117426), C739390Ssg.LIZJ(R.string.__res_0x7f117443), C739390Ssg.LIZJ(R.string.__res_0x7f11742b)};
    public static final String[] LJ = {C739390Ssg.LIZJ(R.string.__res_0x7f117451), C739390Ssg.LIZJ(R.string.__res_0x7f11743c), C739390Ssg.LIZJ(R.string.__res_0x7f11744f), C739390Ssg.LIZJ(R.string.__res_0x7f112dbe), C739390Ssg.LIZJ(R.string.__res_0x7f110e5a), C739390Ssg.LIZJ(R.string.__res_0x7f117423), CameraShootMode.SHOOT_MODE_INSPIRE.getUiTag()};

    @JvmStatic
    public static final boolean LIZ(CharSequence charSequence) {
        for (String str : LIZIZ) {
            if (TextUtils.equals(charSequence, str)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ(CharSequence charSequence) {
        for (String str : LIZ) {
            if (TextUtils.equals(charSequence, str)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(CharSequence charSequence) {
        for (String str : LIZLLL) {
            if (TextUtils.equals(charSequence, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZLLL(ShortVideoContext shortVideoContext, String str) {
        if ((TextUtils.equals(str, C739390Ssg.LIZJ(R.string.__res_0x7f11743a)) || (shortVideoContext != null && shortVideoContext.n4)) && C682710QjS.LIZ) {
            return true;
        }
        return false;
    }

    public static List LIZJ(Context context, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        if (!CreativePermissionManager.LJ(30, context) && (LIZIZ(charSequence) || LJ(charSequence))) {
            arrayList.add("android.permission.CAMERA");
        }
        if (!CreativePermissionManager.LIZLLL(30, context) && (LIZ(charSequence) || LJ(charSequence))) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        return arrayList;
    }
}
