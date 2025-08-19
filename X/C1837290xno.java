package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.group.api.exp.IMGroupApplyTrackFix2Setting;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMInternalService;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837290xno {
    public String LIZ;
    public Uri LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public Function0<Unit> LJIILJJIL;

    public final void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String LIZIZ() {
        PlatformAbility.LIZIZ.getReflow().LJI();
        return "fragment_type";
    }

    public C1837290xno() {
        new Bundle();
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJJI = "";
    }

    public final boolean LIZ() {
        if (IMInternalService.createIIMInternalServicebyMonsterPlugin(false).isImReduction()) {
            IMLog.i("is im reduction");
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema: ");
        sb.append(this.LIZ);
        sb.append(", keyUrl: ");
        sb.append(this.LIZJ);
        sb.append(", cId: ");
        sb.append(this.LJ);
        sb.append(", secretType: ");
        sb.append(this.LJIIIIZZ);
        sb.append(", enterFrom: ");
        sb.append(this.LJFF);
        IMLog.i(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LIZJ) || TextUtils.isEmpty(this.LJ) || TextUtils.isEmpty(this.LJIIIIZZ) || TextUtils.isEmpty(this.LJFF)) {
            return false;
        }
        return true;
    }

    public final DialogFragment LJ(Context context) {
        String str;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = this.LJIIJ;
        String str2 = "token";
        if (i == 35) {
            str = "token";
        } else {
            if (i == 67) {
                str = "link";
            } else {
                str = null;
                if (i != 35) {
                    if (i != 67) {
                        str2 = null;
                    }
                }
            }
            str2 = "click_share_link";
        }
        if (IMGroupApplyTrackFix2Setting.LIZ()) {
            if (Intrinsics.areEqual(this.LJFF, "share_link")) {
                this.LJFF = "link";
            }
            if (IMExtensionsKt.isNonNullOrEmpty(this.LJFF)) {
                str = this.LJFF;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(this.LJI)) {
                str2 = this.LJI;
            }
        }
        C1837060xnR c1837060xnR = new C1837060xnR();
        Integer numValueOf = Integer.valueOf(Integer.parseInt(this.LJIIIIZZ));
        C1837050xnQ c1837050xnQ = c1837060xnR.LIZ;
        c1837050xnQ.LIZJ = numValueOf;
        c1837050xnQ.LIZ = this.LJ;
        c1837050xnQ.LJJI = this.LJIIJ;
        c1837050xnQ.LJIIZILJ = this.LJFF;
        c1837050xnQ.LJJIL = this.LJI;
        c1837050xnQ.LJIJI = this.LJII;
        c1837050xnQ.LJIJJ = this.LJIILJJIL;
        c1837060xnR.LIZ(this.LJIIIZ);
        String scene = this.LJIIJJI;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1837050xnQ c1837050xnQ2 = c1837060xnR.LIZ;
        c1837050xnQ2.getClass();
        c1837050xnQ2.LJJII = scene;
        String str3 = this.LIZLLL;
        C1837050xnQ c1837050xnQ3 = c1837060xnR.LIZ;
        c1837050xnQ3.LIZLLL = str3;
        c1837050xnQ3.LJJJJJ = this.LJIIL;
        c1837050xnQ3.LJJIZ = str2;
        c1837050xnQ3.LJJJ = str;
        String str4 = this.LJIILIIL;
        if (str4 != null) {
            c1837060xnR.LIZ.LJIIJ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_user_id", str4));
        }
        C1837050xnQ c1837050xnQ4 = c1837060xnR.LIZ;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            return C1838840xqJ.LIZIZ.join().LJII(supportFragmentManager, c1837050xnQ4);
        }
        Function0<Unit> function0 = this.LJIILJJIL;
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|2|(29:4|(1:6)|7|(1:11)|12|77|15|(1:17)|18|(1:22)|23|(1:27)|28|29|(1:33)|34|(1:38)|39|(1:43)|44|(1:48)|49|(5:51|(1:55)|56|(1:60)|61)|(1:65)|66|(1:72)(1:70)|71|75|76)(1:13)|14|7|(2:9|11)(0)|12|77|15|(0)|18|(4:20|22|23|(5:25|27|28|29|(4:31|33|34|(4:36|38|39|(4:41|43|44|(7:46|48|49|(0)|(2:63|65)|66|(3:68|72|71)(0))(0))(0))(0))(0))(0))(0)|75|76) */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0103, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0104, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.i.sd.cha.com9.com320", "in", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(O.O.C("fail : ", r4.getMessage()));
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:15:0x003b, B:17:0x004c, B:18:0x0052, B:20:0x006b, B:23:0x0074, B:25:0x007a, B:28:0x0083, B:31:0x008b, B:34:0x0092, B:36:0x0096, B:39:0x009f, B:41:0x00a5, B:44:0x00ae, B:46:0x00b4, B:49:0x00bd, B:51:0x00c5, B:53:0x00c9, B:56:0x00d2, B:58:0x00d8, B:61:0x00e1, B:63:0x00e5, B:66:0x00ec, B:68:0x00f2, B:70:0x00fa, B:71:0x00fe), top: B:77:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5 A[Catch: Exception -> 0x0103, TryCatch #0 {Exception -> 0x0103, blocks: (B:15:0x003b, B:17:0x004c, B:18:0x0052, B:20:0x006b, B:23:0x0074, B:25:0x007a, B:28:0x0083, B:31:0x008b, B:34:0x0092, B:36:0x0096, B:39:0x009f, B:41:0x00a5, B:44:0x00ae, B:46:0x00b4, B:49:0x00bd, B:51:0x00c5, B:53:0x00c9, B:56:0x00d2, B:58:0x00d8, B:61:0x00e1, B:63:0x00e5, B:66:0x00ec, B:68:0x00f2, B:70:0x00fa, B:71:0x00fe), top: B:77:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.os.Bundle r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1837290xno.LIZJ(android.os.Bundle, kotlin.jvm.functions.Function0):void");
    }
}
