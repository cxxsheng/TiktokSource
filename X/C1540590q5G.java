package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* renamed from: X.0q5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540590q5G {
    public static int LJIIJ;
    public final Context LIZ;
    public final String LIZIZ;
    public final List<Pattern> LIZJ;
    public final List<Uri> LIZLLL;
    public final List<InterfaceC1510450pIe> LJ;
    public final String LJFF;
    public final InterfaceC1540610q5I LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public C1540590q5G(C1540570q5E c1540570q5E) {
        Context context = c1540570q5E.LIZ;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext == null) {
                this.LIZ = c1540570q5E.LIZ;
            } else {
                this.LIZ = applicationContext;
            }
            if (TextUtils.isEmpty(c1540570q5E.LIZJ)) {
                this.LJII = C1540660q5N.LIZ(this.LIZ);
            } else {
                this.LJII = c1540570q5E.LIZJ;
            }
            if (!TextUtils.isEmpty(c1540570q5E.LIZIZ)) {
                this.LIZIZ = c1540570q5E.LIZIZ;
                if (!TextUtils.isEmpty(c1540570q5E.LJIIIZ)) {
                    this.LJIIIIZZ = c1540570q5E.LJIIIZ;
                    int i = c1540570q5E.LJIIJJI;
                    if (i != 0) {
                        LJIIJ = i;
                    }
                    this.LIZJ = c1540570q5E.LJI;
                    this.LJ = c1540570q5E.LIZLLL;
                    List<Uri> list = c1540570q5E.LJII;
                    if (list == null) {
                        this.LIZLLL = Arrays.asList(Uri.fromFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ), "gecko_offline_res_x")));
                    } else {
                        this.LIZLLL = list;
                    }
                    this.LJFF = c1540570q5E.LJIIIIZZ;
                    this.LJI = c1540570q5E.LJ;
                    String str = c1540570q5E.LJIIJ;
                    this.LJIIIZ = str;
                    if (!TextUtils.isEmpty(str)) {
                        return;
                    } else {
                        throw new IllegalArgumentException("region == null");
                    }
                }
                throw new IllegalArgumentException("host empty");
            }
            throw new IllegalArgumentException("accessKey empty");
        }
        throw new IllegalArgumentException("context == null");
    }
}
