package X;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Pair;

/* renamed from: X.0Ohd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C630620Ohd {
    public final Context LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public long LJIILJJIL;
    public int LJIILL;
    public int LJIILLIIL;
    public Intent LJIIZILJ;
    public InterfaceC630960OiB LJIJJ;
    public int LJIJJLI;
    public String LJIL;
    public float LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public String LJJIIJ;
    public String LJJIIJZLJL;
    public InterfaceC636970Ors LJJIIZ;
    public InterfaceC631040OiJ LJJIIZI;
    public AssetManager LJJIJ;
    public String LJJIJIIJI;
    public Object LJJIJIIJIL;
    public boolean LJJIJIL;
    public int LJJIJL;
    public int LJJIJLIJ;
    public String LJJIZ;
    public InterfaceC630890Oi4 LJJJ;
    public boolean LJJJI;
    public C626870Oba LJJJIL;
    public boolean LJJJJI;
    public boolean LJJJJIZL;
    public Pair<Integer, Integer> LJJJJJ;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public boolean LJJJJLI;
    public boolean LJJJJLL;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public boolean LJJJZ;
    public boolean LJJL;
    public boolean LJJLI;
    public int LJIJ = -1;
    public int LJIJI = -1;
    public int LJJIL = 2;
    public boolean LJJJJ = true;
    public int LJJJJZ = -1;
    public String LJJJLZIJ = "";

    public final C630610Ohc LIZ() {
        String str;
        int iMin;
        String str2;
        int i = this.LIZLLL;
        if (i == 0) {
            i = LivePhotoEditExperiments.DEFAULT;
        }
        this.LIZLLL = i;
        int i2 = this.LJ;
        if (i2 == 0) {
            i2 = CameraPositionSearchWaitTime.DEFAULT;
        }
        this.LJ = i2;
        int i3 = this.LJFF;
        if (i3 == 0) {
            i3 = 800;
        }
        this.LJFF = i3;
        int i4 = this.LJIIIIZZ;
        if (i4 == 0) {
            i4 = 360;
        }
        this.LJIIIIZZ = i4;
        int i5 = this.LJIIIZ;
        if (i5 == 0) {
            i5 = 640;
        }
        this.LJIIIZ = i5;
        int i6 = this.LJI;
        if (i6 == 0) {
            i6 = 15;
        }
        this.LJI = i6;
        int i7 = this.LJIILIIL;
        if (i7 == 0) {
            i7 = 9;
        }
        this.LJIILIIL = i7;
        long j = this.LJIILJJIL;
        if (j == 0) {
            j = 60000;
        }
        this.LJIILJJIL = j;
        int i8 = this.LJIILL;
        if (i8 == 0) {
            i8 = 44100;
        }
        this.LJIILL = i8;
        int i9 = 2;
        int i10 = 1;
        if (this.LJIILLIIL != 2) {
            i9 = 1;
        }
        this.LJIILLIIL = i9;
        String str3 = "";
        if (TextUtils.isEmpty(this.LIZIZ)) {
            str = "";
        } else {
            str = this.LIZIZ;
        }
        this.LIZIZ = str;
        int i11 = this.LJIIL;
        if (i11 == 0) {
            iMin = 1;
        } else {
            iMin = Math.min(i11, 3);
        }
        this.LJIIL = iMin;
        int i12 = this.LJIJ;
        if (i12 == -1) {
            i12 = 4;
        }
        this.LJIJ = i12;
        int i13 = this.LJIJI;
        if (i13 == -1) {
            i13 = 1;
        }
        this.LJIJI = i13;
        if ("".equals(this.LJIL)) {
            str2 = "live-stream-sdk";
        } else {
            str2 = this.LJIL;
        }
        this.LJIL = str2;
        int i14 = this.LJJIFFI;
        if (i14 != 0) {
            i10 = i14;
        }
        this.LJJIFFI = i10;
        float f = this.LJJ;
        if (f == 0.0f) {
            f = 2.0f;
        }
        this.LJJ = f;
        String str4 = this.LJJIIJZLJL;
        if (str4 == null) {
            str4 = "";
        }
        this.LJJIIJZLJL = str4;
        String str5 = this.LJJIIJ;
        if (str5 == null) {
            str5 = "";
        }
        this.LJJIIJ = str5;
        if (!TextUtils.isEmpty(this.LJJIZ)) {
            str3 = this.LJJIZ;
        }
        this.LJJIZ = str3;
        return new C630610Ohc(this);
    }

    public C630620Ohd(Context context) {
        this.LIZ = context;
    }
}
