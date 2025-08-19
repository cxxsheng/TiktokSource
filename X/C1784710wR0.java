package X;

import X.C1784760wR5;
import X.InterfaceC1784740wR3;
import android.content.Context;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.io.File;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wR0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784710wR0 implements InterfaceC1784740wR3 {
    public final Context LIZIZ;
    public final InterfaceC1784730wR2 LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public C1784710wR0(Context context, C2363101HVp oliveDecode) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oliveDecode, "oliveDecode");
        this.LIZIZ = context;
        this.LIZJ = oliveDecode;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new Function0<Boolean>() { // from class: com.oplus.gallery.olive_decoder_android.a$b
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public Boolean invoke() {
                boolean zHasSystemFeature;
                C1784760wR5 c1784760wR5 = InterfaceC1784740wR3.LIZ;
                Context context2 = this.a.LIZIZ;
                c1784760wR5.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                PackageManager packageManager = context2.getPackageManager();
                if (packageManager == null) {
                    zHasSystemFeature = false;
                } else {
                    zHasSystemFeature = packageManager.hasSystemFeature("oplus.software.gallery.olive");
                }
                return Boolean.valueOf(zHasSystemFeature);
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: com.oplus.gallery.olive_decoder_android.a$a
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public String invoke() {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this.a.LIZIZ);
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
                String str = File.separator;
                sb.append((Object) str);
                sb.append("oplus_live");
                sb.append((Object) str);
                return sb.toString();
            }
        });
    }

    @Override // X.InterfaceC1784730wR2
    public final C2363111HVq LIZ() {
        if (LJ()) {
            return this.LIZJ.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1784730wR2
    public final boolean LIZIZ() {
        if (LJ()) {
            return this.LIZJ.LIZIZ();
        }
        return false;
    }

    @Override // X.InterfaceC1784730wR2
    public final InputStream LIZJ() {
        if (LJ()) {
            return this.LIZJ.LIZJ();
        }
        return null;
    }

    @Override // X.InterfaceC1784730wR2
    public final InputStream LIZLLL() {
        if (LJ()) {
            return this.LIZJ.LIZLLL();
        }
        return null;
    }

    public final boolean LJ() {
        if (IExternalService.Companion.getOrDefault().albumService().needSkipOppoIsDeviceSupportLivePhoto()) {
            return true;
        }
        return ((Boolean) this.LIZLLL.getValue()).booleanValue();
    }

    public final void LJFF() {
        File[] fileArrListFiles;
        if (this.LJ.getValue() == null) {
            return;
        }
        File file = new File((String) this.LJ.getValue());
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            int length = fileArrListFiles.length;
            int i = 0;
            while (i < length) {
                File file2 = fileArrListFiles[i];
                i++;
                if (file2.isFile()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
    }
}
