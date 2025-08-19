package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;

/* renamed from: X.18bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21360018bj {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public IAppContextDepend LJIIL;

    public final String LIZIZ() {
        if (LIZ(this.LIZ)) {
            this.LIZ = LJ().getAppId();
        }
        return this.LIZ;
    }

    public final String LIZJ() {
        if (LIZ(this.LIZIZ)) {
            this.LIZIZ = LJ().getAppName();
        }
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        if (LIZ(this.LJFF)) {
            this.LJFF = LJ().getChannel();
        }
        return this.LJFF;
    }

    public final IAppContextDepend LJ() {
        if (this.LJIIL == null) {
            this.LJIIL = (IAppContextDepend) C1571770qtY.a.getService(IAppContextDepend.class);
        }
        return this.LJIIL;
    }

    public final String LJFF() {
        if (LIZ(this.LJIIIZ)) {
            this.LJIIIZ = LJ().getDeviceId();
        }
        return this.LJIIIZ;
    }

    public final String LJI() {
        if (!C18WZ.LJFF) {
            return "";
        }
        if (LIZ(this.LJIIJJI)) {
            this.LJIIJJI = LJ().getOpenUdid();
        }
        return this.LJIIJJI;
    }

    public final String LJII() {
        if (!C18WZ.LJFF) {
            return "";
        }
        if (LIZ(this.LJIIJ)) {
            this.LJIIJ = LJ().getUuid();
        }
        return this.LJIIJ;
    }

    public final String toString() {
        String strEncode;
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(LIZLLL())) {
            sb.append("&channel=");
            sb.append(Uri.encode(LIZLLL()));
        }
        if (!TextUtils.isEmpty(LIZIZ())) {
            sb.append("&aid=");
            sb.append(Uri.encode(LIZIZ()));
        }
        if (!TextUtils.isEmpty(LIZJ())) {
            sb.append("&app_name=");
            sb.append(Uri.encode(LIZJ()));
        }
        if (LIZ(this.LJ)) {
            this.LJ = LJ().getUpdateVersionCode();
        }
        if (!TextUtils.isEmpty(this.LJ)) {
            sb.append("&update_version_code=");
            if (LIZ(this.LJ)) {
                this.LJ = LJ().getUpdateVersionCode();
            }
            sb.append(Uri.encode(this.LJ));
        }
        if (LIZ(this.LIZJ)) {
            this.LIZJ = LJ().getVersionCode();
        }
        if (!TextUtils.isEmpty(this.LIZJ)) {
            sb.append("&version_code=");
            if (LIZ(this.LIZJ)) {
                this.LIZJ = LJ().getVersionCode();
            }
            sb.append(Uri.encode(this.LIZJ));
        }
        if (LIZ(this.LIZLLL)) {
            this.LIZLLL = LJ().getVersionName();
        }
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            sb.append("&version_name=");
            if (LIZ(this.LIZLLL)) {
                this.LIZLLL = LJ().getVersionName();
            }
            sb.append(Uri.encode(this.LIZLLL));
        }
        if (LIZ(this.LJI)) {
            this.LJI = LJ().getManifestVersionCode();
        }
        if (!TextUtils.isEmpty(this.LJI)) {
            sb.append("&manifest_version_code=");
            if (LIZ(this.LJI)) {
                this.LJI = LJ().getManifestVersionCode();
            }
            sb.append(Uri.encode(this.LJI));
        }
        sb.append("&language=");
        if (LIZ(this.LJII)) {
            this.LJII = LJ().getLanguage();
        }
        if (TextUtils.isEmpty(this.LJII)) {
            strEncode = "zh";
        } else {
            if (LIZ(this.LJII)) {
                this.LJII = LJ().getLanguage();
            }
            strEncode = Uri.encode(this.LJII);
        }
        sb.append(strEncode);
        if (LIZ(this.LJIIIIZZ)) {
            this.LJIIIIZZ = LJ().getInstallId();
        }
        if (!TextUtils.isEmpty(this.LJIIIIZZ)) {
            sb.append("&iid=");
            if (LIZ(this.LJIIIIZZ)) {
                this.LJIIIIZZ = LJ().getInstallId();
            }
            sb.append(Uri.encode(this.LJIIIIZZ));
        }
        if (!TextUtils.isEmpty(LJFF())) {
            sb.append("&device_id=");
            sb.append(Uri.encode(LJFF()));
        }
        if (!TextUtils.isEmpty(LJII())) {
            sb.append("&uuid=");
            sb.append(Uri.encode(LJII()));
        }
        if (!TextUtils.isEmpty(LJI())) {
            sb.append("&openudid=");
            sb.append(Uri.encode(LJI()));
        }
        return sb.toString();
    }

    public final boolean LIZ(String str) {
        if (TextUtils.isEmpty(str) && LJ() != null) {
            return true;
        }
        return false;
    }
}
